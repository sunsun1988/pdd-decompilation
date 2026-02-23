package com.xunmeng.pinduoduo.service_hook.f;

import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static final Map<Object, a> d = new ConcurrentHashMap();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        Object f20607a;
        Object b;
        Method c;
        Object[] d;

        abstract int f();

        abstract int g();

        public abstract Object k();

        protected int h() {
            return p.b((Integer) this.d[g()]);
        }

        public boolean j() {
            if (this.d.length == f() && this.d[g()].getClass() == Integer.class) {
                return true;
            }
            return false;
        }

        public Object l() {
            try {
                Object[] objArr = this.d;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                copyOf[g()] = 0;
                Logger.logI("Pdd.TelephonyRegistry", "invokeRemove {raw=" + this.f20607a + ", args=" + Arrays.toString(this.d) + "}", "0");
                return this.c.invoke(this.f20607a, copyOf);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        }

        public Object m() {
            try {
                Logger.logI("Pdd.TelephonyRegistry", "invokeListen {raw=" + this.f20607a + ", args=" + Arrays.toString(this.d) + "}", "0");
                return this.c.invoke(this.f20607a, this.d);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        }

        public String toString() {
            return "CallParams{raw=" + this.f20607a + ", proxy=" + this.b + ", method=" + this.c + ", args=" + Arrays.toString(this.d) + '}';
        }

        public a(Object obj, Object obj2, Method method, Object[] objArr) {
            this.f20607a = obj;
            this.b = obj2;
            this.c = method;
            this.d = objArr;
        }

        public boolean e() {
            if (h() == 0) {
                return true;
            }
            return false;
        }

        public boolean i() {
            if ((h() & 1041) != 0) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class b extends a {
        @Override // com.xunmeng.pinduoduo.service_hook.f.e.a
        public Object k() {
            return this.d[3];
        }

        public b(Object obj, Object obj2, Method method, Object[] objArr) {
            super(obj, obj2, method, objArr);
        }

        @Override // com.xunmeng.pinduoduo.service_hook.f.e.a
        int f() {
            return 6;
        }

        @Override // com.xunmeng.pinduoduo.service_hook.f.e.a
        int g() {
            return 4;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class c extends a {
        @Override // com.xunmeng.pinduoduo.service_hook.f.e.a
        public Object k() {
            return this.d[2];
        }

        public c(Object obj, Object obj2, Method method, Object[] objArr) {
            super(obj, obj2, method, objArr);
        }

        @Override // com.xunmeng.pinduoduo.service_hook.f.e.a
        int f() {
            return 5;
        }

        @Override // com.xunmeng.pinduoduo.service_hook.f.e.a
        int g() {
            return 3;
        }
    }

    public static com.xunmeng.pinduoduo.service_hook.d a(Object obj, Object obj2, Method method, Object[] objArr, com.xunmeng.pinduoduo.service_hook.d dVar) {
        a cVar;
        if (Build.VERSION.SDK_INT >= 30) {
            cVar = new b(obj, obj2, method, objArr);
        } else {
            cVar = new c(obj, obj2, method, objArr);
        }
        if (cVar.j()) {
            if (cVar.e()) {
                d.remove(cVar.k());
                Logger.logI("Pdd.TelephonyRegistry", "remove listen from map:" + cVar.toString(), "0");
            } else if (cVar.i()) {
                Map<Object, a> map = d;
                if (!map.containsKey(cVar.k())) {
                    l.I(map, cVar.k(), cVar);
                }
                Logger.i("Pdd.TelephonyRegistry", "add listen to map:" + cVar.toString(), new Throwable());
                if (!AppUtils.a(NewBaseApplication.getContext())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Pi", "0");
                    dVar.b(true);
                    dVar.d(null);
                }
            }
        } else {
            Logger.logI("Pdd.TelephonyRegistry", "args is illegal,args=" + Arrays.toString(objArr), "0");
        }
        return dVar;
    }

    public static void b() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Pj", "0");
        for (a aVar : d.values()) {
            aVar.l();
        }
        if (com.xunmeng.pinduoduo.service_hook.b.c()) {
            d.clear();
        }
    }

    public static void c() {
        if (com.xunmeng.pinduoduo.service_hook.b.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Pk", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Pl", "0");
        for (a aVar : d.values()) {
            aVar.m();
        }
    }
}
