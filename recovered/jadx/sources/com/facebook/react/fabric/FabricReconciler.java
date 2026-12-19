package com.facebook.react.fabric;

import android.util.Log;
import com.facebook.react.common.ArrayUtils;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.UIViewOperationQueue;
import com.facebook.react.uimanager.ViewAtIndex;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class FabricReconciler {
    private static final boolean DEBUG = true;
    private static final String TAG = FabricReconciler.class.getSimpleName();
    private UIViewOperationQueue uiViewOperationQueue;

    public FabricReconciler(UIViewOperationQueue uiViewOperationQueue) {
        this.uiViewOperationQueue = uiViewOperationQueue;
    }

    public void manageChildren(ReactShadowNode previousRootShadowNode, ReactShadowNode newRootShadowNode) {
        List<ReactShadowNode> prevList = previousRootShadowNode == null ? null : previousRootShadowNode.getChildrenList();
        manageChildren(newRootShadowNode, prevList, newRootShadowNode.getChildrenList());
    }

    private void manageChildren(ReactShadowNode parent, @Nullable List<ReactShadowNode> prevList, @Nullable List<ReactShadowNode> newList) {
        if (prevList == null) {
            prevList = Collections.emptyList();
        }
        if (newList == null) {
            newList = Collections.emptyList();
        }
        int sameReactTagIndex = 0;
        while (sameReactTagIndex < Math.min(prevList.size(), newList.size())) {
            ReactShadowNode prevNode = prevList.get(sameReactTagIndex);
            ReactShadowNode newNode = newList.get(sameReactTagIndex);
            if (prevNode != newNode) {
                if (prevNode.getReactTag() != newNode.getReactTag()) {
                    break;
                }
                enqueueUpdateProperties(newNode);
                manageChildren(prevNode, prevNode.getChildrenList(), newNode.getChildrenList());
                newNode.setOriginalReactShadowNode(null);
            }
            sameReactTagIndex++;
        }
        int firstRemovedOrAddedViewIndex = sameReactTagIndex;
        Set<Integer> addedTags = new HashSet<>();
        List<ViewAtIndex> viewsToAdd = new LinkedList<>();
        for (int k = firstRemovedOrAddedViewIndex; k < newList.size(); k++) {
            ReactShadowNode newNode2 = newList.get(k);
            if (!newNode2.isVirtual()) {
                enqueueUpdateProperties(newNode2);
                viewsToAdd.add(new ViewAtIndex(newNode2.getReactTag(), k));
                manageChildren(newNode2, newNode2.getOriginalReactShadowNode() == null ? null : newNode2.getOriginalReactShadowNode().getChildrenList(), newNode2.getChildrenList());
                newNode2.setOriginalReactShadowNode(null);
                addedTags.add(Integer.valueOf(newNode2.getReactTag()));
            }
        }
        List<Integer> tagsToDelete = new LinkedList<>();
        List<Integer> indicesToRemove = new LinkedList<>();
        for (int j = prevList.size() - 1; j >= firstRemovedOrAddedViewIndex; j--) {
            ReactShadowNode nodeToRemove = prevList.get(j);
            if (!nodeToRemove.isVirtual()) {
                indicesToRemove.add(0, Integer.valueOf(j));
                if (!addedTags.contains(Integer.valueOf(nodeToRemove.getReactTag()))) {
                    tagsToDelete.add(Integer.valueOf(nodeToRemove.getReactTag()));
                }
            }
        }
        if (!indicesToRemove.isEmpty() || !viewsToAdd.isEmpty() || !tagsToDelete.isEmpty()) {
            int[] indicesToRemoveArray = ArrayUtils.copyListToArray(indicesToRemove);
            ViewAtIndex[] viewsToAddArray = (ViewAtIndex[]) viewsToAdd.toArray(new ViewAtIndex[viewsToAdd.size()]);
            int[] tagsToDeleteArray = ArrayUtils.copyListToArray(tagsToDelete);
            Log.d(TAG, "manageChildren.enqueueManageChildren parent: " + parent.getReactTag() + "\n\tIndices2Remove: " + Arrays.toString(indicesToRemoveArray) + "\n\tViews2Add: " + Arrays.toString(viewsToAddArray) + "\n\tTags2Delete: " + Arrays.toString(tagsToDeleteArray));
            this.uiViewOperationQueue.enqueueManageChildren(parent.getReactTag(), indicesToRemoveArray, viewsToAddArray, tagsToDeleteArray);
        }
    }

    private void enqueueUpdateProperties(ReactShadowNode node) {
        int reactTag = node.getReactTag();
        Log.d(TAG, "manageChildren.enqueueUpdateProperties \n\ttag: " + reactTag + "\n\tviewClass: " + node.getViewClass() + "\n\tinstanceHandle: " + node.getInstanceHandle() + "\n\tnewProps: " + node.getNewProps());
        if (node.getNewProps() != null) {
            this.uiViewOperationQueue.enqueueUpdateProperties(reactTag, node.getViewClass(), node.getNewProps());
        }
        this.uiViewOperationQueue.enqueueUpdateInstanceHandle(reactTag, node.getInstanceHandle());
    }
}
