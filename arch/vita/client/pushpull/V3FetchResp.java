package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class V3FetchResp implements Serializable {
    public static com.android.efix.a efixTag;
    @SerializedName("latest")
    private List<V3RemoteComponentInfo> latest = new ArrayList();

    public boolean equals(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 4259);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return j$$ExternalSynthetic0.m0(this.latest, ((V3FetchResp) obj).latest);
    }

    public int hashCode() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4261);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return Arrays.hashCode(new Object[]{this.latest});
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4262);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "V3FetchResp{latest=" + this.latest + '}';
    }

    public void setLatest(List<V3RemoteComponentInfo> list) {
        this.latest = list;
    }

    public List<V3RemoteComponentInfo> getLatest() {
        return this.latest;
    }
}
