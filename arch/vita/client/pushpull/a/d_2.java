package com.xunmeng.pinduoduo.arch.vita.client.pushpull.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.arch.vita.client.FetchResp;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d_2 implements Parcelable {
    public static final Parcelable.Creator<d_2> CREATOR = new Parcelable.Creator<d_2>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.d_2.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public d_2 createFromParcel(Parcel parcel) {
            return new d_2(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public d_2[] newArray(int i) {
            return new d_2[i];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public List<RemoteComponentInfo> f8438a;
    public int b;
    private FetchResp d;

    public FetchResp c() {
        if (this.d == null) {
            FetchResp fetchResp = new FetchResp();
            this.d = fetchResp;
            fetchResp.setLatestComponents(this.f8438a);
        }
        return this.d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f8438a);
        parcel.writeInt(this.b);
    }

    public d_2() {
        this.f8438a = new ArrayList();
        this.b = -2;
    }

    protected d_2(Parcel parcel) {
        this.f8438a = new ArrayList();
        this.b = -2;
        this.f8438a = parcel.createTypedArrayList(RemoteComponentInfo.CREATOR);
        this.b = parcel.readInt();
    }

    public d_2(FetchResp fetchResp) {
        this.f8438a = new ArrayList();
        this.b = -2;
        this.d = fetchResp;
        this.f8438a = fetchResp.getLatestComponents();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
