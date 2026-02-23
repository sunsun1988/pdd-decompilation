package com.xunmeng.pinduoduo.mall.combiner_order;

import android.arch.lifecycle.MutableLiveData;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.mall.combiner_order.x;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    private final Map<com.xunmeng.pinduoduo.mall.entity.p, Map<String, Map<Long, MallGoods.c>>> p = new HashMap();
    private final boolean q = com.xunmeng.pinduoduo.mall.c.s.bF();

    private Map<Long, MallGoods.c> r(com.xunmeng.pinduoduo.mall.entity.p pVar, String str) {
        if (pVar == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, pVar);
        if (this.q) {
            if (map == null) {
                map = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, pVar, map);
            }
            if (((Map) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str)) == null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, new HashMap());
            }
        } else if (map == null) {
            return null;
        }
        return (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
    }

    private MallGoods.c s(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, String str2) {
        Map<Long, MallGoods.c> r;
        if (pVar == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (r = r(pVar, str)) == null) {
            return null;
        }
        return (MallGoods.c) com.xunmeng.pinduoduo.aop_defensor.l.h(r, Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.f(str2, 0L)));
    }

    public <T extends com.xunmeng.pinduoduo.mall.i.a> void a(List<T> list, com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (pVar != null) {
            Map c = com.xunmeng.pinduoduo.mall.p.a.a(list).d(h.f17484a).b(i.f17485a).c();
            Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, pVar);
            if (map == null) {
                map = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, pVar, map);
            }
            map.putAll(c);
        }
    }

    public void k(com.xunmeng.pinduoduo.mall.entity.p pVar, x xVar, com.xunmeng.pinduoduo.mall.i.a aVar, String str, String str2, long j) {
        if (pVar != null && xVar != null) {
            if (aVar != null) {
                if (!TextUtils.isEmpty(str)) {
                    f(pVar, aVar.mall_id, str, 0L);
                }
                if (!TextUtils.isEmpty(str2)) {
                    f(pVar, aVar.mall_id, str2, j);
                }
            }
            for (Long l : com.xunmeng.pinduoduo.mall.p.a.a(xVar.a()).e(l.f17488a).c().keySet()) {
                i(pVar, Long.toString(com.xunmeng.pinduoduo.aop_defensor.p.c(l)));
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(xVar.a());
            while (V.hasNext()) {
                x.a aVar2 = (x.a) V.next();
                if (aVar2 != null && aVar2.f17504a > 0 && aVar2.b > 0) {
                    f(pVar, Long.toString(aVar2.f17504a), Long.toString(aVar2.b), aVar2.c);
                }
            }
        }
    }

    public void b(MutableLiveData<Map<com.xunmeng.pinduoduo.mall.entity.p, List<z>>> mutableLiveData) {
        Map<com.xunmeng.pinduoduo.mall.entity.p, List<z>> value = mutableLiveData.getValue();
        if (value != null) {
            for (Map.Entry<com.xunmeng.pinduoduo.mall.entity.p, List<z>> entry : value.entrySet()) {
                List<z> value2 = entry.getValue();
                com.xunmeng.pinduoduo.mall.entity.p key = entry.getKey();
                if (key != null && value2 != null) {
                    for (Map.Entry entry2 : com.xunmeng.pinduoduo.mall.p.a.a(value2).e(j.f17486a).c().entrySet()) {
                        if (entry2 != null) {
                            String str = (String) entry2.getKey();
                            i(key, str);
                            for (z zVar : (Set) entry2.getValue()) {
                                f(key, str, zVar.b().getSku_id(), zVar.c());
                            }
                        }
                    }
                }
            }
        }
    }

    public void c(MutableLiveData<Map<com.xunmeng.pinduoduo.mall.entity.p, List<z>>> mutableLiveData, com.xunmeng.pinduoduo.mall.entity.p pVar) {
        List list;
        Map<com.xunmeng.pinduoduo.mall.entity.p, List<z>> value = mutableLiveData.getValue();
        if (value != null && pVar != null && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(value, pVar)) != null) {
            for (Map.Entry entry : com.xunmeng.pinduoduo.mall.p.a.a(list).e(k.f17487a).c().entrySet()) {
                if (entry != null) {
                    String str = (String) entry.getKey();
                    i(pVar, str);
                    for (z zVar : (Set) entry.getValue()) {
                        f(pVar, str, zVar.b().getSku_id(), zVar.c());
                    }
                }
            }
        }
    }

    public Long d(com.xunmeng.pinduoduo.mall.entity.p pVar, String str) {
        Map<Long, MallGoods.c> r = r(pVar, str);
        if (r != null && !r.isEmpty()) {
            ArrayList arrayList = new ArrayList(r.values());
            Collections.sort(arrayList, new Comparator<MallGoods.c>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.g.1
                @Override // java.util.Comparator
                /* renamed from: b */
                public int compare(MallGoods.c cVar, MallGoods.c cVar2) {
                    return (int) (cVar2.c - cVar.c);
                }
            });
            MallGoods.c cVar = (MallGoods.c) com.xunmeng.pinduoduo.mall.c.r.a(arrayList, 0);
            if (cVar != null) {
                return Long.valueOf(cVar.f17554a);
            }
            return null;
        }
        return null;
    }

    public long e(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, long j) {
        Map<Long, MallGoods.c> r = r(pVar, str);
        if (r == null) {
            return j;
        }
        long j2 = 0;
        for (Map.Entry<Long, MallGoods.c> entry : r.entrySet()) {
            if (entry != null && entry.getValue() != null) {
                j2 += entry.getValue().b;
            }
        }
        return j2;
    }

    public void f(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, String str2, long j) {
        Map<Long, MallGoods.c> r = r(pVar, str);
        if (r == null) {
            return;
        }
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(str2);
        if (j == 0) {
            r.remove(Long.valueOf(b));
            return;
        }
        MallGoods.c cVar = (MallGoods.c) com.xunmeng.pinduoduo.aop_defensor.l.h(r, Long.valueOf(b));
        if (cVar == null) {
            MallGoods.c cVar2 = new MallGoods.c();
            cVar2.f17554a = b;
            cVar2.b = j;
            cVar2.c = System.currentTimeMillis() / 1000;
            com.xunmeng.pinduoduo.aop_defensor.l.I(r, Long.valueOf(b), cVar2);
            return;
        }
        cVar.b = j;
        cVar.c = System.currentTimeMillis() / 1000;
    }

    public void g(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, List<Long> list) {
        Map<Long, MallGoods.c> r;
        if (r(pVar, str) != null && list != null && (r = r(pVar, str)) != null) {
            ArrayList arrayList = new ArrayList(r.keySet());
            arrayList.removeAll(list);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                Long l = (Long) V.next();
                if (l != null) {
                    r.remove(l);
                }
            }
        }
    }

    public long h(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, String str2) {
        MallGoods.c s = s(pVar, str, str2);
        if (s == null) {
            return 0L;
        }
        return s.b;
    }

    public void i(com.xunmeng.pinduoduo.mall.entity.p pVar, String str) {
        Map<Long, MallGoods.c> r;
        if (!TextUtils.isEmpty(str) && (r = r(pVar, str)) != null) {
            r.clear();
        }
    }

    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (com.xunmeng.pinduoduo.mall.entity.p pVar : this.p.keySet()) {
            i(pVar, str);
        }
    }
}
