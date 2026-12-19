package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaConstants;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaUnit;
import com.facebook.yoga.YogaWrap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class LayoutShadowNode extends ReactShadowNodeImpl {
    private final MutableYogaValue mTempYogaValue;

    private static class MutableYogaValue {
        YogaUnit unit;
        float value;

        private MutableYogaValue() {
        }

        private MutableYogaValue(MutableYogaValue mutableYogaValue) {
            this.value = mutableYogaValue.value;
            this.unit = mutableYogaValue.unit;
        }

        void setFromDynamic(Dynamic dynamic) {
            if (dynamic.isNull()) {
                this.unit = YogaUnit.UNDEFINED;
                this.value = 1.0E21f;
                return;
            }
            if (dynamic.getType() == ReadableType.String) {
                String s = dynamic.asString();
                if (s.equals("auto")) {
                    this.unit = YogaUnit.AUTO;
                    this.value = 1.0E21f;
                    return;
                } else {
                    if (s.endsWith("%")) {
                        this.unit = YogaUnit.PERCENT;
                        this.value = Float.parseFloat(s.substring(0, s.length() - 1));
                        return;
                    }
                    throw new IllegalArgumentException("Unknown value: " + s);
                }
            }
            this.unit = YogaUnit.POINT;
            this.value = PixelUtil.toPixelFromDIP(dynamic.asDouble());
        }
    }

    public LayoutShadowNode() {
        this.mTempYogaValue = new MutableYogaValue();
    }

    protected LayoutShadowNode(LayoutShadowNode node) {
        super(node);
        this.mTempYogaValue = new MutableYogaValue(node.mTempYogaValue);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl
    public LayoutShadowNode copy() {
        return new LayoutShadowNode(this);
    }

    @ReactProp(name = "width")
    public void setWidth(Dynamic width) {
        if (!isVirtual()) {
            this.mTempYogaValue.setFromDynamic(width);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setStyleWidth(this.mTempYogaValue.value);
                    break;
                case AUTO:
                    setStyleWidthAuto();
                    break;
                case PERCENT:
                    setStyleWidthPercent(this.mTempYogaValue.value);
                    break;
            }
            width.recycle();
        }
    }

    @ReactProp(name = ViewProps.MIN_WIDTH)
    public void setMinWidth(Dynamic minWidth) {
        if (!isVirtual()) {
            this.mTempYogaValue.setFromDynamic(minWidth);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setStyleMinWidth(this.mTempYogaValue.value);
                    break;
                case PERCENT:
                    setStyleMinWidthPercent(this.mTempYogaValue.value);
                    break;
            }
            minWidth.recycle();
        }
    }

    @ReactProp(name = ViewProps.MAX_WIDTH)
    public void setMaxWidth(Dynamic maxWidth) {
        if (!isVirtual()) {
            this.mTempYogaValue.setFromDynamic(maxWidth);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setStyleMaxWidth(this.mTempYogaValue.value);
                    break;
                case PERCENT:
                    setStyleMaxWidthPercent(this.mTempYogaValue.value);
                    break;
            }
            maxWidth.recycle();
        }
    }

    @ReactProp(name = "height")
    public void setHeight(Dynamic height) {
        if (!isVirtual()) {
            this.mTempYogaValue.setFromDynamic(height);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setStyleHeight(this.mTempYogaValue.value);
                    break;
                case AUTO:
                    setStyleHeightAuto();
                    break;
                case PERCENT:
                    setStyleHeightPercent(this.mTempYogaValue.value);
                    break;
            }
            height.recycle();
        }
    }

    @ReactProp(name = ViewProps.MIN_HEIGHT)
    public void setMinHeight(Dynamic minHeight) {
        if (!isVirtual()) {
            this.mTempYogaValue.setFromDynamic(minHeight);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setStyleMinHeight(this.mTempYogaValue.value);
                    break;
                case PERCENT:
                    setStyleMinHeightPercent(this.mTempYogaValue.value);
                    break;
            }
            minHeight.recycle();
        }
    }

    @ReactProp(name = ViewProps.MAX_HEIGHT)
    public void setMaxHeight(Dynamic maxHeight) {
        if (!isVirtual()) {
            this.mTempYogaValue.setFromDynamic(maxHeight);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setStyleMaxHeight(this.mTempYogaValue.value);
                    break;
                case PERCENT:
                    setStyleMaxHeightPercent(this.mTempYogaValue.value);
                    break;
            }
            maxHeight.recycle();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    @ReactProp(defaultFloat = 0.0f, name = ViewProps.FLEX)
    public void setFlex(float flex) {
        if (!isVirtual()) {
            super.setFlex(flex);
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    @ReactProp(defaultFloat = 0.0f, name = ViewProps.FLEX_GROW)
    public void setFlexGrow(float flexGrow) {
        if (!isVirtual()) {
            super.setFlexGrow(flexGrow);
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    @ReactProp(defaultFloat = 0.0f, name = ViewProps.FLEX_SHRINK)
    public void setFlexShrink(float flexShrink) {
        if (!isVirtual()) {
            super.setFlexShrink(flexShrink);
        }
    }

    @ReactProp(name = ViewProps.FLEX_BASIS)
    public void setFlexBasis(Dynamic flexBasis) {
        if (!isVirtual()) {
            this.mTempYogaValue.setFromDynamic(flexBasis);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setFlexBasis(this.mTempYogaValue.value);
                    break;
                case AUTO:
                    setFlexBasisAuto();
                    break;
                case PERCENT:
                    setFlexBasisPercent(this.mTempYogaValue.value);
                    break;
            }
            flexBasis.recycle();
        }
    }

    @ReactProp(defaultFloat = YogaConstants.UNDEFINED, name = ViewProps.ASPECT_RATIO)
    public void setAspectRatio(float aspectRatio) {
        setStyleAspectRatio(aspectRatio);
    }

    @ReactProp(name = ViewProps.FLEX_DIRECTION)
    public void setFlexDirection(@Nullable String flexDirection) {
        if (!isVirtual()) {
            if (flexDirection == null) {
                setFlexDirection(YogaFlexDirection.COLUMN);
                return;
            }
            switch (flexDirection) {
                case "column":
                    setFlexDirection(YogaFlexDirection.COLUMN);
                    return;
                case "column-reverse":
                    setFlexDirection(YogaFlexDirection.COLUMN_REVERSE);
                    return;
                case "row":
                    setFlexDirection(YogaFlexDirection.ROW);
                    return;
                case "row-reverse":
                    setFlexDirection(YogaFlexDirection.ROW_REVERSE);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for flexDirection: " + flexDirection);
            }
        }
    }

    @ReactProp(name = ViewProps.FLEX_WRAP)
    public void setFlexWrap(@Nullable String flexWrap) {
        if (!isVirtual()) {
            if (flexWrap == null) {
                setFlexWrap(YogaWrap.NO_WRAP);
                return;
            }
            switch (flexWrap) {
                case "nowrap":
                    setFlexWrap(YogaWrap.NO_WRAP);
                    return;
                case "wrap":
                    setFlexWrap(YogaWrap.WRAP);
                    return;
                case "wrap-reverse":
                    setFlexWrap(YogaWrap.WRAP_REVERSE);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for flexWrap: " + flexWrap);
            }
        }
    }

    @ReactProp(name = ViewProps.ALIGN_SELF)
    public void setAlignSelf(@Nullable String alignSelf) {
        if (!isVirtual()) {
            if (alignSelf == null) {
                setAlignSelf(YogaAlign.AUTO);
                return;
            }
            switch (alignSelf) {
                case "auto":
                    setAlignSelf(YogaAlign.AUTO);
                    return;
                case "flex-start":
                    setAlignSelf(YogaAlign.FLEX_START);
                    return;
                case "center":
                    setAlignSelf(YogaAlign.CENTER);
                    return;
                case "flex-end":
                    setAlignSelf(YogaAlign.FLEX_END);
                    return;
                case "stretch":
                    setAlignSelf(YogaAlign.STRETCH);
                    return;
                case "baseline":
                    setAlignSelf(YogaAlign.BASELINE);
                    return;
                case "space-between":
                    setAlignSelf(YogaAlign.SPACE_BETWEEN);
                    return;
                case "space-around":
                    setAlignSelf(YogaAlign.SPACE_AROUND);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for alignSelf: " + alignSelf);
            }
        }
    }

    @ReactProp(name = ViewProps.ALIGN_ITEMS)
    public void setAlignItems(@Nullable String alignItems) {
        if (!isVirtual()) {
            if (alignItems == null) {
                setAlignItems(YogaAlign.STRETCH);
                return;
            }
            switch (alignItems) {
                case "auto":
                    setAlignItems(YogaAlign.AUTO);
                    return;
                case "flex-start":
                    setAlignItems(YogaAlign.FLEX_START);
                    return;
                case "center":
                    setAlignItems(YogaAlign.CENTER);
                    return;
                case "flex-end":
                    setAlignItems(YogaAlign.FLEX_END);
                    return;
                case "stretch":
                    setAlignItems(YogaAlign.STRETCH);
                    return;
                case "baseline":
                    setAlignItems(YogaAlign.BASELINE);
                    return;
                case "space-between":
                    setAlignItems(YogaAlign.SPACE_BETWEEN);
                    return;
                case "space-around":
                    setAlignItems(YogaAlign.SPACE_AROUND);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for alignItems: " + alignItems);
            }
        }
    }

    @ReactProp(name = ViewProps.ALIGN_CONTENT)
    public void setAlignContent(@Nullable String alignContent) {
        if (!isVirtual()) {
            if (alignContent == null) {
                setAlignContent(YogaAlign.FLEX_START);
                return;
            }
            switch (alignContent) {
                case "auto":
                    setAlignContent(YogaAlign.AUTO);
                    return;
                case "flex-start":
                    setAlignContent(YogaAlign.FLEX_START);
                    return;
                case "center":
                    setAlignContent(YogaAlign.CENTER);
                    return;
                case "flex-end":
                    setAlignContent(YogaAlign.FLEX_END);
                    return;
                case "stretch":
                    setAlignContent(YogaAlign.STRETCH);
                    return;
                case "baseline":
                    setAlignContent(YogaAlign.BASELINE);
                    return;
                case "space-between":
                    setAlignContent(YogaAlign.SPACE_BETWEEN);
                    return;
                case "space-around":
                    setAlignContent(YogaAlign.SPACE_AROUND);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for alignContent: " + alignContent);
            }
        }
    }

    @ReactProp(name = ViewProps.JUSTIFY_CONTENT)
    public void setJustifyContent(@Nullable String justifyContent) {
        if (!isVirtual()) {
            if (justifyContent == null) {
                setJustifyContent(YogaJustify.FLEX_START);
                return;
            }
            switch (justifyContent) {
                case "flex-start":
                    setJustifyContent(YogaJustify.FLEX_START);
                    return;
                case "center":
                    setJustifyContent(YogaJustify.CENTER);
                    return;
                case "flex-end":
                    setJustifyContent(YogaJustify.FLEX_END);
                    return;
                case "space-between":
                    setJustifyContent(YogaJustify.SPACE_BETWEEN);
                    return;
                case "space-around":
                    setJustifyContent(YogaJustify.SPACE_AROUND);
                    return;
                case "space-evenly":
                    setJustifyContent(YogaJustify.SPACE_EVENLY);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for justifyContent: " + justifyContent);
            }
        }
    }

    @ReactProp(name = ViewProps.OVERFLOW)
    public void setOverflow(@Nullable String overflow) {
        if (!isVirtual()) {
            if (overflow == null) {
                setOverflow(YogaOverflow.VISIBLE);
                return;
            }
            switch (overflow) {
                case "visible":
                    setOverflow(YogaOverflow.VISIBLE);
                    return;
                case "hidden":
                    setOverflow(YogaOverflow.HIDDEN);
                    return;
                case "scroll":
                    setOverflow(YogaOverflow.SCROLL);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for overflow: " + overflow);
            }
        }
    }

    @ReactProp(name = ViewProps.DISPLAY)
    public void setDisplay(@Nullable String display) {
        if (!isVirtual()) {
            if (display == null) {
                setDisplay(YogaDisplay.FLEX);
                return;
            }
            switch (display) {
                case "flex":
                    setDisplay(YogaDisplay.FLEX);
                    return;
                case "none":
                    setDisplay(YogaDisplay.NONE);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for display: " + display);
            }
        }
    }

    @ReactPropGroup(names = {ViewProps.MARGIN, ViewProps.MARGIN_VERTICAL, ViewProps.MARGIN_HORIZONTAL, ViewProps.MARGIN_START, ViewProps.MARGIN_END, ViewProps.MARGIN_TOP, ViewProps.MARGIN_BOTTOM, ViewProps.MARGIN_LEFT, ViewProps.MARGIN_RIGHT})
    public void setMargins(int index, Dynamic margin) {
        if (!isVirtual()) {
            int spacingType = maybeTransformLeftRightToStartEnd(ViewProps.PADDING_MARGIN_SPACING_TYPES[index]);
            this.mTempYogaValue.setFromDynamic(margin);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setMargin(spacingType, this.mTempYogaValue.value);
                    break;
                case AUTO:
                    setMarginAuto(spacingType);
                    break;
                case PERCENT:
                    setMarginPercent(spacingType, this.mTempYogaValue.value);
                    break;
            }
            margin.recycle();
        }
    }

    @ReactPropGroup(names = {ViewProps.PADDING, ViewProps.PADDING_VERTICAL, ViewProps.PADDING_HORIZONTAL, ViewProps.PADDING_START, ViewProps.PADDING_END, ViewProps.PADDING_TOP, ViewProps.PADDING_BOTTOM, ViewProps.PADDING_LEFT, ViewProps.PADDING_RIGHT})
    public void setPaddings(int index, Dynamic padding) {
        if (!isVirtual()) {
            int spacingType = maybeTransformLeftRightToStartEnd(ViewProps.PADDING_MARGIN_SPACING_TYPES[index]);
            this.mTempYogaValue.setFromDynamic(padding);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setPadding(spacingType, this.mTempYogaValue.value);
                    break;
                case PERCENT:
                    setPaddingPercent(spacingType, this.mTempYogaValue.value);
                    break;
            }
            padding.recycle();
        }
    }

    @ReactPropGroup(defaultFloat = YogaConstants.UNDEFINED, names = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_START_WIDTH, ViewProps.BORDER_END_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH})
    public void setBorderWidths(int index, float borderWidth) {
        if (!isVirtual()) {
            int spacingType = maybeTransformLeftRightToStartEnd(ViewProps.BORDER_SPACING_TYPES[index]);
            setBorder(spacingType, PixelUtil.toPixelFromDIP(borderWidth));
        }
    }

    @ReactPropGroup(names = {ViewProps.START, ViewProps.END, ViewProps.LEFT, ViewProps.RIGHT, ViewProps.TOP, ViewProps.BOTTOM})
    public void setPositionValues(int index, Dynamic position) {
        if (!isVirtual()) {
            int[] POSITION_SPACING_TYPES = {4, 5, 0, 2, 1, 3};
            int spacingType = maybeTransformLeftRightToStartEnd(POSITION_SPACING_TYPES[index]);
            this.mTempYogaValue.setFromDynamic(position);
            switch (this.mTempYogaValue.unit) {
                case POINT:
                case UNDEFINED:
                    setPosition(spacingType, this.mTempYogaValue.value);
                    break;
                case PERCENT:
                    setPositionPercent(spacingType, this.mTempYogaValue.value);
                    break;
            }
            position.recycle();
        }
    }

    private int maybeTransformLeftRightToStartEnd(int spacingType) {
        if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(getThemedContext())) {
            switch (spacingType) {
                case 0:
                    return 4;
                case 1:
                default:
                    return spacingType;
                case 2:
                    return 5;
            }
        }
        return spacingType;
    }

    @ReactProp(name = ViewProps.POSITION)
    public void setPosition(@Nullable String position) {
        if (!isVirtual()) {
            if (position == null) {
                setPositionType(YogaPositionType.RELATIVE);
                return;
            }
            switch (position) {
                case "relative":
                    setPositionType(YogaPositionType.RELATIVE);
                    return;
                case "absolute":
                    setPositionType(YogaPositionType.ABSOLUTE);
                    return;
                default:
                    throw new JSApplicationIllegalArgumentException("invalid value for position: " + position);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    @ReactProp(name = ViewProps.ON_LAYOUT)
    public void setShouldNotifyOnLayout(boolean shouldNotifyOnLayout) {
        super.setShouldNotifyOnLayout(shouldNotifyOnLayout);
    }
}
