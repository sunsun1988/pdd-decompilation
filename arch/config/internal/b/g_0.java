package com.xunmeng.pinduoduo.arch.config.internal.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.d;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g_0 implements h_0.a_0 {
    public static final Parcelable.Creator<g_0> CREATOR = new Parcelable.Creator<g_0>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.g_0.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public g_0 createFromParcel(Parcel parcel) {
            return new g_0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public g_0[] newArray(int i) {
            return new g_0[i];
        }
    };
    private final Map<String, String> c;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(l.M(this.c));
        for (Map.Entry<String, String> entry : this.c.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    protected g_0(Parcel parcel) {
        int readInt = parcel.readInt();
        HashMap hashMap = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            l.I(hashMap, parcel.readString(), parcel.readString());
        }
        this.c = hashMap;
    }

    public g_0(Map<String, String> map) {
        this.c = map;
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    /* renamed from: b */
    public void a(e eVar) {
        Iterator V = l.V(eVar.o());
        while (V.hasNext()) {
            d dVar = (d) V.next();
            if (dVar != null) {
                dVar.b((String) l.h(this.c, "key_check_update"), (String) l.h(this.c, "key_update_result"));
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
