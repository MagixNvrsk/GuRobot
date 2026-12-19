package com.facebook.react.views.text;

import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.annotations.ReactProp;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ReactRawTextShadowNode extends ReactShadowNodeImpl {

    @VisibleForTesting
    public static final String PROP_TEXT = "text";

    @Nullable
    private String mText;

    public ReactRawTextShadowNode() {
        this.mText = null;
    }

    private ReactRawTextShadowNode(ReactRawTextShadowNode node) {
        super(node);
        this.mText = null;
        this.mText = node.mText;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl
    protected ReactShadowNodeImpl copy() {
        return new ReactRawTextShadowNode(this);
    }

    @ReactProp(name = "text")
    public void setText(@Nullable String text) {
        this.mText = text;
        markUpdated();
    }

    @Nullable
    public String getText() {
        return this.mText;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtual() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl
    public String toString() {
        return getViewClass() + " [text: " + this.mText + "]";
    }
}
