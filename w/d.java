package com.xunmeng.pinduoduo.w;

import android.app.PddActivityThread;
import android.arch.persistence.a.c;
import android.arch.persistence.room.RoomDatabase;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.w.b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    private static volatile d e;
    private static boolean f;
    private static Set<Class> g = new HashSet();
    private static Map<android.arch.persistence.room.a.a, Class> h = new HashMap();
    private static Map<RoomDatabase.b, Class> i = new HashMap();
    private static Map<Class, String> l = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public c.InterfaceC0007c f25261a;
    private String j = com.pushsdk.a.d;
    private Map<String, b> k = new HashMap();
    private Map<Class, Method> m = new HashMap();
    private Map<Class, Class> n = new HashMap();
    private Map<Class, List<android.arch.persistence.room.a.a>> o = new HashMap();
    private Map<Class, List<RoomDatabase.b>> p = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <T, E extends RoomDatabase> T c(Class<T> cls, String str, boolean z, boolean z2) {
        Class cls2 = (Class) l.h(this.n, cls);
        if (cls2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073if", "0");
            return null;
        }
        String s = s(cls2, str, z);
        b bVar = (b) l.h(this.k, s);
        if (bVar != null) {
            return (T) t(cls, bVar.a());
        }
        if (a.b() && e.a().d(s)) {
            Logger.logI("DataCenter", "db is marked. we just delete " + s, "0");
            e.a().b(s);
            e.a().e(s);
            e a2 = e.a();
            a2.e(s + "-shm");
            e a3 = e.a();
            a3.e(s + "-wal");
            HashMap hashMap = new HashMap();
            l.I(hashMap, "db_name", s);
            l.I(hashMap, "cause_dao", cls.getName());
            ITracker.error().e(30047).d(10002).f("db was removed").g(hashMap).l();
        }
        b f2 = new b.a(PddActivityThread.getApplication(), cls2).b(s).c(z2).a((List) l.h(this.o, cls2)).d((List) l.h(this.p, cls2)).e(this.f25261a).f();
        if (f2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073iB", "0");
            return null;
        }
        l.I(this.k, s, f2);
        return (T) t(cls, f2.a());
    }

    public static d b() {
        if (e == null) {
            synchronized (d.class) {
                if (e == null) {
                    e = new d();
                }
            }
        }
        return e;
    }

    private void q() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073h4", "0");
        u();
        try {
            if (!f) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073h5", "0");
                ITracker.error().e(30047).d(10003).f("isLoadByPlugin is false").l();
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073hj", "0");
            }
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
        r();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073hk", "0");
    }

    private void r() {
        Method[] declaredMethods;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073hL", "0");
        for (Class cls : l.keySet()) {
            if (cls.getSuperclass() != RoomDatabase.class) {
                Logger.logI("DataCenter", "parseDb class " + cls + " super not roomdatabase", "0");
            } else {
                for (Method method : cls.getDeclaredMethods()) {
                    Class<?> returnType = method.getReturnType();
                    if (!g.contains(returnType)) {
                        Logger.logI("DataCenter", "daoSet dont contain " + returnType, "0");
                    } else {
                        l.I(this.n, returnType, cls);
                        l.I(this.m, returnType, method);
                    }
                }
            }
        }
        for (Map.Entry<android.arch.persistence.room.a.a, Class> entry : h.entrySet()) {
            android.arch.persistence.room.a.a key = entry.getKey();
            Class value = entry.getValue();
            List list = (List) l.h(this.o, value);
            if (list == null) {
                list = new LinkedList();
                l.I(this.o, value, list);
            }
            list.add(key);
        }
        for (Map.Entry<RoomDatabase.b, Class> entry2 : i.entrySet()) {
            RoomDatabase.b key2 = entry2.getKey();
            Class value2 = entry2.getValue();
            List list2 = (List) l.h(this.p, value2);
            if (list2 == null) {
                list2 = new LinkedList();
                l.I(this.p, value2, list2);
            }
            list2.add(key2);
        }
        g.clear();
        h.clear();
        i.clear();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073i3", "0");
    }

    private String s(Class cls, String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("Pdd_");
        sb.append(this.j);
        sb.append((String) l.h(l, cls));
        sb.append("_");
        sb.append(cls.getSimpleName());
        if (str != null && !str.isEmpty()) {
            sb.append("_");
            sb.append(str);
        }
        if (z) {
            String currentProcessName = PddActivityThread.currentProcessName();
            String currentPackageName = PddActivityThread.currentPackageName();
            Logger.logI("DataCenter", "getDbName multiProcess enable " + cls.getName() + " processName " + currentProcessName, "0");
            if (!TextUtils.isEmpty(currentProcessName) && !TextUtils.isEmpty(currentPackageName) && !TextUtils.equals(currentPackageName, currentProcessName)) {
                int o = l.o(currentProcessName, ":");
                if (o != -1 && o < l.m(currentProcessName)) {
                    currentProcessName = i.a(currentProcessName, o);
                }
                if (!TextUtils.isEmpty(currentProcessName)) {
                    sb.append("_");
                    sb.append(currentProcessName);
                }
            }
        }
        return sb.toString();
    }

    private <E, T extends RoomDatabase> E t(Class<E> cls, T t) {
        try {
            return (E) ((Method) l.h(this.m, cls)).invoke(t, new Object[0]);
        } catch (IllegalAccessException e2) {
            ThrowableExtension.printStackTrace(e2);
            return null;
        } catch (InvocationTargetException e3) {
            ThrowableExtension.printStackTrace(e3);
            return null;
        }
    }

    public String d(Class cls, String str, boolean z) {
        Class cls2 = (Class) l.h(this.n, cls);
        if (cls2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073if", "0");
            return null;
        }
        return s(cls2, str, z);
    }

    private d() {
        q();
    }

    private static void u() {
    }
}
