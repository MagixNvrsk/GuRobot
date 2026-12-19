package com.facebook.react.views.progressbar;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ProgressBarShadowNode extends LayoutShadowNode implements YogaMeasureFunction {
    private final SparseIntArray mHeight;
    private final Set<Integer> mMeasured;
    private String mStyle;
    private final SparseIntArray mWidth;

    public ProgressBarShadowNode() {
        this.mStyle = "Normal";
        this.mHeight = new SparseIntArray();
        this.mWidth = new SparseIntArray();
        this.mMeasured = new HashSet();
        initMeasureFunction();
    }

    public ProgressBarShadowNode(ProgressBarShadowNode node) {
        super(node);
        this.mStyle = "Normal";
        this.mWidth = node.mWidth.clone();
        this.mHeight = node.mHeight.clone();
        this.mMeasured = new HashSet(node.mMeasured);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopyWithNewChildren(long instanceHandle) {
        ProgressBarShadowNode node = (ProgressBarShadowNode) super.mutableCopyWithNewChildren(instanceHandle);
        node.initMeasureFunction();
        return node;
    }

    private void initMeasureFunction() {
        setMeasureFunction(this);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopy(long instanceHandle) {
        ProgressBarShadowNode node = (ProgressBarShadowNode) super.mutableCopy(instanceHandle);
        node.initMeasureFunction();
        return node;
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode, com.facebook.react.uimanager.ReactShadowNodeImpl
    public ProgressBarShadowNode copy() {
        return new ProgressBarShadowNode(this);
    }

    @Nullable
    public String getStyle() {
        return this.mStyle;
    }

    @ReactProp(name = "styleAttr")
    public void setStyle(@Nullable String style) {
        if (style == null) {
            style = "Normal";
        }
        this.mStyle = style;
    }

    @Override // com.facebook.yoga.YogaMeasureFunction
    public long measure(YogaNode node, float width, YogaMeasureMode widthMode, float height, YogaMeasureMode heightMode) {
        int style = ReactProgressBarViewManager.getStyleFromString(getStyle());
        if (!this.mMeasured.contains(Integer.valueOf(style))) {
            ProgressBar progressBar = ReactProgressBarViewManager.createProgressBar(getThemedContext(), style);
            int spec = View.MeasureSpec.makeMeasureSpec(-2, 0);
            progressBar.measure(spec, spec);
            this.mHeight.put(style, progressBar.getMeasuredHeight());
            this.mWidth.put(style, progressBar.getMeasuredWidth());
            this.mMeasured.add(Integer.valueOf(style));
        }
        return YogaMeasureOutput.make(this.mWidth.get(style), this.mHeight.get(style));
    }
}
