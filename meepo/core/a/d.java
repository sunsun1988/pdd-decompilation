package com.xunmeng.pinduoduo.meepo.core.a;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.k;
import com.xunmeng.pinduoduo.meepo.core.f.c;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public static final a f18118a = e.f18120a;
    public static final a b = f.f18121a;
    public Page c;
    private com.xunmeng.pinduoduo.meepo.core.event.a f;
    private List<? extends k> g;
    private a h;
    private c.a i = new c.a() { // from class: com.xunmeng.pinduoduo.meepo.core.a.d.1
        @Override // com.xunmeng.pinduoduo.meepo.core.f.c.a
        public void b(k kVar, Exception exc) {
            String stackTraceString;
            String o = d.this.c.o();
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073ZE\u0005\u0007%s", "0", kVar.getClass().getName());
            if (exc instanceof InvocationTargetException) {
                stackTraceString = Log.getStackTraceString(((InvocationTargetException) exc).getTargetException());
            } else {
                stackTraceString = Log.getStackTraceString(exc);
            }
            PLog.logE("Web.SubscriberInvocationHandler", "stack:" + stackTraceString, "0");
            if (!com.xunmeng.pinduoduo.operation.a.a.f18618a) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "failed_extension", kVar.getClass().getName());
                l.I(hashMap, "failing_page", r.a(o).getPath());
                ITracker.error().c(d.this.c.m()).i(o).e(30100).g(hashMap).d(400).f(stackTraceString).l();
                return;
            }
            throw new RuntimeException(exc);
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        Object b(List<Object> list);
    }

    private void j(com.xunmeng.pinduoduo.meepo.core.event.a aVar, List<? extends k> list, Page page, a aVar2) {
        this.f = aVar;
        this.g = list;
        this.c = page;
        this.h = aVar2;
    }

    private Object k(Method method) {
        if (this.f.d() != null) {
            return this.f.d();
        }
        Class<?> returnType = method.getReturnType();
        if (returnType != Boolean.class && returnType != Boolean.TYPE) {
            if (returnType != Integer.class && returnType != Float.class && returnType != Double.class && returnType != Long.class && returnType != Character.class && returnType != Byte.class && returnType != Short.class) {
                if (returnType != Integer.TYPE && returnType != Float.TYPE && returnType != Double.TYPE && returnType != Long.TYPE && returnType != Character.TYPE && returnType != Byte.TYPE && returnType != Short.TYPE) {
                    return null;
                }
                return 0;
            }
            return 0;
        }
        return false;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        List<? extends k> list = this.g;
        if (list != null && list.size() != 0) {
            ArrayList<g> arrayList = new ArrayList();
            for (k kVar : this.g) {
                arrayList.add(new g(kVar, method, com.xunmeng.pinduoduo.meepo.core.d.a.c(kVar.getClass(), method)));
            }
            Collections.sort(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (g gVar : arrayList) {
                arrayList2.add(gVar.d(objArr, this.i));
            }
            return this.h.b(arrayList2);
        }
        return k(method);
    }

    public d(com.xunmeng.pinduoduo.meepo.core.event.a aVar, List<? extends k> list, Page page) {
        j(aVar, list, page, b);
    }

    public d(com.xunmeng.pinduoduo.meepo.core.event.a aVar, List<? extends k> list, Page page, a aVar2) {
        j(aVar, list, page, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object d(List list) {
        Iterator V = l.V(list);
        Object obj = null;
        while (V.hasNext()) {
            Object next = V.next();
            if (obj == null) {
                obj = next;
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object e(List list) {
        Iterator V = l.V(list);
        while (true) {
            boolean z = false;
            while (V.hasNext()) {
                Object next = V.next();
                if (next instanceof Boolean) {
                    if (z || p.g((Boolean) next)) {
                        z = true;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }
}
