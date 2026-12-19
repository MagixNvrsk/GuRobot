package com.facebook.react.views.modal;

import android.graphics.Point;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;

/* JADX INFO: loaded from: classes.dex */
class ModalHostShadowNode extends LayoutShadowNode {
    public ModalHostShadowNode() {
    }

    private ModalHostShadowNode(ModalHostShadowNode node) {
        super(node);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.LayoutShadowNode, com.facebook.react.uimanager.ReactShadowNodeImpl
    public ModalHostShadowNode copy() {
        return new ModalHostShadowNode(this);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void addChildAt(ReactShadowNodeImpl child, int i) {
        super.addChildAt(child, i);
        Point modalSize = ModalHostHelper.getModalHostSize(getThemedContext());
        child.setStyleWidth(modalSize.x);
        child.setStyleHeight(modalSize.y);
    }
}
