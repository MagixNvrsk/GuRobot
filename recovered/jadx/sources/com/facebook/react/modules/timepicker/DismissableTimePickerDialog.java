package com.facebook.react.modules.timepicker;

import android.app.TimePickerDialog;
import android.content.Context;
import android.os.Build;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class DismissableTimePickerDialog extends TimePickerDialog {
    public DismissableTimePickerDialog(Context context, @Nullable TimePickerDialog.OnTimeSetListener callback, int hourOfDay, int minute, boolean is24HourView) {
        super(context, callback, hourOfDay, minute, is24HourView);
    }

    public DismissableTimePickerDialog(Context context, int theme, @Nullable TimePickerDialog.OnTimeSetListener callback, int hourOfDay, int minute, boolean is24HourView) {
        super(context, theme, callback, hourOfDay, minute, is24HourView);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        if (Build.VERSION.SDK_INT > 19) {
            super.onStop();
        }
    }
}
