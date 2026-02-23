package com.xunmeng.pinduoduo.pdddiinterface.network.a.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pdddiinterface.network.b;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.h;
import okhttp3.q;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements b.a<com.xunmeng.pinduoduo.pdddiinterface.network.a.a, com.xunmeng.pinduoduo.pdddiinterface.network.a.b> {
    private static volatile OkHttpClient f;
    private static volatile OkHttpClient g;
    private com.xunmeng.pinduoduo.pdddiinterface.a.a<OkHttpClient> e;
    private final Object h = new Object();
    private final Object i = new Object();

    @Override // com.xunmeng.pinduoduo.pdddiinterface.network.b.a
    /* renamed from: c */
    public com.xunmeng.pinduoduo.pdddiinterface.network.b<com.xunmeng.pinduoduo.pdddiinterface.network.a.b> b(com.xunmeng.pinduoduo.pdddiinterface.network.a.a aVar, Map<String, List<String>> map, q qVar, Map<String, String> map2) {
        if (f == null) {
            synchronized (this.h) {
                if (f == null) {
                    h.a aVar2 = new h.a();
                    for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Iterator V = l.V(entry.getValue());
                        while (V.hasNext()) {
                            aVar2.e(key, (String) V.next());
                        }
                    }
                    if (qVar == null) {
                        qVar = q.i;
                    }
                    f = this.e.b().aS().ac(aVar2.c()).aa(qVar).ao();
                }
            }
        }
        return new g(f, aVar, map2);
    }

    @Override // com.xunmeng.pinduoduo.pdddiinterface.network.b.a
    /* renamed from: d */
    public com.xunmeng.pinduoduo.pdddiinterface.network.b<com.xunmeng.pinduoduo.pdddiinterface.network.a.b> a(com.xunmeng.pinduoduo.pdddiinterface.network.a.a aVar, q qVar, Map<String, String> map) {
        if (g == null) {
            synchronized (this.i) {
                if (g == null) {
                    if (qVar == null) {
                        qVar = q.i;
                    }
                    g = this.e.b().aS().aa(qVar).ao();
                }
            }
        }
        return new g(g, aVar, map);
    }

    public b(com.xunmeng.pinduoduo.pdddiinterface.a.a<OkHttpClient> aVar) {
        this.e = aVar;
    }
}
