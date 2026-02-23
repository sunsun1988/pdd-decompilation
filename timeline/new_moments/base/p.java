package com.xunmeng.pinduoduo.timeline.new_moments.base;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {
    private final Map<Integer, Class<? extends h<?, ?>>> e = new HashMap();
    private final Map<Integer, h<?, ?>> f = new HashMap();
    private final List<h<?, ?>> g = new ArrayList();

    public <T extends ab> void a(int i, h<T, ?> hVar) {
        if (!this.f.containsKey(Integer.valueOf(i))) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, Integer.valueOf(i), hVar);
            this.g.add(hVar);
        }
    }

    public void b(int i, Class<? extends h<?, ?>> cls) {
        if (!this.e.containsKey(Integer.valueOf(i))) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, Integer.valueOf(i), cls);
        }
    }

    public void c(int i, Class<? extends h<?, ?>> cls) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, Integer.valueOf(i), cls);
    }

    public h<?, ?> d(int i) {
        h<?, ?> hVar = (h) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, Integer.valueOf(i));
        if (hVar != null) {
            return hVar;
        }
        Class cls = (Class) com.xunmeng.pinduoduo.aop_defensor.l.h(this.e, Integer.valueOf(i));
        if (cls != null) {
            try {
                h<?, ?> hVar2 = (h) cls.newInstance();
                a(i, hVar2);
                return hVar2;
            } catch (IllegalAccessException e) {
                PLog.e("ViewTypeBinderPool", "getBinderByViewType", e);
                return null;
            } catch (InstantiationException e2) {
                PLog.e("ViewTypeBinderPool", "getBinderByViewType", e2);
                return null;
            }
        }
        return null;
    }
}
