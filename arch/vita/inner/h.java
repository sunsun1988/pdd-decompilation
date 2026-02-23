package com.xunmeng.pinduoduo.arch.vita.inner;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private final Set<String> d = new HashSet();
    private final Map<String, List<a>> e = new HashMap();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b(String str) {
        this.d.add(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c() {
        this.d.clear();
        for (Map.Entry<String, List<a>> entry : this.e.entrySet()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(entry.getValue());
            while (V.hasNext()) {
                ((a) V.next()).a();
            }
        }
        this.e.clear();
    }

    public Set<String> a() {
        return this.d;
    }
}
