package com.facebook.react.uimanager;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class ViewAtIndex {
    public static Comparator<ViewAtIndex> COMPARATOR = new Comparator<ViewAtIndex>() { // from class: com.facebook.react.uimanager.ViewAtIndex.1
        @Override // java.util.Comparator
        public int compare(ViewAtIndex lhs, ViewAtIndex rhs) {
            return lhs.mIndex - rhs.mIndex;
        }
    };
    public final int mIndex;
    public final int mTag;

    public ViewAtIndex(int tag, int index) {
        this.mTag = tag;
        this.mIndex = index;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        ViewAtIndex other = (ViewAtIndex) obj;
        return this.mIndex == other.mIndex && this.mTag == other.mTag;
    }

    public String toString() {
        return "[" + this.mTag + ", " + this.mIndex + "]";
    }
}
