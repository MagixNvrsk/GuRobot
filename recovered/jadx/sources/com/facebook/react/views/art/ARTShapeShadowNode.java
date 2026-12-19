package com.facebook.react.views.art;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.ArrayUtils;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.annotations.ReactProp;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ARTShapeShadowNode extends ARTVirtualNode {
    private static final int CAP_BUTT = 0;
    private static final int CAP_ROUND = 1;
    private static final int CAP_SQUARE = 2;
    private static final int COLOR_TYPE_LINEAR_GRADIENT = 1;
    private static final int COLOR_TYPE_PATTERN = 3;
    private static final int COLOR_TYPE_RADIAL_GRADIENT = 2;
    private static final int COLOR_TYPE_SOLID_COLOR = 0;
    private static final int JOIN_BEVEL = 2;
    private static final int JOIN_MITER = 0;
    private static final int JOIN_ROUND = 1;
    private static final int PATH_TYPE_ARC = 4;
    private static final int PATH_TYPE_CLOSE = 1;
    private static final int PATH_TYPE_CURVETO = 3;
    private static final int PATH_TYPE_LINETO = 2;
    private static final int PATH_TYPE_MOVETO = 0;

    @Nullable
    private float[] mBrushData;

    @Nullable
    protected Path mPath;
    private int mStrokeCap;

    @Nullable
    private float[] mStrokeColor;

    @Nullable
    private float[] mStrokeDash;
    private int mStrokeJoin;
    private float mStrokeWidth;

    public ARTShapeShadowNode() {
        this.mStrokeWidth = 1.0f;
        this.mStrokeCap = 1;
        this.mStrokeJoin = 1;
    }

    public ARTShapeShadowNode(ARTShapeShadowNode node) {
        super(node);
        this.mStrokeWidth = 1.0f;
        this.mStrokeCap = 1;
        this.mStrokeJoin = 1;
        this.mPath = new Path(node.mPath);
        this.mStrokeColor = ArrayUtils.copyArray(node.mStrokeColor);
        this.mBrushData = ArrayUtils.copyArray(node.mBrushData);
        this.mStrokeDash = ArrayUtils.copyArray(node.mStrokeDash);
        this.mStrokeWidth = node.mStrokeWidth;
        this.mStrokeCap = node.mStrokeCap;
        this.mStrokeJoin = node.mStrokeJoin;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl
    public ARTShapeShadowNode copy() {
        return new ARTShapeShadowNode(this);
    }

    @ReactProp(name = "d")
    public void setShapePath(@Nullable ReadableArray shapePath) {
        float[] pathData = PropHelper.toFloatArray(shapePath);
        this.mPath = createPath(pathData);
        markUpdated();
    }

    @ReactProp(name = "stroke")
    public void setStroke(@Nullable ReadableArray strokeColors) {
        this.mStrokeColor = PropHelper.toFloatArray(strokeColors);
        markUpdated();
    }

    @ReactProp(name = "strokeDash")
    public void setStrokeDash(@Nullable ReadableArray strokeDash) {
        this.mStrokeDash = PropHelper.toFloatArray(strokeDash);
        markUpdated();
    }

    @ReactProp(name = "fill")
    public void setFill(@Nullable ReadableArray fillColors) {
        this.mBrushData = PropHelper.toFloatArray(fillColors);
        markUpdated();
    }

    @ReactProp(defaultFloat = 1.0f, name = "strokeWidth")
    public void setStrokeWidth(float strokeWidth) {
        this.mStrokeWidth = strokeWidth;
        markUpdated();
    }

    @ReactProp(defaultInt = 1, name = "strokeCap")
    public void setStrokeCap(int strokeCap) {
        this.mStrokeCap = strokeCap;
        markUpdated();
    }

    @ReactProp(defaultInt = 1, name = "strokeJoin")
    public void setStrokeJoin(int strokeJoin) {
        this.mStrokeJoin = strokeJoin;
        markUpdated();
    }

    @Override // com.facebook.react.views.art.ARTVirtualNode
    public void draw(Canvas canvas, Paint paint, float opacity) {
        float opacity2 = opacity * this.mOpacity;
        if (opacity2 > 0.01f) {
            saveAndSetupCanvas(canvas);
            if (this.mPath == null) {
                throw new JSApplicationIllegalArgumentException("Shapes should have a valid path (d) prop");
            }
            if (setupFillPaint(paint, opacity2)) {
                canvas.drawPath(this.mPath, paint);
            }
            if (setupStrokePaint(paint, opacity2)) {
                canvas.drawPath(this.mPath, paint);
            }
            restoreCanvas(canvas);
        }
        markUpdateSeen();
    }

    protected boolean setupStrokePaint(Paint paint, float opacity) {
        if (this.mStrokeWidth == 0.0f || this.mStrokeColor == null || this.mStrokeColor.length == 0) {
            return false;
        }
        paint.reset();
        paint.setFlags(1);
        paint.setStyle(Paint.Style.STROKE);
        switch (this.mStrokeCap) {
            case 0:
                paint.setStrokeCap(Paint.Cap.BUTT);
                break;
            case 1:
                paint.setStrokeCap(Paint.Cap.ROUND);
                break;
            case 2:
                paint.setStrokeCap(Paint.Cap.SQUARE);
                break;
            default:
                throw new JSApplicationIllegalArgumentException("strokeCap " + this.mStrokeCap + " unrecognized");
        }
        switch (this.mStrokeJoin) {
            case 0:
                paint.setStrokeJoin(Paint.Join.MITER);
                break;
            case 1:
                paint.setStrokeJoin(Paint.Join.ROUND);
                break;
            case 2:
                paint.setStrokeJoin(Paint.Join.BEVEL);
                break;
            default:
                throw new JSApplicationIllegalArgumentException("strokeJoin " + this.mStrokeJoin + " unrecognized");
        }
        paint.setStrokeWidth(this.mStrokeWidth * this.mScale);
        paint.setARGB((int) (this.mStrokeColor.length > 3 ? this.mStrokeColor[3] * opacity * 255.0f : opacity * 255.0f), (int) (this.mStrokeColor[0] * 255.0f), (int) (this.mStrokeColor[1] * 255.0f), (int) (this.mStrokeColor[2] * 255.0f));
        if (this.mStrokeDash != null && this.mStrokeDash.length > 0) {
            paint.setPathEffect(new DashPathEffect(this.mStrokeDash, 0.0f));
        }
        return true;
    }

    protected boolean setupFillPaint(Paint paint, float opacity) {
        if (this.mBrushData != null && this.mBrushData.length > 0) {
            paint.reset();
            paint.setFlags(1);
            paint.setStyle(Paint.Style.FILL);
            int colorType = (int) this.mBrushData[0];
            switch (colorType) {
                case 0:
                    paint.setARGB((int) (this.mBrushData.length > 4 ? this.mBrushData[4] * opacity * 255.0f : 255.0f * opacity), (int) (this.mBrushData[1] * 255.0f), (int) (this.mBrushData[2] * 255.0f), (int) (this.mBrushData[3] * 255.0f));
                    return true;
                case 1:
                    if (this.mBrushData.length < 5) {
                        FLog.m82w(ReactConstants.TAG, "[ARTShapeShadowNode setupFillPaint] expects 5 elements, received " + this.mBrushData.length);
                        return false;
                    }
                    float gradientStartX = this.mBrushData[1] * this.mScale;
                    float gradientStartY = this.mBrushData[2] * this.mScale;
                    float gradientEndX = this.mBrushData[3] * this.mScale;
                    float gradientEndY = this.mBrushData[4] * this.mScale;
                    int stops = (this.mBrushData.length - 5) / 5;
                    int[] colors = null;
                    float[] positions = null;
                    if (stops > 0) {
                        colors = new int[stops];
                        positions = new float[stops];
                        for (int i = 0; i < stops; i++) {
                            positions[i] = this.mBrushData[(stops * 4) + 5 + i];
                            int r = (int) (255.0f * this.mBrushData[(i * 4) + 5 + 0]);
                            int g = (int) (255.0f * this.mBrushData[(i * 4) + 5 + 1]);
                            int b = (int) (255.0f * this.mBrushData[(i * 4) + 5 + 2]);
                            int a = (int) (255.0f * this.mBrushData[(i * 4) + 5 + 3]);
                            colors[i] = Color.argb(a, r, g, b);
                        }
                    }
                    paint.setShader(new LinearGradient(gradientStartX, gradientStartY, gradientEndX, gradientEndY, colors, positions, Shader.TileMode.CLAMP));
                    return true;
                default:
                    FLog.m82w(ReactConstants.TAG, "ART: Color type " + colorType + " not supported!");
                    return true;
            }
        }
        return false;
    }

    private float modulus(float x, float y) {
        float remainder = x % y;
        if (remainder >= 0.0f) {
            return remainder;
        }
        float modulus = remainder + y;
        return modulus;
    }

    private Path createPath(float[] data) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        int i = 0;
        while (i < data.length) {
            int i2 = i + 1;
            int type = (int) data[i];
            switch (type) {
                case 0:
                    int i3 = i2 + 1;
                    path.moveTo(data[i2] * this.mScale, data[i3] * this.mScale);
                    i = i3 + 1;
                    break;
                case 1:
                    path.close();
                    i = i2;
                    break;
                case 2:
                    int i4 = i2 + 1;
                    path.lineTo(data[i2] * this.mScale, data[i4] * this.mScale);
                    i = i4 + 1;
                    break;
                case 3:
                    int i5 = i2 + 1;
                    float f = data[i2] * this.mScale;
                    int i6 = i5 + 1;
                    float f2 = data[i5] * this.mScale;
                    int i7 = i6 + 1;
                    float f3 = data[i6] * this.mScale;
                    int i8 = i7 + 1;
                    float f4 = data[i7] * this.mScale;
                    int i9 = i8 + 1;
                    path.cubicTo(f, f2, f3, f4, data[i8] * this.mScale, data[i9] * this.mScale);
                    i = i9 + 1;
                    break;
                case 4:
                    int i10 = i2 + 1;
                    float x = data[i2] * this.mScale;
                    int i11 = i10 + 1;
                    float y = data[i10] * this.mScale;
                    int i12 = i11 + 1;
                    float r = data[i11] * this.mScale;
                    int i13 = i12 + 1;
                    float start = (float) Math.toDegrees(data[i12]);
                    int i14 = i13 + 1;
                    float end = (float) Math.toDegrees(data[i13]);
                    int i15 = i14 + 1;
                    boolean counterClockwise = data[i14] != 1.0f;
                    float sweep = end - start;
                    if (Math.abs(sweep) >= 360.0f) {
                        path.addCircle(x, y, r, counterClockwise ? Path.Direction.CCW : Path.Direction.CW);
                        i = i15;
                    } else {
                        float sweep2 = modulus(sweep, 360.0f);
                        if (counterClockwise && sweep2 < 360.0f) {
                            sweep2 = (-1.0f) * (360.0f - sweep2);
                        }
                        RectF oval = new RectF(x - r, y - r, x + r, y + r);
                        path.arcTo(oval, start, sweep2);
                        i = i15;
                    }
                    break;
                default:
                    throw new JSApplicationIllegalArgumentException("Unrecognized drawing instruction " + type);
            }
        }
        return path;
    }
}
