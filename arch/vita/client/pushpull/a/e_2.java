package com.xunmeng.pinduoduo.arch.vita.client.pushpull.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e_2 implements Parcelable {
    public static final Parcelable.Creator<e_2> CREATOR = new Parcelable.Creator<e_2>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.e_2.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e_2 createFromParcel(Parcel parcel) {
            return new e_2(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e_2[] newArray(int i) {
            return new e_2[i];
        }
    };
    private List<UpdateComp> b;
    private com.xunmeng.pinduoduo.arch.vita.client.c c;

    public com.xunmeng.pinduoduo.arch.vita.client.c a() {
        if (this.c == null) {
            com.xunmeng.pinduoduo.arch.vita.client.c cVar = new com.xunmeng.pinduoduo.arch.vita.client.c();
            this.c = cVar;
            cVar.a(this.b);
        }
        return this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.b);
    }

    protected e_2(Parcel parcel) {
        this.b = new ArrayList();
        this.b = parcel.createTypedArrayList(UpdateComp.CREATOR);
    }

    public e_2(com.xunmeng.pinduoduo.arch.vita.client.c cVar) {
        this.b = new ArrayList();
        this.c = cVar;
        this.b = cVar.b();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
