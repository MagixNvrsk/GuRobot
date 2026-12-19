package com.facebook.react.views.text;

/* JADX INFO: loaded from: classes.dex */
public class ReactVirtualTextShadowNode extends ReactBaseTextShadowNode {
    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtual() {
        return true;
    }

    public ReactVirtualTextShadowNode() {
    }

    private ReactVirtualTextShadowNode(ReactVirtualTextShadowNode node) {
        super(node);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.LayoutShadowNode, com.facebook.react.uimanager.ReactShadowNodeImpl
    public ReactVirtualTextShadowNode copy() {
        return new ReactVirtualTextShadowNode(this);
    }
}
