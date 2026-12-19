package com.facebook.react.fabric;

import com.facebook.react.uimanager.ReactShadowNode;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public class RootShadowNodeRegistry {
    private final ConcurrentHashMap<Integer, ReactShadowNode> mTagsToRootNodes = new ConcurrentHashMap<>();

    public synchronized void registerNode(ReactShadowNode node) {
        this.mTagsToRootNodes.put(Integer.valueOf(node.getReactTag()), node);
    }

    public void replaceNode(ReactShadowNode node) {
        this.mTagsToRootNodes.replace(Integer.valueOf(node.getReactTag()), node);
    }

    public void removeNode(Integer tag) {
        this.mTagsToRootNodes.remove(tag);
    }

    public ReactShadowNode getNode(int tag) {
        return this.mTagsToRootNodes.get(Integer.valueOf(tag));
    }
}
