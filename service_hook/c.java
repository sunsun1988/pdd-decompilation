package com.xunmeng.pinduoduo.service_hook;

import java.lang.reflect.Method;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c extends i {
    List<a> b;
    String c;
    String d;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        d a(String str, String str2, d dVar, Object obj, Object obj2, Method method, Object[] objArr);
    }

    @Override // com.xunmeng.pinduoduo.service_hook.i
    protected d a(Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        d dVar = new d();
        if (method == null) {
            return dVar;
        }
        d dVar2 = dVar;
        for (a aVar : this.b) {
            dVar2 = aVar.a(this.c, this.d, dVar2, obj, obj2, method, objArr);
        }
        return dVar2;
    }

    public c(String str, String str2, List<a> list) {
        this.b = list;
        this.c = str;
        this.d = str2;
    }
}
