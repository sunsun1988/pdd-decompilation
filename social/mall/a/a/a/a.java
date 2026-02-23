package com.xunmeng.pinduoduo.social.mall.a.a.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private final Map<Integer, Class<? extends com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?>>> d = new HashMap();
    private final Map<Integer, com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?>> e = new HashMap();

    public <T extends com.xunmeng.pinduoduo.social.mall.base.a.b.a> void a(int i, com.xunmeng.pinduoduo.social.mall.a.a.a<T, ?> aVar) {
        if (!this.e.containsKey(Integer.valueOf(i))) {
            l.I(this.e, Integer.valueOf(i), aVar);
        }
    }

    public void b(int i, Class<? extends com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?>> cls) {
        if (!this.d.containsKey(Integer.valueOf(i))) {
            l.I(this.d, Integer.valueOf(i), cls);
        }
    }

    public com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?> c(int i) {
        com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?> aVar = (com.xunmeng.pinduoduo.social.mall.a.a.a) l.h(this.e, Integer.valueOf(i));
        if (aVar != null) {
            return aVar;
        }
        Class cls = (Class) l.h(this.d, Integer.valueOf(i));
        if (cls != null) {
            try {
                com.xunmeng.pinduoduo.social.mall.a.a.a<?, ?> aVar2 = (com.xunmeng.pinduoduo.social.mall.a.a.a) cls.newInstance();
                a(i, aVar2);
                return aVar2;
            } catch (IllegalAccessException e) {
                PLog.e("MallCellViewBinderPool", "getBinderByViewType", e);
                return null;
            } catch (InstantiationException e2) {
                PLog.e("MallCellViewBinderPool", "getBinderByViewType", e2);
                return null;
            }
        }
        return null;
    }
}
