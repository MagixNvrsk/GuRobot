package com.facebook.react.flat;

/* JADX INFO: loaded from: classes.dex */
final class FlatRootShadowNode extends FlatShadowNode {
    FlatRootShadowNode() {
        forceMountToView();
        signalBackingViewIsCreated();
    }
}
