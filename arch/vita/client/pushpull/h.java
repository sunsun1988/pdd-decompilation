package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    private List<String> h;
    private Map<String, V3RespCompInfo> i;
    private long j;
    private long k;

    public List<V3RespCompInfo> b() {
        ArrayList arrayList = new ArrayList();
        for (V3RespCompInfo v3RespCompInfo : this.i.values()) {
            if (v3RespCompInfo.autoUpgrade) {
                arrayList.add(v3RespCompInfo);
            }
        }
        return arrayList;
    }

    public List<V3RespCompInfo> c(List<UpdateComp> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UpdateComp updateComp = (UpdateComp) V.next();
            V3RespCompInfo v3RespCompInfo = (V3RespCompInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.i, updateComp.name);
            if (v3RespCompInfo == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072u0\u0005\u0007%s", "0", updateComp.name);
            } else if (v3RespCompInfo.isValid()) {
                arrayList.add(v3RespCompInfo);
            }
        }
        return arrayList;
    }

    public List<V3RespCompInfo> d() {
        return new ArrayList(this.i.values());
    }

    public h(List<String> list, Map<String, V3RespCompInfo> map, long j, long j2) {
        this.h = new ArrayList(list);
        this.i = new HashMap(map);
        this.j = j;
        this.k = j2;
    }

    public List<String> a() {
        return this.h;
    }

    public long e() {
        return this.j;
    }

    public long f() {
        return this.k;
    }

    public Map<String, V3RespCompInfo> g() {
        return this.i;
    }
}
