package com.oblador.vectoricons;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.views.text.ReactFontManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class VectorIconsModule extends ReactContextBaseJavaModule {
    public static final String REACT_CLASS = "RNVectorIconsModule";
    private static final Map<String, Typeface> sTypefaceCache = new HashMap();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    public VectorIconsModule(ReactApplicationContext reactContext) {
        super(reactContext);
    }

    @ReactMethod
    public void getImageForFont(String fontFamily, String glyph, Integer fontSize, Integer color, Callback callback) throws Throwable {
        Context context = getReactApplicationContext();
        File cacheFolder = context.getCacheDir();
        String cacheFolderPath = cacheFolder.getAbsolutePath() + "/";
        float scale = context.getResources().getDisplayMetrics().density;
        String scaleSuffix = "@" + (scale == ((float) ((int) scale)) ? Integer.toString((int) scale) : Float.toString(scale)) + "x";
        int size = Math.round(fontSize.intValue() * scale);
        String cacheKey = fontFamily + ":" + glyph + ":" + color;
        String hash = Integer.toString(cacheKey.hashCode(), 32);
        String cacheFilePath = cacheFolderPath + hash + "_" + Integer.toString(fontSize.intValue()) + scaleSuffix + ".png";
        String cacheFileUrl = "file://" + cacheFilePath;
        File cacheFile = new File(cacheFilePath);
        if (cacheFile.exists()) {
            callback.invoke(null, cacheFileUrl);
            return;
        }
        FileOutputStream fos = null;
        Typeface typeface = ReactFontManager.getInstance().getTypeface(fontFamily, 0, context.getAssets());
        Paint paint = new Paint();
        paint.setTypeface(typeface);
        paint.setColor(color.intValue());
        paint.setTextSize(size);
        paint.setAntiAlias(true);
        Rect textBounds = new Rect();
        paint.getTextBounds(glyph, 0, glyph.length(), textBounds);
        int offsetY = size - ((int) paint.getFontMetrics().bottom);
        Bitmap bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawText(glyph, 0, offsetY, paint);
        try {
            try {
                FileOutputStream fos2 = new FileOutputStream(cacheFile);
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos2);
                    fos2.flush();
                    fos2.close();
                    fos = null;
                    callback.invoke(null, cacheFileUrl);
                    if (0 != 0) {
                        try {
                            fos.close();
                            fos = null;
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    fos = fos2;
                    callback.invoke(e.getMessage());
                    if (fos != null) {
                        try {
                            fos.close();
                            fos = null;
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    fos = fos2;
                    callback.invoke(e.getMessage());
                    if (fos != null) {
                        try {
                            fos.close();
                            fos = null;
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fos = fos2;
                    if (fos != null) {
                        try {
                            fos.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
        } catch (IOException e8) {
            e = e8;
        }
    }
}
