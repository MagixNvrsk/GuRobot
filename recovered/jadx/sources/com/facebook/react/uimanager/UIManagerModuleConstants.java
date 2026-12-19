package com.facebook.react.uimanager;

import android.widget.ImageView;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.events.TouchEventType;
import com.facebook.react.views.picker.events.PickerItemSelectEvent;
import com.facebook.react.views.webview.events.TopLoadingErrorEvent;
import com.facebook.react.views.webview.events.TopLoadingFinishEvent;
import com.facebook.react.views.webview.events.TopLoadingStartEvent;
import com.facebook.react.views.webview.events.TopMessageEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class UIManagerModuleConstants {
    public static final String ACTION_DISMISSED = "dismissed";
    public static final String ACTION_ITEM_SELECTED = "itemSelected";

    UIManagerModuleConstants() {
    }

    static Map getBubblingEventTypeConstants() {
        return MapBuilder.builder().put("topChange", MapBuilder.m105of("phasedRegistrationNames", MapBuilder.m106of("bubbled", "onChange", "captured", "onChangeCapture"))).put(PickerItemSelectEvent.EVENT_NAME, MapBuilder.m105of("phasedRegistrationNames", MapBuilder.m106of("bubbled", "onSelect", "captured", "onSelectCapture"))).put(TouchEventType.START.getJSEventName(), MapBuilder.m105of("phasedRegistrationNames", MapBuilder.m106of("bubbled", "onTouchStart", "captured", "onTouchStartCapture"))).put(TouchEventType.MOVE.getJSEventName(), MapBuilder.m105of("phasedRegistrationNames", MapBuilder.m106of("bubbled", "onTouchMove", "captured", "onTouchMoveCapture"))).put(TouchEventType.END.getJSEventName(), MapBuilder.m105of("phasedRegistrationNames", MapBuilder.m106of("bubbled", "onTouchEnd", "captured", "onTouchEndCapture"))).put(TouchEventType.CANCEL.getJSEventName(), MapBuilder.m105of("phasedRegistrationNames", MapBuilder.m106of("bubbled", "onTouchCancel", "captured", "onTouchCancelCapture"))).build();
    }

    static Map getDirectEventTypeConstants() {
        return MapBuilder.builder().put("topContentSizeChange", MapBuilder.m105of("registrationName", "onContentSizeChange")).put("topLayout", MapBuilder.m105of("registrationName", ViewProps.ON_LAYOUT)).put(TopLoadingErrorEvent.EVENT_NAME, MapBuilder.m105of("registrationName", "onLoadingError")).put(TopLoadingFinishEvent.EVENT_NAME, MapBuilder.m105of("registrationName", "onLoadingFinish")).put(TopLoadingStartEvent.EVENT_NAME, MapBuilder.m105of("registrationName", "onLoadingStart")).put("topSelectionChange", MapBuilder.m105of("registrationName", "onSelectionChange")).put(TopMessageEvent.EVENT_NAME, MapBuilder.m105of("registrationName", "onMessage")).put("topScrollBeginDrag", MapBuilder.m105of("registrationName", "onScrollBeginDrag")).put("topScrollEndDrag", MapBuilder.m105of("registrationName", "onScrollEndDrag")).put("topScroll", MapBuilder.m105of("registrationName", "onScroll")).put("topMomentumScrollBegin", MapBuilder.m105of("registrationName", "onMomentumScrollBegin")).put("topMomentumScrollEnd", MapBuilder.m105of("registrationName", "onMomentumScrollEnd")).build();
    }

    public static Map<String, Object> getConstants() {
        Map<String, Object> constants = MapBuilder.newHashMap();
        constants.put("UIView", MapBuilder.m105of("ContentMode", MapBuilder.m107of("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal()), "ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal()), "ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal()))));
        constants.put("StyleConstants", MapBuilder.m105of("PointerEventsValues", MapBuilder.m108of(ViewProps.NONE, Integer.valueOf(PointerEvents.NONE.ordinal()), "boxNone", Integer.valueOf(PointerEvents.BOX_NONE.ordinal()), "boxOnly", Integer.valueOf(PointerEvents.BOX_ONLY.ordinal()), "unspecified", Integer.valueOf(PointerEvents.AUTO.ordinal()))));
        constants.put("PopupMenu", MapBuilder.m106of(ACTION_DISMISSED, ACTION_DISMISSED, ACTION_ITEM_SELECTED, ACTION_ITEM_SELECTED));
        constants.put("AccessibilityEventTypes", MapBuilder.m106of("typeWindowStateChanged", 32, "typeViewClicked", 1));
        return constants;
    }
}
