package com.facebook.react.flat;

import android.support.v4.text.TextDirectionHeuristicsCompat;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.fbui.textlayoutbuilder.TextLayoutBuilder;
import com.facebook.fbui.textlayoutbuilder.glyphwarmer.GlyphWarmerImpl;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class RCTText extends RCTVirtualText implements YogaMeasureFunction {
    private static final int ALIGNMENT_LEFT = 3;
    private static final int ALIGNMENT_RIGHT = 4;
    private static final TextLayoutBuilder sTextLayoutBuilder = new TextLayoutBuilder().setShouldCacheLayout(false).setShouldWarmText(true).setGlyphWarmer(new GlyphWarmerImpl());

    @Nullable
    private DrawTextLayout mDrawCommand;

    @Nullable
    private CharSequence mText;
    private float mSpacingMult = 1.0f;
    private float mSpacingAdd = 0.0f;
    private int mNumberOfLines = Integer.MAX_VALUE;
    private int mAlignment = 0;
    private boolean mIncludeFontPadding = true;

    public RCTText() {
        setMeasureFunction(this);
        getSpan().setFontSize(getDefaultFontSize());
    }

    @Override // com.facebook.react.flat.FlatTextShadowNode, com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtual() {
        return false;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtualAnchor() {
        return true;
    }

    @Override // com.facebook.yoga.YogaMeasureFunction
    public long measure(YogaNode node, float width, YogaMeasureMode widthMode, float height, YogaMeasureMode heightMode) {
        CharSequence text = getText();
        if (TextUtils.isEmpty(text)) {
            this.mText = null;
            return YogaMeasureOutput.make(0, 0);
        }
        this.mText = text;
        Layout layout = createTextLayout((int) Math.ceil(width), widthMode, TextUtils.TruncateAt.END, this.mIncludeFontPadding, this.mNumberOfLines, this.mNumberOfLines == 1, text, getFontSize(), this.mSpacingAdd, this.mSpacingMult, getFontStyle(), getAlignment());
        if (this.mDrawCommand != null && !this.mDrawCommand.isFrozen()) {
            this.mDrawCommand.setLayout(layout);
        } else {
            this.mDrawCommand = new DrawTextLayout(layout);
        }
        return YogaMeasureOutput.make(this.mDrawCommand.getLayoutWidth(), this.mDrawCommand.getLayoutHeight());
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    protected void collectState(StateBuilder stateBuilder, float left, float top, float right, float bottom, float clipLeft, float clipTop, float clipRight, float clipBottom) {
        super.collectState(stateBuilder, left, top, right, bottom, clipLeft, clipTop, clipRight, clipBottom);
        if (this.mText == null) {
            if (bottom - top > 0.0f && right - left > 0.0f) {
                CharSequence text = getText();
                if (!TextUtils.isEmpty(text)) {
                    this.mText = text;
                }
            }
            if (this.mText == null) {
                return;
            }
        }
        boolean updateNodeRegion = false;
        if (this.mDrawCommand == null) {
            this.mDrawCommand = new DrawTextLayout(createTextLayout((int) Math.ceil(right - left), YogaMeasureMode.EXACTLY, TextUtils.TruncateAt.END, this.mIncludeFontPadding, this.mNumberOfLines, this.mNumberOfLines == 1, this.mText, getFontSize(), this.mSpacingAdd, this.mSpacingMult, getFontStyle(), getAlignment()));
            updateNodeRegion = true;
        }
        float left2 = left + getPadding(0);
        float top2 = top + getPadding(1);
        this.mDrawCommand = (DrawTextLayout) this.mDrawCommand.updateBoundsAndFreeze(left2, top2, left2 + this.mDrawCommand.getLayoutWidth(), top2 + this.mDrawCommand.getLayoutHeight(), clipLeft, clipTop, clipRight, clipBottom);
        stateBuilder.addDrawCommand(this.mDrawCommand);
        if (updateNodeRegion) {
            NodeRegion nodeRegion = getNodeRegion();
            if (nodeRegion instanceof TextNodeRegion) {
                ((TextNodeRegion) nodeRegion).setLayout(this.mDrawCommand.getLayout());
            }
        }
        performCollectAttachDetachListeners(stateBuilder);
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    boolean doesDraw() {
        return true;
    }

    @ReactProp(defaultDouble = Double.NaN, name = ViewProps.LINE_HEIGHT)
    public void setLineHeight(double lineHeight) {
        if (Double.isNaN(lineHeight)) {
            this.mSpacingMult = 1.0f;
            this.mSpacingAdd = 0.0f;
        } else {
            this.mSpacingMult = 0.0f;
            this.mSpacingAdd = PixelUtil.toPixelFromSP((float) lineHeight);
        }
        notifyChanged(true);
    }

    @ReactProp(defaultInt = Integer.MAX_VALUE, name = ViewProps.NUMBER_OF_LINES)
    public void setNumberOfLines(int numberOfLines) {
        this.mNumberOfLines = numberOfLines;
        notifyChanged(true);
    }

    @ReactProp(defaultBoolean = true, name = ViewProps.INCLUDE_FONT_PADDING)
    public void setIncludeFontPadding(boolean includepad) {
        this.mIncludeFontPadding = includepad;
    }

    @Override // com.facebook.react.flat.FlatShadowNode
    void updateNodeRegion(float left, float top, float right, float bottom, boolean isVirtual) {
        NodeRegion nodeRegion = getNodeRegion();
        if (this.mDrawCommand == null) {
            if (!nodeRegion.matches(left, top, right, bottom, isVirtual)) {
                setNodeRegion(new TextNodeRegion(left, top, right, bottom, getReactTag(), isVirtual, null));
                return;
            }
            return;
        }
        Layout layout = null;
        if (nodeRegion instanceof TextNodeRegion) {
            layout = ((TextNodeRegion) nodeRegion).getLayout();
        }
        Layout newLayout = this.mDrawCommand.getLayout();
        if (!nodeRegion.matches(left, top, right, bottom, isVirtual) || layout != newLayout) {
            setNodeRegion(new TextNodeRegion(left, top, right, bottom, getReactTag(), isVirtual, newLayout));
        }
    }

    @Override // com.facebook.react.flat.RCTVirtualText
    protected int getDefaultFontSize() {
        return fontSizeFromSp(14.0f);
    }

    @Override // com.facebook.react.flat.FlatTextShadowNode
    protected void notifyChanged(boolean shouldRemeasure) {
        dirty();
    }

    @ReactProp(name = ViewProps.TEXT_ALIGN)
    public void setTextAlign(@Nullable String textAlign) {
        if (textAlign == null || "auto".equals(textAlign)) {
            this.mAlignment = 0;
        } else if (ViewProps.LEFT.equals(textAlign)) {
            this.mAlignment = 3;
        } else if (ViewProps.RIGHT.equals(textAlign)) {
            this.mAlignment = 5;
        } else if ("center".equals(textAlign)) {
            this.mAlignment = 17;
        } else {
            throw new JSApplicationIllegalArgumentException("Invalid textAlign: " + textAlign);
        }
        notifyChanged(false);
    }

    public Layout.Alignment getAlignment() {
        int index;
        boolean isRtl = getLayoutDirection() == YogaDirection.RTL;
        switch (this.mAlignment) {
            case 3:
                index = isRtl ? 4 : 3;
                return Layout.Alignment.values()[index];
            case 5:
                index = isRtl ? 3 : 4;
                return Layout.Alignment.values()[index];
            case 17:
                return Layout.Alignment.ALIGN_CENTER;
            default:
                return Layout.Alignment.ALIGN_NORMAL;
        }
    }

    private static Layout createTextLayout(int width, YogaMeasureMode widthMode, TextUtils.TruncateAt ellipsize, boolean shouldIncludeFontPadding, int maxLines, boolean isSingleLine, CharSequence text, int textSize, float extraSpacing, float spacingMultiplier, int textStyle, Layout.Alignment textAlignment) {
        int textMeasureMode;
        switch (widthMode) {
            case UNDEFINED:
                textMeasureMode = 0;
                break;
            case EXACTLY:
                textMeasureMode = 1;
                break;
            case AT_MOST:
                textMeasureMode = 2;
                break;
            default:
                throw new IllegalStateException("Unexpected size mode: " + widthMode);
        }
        sTextLayoutBuilder.setEllipsize(ellipsize).setMaxLines(maxLines).setSingleLine(isSingleLine).setText(text).setTextSize(textSize).setWidth(width, textMeasureMode);
        sTextLayoutBuilder.setTextStyle(textStyle);
        sTextLayoutBuilder.setTextDirection(TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR);
        sTextLayoutBuilder.setIncludeFontPadding(shouldIncludeFontPadding);
        sTextLayoutBuilder.setTextSpacingExtra(extraSpacing);
        sTextLayoutBuilder.setTextSpacingMultiplier(spacingMultiplier);
        sTextLayoutBuilder.setAlignment(textAlignment);
        Layout newLayout = sTextLayoutBuilder.build();
        sTextLayoutBuilder.setText(null);
        return newLayout;
    }
}
