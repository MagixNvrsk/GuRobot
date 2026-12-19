package com.facebook.react.views.checkbox;

import android.content.Context;
import android.widget.CheckBox;

/* JADX INFO: loaded from: classes.dex */
class ReactCheckBox extends CheckBox {
    private boolean mAllowChange;

    public ReactCheckBox(Context context) {
        super(context);
        this.mAllowChange = true;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        if (this.mAllowChange) {
            this.mAllowChange = false;
            super.setChecked(checked);
        }
    }

    void setOn(boolean on) {
        if (isChecked() != on) {
            super.setChecked(on);
        }
        this.mAllowChange = true;
    }
}
