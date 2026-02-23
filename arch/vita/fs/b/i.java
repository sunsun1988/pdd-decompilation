package com.xunmeng.pinduoduo.arch.vita.fs.b;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.fs.b.a;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.t;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i implements a {
    public static com.android.efix.a k;
    private static final String q = com.xunmeng.pinduoduo.arch.vita.b.a.B().getPackageName() + ".vita_update";
    private final com.xunmeng.pinduoduo.arch.vita.p.a r;
    private final com.xunmeng.pinduoduo.arch.vita.p.a v;
    private final com.xunmeng.pinduoduo.arch.vita.p.a x;
    private final com.xunmeng.pinduoduo.arch.vita.fs.c.e s = com.xunmeng.pinduoduo.arch.vita.fs.c.e.a(new File(com.xunmeng.pinduoduo.arch.vita.b.a.A(), "mmkv.vlock"));
    private boolean t = false;
    private final Map<String, LocalComponentInfo> u = new ConcurrentHashMap();
    private final Map<String, String> w = new ConcurrentHashMap();
    private final Collection<a.InterfaceC0470a> y = new HashSet();

    private void A(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, String str) {
        if (com.android.efix.d.c(new Object[]{localComponentInfo, localComponentInfo2, str}, this, k, false, 4446).f1422a) {
            return;
        }
        Intent intent = new Intent();
        String d = AppUtils.d(com.xunmeng.pinduoduo.arch.vita.b.a.B().getApplicationContext());
        com.xunmeng.pinduoduo.aop_defensor.j.o(com.xunmeng.pinduoduo.aop_defensor.j.o(intent.setPackage(com.xunmeng.pinduoduo.aop_defensor.l.F(com.xunmeng.pinduoduo.arch.vita.b.a.B().getApplicationContext())).setAction(q).putExtra("intent_key_event_type", str), "comp_info", localComponentInfo2), "old_comp_info", localComponentInfo).putExtra("sub_process_name", d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vG\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d, str, localComponentInfo2);
        com.xunmeng.pinduoduo.arch.vita.utils.d.b(com.xunmeng.pinduoduo.arch.vita.b.a.C(), intent);
    }

    private void B(LocalComponentInfo localComponentInfo) {
        if (!com.android.efix.d.c(new Object[]{localComponentInfo}, this, k, false, 4457).f1422a && localComponentInfo != null && !TextUtils.isEmpty(localComponentInfo.uniqueName)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.u, localComponentInfo.uniqueName, localComponentInfo);
            String json = LocalComponentInfo.toJson(localComponentInfo);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            this.v.putString(localComponentInfo.uniqueName, json);
            D(localComponentInfo.uniqueName);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072wx\u0005\u0007%s", "0", localComponentInfo);
        }
    }

    private void C() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4468).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072B7", "0");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final List<LocalComponentInfo> arrayList = new ArrayList<>();
        if (this.r.f("vita_has_migrate_comp_info_v3")) {
            String[] b = this.v.b();
            if (b != null) {
                for (String str : b) {
                    LocalComponentInfo b2 = b(str);
                    if (b2 != null) {
                        arrayList.add(b2);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Bz\u0005\u0007%s", "0", b2);
                    }
                }
            }
        } else {
            arrayList = F(true);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
                String json = LocalComponentInfo.toJson(localComponentInfo);
                if (!TextUtils.isEmpty(json)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.u, localComponentInfo.uniqueName, localComponentInfo);
                    this.v.putString(localComponentInfo.uniqueName, json);
                    D(localComponentInfo.uniqueName);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072BP\u0005\u0007%s", "0", localComponentInfo);
                }
            }
            this.r.putBoolean("vita_has_migrate_comp_info_v3", true);
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#checkFileSeparate", new Runnable(arrayList) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.j

            /* renamed from: a  reason: collision with root package name */
            private final List f8482a;

            @Override // java.lang.Runnable
            public void run() {
                i.o(this.f8482a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8482a = arrayList;
            }
        });
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#verifyManifest", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.k

            /* renamed from: a  reason: collision with root package name */
            private final i f8483a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8483a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8483a = this;
            }
        });
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072C9\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
    }

    private void D(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, k, false, 4469).f1422a) {
            return;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.w, str, valueOf);
        this.x.putString(str, valueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void p() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4470).f1422a) {
            return;
        }
        HashSet<String> hashSet = new HashSet();
        for (LocalComponentInfo localComponentInfo : a()) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(com.xunmeng.pinduoduo.arch.vita.b.a.g().r(localComponentInfo.dirName, localComponentInfo.uniqueName))) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Cm\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.dirName, localComponentInfo.uniqueName);
                com.xunmeng.pinduoduo.arch.vita.b.a.d().n().f(localComponentInfo.uniqueName, 21, "manifest not found when init");
                hashSet.add(localComponentInfo.uniqueName);
            }
        }
        for (String str : hashSet) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072CD\u0005\u0007%s", "0", str);
            com.xunmeng.pinduoduo.arch.vita.b.a.g().h(str);
        }
    }

    private List<LocalComponentInfo> F(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 4471);
        if (c.f1422a) {
            return (List) c.b;
        }
        String string = this.r.getString("_vita_component_list", null);
        if (TextUtils.isEmpty(string)) {
            return new ArrayList();
        }
        List<LocalComponentInfo> fromJson2List = JSONFormatUtils.fromJson2List(string, LocalComponentInfo.class);
        final ArrayList arrayList = new ArrayList();
        ListIterator<LocalComponentInfo> listIterator = fromJson2List.listIterator();
        while (listIterator.hasNext()) {
            LocalComponentInfo next = listIterator.next();
            if (next != null && next.uniqueName != null) {
                if (com.xunmeng.pinduoduo.arch.vita.utils.f.b(next.uniqueName)) {
                    arrayList.add(next);
                    listIterator.remove();
                }
            } else {
                listIterator.remove();
            }
        }
        if (z) {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#uninstall", new Runnable(arrayList) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.l

                /* renamed from: a  reason: collision with root package name */
                private final List f8484a;

                @Override // java.lang.Runnable
                public void run() {
                    i.n(this.f8484a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8484a = arrayList;
                }
            });
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072CT\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List)));
        return fromJson2List;
    }

    private boolean G(List<LocalComponentInfo> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, k, false, 4472);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String json = JSONFormatUtils.toJson(list);
        if (TextUtils.isEmpty(json)) {
            return false;
        }
        return this.r.putString("_vita_component_list", json).commit();
    }

    private void z() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4443).f1422a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(q);
        com.xunmeng.pinduoduo.arch.vita.utils.d.a(com.xunmeng.pinduoduo.arch.vita.b.a.B(), new b_2$2(this), intentFilter);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public Collection<LocalComponentInfo> a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 4449);
        if (c.f1422a) {
            return (Collection) c.b;
        }
        l();
        ArrayList arrayList = new ArrayList();
        if (AbTest.isTrue("vita_fix_get_all_comps_7000", false)) {
            String[] b = this.v.b();
            if (b == null) {
                b = new String[0];
            }
            HashSet<String> hashSet = new HashSet(this.u.keySet());
            hashSet.addAll(new HashSet(Arrays.asList(b)));
            for (String str : hashSet) {
                LocalComponentInfo b2 = b(str);
                if (b2 != null) {
                    arrayList.add(b2);
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072vW\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(b.length), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)));
        } else {
            String[] b3 = this.v.b();
            if (b3 == null) {
                return arrayList;
            }
            for (String str2 : b3) {
                LocalComponentInfo b4 = b(str2);
                if (b4 != null) {
                    arrayList.add(b4);
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072wk\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)));
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public LocalComponentInfo b(String str) {
        LocalComponentInfo fromJson;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, k, false, 4453);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        l();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String a2 = this.x.a(str);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(a2, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, str))) {
            this.u.remove(str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.w, str, a2);
        }
        LocalComponentInfo localComponentInfo = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.u, str);
        if (localComponentInfo != null) {
            return localComponentInfo;
        }
        String a3 = this.v.a(str);
        if (TextUtils.isEmpty(a3) || (fromJson = LocalComponentInfo.fromJson(a3)) == null) {
            return null;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.u, str, fromJson);
        return fromJson;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean c(LocalComponentInfo localComponentInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{localComponentInfo}, this, k, false, 4458);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        l();
        this.s.f("addLocalComponent");
        List<LocalComponentInfo> F = F(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(localComponentInfo);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(F);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) V.next();
            if (!TextUtils.equals(localComponentInfo2.uniqueName, localComponentInfo.uniqueName)) {
                arrayList.add(localComponentInfo2);
            }
        }
        boolean G = G(arrayList);
        LocalComponentInfo b = b(localComponentInfo.uniqueName);
        localComponentInfo.setInstallTime(System.currentTimeMillis());
        B(localComponentInfo);
        A(b, localComponentInfo, "upgrade_type_event");
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(m());
        while (V2.hasNext()) {
            a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
            if (interfaceC0470a != null) {
                if (b != null) {
                    if (v.b(b.version, localComponentInfo.version)) {
                        interfaceC0470a.e(b, localComponentInfo, true);
                    } else if (v.d(b.version, localComponentInfo.version)) {
                        interfaceC0470a.f(b, localComponentInfo, true);
                    }
                } else {
                    interfaceC0470a.d(localComponentInfo, true);
                }
            }
        }
        this.s.g("addLocalComponent");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072wR\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.uniqueName, Boolean.valueOf(G));
        return G;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public LocalComponentInfo d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, k, false, 4459);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        l();
        this.s.f("removeLocalComponent");
        List<LocalComponentInfo> F = F(false);
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(F);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (!TextUtils.equals(localComponentInfo.uniqueName, str)) {
                arrayList.add(localComponentInfo);
            }
        }
        G(arrayList);
        LocalComponentInfo b = b(str);
        if (b == null) {
            this.s.g("removeLocalComponent");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072x3\u0005\u0007%s", "0", str);
            return null;
        }
        this.u.remove(str);
        this.v.remove(str);
        D(str);
        Logger.i("Vita.NewLocalCompInfoManager", "uninstall comp: " + str, new Throwable());
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(m());
        while (V2.hasNext()) {
            a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
            if (interfaceC0470a != null) {
                interfaceC0470a.b(b, true);
            }
        }
        A(b, b, "remove_event");
        this.s.g("removeLocalComponent");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xq\u0005\u0007%s", "0", str);
        return b;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public LocalComponentInfo e(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, k, false, 4460);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        if (TextUtils.isEmpty(str2)) {
            return d(str);
        }
        l();
        this.s.f("removeLocalComponent");
        List<LocalComponentInfo> F = F(false);
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(F);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (!TextUtils.equals(localComponentInfo.uniqueName, str)) {
                arrayList.add(localComponentInfo);
            } else if (!TextUtils.equals(localComponentInfo.getCompVersion(), str2)) {
                arrayList.add(localComponentInfo);
            }
        }
        G(arrayList);
        LocalComponentInfo b = b(str);
        if (b != null && TextUtils.equals(b.getCompVersion(), str2)) {
            this.u.remove(str);
            this.v.remove(str);
            D(str);
            Logger.i("Vita.NewLocalCompInfoManager", "uninstall comp: " + str + ",version:" + str2, new Throwable());
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(m());
            while (V2.hasNext()) {
                a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                if (interfaceC0470a != null) {
                    interfaceC0470a.b(b, true);
                }
            }
            A(b, b, "remove_event");
            this.s.g("removeLocalComponent");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072y0\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return b;
        }
        this.s.g("removeLocalComponent");
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072xI\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean f(String str, String str2, String str3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, this, k, false, 4461);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        l();
        this.s.f("updateLocalCompWithAbsFilesDir");
        List<LocalComponentInfo> F = F(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(F);
        boolean z = false;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (TextUtils.equals(localComponentInfo.uniqueName, str) && TextUtils.equals(localComponentInfo.version, str2)) {
                localComponentInfo.setAbsFilesDir(str3);
                z = true;
            }
        }
        if (!z) {
            this.s.g("updateLocalCompWithAbsFilesDir");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072yi\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return false;
        }
        boolean G = G(F);
        LocalComponentInfo b = b(str);
        if (b == null) {
            this.s.g("updateLocalCompWithAbsFilesDir");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072yj\u0005\u0007%s", "0", str);
            return false;
        } else if (!TextUtils.equals(b.version, str2)) {
            this.s.g("updateLocalCompWithAbsFilesDir");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072yD\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, b.version, str2);
            return false;
        } else {
            LocalComponentInfo copyLocalComponentInfo = LocalComponentInfo.copyLocalComponentInfo(b);
            b.setAbsFilesDir(str3);
            B(b);
            if (copyLocalComponentInfo != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(m());
                while (V2.hasNext()) {
                    a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                    if (interfaceC0470a != null) {
                        interfaceC0470a.g(copyLocalComponentInfo, b, true);
                    }
                }
            }
            A(copyLocalComponentInfo, b, "update_abs_files_dir_event");
            this.s.g("updateLocalCompWithAbsFilesDir");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072yO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, Boolean.valueOf(G));
            return G;
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean g(LocalComponentInfo localComponentInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{localComponentInfo}, this, k, false, 4462);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        l();
        this.s.f("updateLocalCompWithDir");
        List<LocalComponentInfo> F = F(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(F);
        boolean z = false;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) V.next();
            if (TextUtils.equals(localComponentInfo2.uniqueName, localComponentInfo.uniqueName) && TextUtils.equals(localComponentInfo2.version, localComponentInfo.version) && (!TextUtils.equals(localComponentInfo2.dirName, localComponentInfo.dirName) || localComponentInfo2.useNewDir != localComponentInfo.useNewDir)) {
                localComponentInfo2.dirName = localComponentInfo.dirName;
                localComponentInfo2.useNewDir = localComponentInfo.useNewDir;
                z = true;
            }
        }
        if (!z) {
            this.s.g("updateLocalCompWithDir");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072z3\u0005\u0007%s", "0", localComponentInfo);
            return true;
        }
        boolean G = G(F);
        LocalComponentInfo b = b(localComponentInfo.uniqueName);
        if (b == null) {
            this.s.g("updateLocalCompWithDir");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072zh\u0005\u0007%s", "0", localComponentInfo.uniqueName);
            return false;
        }
        LocalComponentInfo copyLocalComponentInfo = LocalComponentInfo.copyLocalComponentInfo(b);
        b.dirName = localComponentInfo.dirName;
        b.useNewDir = localComponentInfo.useNewDir;
        B(b);
        if (G) {
            if (copyLocalComponentInfo != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(m());
                while (V2.hasNext()) {
                    a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                    if (interfaceC0470a != null) {
                        interfaceC0470a.h(b, true);
                    }
                }
            }
            A(copyLocalComponentInfo, b, "update_event");
        }
        this.s.g("updateLocalCompWithDir");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zE\u0005\u0007%s", "0", localComponentInfo);
        return G;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean h(Collection<LocalComponentInfo> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, k, false, 4464);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        l();
        if (collection.size() == 0) {
            return false;
        }
        this.s.f("updateLocalComponents");
        List<LocalComponentInfo> F = F(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(F);
        boolean z = false;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            for (LocalComponentInfo localComponentInfo2 : collection) {
                if (TextUtils.equals(localComponentInfo.uniqueName, localComponentInfo2.uniqueName) && (localComponentInfo.upgradeType != localComponentInfo2.upgradeType || !j$$ExternalSynthetic0.m0(localComponentInfo.mcmGroupEnName, localComponentInfo2.mcmGroupEnName) || !j$$ExternalSynthetic0.m0(localComponentInfo.basicInfoMd5, localComponentInfo2.basicInfoMd5) || !j$$ExternalSynthetic0.m0(localComponentInfo.schemas, localComponentInfo2.schemas) || localComponentInfo.isFileSeparatePatching != localComponentInfo2.isFileSeparatePatching || localComponentInfo.isUsedFileSeparatePatch != localComponentInfo2.isUsedFileSeparatePatch)) {
                    localComponentInfo.upgradeType = localComponentInfo2.upgradeType;
                    localComponentInfo.mcmGroupEnName = localComponentInfo2.mcmGroupEnName;
                    localComponentInfo.basicInfoMd5 = localComponentInfo2.basicInfoMd5;
                    localComponentInfo.schemas = localComponentInfo2.schemas;
                    localComponentInfo.isFileSeparatePatching = localComponentInfo2.isFileSeparatePatching;
                    localComponentInfo.isUsedFileSeparatePatch = localComponentInfo2.isUsedFileSeparatePatch;
                    z = true;
                }
            }
        }
        if (!z) {
            this.s.g("updateLocalComponents");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Ax\u0005\u0007%s", "0", collection);
            return false;
        }
        boolean G = G(F);
        for (LocalComponentInfo localComponentInfo3 : collection) {
            LocalComponentInfo b = b(localComponentInfo3.uniqueName);
            if (b != null && (!j$$ExternalSynthetic0.m0(b.schemas, localComponentInfo3.schemas) || b.upgradeType != localComponentInfo3.upgradeType || !j$$ExternalSynthetic0.m0(b.basicInfoMd5, localComponentInfo3.basicInfoMd5) || !j$$ExternalSynthetic0.m0(b.mcmGroupEnName, localComponentInfo3.mcmGroupEnName))) {
                LocalComponentInfo copyLocalComponentInfo = LocalComponentInfo.copyLocalComponentInfo(b);
                if (copyLocalComponentInfo != null) {
                    b.upgradeType = localComponentInfo3.upgradeType;
                    b.mcmGroupEnName = localComponentInfo3.mcmGroupEnName;
                    b.basicInfoMd5 = localComponentInfo3.basicInfoMd5;
                    b.schemas = localComponentInfo3.schemas;
                    B(b);
                    Logger.logI("Vita.NewLocalCompInfoManager", "updateLocalComps：" + copyLocalComponentInfo.schemas + " -> " + b.schemas + ", " + copyLocalComponentInfo.upgradeType + " -> " + b.upgradeType + ", " + copyLocalComponentInfo.basicInfoMd5 + " -> " + b.basicInfoMd5 + ", " + copyLocalComponentInfo.mcmGroupEnName + " -> " + b.mcmGroupEnName, "0");
                    A(copyLocalComponentInfo, b, "update_event");
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(m());
                    while (V2.hasNext()) {
                        a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                        if (interfaceC0470a != null) {
                            interfaceC0470a.h(localComponentInfo3, true);
                        }
                    }
                }
            }
        }
        this.s.g("updateLocalComponents");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072AM\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(collection.size()), Boolean.valueOf(G));
        return G;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public void i(String str, boolean z, Boolean bool) {
        boolean g;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), bool}, this, k, false, 4463).f1422a) {
            return;
        }
        l();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zT", "0");
        LocalComponentInfo b = b(str);
        if (b == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Ag\u0005\u0007%s", "0", str);
            return;
        }
        boolean z2 = b.isFileSeparatePatching;
        boolean z3 = b.isUsedFileSeparatePatch;
        b.isFileSeparatePatching = z;
        if (bool == null) {
            g = b.isUsedFileSeparatePatch;
        } else {
            g = p.g(bool);
        }
        b.isUsedFileSeparatePatch = g;
        B(b);
        Logger.logI("Vita.NewLocalCompInfoManager", "updateFileSeparateInfo, compId: %s, isFileSeparatePatching: %s -> %s, isUsedFileSeparatePatch: %s -> %s", "0", str, Boolean.valueOf(z2), Boolean.valueOf(b.isFileSeparatePatching), Boolean.valueOf(z3), Boolean.valueOf(b.isUsedFileSeparatePatch));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public void j(a.InterfaceC0470a interfaceC0470a) {
        if (com.android.efix.d.c(new Object[]{interfaceC0470a}, this, k, false, 4465).f1422a) {
            return;
        }
        synchronized (this.y) {
            this.y.add(interfaceC0470a);
        }
    }

    public synchronized void l() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4467).f1422a) {
            return;
        }
        if (this.t) {
            return;
        }
        this.t = true;
        C();
    }

    public List<a.InterfaceC0470a> m() {
        ArrayList arrayList;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 4473);
        if (c.f1422a) {
            return (List) c.b;
        }
        synchronized (this.y) {
            arrayList = new ArrayList(this.y);
        }
        return arrayList;
    }

    public i() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.r = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("Vita", true, null);
        this.v = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita_local_comp_v2", true, null);
        this.x = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita_last_update_comp_time_v2", true, null);
        z();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vf\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        j(new a.InterfaceC0470a() { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.i.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8481a;

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void b(LocalComponentInfo localComponentInfo, boolean z) {
                if (com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8481a, false, 4430).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072wm\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void d(LocalComponentInfo localComponentInfo, boolean z) {
                if (com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8481a, false, 4426).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072vd\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void e(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (com.android.efix.d.c(new Object[]{localComponentInfo, localComponentInfo2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8481a, false, 4428).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072vI\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, localComponentInfo2, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void f(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (com.android.efix.d.c(new Object[]{localComponentInfo, localComponentInfo2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8481a, false, 4429).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072vU\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, localComponentInfo2, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void g(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (com.android.efix.d.c(new Object[]{localComponentInfo, localComponentInfo2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8481a, false, 4432).f1422a) {
                    return;
                }
                c.e(this, localComponentInfo, localComponentInfo2, z);
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void h(LocalComponentInfo localComponentInfo, boolean z) {
                if (com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8481a, false, 4431).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072wv\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, Boolean.valueOf(z));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            com.xunmeng.pinduoduo.arch.vita.b.a.d().p().a(localComponentInfo.getCompId()).d();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072De\u0005\u0007%s", "0", localComponentInfo.getCompIdMd5());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (localComponentInfo.isUsedFileSeparatePatch && t.a() && !com.xunmeng.pinduoduo.arch.vita.b.a.j().c(localComponentInfo.uniqueName)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dr\u0005\u0007%s", "0", localComponentInfo.uniqueName);
                com.xunmeng.pinduoduo.arch.vita.b.a.m().y(localComponentInfo.uniqueName);
            }
        }
    }
}
