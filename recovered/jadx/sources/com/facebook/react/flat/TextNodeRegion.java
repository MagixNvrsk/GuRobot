package com.facebook.react.flat;

import android.text.Layout;
import android.text.Spanned;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class TextNodeRegion extends NodeRegion {

    @Nullable
    private Layout mLayout;

    TextNodeRegion(float left, float top, float right, float bottom, int tag, boolean isVirtual, @Nullable Layout layout) {
        super(left, top, right, bottom, tag, isVirtual);
        this.mLayout = layout;
    }

    public void setLayout(Layout layout) {
        this.mLayout = layout;
    }

    @Nullable
    Layout getLayout() {
        return this.mLayout;
    }

    @Override // com.facebook.react.flat.NodeRegion
    int getReactTag(float touchX, float touchY) {
        int y;
        if (this.mLayout != null) {
            CharSequence text = this.mLayout.getText();
            if ((text instanceof Spanned) && (y = Math.round(touchY - getTop())) >= this.mLayout.getLineTop(0) && y < this.mLayout.getLineBottom(this.mLayout.getLineCount() - 1)) {
                float x = Math.round(touchX - getLeft());
                int line = this.mLayout.getLineForVertical(y);
                if (this.mLayout.getLineLeft(line) <= x && x <= this.mLayout.getLineRight(line)) {
                    int off = this.mLayout.getOffsetForHorizontal(line, x);
                    Spanned spanned = (Spanned) text;
                    RCTRawText[] link = (RCTRawText[]) spanned.getSpans(off, off, RCTRawText.class);
                    if (link.length != 0) {
                        return link[0].getReactTag();
                    }
                }
            }
        }
        return super.getReactTag(touchX, touchY);
    }

    @Override // com.facebook.react.flat.NodeRegion
    boolean matchesTag(int tag) {
        if (super.matchesTag(tag)) {
            return true;
        }
        if (this.mLayout != null) {
            CharSequence text = this.mLayout.getText();
            if (text instanceof Spanned) {
                Spanned spannedText = (Spanned) text;
                RCTRawText[] spans = (RCTRawText[]) spannedText.getSpans(0, text.length(), RCTRawText.class);
                for (RCTRawText span : spans) {
                    if (span.getReactTag() == tag) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
