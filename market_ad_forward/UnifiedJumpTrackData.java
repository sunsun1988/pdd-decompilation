package com.xunmeng.pinduoduo.market_ad_forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UnifiedJumpTrackData implements Parcelable {
    public static final Parcelable.Creator<UnifiedJumpTrackData> CREATOR = new Parcelable.Creator<UnifiedJumpTrackData>() { // from class: com.xunmeng.pinduoduo.market_ad_forward.UnifiedJumpTrackData.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public UnifiedJumpTrackData createFromParcel(Parcel parcel) {
            return new UnifiedJumpTrackData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public UnifiedJumpTrackData[] newArray(int i) {
            return new UnifiedJumpTrackData[i];
        }
    };
    private long f;
    private String g;
    private String h;

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xunmeng.pinduoduo.market_ad_forward.UnifiedJumpTrackData e(android.content.Intent r4) {
        /*
            java.lang.String r0 = "0"
            java.lang.String r1 = "MAF.UnifiedJump"
            if (r4 == 0) goto L2e
            java.lang.String r2 = "unifiedJumpData"
            boolean r3 = r4.hasExtra(r2)
            if (r3 == 0) goto L2e
            android.os.Parcelable r4 = r4.getParcelableExtra(r2)     // Catch: java.lang.Exception -> L15
            com.xunmeng.pinduoduo.market_ad_forward.UnifiedJumpTrackData r4 = (com.xunmeng.pinduoduo.market_ad_forward.UnifiedJumpTrackData) r4     // Catch: java.lang.Exception -> L15
            goto L2f
        L15:
            r4 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getParcelableExtra error"
            r2.append(r3)
            java.lang.String r4 = com.xunmeng.pinduoduo.aop_defensor.l.s(r4)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            com.xunmeng.core.log.Logger.logE(r1, r4, r0)
        L2e:
            r4 = 0
        L2f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "get from intent: "
            r2.append(r3)
            if (r4 != 0) goto L3e
            java.lang.String r3 = "null"
            goto L42
        L3e:
            java.lang.String r3 = r4.toString()
        L42:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.xunmeng.core.log.Logger.logI(r1, r2, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.market_ad_forward.UnifiedJumpTrackData.e(android.content.Intent):com.xunmeng.pinduoduo.market_ad_forward.UnifiedJumpTrackData");
    }

    public String toString() {
        return "UnifiedJumpTrackData{lastTime=" + this.f + ", bizType='" + this.g + "', url='" + this.h + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UnifiedJumpTrackData(long j, String str, String str2) {
        this.f = 0L;
        this.f = j;
        this.g = str;
        this.h = str2;
    }

    protected UnifiedJumpTrackData(Parcel parcel) {
        this.f = 0L;
        this.f = parcel.readLong();
        this.g = parcel.readString();
        this.h = parcel.readString();
    }

    public void d(long j) {
        this.f = j;
    }

    public long a() {
        return this.f;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
