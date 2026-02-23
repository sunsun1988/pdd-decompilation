package com.xunmeng.pinduoduo.dynamic_so;

import com.xunmeng.pinduoduo.dynamic_so.w;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ab implements w.a {
    @Override // com.xunmeng.pinduoduo.dynamic_so.w.a
    public void a(List<String> list, w.b bVar, String str, boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            bVar.onReady((String) V.next());
        }
    }

    @Override // com.xunmeng.pinduoduo.dynamic_so.w.a
    public void c(List<String> list, long j) throws Throwable {
        for (String str : list) {
            aa.a(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.dynamic_so.w.a
    public void b(String str) throws Throwable {
        aa.a(str);
    }

    ab() {
    }
}
