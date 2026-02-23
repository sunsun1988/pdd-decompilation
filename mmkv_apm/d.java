package com.xunmeng.pinduoduo.mmkv_apm;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements com.xunmeng.pinduoduo.mmkv.e {
    public static final d c = new d();
    private static final Map<com.xunmeng.pinduoduo.mmkv.h, Boolean> i = new ConcurrentHashMap();
    private final List<com.xunmeng.pinduoduo.mmkv.e> h = Collections.synchronizedList(new ArrayList());

    private synchronized void j(com.xunmeng.pinduoduo.mmkv.h hVar) {
        Iterator V = l.V(this.h);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.mmkv.e) V.next()).a(hVar);
        }
    }

    private synchronized void k(com.xunmeng.pinduoduo.mmkv.h hVar) {
        Iterator V = l.V(this.h);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.mmkv.e) V.next()).b(hVar);
        }
    }

    public synchronized void e(com.xunmeng.pinduoduo.mmkv.e eVar) {
        this.h.add(eVar);
    }

    public synchronized void f(com.xunmeng.pinduoduo.mmkv.e eVar) {
        this.h.remove(eVar);
    }

    private static void l(com.xunmeng.pinduoduo.mmkv.h hVar) {
        l.I(i, hVar, Boolean.TRUE);
    }

    private d() {
    }

    @Override // com.xunmeng.pinduoduo.mmkv.e
    public void b(com.xunmeng.pinduoduo.mmkv.h hVar) {
        k(hVar);
        l(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.xunmeng.pinduoduo.mmkv.h g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (Map.Entry<com.xunmeng.pinduoduo.mmkv.h, Boolean> entry : i.entrySet()) {
            com.xunmeng.pinduoduo.mmkv.h key = entry.getKey();
            if (l.R(str, key.c())) {
                return key;
            }
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.mmkv.e d() {
        return c;
    }

    @Override // com.xunmeng.pinduoduo.mmkv.e
    public void a(com.xunmeng.pinduoduo.mmkv.h hVar) {
        j(hVar);
    }
}
