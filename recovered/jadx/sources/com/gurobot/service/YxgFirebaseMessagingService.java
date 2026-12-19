package com.gurobot.service;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.gurobot.C0949R;
import com.gurobot.MainActivity;
import com.gurobot.MainApplication;
import com.gurobot.YxgPushMessageType;
import com.gurobot.tool.SpUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class YxgFirebaseMessagingService extends FirebaseMessagingService {
    public static final String TAG = "CYAN";

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        String uuid;
        super.onMessageReceived(remoteMessage);
        Map<String, String> dataMap = remoteMessage.getData();
        String type = dataMap.get("type");
        Log.d(TAG, "onMessageReceived type:" + type);
        if (remoteMessage.getNotification() != null) {
            Log.d(TAG, "来自Google FireBase Message");
            boolean isLogin = SpUtils.getBoolean("login_status", false);
            if (YxgPushMessageType.VOICE.type == Integer.parseInt(type)) {
                if (!MainApplication.isAppRunningFront() && (uuid = SpUtils.getString("device_uuid", "")) != null && uuid.length() > 0) {
                    sendNotification(remoteMessage.getNotification().getBody());
                    return;
                }
                return;
            }
            if (YxgPushMessageType.INVITE.type == Integer.parseInt(type) && isLogin) {
                if (MainApplication.isAppRunningFront()) {
                    String uuid2 = dataMap.get("uuid");
                    String fromUserId = dataMap.get("from_user_id");
                    String fromNickName = dataMap.get("from_nick_name");
                    Intent intent = new Intent(LocalReceiver.ACTION);
                    intent.putExtra("uuid", uuid2);
                    intent.putExtra("from_user_id", Integer.parseInt(fromUserId));
                    intent.putExtra("from_nick_name", fromNickName);
                    LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
                    return;
                }
                sendNotification(remoteMessage.getNotification().getBody());
            }
        }
    }

    private void sendNotification(String messageBody) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, 1073741824);
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(2);
        NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this).setSmallIcon(C0949R.mipmap.icon).setContentTitle("Voice Message").setContentText(messageBody).setAutoCancel(true).setSound(defaultSoundUri).setContentIntent(pendingIntent);
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        notificationManager.notify(0, notificationBuilder.build());
    }
}
