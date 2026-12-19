package com.facebook.react.views.textinput;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class ReactEditTextInputConnectionWrapper extends InputConnectionWrapper {
    public static final String BACKSPACE_KEY_VALUE = "Backspace";
    public static final String ENTER_KEY_VALUE = "Enter";
    public static final String NEWLINE_RAW_VALUE = "\n";
    private ReactEditText mEditText;
    private EventDispatcher mEventDispatcher;
    private boolean mIsBatchEdit;

    @Nullable
    private String mKey;

    public ReactEditTextInputConnectionWrapper(InputConnection target, ReactContext reactContext, ReactEditText editText) {
        super(target, false);
        this.mKey = null;
        this.mEventDispatcher = ((UIManagerModule) reactContext.getNativeModule(UIManagerModule.class)).getEventDispatcher();
        this.mEditText = editText;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        this.mIsBatchEdit = true;
        return super.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        this.mIsBatchEdit = false;
        if (this.mKey != null) {
            dispatchKeyEvent(this.mKey);
            this.mKey = null;
        }
        return super.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence text, int newCursorPosition) {
        String key;
        int previousSelectionStart = this.mEditText.getSelectionStart();
        int previousSelectionEnd = this.mEditText.getSelectionEnd();
        boolean consumed = super.setComposingText(text, newCursorPosition);
        int currentSelectionStart = this.mEditText.getSelectionStart();
        boolean noPreviousSelection = previousSelectionStart == previousSelectionEnd;
        boolean cursorDidNotMove = currentSelectionStart == previousSelectionStart;
        boolean cursorMovedBackwardsOrAtBeginningOfInput = currentSelectionStart < previousSelectionStart || currentSelectionStart <= 0;
        if (cursorMovedBackwardsOrAtBeginningOfInput || (!noPreviousSelection && cursorDidNotMove)) {
            key = BACKSPACE_KEY_VALUE;
        } else {
            key = String.valueOf(this.mEditText.getText().charAt(currentSelectionStart - 1));
        }
        dispatchKeyEventOrEnqueue(key);
        return consumed;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence text, int newCursorPosition) {
        String key = text.toString();
        if (key.length() <= 1) {
            if (key.equals("")) {
                key = BACKSPACE_KEY_VALUE;
            }
            dispatchKeyEventOrEnqueue(key);
        }
        return super.commitText(text, newCursorPosition);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int beforeLength, int afterLength) {
        dispatchKeyEvent(BACKSPACE_KEY_VALUE);
        return super.deleteSurroundingText(beforeLength, afterLength);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent event) {
        if (event.getAction() == 0) {
            if (event.getKeyCode() == 67) {
                dispatchKeyEvent(BACKSPACE_KEY_VALUE);
            } else if (event.getKeyCode() == 66) {
                dispatchKeyEvent(ENTER_KEY_VALUE);
            }
        }
        return super.sendKeyEvent(event);
    }

    private void dispatchKeyEventOrEnqueue(String key) {
        if (this.mIsBatchEdit) {
            this.mKey = key;
        } else {
            dispatchKeyEvent(key);
        }
    }

    private void dispatchKeyEvent(String key) {
        if (key.equals(NEWLINE_RAW_VALUE)) {
            key = ENTER_KEY_VALUE;
        }
        this.mEventDispatcher.dispatchEvent(new ReactTextInputKeyPressEvent(this.mEditText.getId(), key));
    }
}
