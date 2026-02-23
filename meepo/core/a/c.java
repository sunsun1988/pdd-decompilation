package com.xunmeng.pinduoduo.meepo.core.a;

import java.lang.reflect.Proxy;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c>> c;
    private Class<? extends Proxy> d;
    private String e;

    public c(String str, Class<? extends Proxy> cls, List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c>> list) {
        this.c = list;
        this.d = cls;
        this.e = str;
    }

    public List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c>> a() {
        return this.c;
    }

    public Class<? extends Proxy> b() {
        return this.d;
    }
}
