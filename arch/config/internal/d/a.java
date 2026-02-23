package com.xunmeng.pinduoduo.arch.config.internal.d;

import android.app.PddActivityThread;
import android.text.TextUtils;
import android.util.Pair;
import com.android.efix.d;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.util.g;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a<T> {
    public static com.android.efix.a q;
    protected com.xunmeng.pinduoduo.arch.config.internal.a.b A;
    private e<j> m;
    private boolean p;
    protected String s;
    protected String t;
    protected boolean u;
    protected g v;
    protected boolean x;
    private Map<String, e<T>> n = new ConcurrentHashMap();
    private final AtomicBoolean o = new AtomicBoolean();
    protected String r = com.pushsdk.a.d;
    public boolean w = false;
    protected final Object y = new Object();
    public final Object z = new Object();

    private void J(Map<String, String> map, Set<String> set, boolean z) {
        if (d.c(new Object[]{map, set, new Byte(z ? (byte) 1 : (byte) 0)}, this, q, false, 20969).f1422a) {
            return;
        }
        if (z) {
            for (String str : set) {
                if (TextUtils.isEmpty(str)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072nB", "0");
                } else {
                    this.n.remove(str);
                }
            }
            K(map, this.n);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nS\u0005\u0007%s", "0", Integer.valueOf(l.M(this.n)));
            return;
        }
        K(map, this.n);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072oc\u0005\u0007%s", "0", Integer.valueOf(l.M(this.n)));
    }

    private void K(Map<String, String> map, Map<String, e<T>> map2) {
        if (d.c(new Object[]{map, map2}, this, q, false, 20970).f1422a) {
            return;
        }
        for (String str : map.keySet()) {
            if (TextUtils.isEmpty(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072nB", "0");
            } else {
                l.I(map2, str, k(str, (String) l.h(map, str)));
            }
        }
    }

    private boolean L(Map<String, String> map) {
        com.android.efix.e c = d.c(new Object[]{map}, this, q, false, 20972);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return map == null || map.isEmpty();
    }

    private Map<String, String> M() {
        com.android.efix.e c = d.c(new Object[0], this, q, false, 20975);
        if (c.f1422a) {
            return (Map) c.b;
        }
        String U = U();
        boolean n = com.xunmeng.pinduoduo.arch.config.e.g.n();
        if (TextUtils.isEmpty(U)) {
            if (n) {
                h("update load local data empty");
                return null;
            }
            return null;
        }
        Map<String, String> map = (Map) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(U, new TypeToken<Map<String, String>>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.d.a_0$1
        }.getType());
        if ((map == null || map.isEmpty()) && n) {
            h("parse load old data empty");
        }
        return map;
    }

    private int O(String str, String str2) {
        com.android.efix.e c = d.c(new Object[]{str, str2}, this, q, false, 20993);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int P = P(str, str2, false);
        if (P == 0) {
            return 0;
        }
        c(4);
        if (P == -100) {
            return -100;
        }
        return -1;
    }

    private int P(String str, String str2, boolean z) {
        com.android.efix.e c = d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, q, false, 21002);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.arch.config.bean.a m = this.m.get().m(str, str2);
        d(m, z);
        if (m.a() == -100) {
            return -100;
        }
        if (!m.e()) {
            Logger.logI("PinRC.BaseStore", "saveToKv key:" + str + " is not success, code: " + m.a() + " isRetry: " + z, "0");
            if (!z) {
                P(str, str2, true);
            } else {
                return -1;
            }
        }
        return 0;
    }

    private void Q(boolean z) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, q, false, 21011).f1422a || this.o.get()) {
            return;
        }
        synchronized (this.o) {
            if (this.o.get()) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072oZ", "0");
            long l = l();
            String U = U();
            if (TextUtils.isEmpty(U)) {
                g(false, "local data empty", z, true);
                this.o.set(true);
                S(false);
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072p0", "0");
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072p1", "0");
            R(U, z, l);
            this.o.set(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072p2", "0");
        }
    }

    private void R(String str, boolean z, long j) {
        if (d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Long(j)}, this, q, false, 21012).f1422a) {
            return;
        }
        Map<String, String> map = (Map) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(str, new TypeToken<Map<String, String>>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.d.a_0$2
        }.getType());
        if (map != null && !map.isEmpty()) {
            T(map, j);
            for (String str2 : map.keySet()) {
                if (TextUtils.isEmpty(str2)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072p4", "0");
                } else {
                    l.I(this.n, str2, k(str2, (String) l.h(map, str2)));
                }
            }
            S(true);
            g(true, com.pushsdk.a.d, z, false);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072p3", "0");
        S(false);
        g(false, "parse local data empty", z, false);
    }

    private void T(final Map<String, String> map, final long j) {
        if (d.c(new Object[]{map, new Long(j)}, this, q, false, 21017).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "RemoteConfig#asynUpdateMMKV", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.w) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072nl", "0");
                    return;
                }
                a.this.D(map, false, j);
                a aVar = a.this;
                aVar.C(map, false, aVar.u, false, j);
            }
        });
    }

    public void C(Map<String, String> map, boolean z, boolean z2, boolean z3, long j) {
        if (d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), new Long(j)}, this, q, false, 20980).f1422a) {
            return;
        }
        String[] w = this.m.get().w();
        if (w != null && w.length != l.M(map)) {
            Logger.logI("PinRC.BaseStore", "respondMigrateHandle mmkv size: " + w.length + " response size: " + l.M(map) + " isRetry: " + z, "0");
            c(0);
            HashMap hashMap = new HashMap();
            StringBuilder sb = new StringBuilder();
            sb.append(w.length);
            sb.append(com.pushsdk.a.d);
            l.I(hashMap, "ab_mmkv_size", sb.toString());
            l.I(hashMap, "ab_response_size", l.M(map) + com.pushsdk.a.d);
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "type", "save_failed_ab_report");
            l.I(hashMap2, "is_ab", z2 + com.pushsdk.a.d);
            l.I(hashMap2, "is_retry", z + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.arch.config.internal.util.d.m(11096L, hashMap2, hashMap, null);
            com.xunmeng.pinduoduo.arch.config.internal.util.d.m(91576L, hashMap2, hashMap, null);
            return;
        }
        b();
    }

    public synchronized Set<String> D(Map<String, String> map, boolean z, long j) {
        int i;
        com.android.efix.e c = d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0), new Long(j)}, this, q, false, 20985);
        if (c.f1422a) {
            return (Set) c.b;
        }
        if (z) {
            this.v.a();
        } else {
            this.v.b();
        }
        if (!z && l() > j) {
            this.v.c();
            return null;
        }
        this.w = true;
        String[] w = this.m.get().w();
        HashSet hashSet = new HashSet();
        if (w != null) {
            Logger.logI("PinRC.BaseStore", "fullUpdateStoreMMKV mmkv key size: " + w.length + " responseMap size: " + l.M(map), "0");
            i = 0;
            for (String str : w) {
                if (str != null && !map.containsKey(str)) {
                    this.m.get().u(str);
                    hashSet.add(str);
                    i++;
                }
            }
        } else {
            i = 0;
        }
        Logger.logI("PinRC.BaseStore", "remove key num: " + i + " isAb: " + this.u + " isNetUpdate: " + z, "0");
        HashSet hashSet2 = new HashSet();
        int i2 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value) && !TextUtils.equals(value, this.m.get().f(key, null))) {
                    int O = O(key, value);
                    if (O != 0) {
                        hashSet2.add(String.valueOf(O));
                    }
                    if (O == -100) {
                        break;
                    }
                    hashSet.add(key);
                    i2++;
                }
            }
        }
        f(hashSet2);
        Logger.logI("PinRC.BaseStore", "writeKvNum: " + i2, "0");
        this.w = false;
        this.v.c();
        return hashSet;
    }

    public e<T> E(String str) {
        String str2;
        boolean z;
        boolean z2 = true;
        com.android.efix.e c = d.c(new Object[]{str}, this, q, false, 21010);
        if (c.f1422a) {
            return (e) c.b;
        }
        if (this.m == null) {
            return null;
        }
        try {
            synchronized (this.z) {
                String f = com.xunmeng.pinduoduo.arch.config.internal.d.b().f(this.t, com.pushsdk.a.d);
                if (!TextUtils.equals(this.r, f)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072oK\u0005\u0007%s\u0005\u0007%s", "0", this.r, f);
                    this.r = f;
                    this.n.clear();
                    synchronized (this.o) {
                        this.o.set(false);
                    }
                }
            }
            e<T> eVar = (e) l.h(this.n, str);
            if (eVar != null) {
                return eVar;
            }
            boolean a2 = a();
            if (!a2) {
                com.xunmeng.pinduoduo.arch.config.bean.a n = this.m.get().n(str, null);
                if (!n.e()) {
                    Logger.logE("PinRC.BaseStore", "getAbValue put read failed : " + str + " code: " + n.a(), "0");
                    c(4);
                    str2 = null;
                    z = true;
                } else {
                    e(true, false, false);
                    z = false;
                    str2 = (String) n.c();
                    z2 = a2;
                }
            } else {
                z2 = a2;
                str2 = null;
                z = false;
            }
            if (z2) {
                synchronized (this.o) {
                    e(false, this.o.get(), this.p);
                }
                Q(z);
                return (e) l.h(this.n, str);
            } else if (TextUtils.isEmpty(str2)) {
                return null;
            } else {
                synchronized (str) {
                    if (this.n.containsKey(str)) {
                        return (e) l.h(this.n, str);
                    }
                    e<T> k = k(str, str2);
                    this.n.put(str, k);
                    return k;
                }
            }
        } catch (Throwable th) {
            Logger.e("PinRC.BaseStore", "getAbValue exception", th);
            return null;
        }
    }

    public boolean F() {
        String str;
        com.android.efix.e c = d.c(new Object[0], this, q, false, 21021);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072pG", "0");
        if (this.u) {
            str = "187EF4436122D1CC2F40DC2B92F0EBA0";
        } else {
            str = "B0AB0254BD58EB87EAEE3172BA49FEFB";
        }
        String a2 = com.xunmeng.pinduoduo.arch.config.internal.c.b.a(str);
        if (a2 == null) {
            return false;
        }
        File file = new File(a2);
        return l.G(file) && file.length() != 0;
    }

    public File I() {
        com.android.efix.e c = d.c(new Object[0], this, q, false, 21027);
        if (c.f1422a) {
            return (File) c.b;
        }
        return PddActivityThread.getApplication().getDir("mango", 0);
    }

    public abstract boolean a();

    public abstract void b();

    public abstract void c(int i);

    public abstract void d(com.xunmeng.pinduoduo.arch.config.bean.a aVar, boolean z);

    public abstract void e(boolean z, boolean z2, boolean z3);

    public abstract void f(Set<String> set);

    public abstract void g(boolean z, String str, boolean z2, boolean z3);

    public abstract void h(String str);

    public abstract void i(String str);

    public abstract e<j> j();

    public abstract e<T> k(String str, String str2);

    public abstract long l();

    private void N(Map<String, String> map, String str) {
        String str2;
        if (d.c(new Object[]{map, str}, this, q, false, 20978).f1422a) {
            return;
        }
        String a2 = com.xunmeng.pinduoduo.arch.config.internal.util.a.a(map);
        if (TextUtils.isEmpty(a2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ow", "0");
            return;
        }
        try {
            if (this.u) {
                str2 = "187EF4436122D1CC2F40DC2B92F0EBA0";
            } else {
                str2 = "B0AB0254BD58EB87EAEE3172BA49FEFB";
            }
            com.xunmeng.pinduoduo.arch.config.internal.c.b.c(str2, a2.getBytes(), str);
            com.xunmeng.pinduoduo.sensitive_api.storage.l.e(I(), "BS");
            com.xunmeng.pinduoduo.arch.config.internal.c.b.b();
            Logger.logI("PinRC.BaseStore", "use new file, is ab file ? " + this.u, "0");
        } catch (IOException e) {
            i(e.getMessage());
            Logger.e("PinRC.BaseStore", "saveFile full update exception: ", e);
        }
    }

    private String U() {
        String str;
        String str2;
        com.android.efix.e c = d.c(new Object[0], this, q, false, 21019);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            j jVar = m.d().s("base-support", true).get();
            if (this.u) {
                str2 = "187EF4436122D1CC2F40DC2B92F0EBA0";
            } else {
                str2 = "B0AB0254BD58EB87EAEE3172BA49FEFB";
            }
            com.xunmeng.pinduoduo.arch.config.internal.c.a aVar = (com.xunmeng.pinduoduo.arch.config.internal.c.a) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(jVar.f(str2, com.pushsdk.a.d), com.xunmeng.pinduoduo.arch.config.internal.c.a.class);
            if (aVar != null) {
                String str3 = aVar.b;
                SecretKeySpec secretKeySpec = new SecretKeySpec(aVar.c.getBytes(), "AES");
                if (str3 != null) {
                    File file = new File(str3);
                    byte[] f = com.xunmeng.pinduoduo.arch.config.e.a.f(file);
                    Logger.logI("PinRC.BaseStore", "load new data size: " + f.length, "0");
                    byte[] o = com.xunmeng.pinduoduo.arch.config.e.a.o(f, secretKeySpec);
                    if (o == null) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072pl", "0");
                        com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, "BS");
                        jVar.u(str2);
                        return null;
                    }
                    return new String(o);
                }
            }
        } catch (Exception e) {
            int i = ErrorCode.LoadDataError.code;
            String s = l.s(e);
            if (this.u) {
                str = "ab";
            } else {
                str = "exp";
            }
            i.d(i, s, str);
            Logger.e("PinRC.BaseStore", "loadLocalFile exception: ", e);
        }
        return null;
    }

    public synchronized Pair<e<j>, Set<String>> B(boolean z, Map<String, String> map, Set<String> set, boolean z2, String str) {
        int i = 1;
        com.android.efix.e c = d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), map, set, new Byte(z2 ? (byte) 1 : (byte) 0), str}, this, q, false, 20962);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        Logger.logI("PinRC.BaseStore", "respondMigrateHandle isAb: " + z, "0");
        if (this.m == null) {
            this.m = j();
        }
        Set<String> hashSet = new HashSet<>();
        synchronized (this.y) {
            this.x = true;
        }
        Logger.logI("PinRC.BaseStore", "respondMigrateHandle isIncrement: " + z2 + " mValueCacheMapSize: " + this.n.size(), "0");
        com.xunmeng.pinduoduo.arch.config.internal.d.b().g(this.s, true);
        com.xunmeng.pinduoduo.arch.config.internal.e.d.c(z);
        if (z2) {
            Map<String, String> M = M();
            boolean L = L(M);
            for (String str2 : set) {
                this.m.get().u(str2);
                if (!L) {
                    M.remove(str2);
                }
                hashSet.add(str2);
            }
            HashSet hashSet2 = new HashSet();
            int i2 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    hashSet.add(entry.getKey());
                    if (i2 != -100) {
                        i2 = O(entry.getKey(), entry.getValue());
                    }
                    if (i2 != 0) {
                        hashSet2.add(String.valueOf(i2));
                    }
                    if (!L) {
                        M.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            f(hashSet2);
            if (!L) {
                N(M, str);
            }
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            hashSet = D(map, true, l());
            N(map, str);
            Logger.logI("PinRC.BaseStore", "respondMigrateHandle cost time: " + (System.currentTimeMillis() - currentTimeMillis), "0");
        }
        if (this.A.f()) {
            synchronized (this.o) {
                J(map, set, z2);
            }
        }
        Logger.logI("PinRC.BaseStore", " response map size: " + map.entrySet().size() + "  mValueCacheMap size: " + this.n.size(), "0");
        Set<String> set2 = hashSet;
        if (!z2) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "ab_response_size", l.M(map) + com.pushsdk.a.d);
            l.I(hashMap, "is_ab", z + com.pushsdk.a.d);
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "type", "save_ab_report");
            com.xunmeng.pinduoduo.arch.config.internal.util.d.m(11096L, hashMap2, hashMap, null);
            com.xunmeng.pinduoduo.arch.config.internal.util.d.m(91576L, hashMap2, hashMap, null);
            C(map, false, z, true, l());
        }
        synchronized (this.z) {
            long currentTimeMillis2 = System.currentTimeMillis();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nm\u0005\u0007%s\u0005\u0007%s", "0", this.r, Long.valueOf(currentTimeMillis2));
            com.xunmeng.pinduoduo.arch.config.internal.d.b().e(this.t, String.valueOf(currentTimeMillis2));
        }
        synchronized (this.y) {
            if (!z) {
                i = 3;
            }
            if (!m.aa(i)) {
                this.x = false;
            }
        }
        return new Pair<>(this.m, set2);
    }

    public a() {
        if (this.m == null) {
            this.m = j();
        }
    }

    public boolean G() {
        return this.x;
    }

    public Object H() {
        return this.y;
    }

    private void S(boolean z) {
        this.p = z;
    }
}
