package com.facebook.react.uimanager;

import com.facebook.yoga.YogaConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Spacing {
    public static final int ALL = 8;
    public static final int BOTTOM = 3;
    public static final int END = 5;
    public static final int HORIZONTAL = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 2;
    public static final int START = 4;
    public static final int TOP = 1;
    public static final int VERTICAL = 7;
    private static final int[] sFlagsMap = {1, 2, 4, 8, 16, 32, 64, 128, 256};
    private final float mDefaultValue;
    private boolean mHasAliasesSet;
    private final float[] mSpacing;
    private int mValueFlags;

    public Spacing() {
        this(0.0f);
    }

    public Spacing(float defaultValue) {
        this.mValueFlags = 0;
        this.mDefaultValue = defaultValue;
        this.mSpacing = newFullSpacingArray();
    }

    public Spacing(Spacing original) {
        this.mValueFlags = 0;
        this.mDefaultValue = original.mDefaultValue;
        this.mSpacing = Arrays.copyOf(original.mSpacing, original.mSpacing.length);
        this.mValueFlags = original.mValueFlags;
        this.mHasAliasesSet = original.mHasAliasesSet;
    }

    public boolean set(int spacingType, float value) {
        if (FloatUtil.floatsEqual(this.mSpacing[spacingType], value)) {
            return false;
        }
        this.mSpacing[spacingType] = value;
        if (YogaConstants.isUndefined(value)) {
            this.mValueFlags &= sFlagsMap[spacingType] ^ (-1);
        } else {
            this.mValueFlags |= sFlagsMap[spacingType];
        }
        this.mHasAliasesSet = ((this.mValueFlags & sFlagsMap[8]) == 0 && (this.mValueFlags & sFlagsMap[7]) == 0 && (this.mValueFlags & sFlagsMap[6]) == 0) ? false : true;
        return true;
    }

    public float get(int spacingType) {
        float defaultValue = (spacingType == 4 || spacingType == 5) ? 1.0E21f : this.mDefaultValue;
        if (this.mValueFlags != 0) {
            if ((this.mValueFlags & sFlagsMap[spacingType]) != 0) {
                return this.mSpacing[spacingType];
            }
            if (this.mHasAliasesSet) {
                int secondType = (spacingType == 1 || spacingType == 3) ? 7 : 6;
                if ((this.mValueFlags & sFlagsMap[secondType]) != 0) {
                    return this.mSpacing[secondType];
                }
                if ((this.mValueFlags & sFlagsMap[8]) != 0) {
                    return this.mSpacing[8];
                }
                return defaultValue;
            }
            return defaultValue;
        }
        return defaultValue;
    }

    public float getRaw(int spacingType) {
        return this.mSpacing[spacingType];
    }

    public void reset() {
        Arrays.fill(this.mSpacing, 1.0E21f);
        this.mHasAliasesSet = false;
        this.mValueFlags = 0;
    }

    float getWithFallback(int spacingType, int fallbackType) {
        return (this.mValueFlags & sFlagsMap[spacingType]) != 0 ? this.mSpacing[spacingType] : get(fallbackType);
    }

    private static float[] newFullSpacingArray() {
        return new float[]{1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f, 1.0E21f};
    }
}
