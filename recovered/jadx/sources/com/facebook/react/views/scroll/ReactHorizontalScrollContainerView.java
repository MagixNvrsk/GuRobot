package com.facebook.react.views.scroll;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import com.facebook.react.modules.i18nmanager.I18nUtil;

/* JADX INFO: loaded from: classes.dex */
public class ReactHorizontalScrollContainerView extends ViewGroup {
    private int mLayoutDirection;

    public ReactHorizontalScrollContainerView(Context context) {
        super(context);
        this.mLayoutDirection = I18nUtil.getInstance().isRTL(context) ? 1 : 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (this.mLayoutDirection == 1) {
            int width = right - left;
            int newRight = 0 + width;
            setLeft(0);
            setRight(newRight);
            int offsetX = computeHorizontalScrollRange() - getScrollX();
            HorizontalScrollView parent = (HorizontalScrollView) getParent();
            parent.scrollTo(offsetX, parent.getScrollY());
        }
    }
}
