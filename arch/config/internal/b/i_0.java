package com.xunmeng.pinduoduo.arch.config.internal.b;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.f;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i_0 extends a implements h_0.a_0 {
    public static final Parcelable.Creator<i_0> CREATOR = new Parcelable.Creator<i_0>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.i_0.2
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public i_0 createFromParcel(Parcel parcel) {
            return new i_0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public i_0[] newArray(int i) {
            return new i_0[i];
        }
    };
    private List<String> d;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    /* renamed from: b */
    public void a(e eVar) {
        if (eVar != null && !this.d.isEmpty()) {
            Iterator V = l.V(this.d);
            while (V.hasNext()) {
                Iterator V2 = l.V(eVar.g((String) V.next()));
                while (V2.hasNext()) {
                    final Pair pair = (Pair) V2.next();
                    c(p.g((Boolean) pair.first), new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.i_0.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ((f) pair.second).b();
                        }
                    }, "RemoteConfig#ExpAbKeyChangeConsumer");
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

    protected i_0(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(parcel.readString());
        }
        this.d = arrayList;
    }

    public i_0(List<String> list) {
        this.d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
