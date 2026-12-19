package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new zzc();

    /* JADX INFO: renamed from: bI */
    Bundle f983bI;
    private Notification baR;
    final int mVersionCode;
    private Map<String, String> zzctd;

    public static class Builder {

        /* JADX INFO: renamed from: bI */
        private final Bundle f984bI = new Bundle();
        private final Map<String, String> zzctd = new ArrayMap();

        public Builder(String str) {
            if (TextUtils.isEmpty(str)) {
                String strValueOf = String.valueOf(str);
                throw new IllegalArgumentException(strValueOf.length() != 0 ? "Invalid to: ".concat(strValueOf) : new String("Invalid to: "));
            }
            this.f984bI.putString("google.to", str);
        }

        public Builder addData(String str, String str2) {
            this.zzctd.put(str, str2);
            return this;
        }

        public RemoteMessage build() {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : this.zzctd.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            bundle.putAll(this.f984bI);
            String token = FirebaseInstanceId.getInstance().getToken();
            if (token != null) {
                this.f984bI.putString("from", token);
            } else {
                this.f984bI.remove("from");
            }
            return new RemoteMessage(bundle);
        }

        public Builder clearData() {
            this.zzctd.clear();
            return this;
        }

        public Builder setCollapseKey(String str) {
            this.f984bI.putString("collapse_key", str);
            return this;
        }

        public Builder setData(Map<String, String> map) {
            this.zzctd.clear();
            this.zzctd.putAll(map);
            return this;
        }

        public Builder setMessageId(String str) {
            this.f984bI.putString("google.message_id", str);
            return this;
        }

        public Builder setMessageType(String str) {
            this.f984bI.putString("message_type", str);
            return this;
        }

        public Builder setTtl(int i) {
            this.f984bI.putString("google.ttl", String.valueOf(i));
            return this;
        }
    }

    public static class Notification {

        /* JADX INFO: renamed from: DZ */
        private final String f985DZ;

        /* JADX INFO: renamed from: JE */
        private final String f986JE;
        private final String baS;
        private final String[] baT;
        private final String baU;
        private final String[] baV;
        private final String baW;
        private final String baX;
        private final String baY;
        private final String mTag;
        private final String zzbfi;

        private Notification(Bundle bundle) {
            this.f985DZ = zza.zzf(bundle, "gcm.n.title");
            this.baS = zza.zzh(bundle, "gcm.n.title");
            this.baT = zzj(bundle, "gcm.n.title");
            this.zzbfi = zza.zzf(bundle, "gcm.n.body");
            this.baU = zza.zzh(bundle, "gcm.n.body");
            this.baV = zzj(bundle, "gcm.n.body");
            this.baW = zza.zzf(bundle, "gcm.n.icon");
            this.baX = zza.zzat(bundle);
            this.mTag = zza.zzf(bundle, "gcm.n.tag");
            this.f986JE = zza.zzf(bundle, "gcm.n.color");
            this.baY = zza.zzf(bundle, "gcm.n.click_action");
        }

        private String[] zzj(Bundle bundle, String str) {
            Object[] objArrZzi = zza.zzi(bundle, str);
            if (objArrZzi == null) {
                return null;
            }
            String[] strArr = new String[objArrZzi.length];
            for (int i = 0; i < objArrZzi.length; i++) {
                strArr[i] = String.valueOf(objArrZzi[i]);
            }
            return strArr;
        }

        public String getBody() {
            return this.zzbfi;
        }

        public String[] getBodyLocalizationArgs() {
            return this.baV;
        }

        public String getBodyLocalizationKey() {
            return this.baU;
        }

        public String getClickAction() {
            return this.baY;
        }

        public String getColor() {
            return this.f986JE;
        }

        public String getIcon() {
            return this.baW;
        }

        public String getSound() {
            return this.baX;
        }

        public String getTag() {
            return this.mTag;
        }

        public String getTitle() {
            return this.f985DZ;
        }

        public String[] getTitleLocalizationArgs() {
            return this.baT;
        }

        public String getTitleLocalizationKey() {
            return this.baS;
        }
    }

    RemoteMessage(int i, Bundle bundle) {
        this.mVersionCode = i;
        this.f983bI = bundle;
    }

    RemoteMessage(Bundle bundle) {
        this(1, bundle);
    }

    public String getCollapseKey() {
        return this.f983bI.getString("collapse_key");
    }

    public Map<String, String> getData() {
        if (this.zzctd == null) {
            this.zzctd = new ArrayMap();
            for (String str : this.f983bI.keySet()) {
                Object obj = this.f983bI.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        this.zzctd.put(str, str2);
                    }
                }
            }
        }
        return this.zzctd;
    }

    public String getFrom() {
        return this.f983bI.getString("from");
    }

    public String getMessageId() {
        String string = this.f983bI.getString("google.message_id");
        return string == null ? this.f983bI.getString("message_id") : string;
    }

    public String getMessageType() {
        return this.f983bI.getString("message_type");
    }

    public Notification getNotification() {
        if (this.baR == null && zza.zzac(this.f983bI)) {
            this.baR = new Notification(this.f983bI);
        }
        return this.baR;
    }

    public long getSentTime() {
        return this.f983bI.getLong("google.sent_time");
    }

    public String getTo() {
        return this.f983bI.getString("google.to");
    }

    public int getTtl() {
        Object obj = this.f983bI.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(obj);
                Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strValueOf).length() + 13).append("Invalid TTL: ").append(strValueOf).toString());
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }

    void zzaf(Intent intent) {
        intent.putExtras(this.f983bI);
    }
}
