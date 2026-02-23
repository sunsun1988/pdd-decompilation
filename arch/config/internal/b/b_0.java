package com.xunmeng.pinduoduo.arch.config.internal.b;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b_0 extends a implements h_0.a_0 {
    public static final Parcelable.Creator<b_0> CREATOR = new Parcelable.Creator<b_0>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.b_0.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b_0 createFromParcel(Parcel parcel) {
            return new b_0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b_0[] newArray(int i) {
            return new b_0[i];
        }
    };
    private List<String> d;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    /* renamed from: b */
    public void a(e eVar) {
        if (eVar != null && !this.d.isEmpty()) {
            Iterator V = l.V(this.d);
            while (V.hasNext()) {
                Iterator V2 = l.V(eVar.j((String) V.next()));
                while (V2.hasNext()) {
                    final Pair pair = (Pair) V2.next();
                    c(p.g((Boolean) pair.first), new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.b_0.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ((com.xunmeng.pinduoduo.arch.config.a) pair.second).b();
                        }
                    }, "RemoteConfig#ABKeyChangeConsumer");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(l.u(this.d));
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            parcel.writeString((String) V.next());
        }
    }

    protected b_0(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(parcel.readString());
        }
        this.d = arrayList;
    }

    public b_0(List<String> list) {
        this.d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
