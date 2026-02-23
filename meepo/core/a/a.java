package com.xunmeng.pinduoduo.meepo.core.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements l {

    /* renamed from: a  reason: collision with root package name */
    private Page f18117a;
    private Map<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.a>, com.xunmeng.pinduoduo.meepo.core.base.a> c = new HashMap();

    private List<com.xunmeng.pinduoduo.meepo.core.base.a> d(Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c> cls) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : new HashSet(com.aimi.android.hybrid.g.b.i())) {
            if ((obj instanceof com.xunmeng.pinduoduo.meepo.core.base.a) && cls.isAssignableFrom(obj.getClass())) {
                arrayList.add((com.xunmeng.pinduoduo.meepo.core.base.a) obj);
            }
        }
        for (Object obj2 : new HashSet(this.f18117a.t().i().h())) {
            if ((obj2 instanceof com.xunmeng.pinduoduo.meepo.core.base.a) && cls.isAssignableFrom(obj2.getClass())) {
                com.xunmeng.pinduoduo.meepo.core.base.a aVar = (com.xunmeng.pinduoduo.meepo.core.base.a) obj2;
                aVar.setPage(this.f18117a);
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.l
    public List<com.xunmeng.pinduoduo.meepo.core.base.a> b(Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c> cls) {
        ArrayList arrayList = new ArrayList();
        List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.a>> b = com.xunmeng.pinduoduo.meepo.core.d.a.b(this.f18117a, cls);
        if (b != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
            while (V.hasNext()) {
                Class<? extends com.xunmeng.pinduoduo.meepo.core.base.a> cls2 = (Class) V.next();
                com.xunmeng.pinduoduo.meepo.core.base.a aVar = (com.xunmeng.pinduoduo.meepo.core.base.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.c, cls2);
                if (aVar == null) {
                    try {
                        com.xunmeng.pinduoduo.meepo.core.base.a aVar2 = (com.xunmeng.pinduoduo.meepo.core.base.a) cls2.newInstance();
                        try {
                            aVar2.setPage(this.f18117a);
                            aVar2.onInitialized();
                            this.c.put(cls2, aVar2);
                            aVar = aVar2;
                        } catch (Exception e) {
                            e = e;
                            aVar = aVar2;
                            PLog.e("DefaultSubscriberManager", "create subscriber error", e);
                            arrayList.add(aVar);
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                arrayList.add(aVar);
            }
        }
        arrayList.addAll(d(cls));
        return arrayList;
    }

    public a(Page page) {
        this.f18117a = page;
    }
}
