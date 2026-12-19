package com.facebook.react.views.text;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.UIViewOperationQueue;
import com.facebook.yoga.YogaConstants;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ReactTextShadowNode extends ReactBaseTextShadowNode {
    private static final TextPaint sTextPaintInstance = new TextPaint(1);

    @Nullable
    private Spannable mPreparedSpannableText;
    private final YogaMeasureFunction mTextMeasureFunction;

    public ReactTextShadowNode() {
        this.mTextMeasureFunction = new YogaMeasureFunction() { // from class: com.facebook.react.views.text.ReactTextShadowNode.1
            @Override // com.facebook.yoga.YogaMeasureFunction
            public long measure(YogaNode node, float width, YogaMeasureMode widthMode, float height, YogaMeasureMode heightMode) {
                Layout layout;
                TextPaint textPaint = ReactTextShadowNode.sTextPaintInstance;
                Spanned text = (Spanned) Assertions.assertNotNull(ReactTextShadowNode.this.mPreparedSpannableText, "Spannable element has not been prepared in onBeforeLayout");
                BoringLayout.Metrics boring = BoringLayout.isBoring(text, textPaint);
                float desiredWidth = boring == null ? Layout.getDesiredWidth(text, textPaint) : Float.NaN;
                boolean unconstrainedWidth = widthMode == YogaMeasureMode.UNDEFINED || width < 0.0f;
                if (boring == null && (unconstrainedWidth || (!YogaConstants.isUndefined(desiredWidth) && desiredWidth <= width))) {
                    int hintWidth = (int) Math.ceil(desiredWidth);
                    if (Build.VERSION.SDK_INT < 23) {
                        layout = new StaticLayout(text, textPaint, hintWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, ReactTextShadowNode.this.mIncludeFontPadding);
                    } else {
                        layout = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, hintWidth).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(ReactTextShadowNode.this.mIncludeFontPadding).setBreakStrategy(ReactTextShadowNode.this.mTextBreakStrategy).setHyphenationFrequency(1).build();
                    }
                } else if (boring != null && (unconstrainedWidth || boring.width <= width)) {
                    layout = BoringLayout.make(text, textPaint, boring.width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, boring, ReactTextShadowNode.this.mIncludeFontPadding);
                } else if (Build.VERSION.SDK_INT < 23) {
                    layout = new StaticLayout(text, textPaint, (int) width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, ReactTextShadowNode.this.mIncludeFontPadding);
                } else {
                    layout = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, (int) width).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(ReactTextShadowNode.this.mIncludeFontPadding).setBreakStrategy(ReactTextShadowNode.this.mTextBreakStrategy).setHyphenationFrequency(1).build();
                }
                if (ReactTextShadowNode.this.mNumberOfLines != -1 && ReactTextShadowNode.this.mNumberOfLines < layout.getLineCount()) {
                    return YogaMeasureOutput.make(layout.getWidth(), layout.getLineBottom(ReactTextShadowNode.this.mNumberOfLines - 1));
                }
                return YogaMeasureOutput.make(layout.getWidth(), layout.getHeight());
            }
        };
        initMeasureFunction();
    }

    private ReactTextShadowNode(ReactTextShadowNode node) {
        super(node);
        this.mTextMeasureFunction = new YogaMeasureFunction() { // from class: com.facebook.react.views.text.ReactTextShadowNode.1
            @Override // com.facebook.yoga.YogaMeasureFunction
            public long measure(YogaNode node2, float width, YogaMeasureMode widthMode, float height, YogaMeasureMode heightMode) {
                Layout layout;
                TextPaint textPaint = ReactTextShadowNode.sTextPaintInstance;
                Spanned text = (Spanned) Assertions.assertNotNull(ReactTextShadowNode.this.mPreparedSpannableText, "Spannable element has not been prepared in onBeforeLayout");
                BoringLayout.Metrics boring = BoringLayout.isBoring(text, textPaint);
                float desiredWidth = boring == null ? Layout.getDesiredWidth(text, textPaint) : Float.NaN;
                boolean unconstrainedWidth = widthMode == YogaMeasureMode.UNDEFINED || width < 0.0f;
                if (boring == null && (unconstrainedWidth || (!YogaConstants.isUndefined(desiredWidth) && desiredWidth <= width))) {
                    int hintWidth = (int) Math.ceil(desiredWidth);
                    if (Build.VERSION.SDK_INT < 23) {
                        layout = new StaticLayout(text, textPaint, hintWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, ReactTextShadowNode.this.mIncludeFontPadding);
                    } else {
                        layout = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, hintWidth).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(ReactTextShadowNode.this.mIncludeFontPadding).setBreakStrategy(ReactTextShadowNode.this.mTextBreakStrategy).setHyphenationFrequency(1).build();
                    }
                } else if (boring != null && (unconstrainedWidth || boring.width <= width)) {
                    layout = BoringLayout.make(text, textPaint, boring.width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, boring, ReactTextShadowNode.this.mIncludeFontPadding);
                } else if (Build.VERSION.SDK_INT < 23) {
                    layout = new StaticLayout(text, textPaint, (int) width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, ReactTextShadowNode.this.mIncludeFontPadding);
                } else {
                    layout = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, (int) width).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(ReactTextShadowNode.this.mIncludeFontPadding).setBreakStrategy(ReactTextShadowNode.this.mTextBreakStrategy).setHyphenationFrequency(1).build();
                }
                if (ReactTextShadowNode.this.mNumberOfLines != -1 && ReactTextShadowNode.this.mNumberOfLines < layout.getLineCount()) {
                    return YogaMeasureOutput.make(layout.getWidth(), layout.getLineBottom(ReactTextShadowNode.this.mNumberOfLines - 1));
                }
                return YogaMeasureOutput.make(layout.getWidth(), layout.getHeight());
            }
        };
        this.mPreparedSpannableText = node.mPreparedSpannableText;
    }

    private void initMeasureFunction() {
        if (!isVirtual()) {
            setMeasureFunction(this.mTextMeasureFunction);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.LayoutShadowNode, com.facebook.react.uimanager.ReactShadowNodeImpl
    public LayoutShadowNode copy() {
        return new ReactTextShadowNode(this);
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopy(long instanceHandle) {
        ReactTextShadowNode copy = (ReactTextShadowNode) super.mutableCopy(instanceHandle);
        copy.initMeasureFunction();
        return copy;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public ReactShadowNodeImpl mutableCopyWithNewChildren(long instanceHandle) {
        ReactTextShadowNode copy = (ReactTextShadowNode) super.mutableCopyWithNewChildren(instanceHandle);
        copy.initMeasureFunction();
        return copy;
    }

    private int getTextAlign() {
        int textAlign = this.mTextAlign;
        if (getLayoutDirection() == YogaDirection.RTL) {
            if (textAlign == 5) {
                return 3;
            }
            if (textAlign == 3) {
                return 5;
            }
            return textAlign;
        }
        return textAlign;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void onBeforeLayout() {
        this.mPreparedSpannableText = spannedFromShadowNode(this, null);
        markUpdated();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtualAnchor() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void markUpdated() {
        super.markUpdated();
        super.dirty();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void onCollectExtraUpdates(UIViewOperationQueue uiViewOperationQueue) {
        super.onCollectExtraUpdates(uiViewOperationQueue);
        if (this.mPreparedSpannableText != null) {
            ReactTextUpdate reactTextUpdate = new ReactTextUpdate(this.mPreparedSpannableText, -1, this.mContainsImages, getPadding(4), getPadding(1), getPadding(5), getPadding(3), getTextAlign(), this.mTextBreakStrategy);
            uiViewOperationQueue.enqueueUpdateExtraData(getReactTag(), reactTextUpdate);
        }
    }
}
