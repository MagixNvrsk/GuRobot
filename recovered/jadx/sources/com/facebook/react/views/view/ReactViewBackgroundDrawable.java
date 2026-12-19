package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.FloatUtil;
import com.facebook.react.uimanager.Spacing;
import com.facebook.yoga.YogaConstants;
import java.util.Arrays;
import java.util.Locale;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ReactViewBackgroundDrawable extends Drawable {
    private static final int ALL_BITS_SET = -1;
    private static final int ALL_BITS_UNSET = 0;
    private static final int DEFAULT_BORDER_ALPHA = 255;
    private static final int DEFAULT_BORDER_COLOR = -16777216;
    private static final int DEFAULT_BORDER_RGB = 0;

    @Nullable
    private Spacing mBorderAlpha;

    @Nullable
    private float[] mBorderCornerRadii;

    @Nullable
    private Spacing mBorderRGB;

    @Nullable
    private BorderStyle mBorderStyle;

    @Nullable
    private Spacing mBorderWidth;

    @Nullable
    private Path mCenterDrawPath;
    private final Context mContext;

    @Nullable
    private PointF mInnerBottomLeftCorner;

    @Nullable
    private PointF mInnerBottomRightCorner;

    @Nullable
    private Path mInnerClipPathForBorderRadius;

    @Nullable
    private RectF mInnerClipTempRectForBorderRadius;

    @Nullable
    private PointF mInnerTopLeftCorner;

    @Nullable
    private PointF mInnerTopRightCorner;
    private int mLayoutDirection;

    @Nullable
    private Path mOuterClipPathForBorderRadius;

    @Nullable
    private RectF mOuterClipTempRectForBorderRadius;

    @Nullable
    private PathEffect mPathEffectForBorderStyle;

    @Nullable
    private Path mPathForBorder;

    @Nullable
    private Path mPathForBorderRadiusOutline;

    @Nullable
    private RectF mTempRectForBorderRadiusOutline;

    @Nullable
    private RectF mTempRectForCenterDrawPath;
    private boolean mNeedUpdatePathForBorderRadius = false;
    private float mBorderRadius = 1.0E21f;
    private final Paint mPaint = new Paint(1);
    private int mColor = 0;
    private int mAlpha = 255;

    public enum BorderRadiusLocation {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_RIGHT,
        BOTTOM_LEFT,
        TOP_START,
        TOP_END,
        BOTTOM_START,
        BOTTOM_END
    }

    private enum BorderStyle {
        SOLID,
        DASHED,
        DOTTED;

        @Nullable
        public PathEffect getPathEffect(float borderWidth) {
            switch (this) {
                case SOLID:
                    return null;
                case DASHED:
                    return new DashPathEffect(new float[]{borderWidth * 3.0f, borderWidth * 3.0f, borderWidth * 3.0f, 3.0f * borderWidth}, 0.0f);
                case DOTTED:
                    return new DashPathEffect(new float[]{borderWidth, borderWidth, borderWidth, borderWidth}, 0.0f);
                default:
                    return null;
            }
        }
    }

    public ReactViewBackgroundDrawable(Context context) {
        this.mContext = context;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        updatePathEffect();
        if (!hasRoundedBorders()) {
            drawRectangularBackgroundWithBorders(canvas);
        } else {
            drawRoundedBackgroundWithBorders(canvas);
        }
    }

    public boolean hasRoundedBorders() {
        if (!YogaConstants.isUndefined(this.mBorderRadius) && this.mBorderRadius > 0.0f) {
            return true;
        }
        if (this.mBorderCornerRadii != null) {
            for (float borderRadii : this.mBorderCornerRadii) {
                if (!YogaConstants.isUndefined(borderRadii) && borderRadii > 0.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        this.mNeedUpdatePathForBorderRadius = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (alpha != this.mAlpha) {
            this.mAlpha = alpha;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf) {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return ColorUtil.getOpacityFromColor(ColorUtil.multiplyColorAlpha(this.mColor, this.mAlpha));
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (Build.VERSION.SDK_INT < 21) {
            super.getOutline(outline);
            return;
        }
        if ((!YogaConstants.isUndefined(this.mBorderRadius) && this.mBorderRadius > 0.0f) || this.mBorderCornerRadii != null) {
            updatePath();
            outline.setConvexPath(this.mPathForBorderRadiusOutline);
        } else {
            outline.setRect(getBounds());
        }
    }

    public void setBorderWidth(int position, float width) {
        if (this.mBorderWidth == null) {
            this.mBorderWidth = new Spacing();
        }
        if (!FloatUtil.floatsEqual(this.mBorderWidth.getRaw(position), width)) {
            this.mBorderWidth.set(position, width);
            switch (position) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    this.mNeedUpdatePathForBorderRadius = true;
                    break;
            }
            invalidateSelf();
        }
    }

    public void setBorderColor(int position, float rgb, float alpha) {
        setBorderRGB(position, rgb);
        setBorderAlpha(position, alpha);
    }

    private void setBorderRGB(int position, float rgb) {
        if (this.mBorderRGB == null) {
            this.mBorderRGB = new Spacing(0.0f);
        }
        if (!FloatUtil.floatsEqual(this.mBorderRGB.getRaw(position), rgb)) {
            this.mBorderRGB.set(position, rgb);
            invalidateSelf();
        }
    }

    private void setBorderAlpha(int position, float alpha) {
        if (this.mBorderAlpha == null) {
            this.mBorderAlpha = new Spacing(255.0f);
        }
        if (!FloatUtil.floatsEqual(this.mBorderAlpha.getRaw(position), alpha)) {
            this.mBorderAlpha.set(position, alpha);
            invalidateSelf();
        }
    }

    public void setBorderStyle(@Nullable String style) {
        BorderStyle borderStyle = style == null ? null : BorderStyle.valueOf(style.toUpperCase(Locale.US));
        if (this.mBorderStyle != borderStyle) {
            this.mBorderStyle = borderStyle;
            this.mNeedUpdatePathForBorderRadius = true;
            invalidateSelf();
        }
    }

    public void setRadius(float radius) {
        if (!FloatUtil.floatsEqual(this.mBorderRadius, radius)) {
            this.mBorderRadius = radius;
            this.mNeedUpdatePathForBorderRadius = true;
            invalidateSelf();
        }
    }

    public void setRadius(float radius, int position) {
        if (this.mBorderCornerRadii == null) {
            this.mBorderCornerRadii = new float[8];
            Arrays.fill(this.mBorderCornerRadii, 1.0E21f);
        }
        if (!FloatUtil.floatsEqual(this.mBorderCornerRadii[position], radius)) {
            this.mBorderCornerRadii[position] = radius;
            this.mNeedUpdatePathForBorderRadius = true;
            invalidateSelf();
        }
    }

    public float getFullBorderRadius() {
        if (YogaConstants.isUndefined(this.mBorderRadius)) {
            return 0.0f;
        }
        return this.mBorderRadius;
    }

    public float getBorderRadius(BorderRadiusLocation location) {
        return getBorderRadiusOrDefaultTo(1.0E21f, location);
    }

    public float getBorderRadiusOrDefaultTo(float defaultValue, BorderRadiusLocation location) {
        if (this.mBorderCornerRadii != null) {
            float radius = this.mBorderCornerRadii[location.ordinal()];
            return !YogaConstants.isUndefined(radius) ? radius : defaultValue;
        }
        return defaultValue;
    }

    public void setColor(int color) {
        this.mColor = color;
        invalidateSelf();
    }

    public int getResolvedLayoutDirection() {
        return this.mLayoutDirection;
    }

    public boolean setResolvedLayoutDirection(int layoutDirection) {
        if (this.mLayoutDirection == layoutDirection) {
            return false;
        }
        this.mLayoutDirection = layoutDirection;
        return onResolvedLayoutDirectionChanged(layoutDirection);
    }

    public boolean onResolvedLayoutDirectionChanged(int layoutDirection) {
        return false;
    }

    @VisibleForTesting
    public int getColor() {
        return this.mColor;
    }

    private void drawRoundedBackgroundWithBorders(Canvas canvas) {
        updatePath();
        canvas.save();
        int useColor = ColorUtil.multiplyColorAlpha(this.mColor, this.mAlpha);
        if (Color.alpha(useColor) != 0) {
            this.mPaint.setColor(useColor);
            this.mPaint.setStyle(Paint.Style.FILL);
            canvas.drawPath(this.mInnerClipPathForBorderRadius, this.mPaint);
        }
        RectF borderWidth = getDirectionAwareBorderInsets();
        if (borderWidth.top > 0.0f || borderWidth.bottom > 0.0f || borderWidth.left > 0.0f || borderWidth.right > 0.0f) {
            float fullBorderWidth = getFullBorderWidth();
            if (borderWidth.top != fullBorderWidth || borderWidth.bottom != fullBorderWidth || borderWidth.left != fullBorderWidth || borderWidth.right != fullBorderWidth) {
                this.mPaint.setStyle(Paint.Style.FILL);
                canvas.clipPath(this.mOuterClipPathForBorderRadius, Region.Op.INTERSECT);
                canvas.clipPath(this.mInnerClipPathForBorderRadius, Region.Op.DIFFERENCE);
                int colorLeft = getBorderColor(0);
                int colorTop = getBorderColor(1);
                int colorRight = getBorderColor(2);
                int colorBottom = getBorderColor(3);
                if (Build.VERSION.SDK_INT >= 17) {
                    boolean isRTL = getResolvedLayoutDirection() == 1;
                    int colorStart = getBorderColor(4);
                    int colorEnd = getBorderColor(5);
                    if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(this.mContext)) {
                        if (!isBorderColorDefined(4)) {
                            colorStart = colorLeft;
                        }
                        if (!isBorderColorDefined(5)) {
                            colorEnd = colorRight;
                        }
                        int directionAwareColorLeft = isRTL ? colorEnd : colorStart;
                        int directionAwareColorRight = isRTL ? colorStart : colorEnd;
                        colorLeft = directionAwareColorLeft;
                        colorRight = directionAwareColorRight;
                    } else {
                        int directionAwareColorLeft2 = isRTL ? colorEnd : colorStart;
                        int directionAwareColorRight2 = isRTL ? colorStart : colorEnd;
                        boolean isColorStartDefined = isBorderColorDefined(4);
                        boolean isColorEndDefined = isBorderColorDefined(5);
                        boolean isDirectionAwareColorLeftDefined = isRTL ? isColorEndDefined : isColorStartDefined;
                        boolean isDirectionAwareColorRightDefined = isRTL ? isColorStartDefined : isColorEndDefined;
                        if (isDirectionAwareColorLeftDefined) {
                            colorLeft = directionAwareColorLeft2;
                        }
                        if (isDirectionAwareColorRightDefined) {
                            colorRight = directionAwareColorRight2;
                        }
                    }
                }
                float left = this.mOuterClipTempRectForBorderRadius.left;
                float right = this.mOuterClipTempRectForBorderRadius.right;
                float top = this.mOuterClipTempRectForBorderRadius.top;
                float bottom = this.mOuterClipTempRectForBorderRadius.bottom;
                if (borderWidth.left > 0.0f) {
                    float x2 = this.mInnerTopLeftCorner.x;
                    float y2 = this.mInnerTopLeftCorner.y;
                    float x3 = this.mInnerBottomLeftCorner.x;
                    float y3 = this.mInnerBottomLeftCorner.y;
                    drawQuadrilateral(canvas, colorLeft, left, top, x2, y2, x3, y3, left, bottom);
                }
                if (borderWidth.top > 0.0f) {
                    float x4 = this.mInnerTopLeftCorner.x;
                    float y4 = this.mInnerTopLeftCorner.y;
                    float x5 = this.mInnerTopRightCorner.x;
                    float y5 = this.mInnerTopRightCorner.y;
                    drawQuadrilateral(canvas, colorTop, left, top, x4, y4, x5, y5, right, top);
                }
                if (borderWidth.right > 0.0f) {
                    float x6 = this.mInnerTopRightCorner.x;
                    float y6 = this.mInnerTopRightCorner.y;
                    float x7 = this.mInnerBottomRightCorner.x;
                    float y7 = this.mInnerBottomRightCorner.y;
                    drawQuadrilateral(canvas, colorRight, right, top, x6, y6, x7, y7, right, bottom);
                }
                if (borderWidth.bottom > 0.0f) {
                    float x8 = this.mInnerBottomLeftCorner.x;
                    float y8 = this.mInnerBottomLeftCorner.y;
                    float x9 = this.mInnerBottomRightCorner.x;
                    float y9 = this.mInnerBottomRightCorner.y;
                    drawQuadrilateral(canvas, colorBottom, left, bottom, x8, y8, x9, y9, right, bottom);
                }
            } else if (fullBorderWidth > 0.0f) {
                int borderColor = getBorderColor(8);
                this.mPaint.setColor(ColorUtil.multiplyColorAlpha(borderColor, this.mAlpha));
                this.mPaint.setStyle(Paint.Style.STROKE);
                this.mPaint.setStrokeWidth(fullBorderWidth);
                canvas.drawPath(this.mCenterDrawPath, this.mPaint);
            }
        }
        canvas.restore();
    }

    private void updatePath() {
        if (this.mNeedUpdatePathForBorderRadius) {
            this.mNeedUpdatePathForBorderRadius = false;
            if (this.mInnerClipPathForBorderRadius == null) {
                this.mInnerClipPathForBorderRadius = new Path();
            }
            if (this.mOuterClipPathForBorderRadius == null) {
                this.mOuterClipPathForBorderRadius = new Path();
            }
            if (this.mPathForBorderRadiusOutline == null) {
                this.mPathForBorderRadiusOutline = new Path();
            }
            if (this.mCenterDrawPath == null) {
                this.mCenterDrawPath = new Path();
            }
            if (this.mInnerClipTempRectForBorderRadius == null) {
                this.mInnerClipTempRectForBorderRadius = new RectF();
            }
            if (this.mOuterClipTempRectForBorderRadius == null) {
                this.mOuterClipTempRectForBorderRadius = new RectF();
            }
            if (this.mTempRectForBorderRadiusOutline == null) {
                this.mTempRectForBorderRadiusOutline = new RectF();
            }
            if (this.mTempRectForCenterDrawPath == null) {
                this.mTempRectForCenterDrawPath = new RectF();
            }
            this.mInnerClipPathForBorderRadius.reset();
            this.mOuterClipPathForBorderRadius.reset();
            this.mPathForBorderRadiusOutline.reset();
            this.mCenterDrawPath.reset();
            this.mInnerClipTempRectForBorderRadius.set(getBounds());
            this.mOuterClipTempRectForBorderRadius.set(getBounds());
            this.mTempRectForBorderRadiusOutline.set(getBounds());
            this.mTempRectForCenterDrawPath.set(getBounds());
            float fullBorderWidth = getFullBorderWidth();
            if (fullBorderWidth > 0.0f) {
                this.mTempRectForCenterDrawPath.inset(0.5f * fullBorderWidth, 0.5f * fullBorderWidth);
            }
            RectF borderWidth = getDirectionAwareBorderInsets();
            this.mInnerClipTempRectForBorderRadius.top += borderWidth.top;
            this.mInnerClipTempRectForBorderRadius.bottom -= borderWidth.bottom;
            this.mInnerClipTempRectForBorderRadius.left += borderWidth.left;
            this.mInnerClipTempRectForBorderRadius.right -= borderWidth.right;
            float borderRadius = getFullBorderRadius();
            float topLeftRadius = getBorderRadiusOrDefaultTo(borderRadius, BorderRadiusLocation.TOP_LEFT);
            float topRightRadius = getBorderRadiusOrDefaultTo(borderRadius, BorderRadiusLocation.TOP_RIGHT);
            float bottomLeftRadius = getBorderRadiusOrDefaultTo(borderRadius, BorderRadiusLocation.BOTTOM_LEFT);
            float bottomRightRadius = getBorderRadiusOrDefaultTo(borderRadius, BorderRadiusLocation.BOTTOM_RIGHT);
            if (Build.VERSION.SDK_INT >= 17) {
                boolean isRTL = getResolvedLayoutDirection() == 1;
                float topStartRadius = getBorderRadius(BorderRadiusLocation.TOP_START);
                float topEndRadius = getBorderRadius(BorderRadiusLocation.TOP_END);
                float bottomStartRadius = getBorderRadius(BorderRadiusLocation.BOTTOM_START);
                float bottomEndRadius = getBorderRadius(BorderRadiusLocation.BOTTOM_END);
                if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(this.mContext)) {
                    if (YogaConstants.isUndefined(topStartRadius)) {
                        topStartRadius = topLeftRadius;
                    }
                    if (YogaConstants.isUndefined(topEndRadius)) {
                        topEndRadius = topRightRadius;
                    }
                    if (YogaConstants.isUndefined(bottomStartRadius)) {
                        bottomStartRadius = bottomLeftRadius;
                    }
                    if (YogaConstants.isUndefined(bottomEndRadius)) {
                        bottomEndRadius = bottomRightRadius;
                    }
                    float directionAwareTopLeftRadius = isRTL ? topEndRadius : topStartRadius;
                    topLeftRadius = directionAwareTopLeftRadius;
                    topRightRadius = isRTL ? topStartRadius : topEndRadius;
                    bottomLeftRadius = isRTL ? bottomEndRadius : bottomStartRadius;
                    bottomRightRadius = isRTL ? bottomStartRadius : bottomEndRadius;
                } else {
                    float directionAwareTopLeftRadius2 = isRTL ? topEndRadius : topStartRadius;
                    float directionAwareTopRightRadius = isRTL ? topStartRadius : topEndRadius;
                    float directionAwareBottomLeftRadius = isRTL ? bottomEndRadius : bottomStartRadius;
                    float directionAwareBottomRightRadius = isRTL ? bottomStartRadius : bottomEndRadius;
                    if (!YogaConstants.isUndefined(directionAwareTopLeftRadius2)) {
                        topLeftRadius = directionAwareTopLeftRadius2;
                    }
                    if (!YogaConstants.isUndefined(directionAwareTopRightRadius)) {
                        topRightRadius = directionAwareTopRightRadius;
                    }
                    if (!YogaConstants.isUndefined(directionAwareBottomLeftRadius)) {
                        bottomLeftRadius = directionAwareBottomLeftRadius;
                    }
                    if (!YogaConstants.isUndefined(directionAwareBottomRightRadius)) {
                        bottomRightRadius = directionAwareBottomRightRadius;
                    }
                }
            }
            float innerTopLeftRadiusX = Math.max(topLeftRadius - borderWidth.left, 0.0f);
            float innerTopLeftRadiusY = Math.max(topLeftRadius - borderWidth.top, 0.0f);
            float innerTopRightRadiusX = Math.max(topRightRadius - borderWidth.right, 0.0f);
            float innerTopRightRadiusY = Math.max(topRightRadius - borderWidth.top, 0.0f);
            float innerBottomRightRadiusX = Math.max(bottomRightRadius - borderWidth.right, 0.0f);
            float innerBottomRightRadiusY = Math.max(bottomRightRadius - borderWidth.bottom, 0.0f);
            float innerBottomLeftRadiusX = Math.max(bottomLeftRadius - borderWidth.left, 0.0f);
            float innerBottomLeftRadiusY = Math.max(bottomLeftRadius - borderWidth.bottom, 0.0f);
            this.mInnerClipPathForBorderRadius.addRoundRect(this.mInnerClipTempRectForBorderRadius, new float[]{innerTopLeftRadiusX, innerTopLeftRadiusY, innerTopRightRadiusX, innerTopRightRadiusY, innerBottomRightRadiusX, innerBottomRightRadiusY, innerBottomLeftRadiusX, innerBottomLeftRadiusY}, Path.Direction.CW);
            this.mOuterClipPathForBorderRadius.addRoundRect(this.mOuterClipTempRectForBorderRadius, new float[]{topLeftRadius, topLeftRadius, topRightRadius, topRightRadius, bottomRightRadius, bottomRightRadius, bottomLeftRadius, bottomLeftRadius}, Path.Direction.CW);
            float extraRadiusForOutline = 0.0f;
            if (this.mBorderWidth != null) {
                extraRadiusForOutline = this.mBorderWidth.get(8) / 2.0f;
            }
            this.mPathForBorderRadiusOutline.addRoundRect(this.mTempRectForBorderRadiusOutline, new float[]{topLeftRadius + extraRadiusForOutline, topLeftRadius + extraRadiusForOutline, topRightRadius + extraRadiusForOutline, topRightRadius + extraRadiusForOutline, bottomRightRadius + extraRadiusForOutline, bottomRightRadius + extraRadiusForOutline, bottomLeftRadius + extraRadiusForOutline, bottomLeftRadius + extraRadiusForOutline}, Path.Direction.CW);
            this.mCenterDrawPath.addRoundRect(this.mTempRectForCenterDrawPath, new float[]{innerTopLeftRadiusX + extraRadiusForOutline, innerTopLeftRadiusY + extraRadiusForOutline, innerTopRightRadiusX + extraRadiusForOutline, innerTopRightRadiusY + extraRadiusForOutline, innerBottomRightRadiusX + extraRadiusForOutline, innerBottomRightRadiusY + extraRadiusForOutline, innerBottomLeftRadiusX + extraRadiusForOutline, innerBottomLeftRadiusY + extraRadiusForOutline}, Path.Direction.CW);
            if (this.mInnerTopLeftCorner == null) {
                this.mInnerTopLeftCorner = new PointF();
            }
            this.mInnerTopLeftCorner.x = this.mInnerClipTempRectForBorderRadius.left;
            this.mInnerTopLeftCorner.y = this.mInnerClipTempRectForBorderRadius.top;
            getEllipseIntersectionWithLine(this.mInnerClipTempRectForBorderRadius.left, this.mInnerClipTempRectForBorderRadius.top, this.mInnerClipTempRectForBorderRadius.left + (2.0f * innerTopLeftRadiusX), this.mInnerClipTempRectForBorderRadius.top + (2.0f * innerTopLeftRadiusY), this.mOuterClipTempRectForBorderRadius.left, this.mOuterClipTempRectForBorderRadius.top, this.mInnerClipTempRectForBorderRadius.left, this.mInnerClipTempRectForBorderRadius.top, this.mInnerTopLeftCorner);
            if (this.mInnerBottomLeftCorner == null) {
                this.mInnerBottomLeftCorner = new PointF();
            }
            this.mInnerBottomLeftCorner.x = this.mInnerClipTempRectForBorderRadius.left;
            this.mInnerBottomLeftCorner.y = this.mInnerClipTempRectForBorderRadius.bottom;
            getEllipseIntersectionWithLine(this.mInnerClipTempRectForBorderRadius.left, this.mInnerClipTempRectForBorderRadius.bottom - (2.0f * innerBottomLeftRadiusY), this.mInnerClipTempRectForBorderRadius.left + (2.0f * innerBottomLeftRadiusX), this.mInnerClipTempRectForBorderRadius.bottom, this.mOuterClipTempRectForBorderRadius.left, this.mOuterClipTempRectForBorderRadius.bottom, this.mInnerClipTempRectForBorderRadius.left, this.mInnerClipTempRectForBorderRadius.bottom, this.mInnerBottomLeftCorner);
            if (this.mInnerTopRightCorner == null) {
                this.mInnerTopRightCorner = new PointF();
            }
            this.mInnerTopRightCorner.x = this.mInnerClipTempRectForBorderRadius.right;
            this.mInnerTopRightCorner.y = this.mInnerClipTempRectForBorderRadius.top;
            getEllipseIntersectionWithLine(this.mInnerClipTempRectForBorderRadius.right - (2.0f * innerTopRightRadiusX), this.mInnerClipTempRectForBorderRadius.top, this.mInnerClipTempRectForBorderRadius.right, this.mInnerClipTempRectForBorderRadius.top + (2.0f * innerTopRightRadiusY), this.mOuterClipTempRectForBorderRadius.right, this.mOuterClipTempRectForBorderRadius.top, this.mInnerClipTempRectForBorderRadius.right, this.mInnerClipTempRectForBorderRadius.top, this.mInnerTopRightCorner);
            if (this.mInnerBottomRightCorner == null) {
                this.mInnerBottomRightCorner = new PointF();
            }
            this.mInnerBottomRightCorner.x = this.mInnerClipTempRectForBorderRadius.right;
            this.mInnerBottomRightCorner.y = this.mInnerClipTempRectForBorderRadius.bottom;
            getEllipseIntersectionWithLine(this.mInnerClipTempRectForBorderRadius.right - (2.0f * innerBottomRightRadiusX), this.mInnerClipTempRectForBorderRadius.bottom - (2.0f * innerBottomRightRadiusY), this.mInnerClipTempRectForBorderRadius.right, this.mInnerClipTempRectForBorderRadius.bottom, this.mOuterClipTempRectForBorderRadius.right, this.mOuterClipTempRectForBorderRadius.bottom, this.mInnerClipTempRectForBorderRadius.right, this.mInnerClipTempRectForBorderRadius.bottom, this.mInnerBottomRightCorner);
        }
    }

    private static void getEllipseIntersectionWithLine(double ellipseBoundsLeft, double ellipseBoundsTop, double ellipseBoundsRight, double ellipseBoundsBottom, double lineStartX, double lineStartY, double lineEndX, double lineEndY, PointF result) {
        double ellipseCenterX = (ellipseBoundsLeft + ellipseBoundsRight) / 2.0d;
        double ellipseCenterY = (ellipseBoundsTop + ellipseBoundsBottom) / 2.0d;
        double lineStartX2 = lineStartX - ellipseCenterX;
        double lineStartY2 = lineStartY - ellipseCenterY;
        double a = Math.abs(ellipseBoundsRight - ellipseBoundsLeft) / 2.0d;
        double b = Math.abs(ellipseBoundsBottom - ellipseBoundsTop) / 2.0d;
        double m = ((lineEndY - ellipseCenterY) - lineStartY2) / ((lineEndX - ellipseCenterX) - lineStartX2);
        double c = lineStartY2 - (m * lineStartX2);
        double A = (b * b) + (a * a * m * m);
        double B = 2.0d * a * a * c * m;
        double C = a * a * ((c * c) - (b * b));
        double D = Math.sqrt(((-C) / A) + Math.pow(B / (2.0d * A), 2.0d));
        double x2 = ((-B) / (2.0d * A)) - D;
        double y2 = (m * x2) + c;
        double x = x2 + ellipseCenterX;
        double y = y2 + ellipseCenterY;
        if (!Double.isNaN(x) && !Double.isNaN(y)) {
            result.x = (float) x;
            result.y = (float) y;
        }
    }

    public float getBorderWidthOrDefaultTo(float defaultValue, int spacingType) {
        if (this.mBorderWidth != null) {
            float width = this.mBorderWidth.getRaw(spacingType);
            return !YogaConstants.isUndefined(width) ? width : defaultValue;
        }
        return defaultValue;
    }

    private void updatePathEffect() {
        this.mPathEffectForBorderStyle = this.mBorderStyle != null ? this.mBorderStyle.getPathEffect(getFullBorderWidth()) : null;
        this.mPaint.setPathEffect(this.mPathEffectForBorderStyle);
    }

    public float getFullBorderWidth() {
        if (this.mBorderWidth == null || YogaConstants.isUndefined(this.mBorderWidth.getRaw(8))) {
            return 0.0f;
        }
        return this.mBorderWidth.getRaw(8);
    }

    private static int fastBorderCompatibleColorOrZero(int borderLeft, int borderTop, int borderRight, int borderBottom, int colorLeft, int colorTop, int colorRight, int colorBottom) {
        int andSmear = (borderRight > 0 ? colorRight : -1) & (borderLeft > 0 ? colorLeft : -1) & (borderTop > 0 ? colorTop : -1) & (borderBottom > 0 ? colorBottom : -1);
        if (borderLeft <= 0) {
            colorLeft = 0;
        }
        if (borderTop <= 0) {
            colorTop = 0;
        }
        int i = colorLeft | colorTop;
        if (borderRight <= 0) {
            colorRight = 0;
        }
        int i2 = i | colorRight;
        if (borderBottom <= 0) {
            colorBottom = 0;
        }
        int orSmear = i2 | colorBottom;
        if (andSmear == orSmear) {
            return andSmear;
        }
        return 0;
    }

    private void drawRectangularBackgroundWithBorders(Canvas canvas) {
        int useColor = ColorUtil.multiplyColorAlpha(this.mColor, this.mAlpha);
        if (Color.alpha(useColor) != 0) {
            this.mPaint.setColor(useColor);
            this.mPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(getBounds(), this.mPaint);
        }
        RectF borderWidth = getDirectionAwareBorderInsets();
        int borderLeft = Math.round(borderWidth.left);
        int borderTop = Math.round(borderWidth.top);
        int borderRight = Math.round(borderWidth.right);
        int borderBottom = Math.round(borderWidth.bottom);
        if (borderLeft > 0 || borderRight > 0 || borderTop > 0 || borderBottom > 0) {
            Rect bounds = getBounds();
            int colorLeft = getBorderColor(0);
            int colorTop = getBorderColor(1);
            int colorRight = getBorderColor(2);
            int colorBottom = getBorderColor(3);
            if (Build.VERSION.SDK_INT >= 17) {
                boolean isRTL = getResolvedLayoutDirection() == 1;
                int colorStart = getBorderColor(4);
                int colorEnd = getBorderColor(5);
                if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(this.mContext)) {
                    if (!isBorderColorDefined(4)) {
                        colorStart = colorLeft;
                    }
                    if (!isBorderColorDefined(5)) {
                        colorEnd = colorRight;
                    }
                    int directionAwareColorLeft = isRTL ? colorEnd : colorStart;
                    int directionAwareColorRight = isRTL ? colorStart : colorEnd;
                    colorLeft = directionAwareColorLeft;
                    colorRight = directionAwareColorRight;
                } else {
                    int directionAwareColorLeft2 = isRTL ? colorEnd : colorStart;
                    int directionAwareColorRight2 = isRTL ? colorStart : colorEnd;
                    boolean isColorStartDefined = isBorderColorDefined(4);
                    boolean isColorEndDefined = isBorderColorDefined(5);
                    boolean isDirectionAwareColorLeftDefined = isRTL ? isColorEndDefined : isColorStartDefined;
                    boolean isDirectionAwareColorRightDefined = isRTL ? isColorStartDefined : isColorEndDefined;
                    if (isDirectionAwareColorLeftDefined) {
                        colorLeft = directionAwareColorLeft2;
                    }
                    if (isDirectionAwareColorRightDefined) {
                        colorRight = directionAwareColorRight2;
                    }
                }
            }
            int left = bounds.left;
            int top = bounds.top;
            int fastBorderColor = fastBorderCompatibleColorOrZero(borderLeft, borderTop, borderRight, borderBottom, colorLeft, colorTop, colorRight, colorBottom);
            if (fastBorderColor != 0) {
                if (Color.alpha(fastBorderColor) != 0) {
                    int right = bounds.right;
                    int bottom = bounds.bottom;
                    this.mPaint.setColor(fastBorderColor);
                    if (borderLeft > 0) {
                        int leftInset = left + borderLeft;
                        canvas.drawRect(left, top, leftInset, bottom - borderBottom, this.mPaint);
                    }
                    if (borderTop > 0) {
                        int topInset = top + borderTop;
                        canvas.drawRect(left + borderLeft, top, right, topInset, this.mPaint);
                    }
                    if (borderRight > 0) {
                        int rightInset = right - borderRight;
                        canvas.drawRect(rightInset, top + borderTop, right, bottom, this.mPaint);
                    }
                    if (borderBottom > 0) {
                        int bottomInset = bottom - borderBottom;
                        canvas.drawRect(left, bottomInset, right - borderRight, bottom, this.mPaint);
                        return;
                    }
                    return;
                }
                return;
            }
            this.mPaint.setAntiAlias(false);
            int width = bounds.width();
            int height = bounds.height();
            if (borderLeft > 0) {
                float x1 = left;
                float y1 = top;
                float x2 = left + borderLeft;
                float y2 = top + borderTop;
                float x3 = left + borderLeft;
                float y3 = (top + height) - borderBottom;
                float x4 = left;
                float y4 = top + height;
                drawQuadrilateral(canvas, colorLeft, x1, y1, x2, y2, x3, y3, x4, y4);
            }
            if (borderTop > 0) {
                float x5 = left;
                float y5 = top;
                float x6 = left + borderLeft;
                float y6 = top + borderTop;
                float x7 = (left + width) - borderRight;
                float y7 = top + borderTop;
                float x8 = left + width;
                float y8 = top;
                drawQuadrilateral(canvas, colorTop, x5, y5, x6, y6, x7, y7, x8, y8);
            }
            if (borderRight > 0) {
                float x9 = left + width;
                float y9 = top;
                float x10 = left + width;
                float y10 = top + height;
                float x11 = (left + width) - borderRight;
                float y11 = (top + height) - borderBottom;
                float x12 = (left + width) - borderRight;
                float y12 = top + borderTop;
                drawQuadrilateral(canvas, colorRight, x9, y9, x10, y10, x11, y11, x12, y12);
            }
            if (borderBottom > 0) {
                float x13 = left;
                float y13 = top + height;
                float x14 = left + width;
                float y14 = top + height;
                float x15 = (left + width) - borderRight;
                float y15 = (top + height) - borderBottom;
                float x16 = left + borderLeft;
                float y16 = (top + height) - borderBottom;
                drawQuadrilateral(canvas, colorBottom, x13, y13, x14, y14, x15, y15, x16, y16);
            }
            this.mPaint.setAntiAlias(true);
        }
    }

    private void drawQuadrilateral(Canvas canvas, int fillColor, float x1, float y1, float x2, float y2, float x3, float y3, float x4, float y4) {
        if (fillColor != 0) {
            if (this.mPathForBorder == null) {
                this.mPathForBorder = new Path();
            }
            this.mPaint.setColor(fillColor);
            this.mPathForBorder.reset();
            this.mPathForBorder.moveTo(x1, y1);
            this.mPathForBorder.lineTo(x2, y2);
            this.mPathForBorder.lineTo(x3, y3);
            this.mPathForBorder.lineTo(x4, y4);
            this.mPathForBorder.lineTo(x1, y1);
            canvas.drawPath(this.mPathForBorder, this.mPaint);
        }
    }

    private int getBorderWidth(int position) {
        if (this.mBorderWidth == null) {
            return 0;
        }
        float width = this.mBorderWidth.get(position);
        if (YogaConstants.isUndefined(width)) {
            return -1;
        }
        return Math.round(width);
    }

    private static int colorFromAlphaAndRGBComponents(float alpha, float rgb) {
        int rgbComponent = 16777215 & ((int) rgb);
        int alphaComponent = (-16777216) & (((int) alpha) << 24);
        return rgbComponent | alphaComponent;
    }

    private boolean isBorderColorDefined(int position) {
        float rgb = this.mBorderRGB != null ? this.mBorderRGB.get(position) : 1.0E21f;
        float alpha = this.mBorderAlpha != null ? this.mBorderAlpha.get(position) : 1.0E21f;
        return (YogaConstants.isUndefined(rgb) || YogaConstants.isUndefined(alpha)) ? false : true;
    }

    private int getBorderColor(int position) {
        float rgb = this.mBorderRGB != null ? this.mBorderRGB.get(position) : 0.0f;
        float alpha = this.mBorderAlpha != null ? this.mBorderAlpha.get(position) : 255.0f;
        return colorFromAlphaAndRGBComponents(alpha, rgb);
    }

    public RectF getDirectionAwareBorderInsets() {
        float borderWidth = getBorderWidthOrDefaultTo(0.0f, 8);
        float borderTopWidth = getBorderWidthOrDefaultTo(borderWidth, 1);
        float borderBottomWidth = getBorderWidthOrDefaultTo(borderWidth, 3);
        float borderLeftWidth = getBorderWidthOrDefaultTo(borderWidth, 0);
        float borderRightWidth = getBorderWidthOrDefaultTo(borderWidth, 2);
        if (Build.VERSION.SDK_INT >= 17 && this.mBorderWidth != null) {
            boolean isRTL = getResolvedLayoutDirection() == 1;
            float borderStartWidth = this.mBorderWidth.getRaw(4);
            float borderEndWidth = this.mBorderWidth.getRaw(5);
            if (I18nUtil.getInstance().doLeftAndRightSwapInRTL(this.mContext)) {
                if (YogaConstants.isUndefined(borderStartWidth)) {
                    borderStartWidth = borderLeftWidth;
                }
                if (YogaConstants.isUndefined(borderEndWidth)) {
                    borderEndWidth = borderRightWidth;
                }
                borderLeftWidth = isRTL ? borderEndWidth : borderStartWidth;
                borderRightWidth = isRTL ? borderStartWidth : borderEndWidth;
            } else {
                float directionAwareBorderLeftWidth = isRTL ? borderEndWidth : borderStartWidth;
                float directionAwareBorderRightWidth = isRTL ? borderStartWidth : borderEndWidth;
                if (!YogaConstants.isUndefined(directionAwareBorderLeftWidth)) {
                    borderLeftWidth = directionAwareBorderLeftWidth;
                }
                if (!YogaConstants.isUndefined(directionAwareBorderRightWidth)) {
                    borderRightWidth = directionAwareBorderRightWidth;
                }
            }
        }
        return new RectF(borderLeftWidth, borderTopWidth, borderRightWidth, borderBottomWidth);
    }
}
