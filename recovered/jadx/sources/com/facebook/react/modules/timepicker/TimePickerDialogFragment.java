package com.facebook.react.modules.timepicker;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.format.DateFormat;
import java.util.Calendar;
import java.util.Locale;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class TimePickerDialogFragment extends DialogFragment {

    @Nullable
    private DialogInterface.OnDismissListener mOnDismissListener;

    @Nullable
    private TimePickerDialog.OnTimeSetListener mOnTimeSetListener;

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Bundle args = getArguments();
        return createDialog(args, getActivity(), this.mOnTimeSetListener);
    }

    static Dialog createDialog(Bundle args, Context activityContext, @Nullable TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        Calendar now = Calendar.getInstance();
        int hour = now.get(11);
        int minute = now.get(12);
        boolean is24hour = DateFormat.is24HourFormat(activityContext);
        TimePickerMode mode = TimePickerMode.DEFAULT;
        if (args != null && args.getString("mode", null) != null) {
            mode = TimePickerMode.valueOf(args.getString("mode").toUpperCase(Locale.US));
        }
        if (args != null) {
            hour = args.getInt("hour", now.get(11));
            minute = args.getInt("minute", now.get(12));
            is24hour = args.getBoolean("is24Hour", DateFormat.is24HourFormat(activityContext));
        }
        if (Build.VERSION.SDK_INT >= 21) {
            if (mode == TimePickerMode.CLOCK) {
                return new DismissableTimePickerDialog(activityContext, activityContext.getResources().getIdentifier("ClockTimePickerDialog", "style", activityContext.getPackageName()), onTimeSetListener, hour, minute, is24hour);
            }
            if (mode == TimePickerMode.SPINNER) {
                return new DismissableTimePickerDialog(activityContext, activityContext.getResources().getIdentifier("SpinnerTimePickerDialog", "style", activityContext.getPackageName()), onTimeSetListener, hour, minute, is24hour);
            }
        }
        return new DismissableTimePickerDialog(activityContext, onTimeSetListener, hour, minute, is24hour);
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (this.mOnDismissListener != null) {
            this.mOnDismissListener.onDismiss(dialog);
        }
    }

    public void setOnDismissListener(@Nullable DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setOnTimeSetListener(@Nullable TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        this.mOnTimeSetListener = onTimeSetListener;
    }
}
