package com.xunmeng.pinduoduo.arch.vita.fs.b;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.fs.b.a;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.t;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ac;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements a {
    public static com.android.efix.a k;
    private static final String s = com.xunmeng.pinduoduo.arch.vita.b.a.B().getPackageName() + ".vita_update";
    private final com.xunmeng.pinduoduo.arch.vita.p.a t;
    private final com.xunmeng.pinduoduo.arch.vita.fs.c.e u = com.xunmeng.pinduoduo.arch.vita.fs.c.e.a(new File(com.xunmeng.pinduoduo.arch.vita.b.a.A(), "mmkv.vlock"));
    private boolean v = false;
    public final Map<String, LocalComponentInfo> l = new ConcurrentHashMap();
    private final Collection<a.InterfaceC0470a> w = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void r() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4450).f1422a) {
            return;
        }
        HashSet<String> hashSet = new HashSet();
        for (LocalComponentInfo localComponentInfo : a()) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(n(localComponentInfo.dirName, localComponentInfo.uniqueName))) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072zx\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.dirName, localComponentInfo.uniqueName);
                com.xunmeng.pinduoduo.arch.vita.b.a.d().n().f(localComponentInfo.uniqueName, 21, "manifest not found when init");
                hashSet.add(localComponentInfo.uniqueName);
            }
        }
        for (String str : hashSet) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072zy\u0005\u0007%s", "0", str);
            com.xunmeng.pinduoduo.arch.vita.b.a.g().h(str);
        }
    }

    private List<LocalComponentInfo> B(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 4452);
        if (c.f1422a) {
            return (List) c.b;
        }
        String string = this.t.getString("_vita_component_list", null);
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
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#uninstall", new Runnable(arrayList) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.g

                /* renamed from: a  reason: collision with root package name */
                private final List f8479a;

                @Override // java.lang.Runnable
                public void run() {
                    d.p(this.f8479a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8479a = arrayList;
                }
            });
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072A3\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List)));
        return fromJson2List;
    }

    private boolean C(List<LocalComponentInfo> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, k, false, 4454);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String json = JSONFormatUtils.toJson(list);
        if (TextUtils.isEmpty(json)) {
            return false;
        }
        return this.t.putString("_vita_component_list", json).commit();
    }

    private void x() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4433).f1422a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(s);
        com.xunmeng.pinduoduo.arch.vita.utils.d.a(com.xunmeng.pinduoduo.arch.vita.b.a.B(), new a_2$2(this), intentFilter);
    }

    private void y(LocalComponentInfo localComponentInfo, String str) {
        if (com.android.efix.d.c(new Object[]{localComponentInfo, str}, this, k, false, 4434).f1422a) {
            return;
        }
        Intent intent = new Intent();
        String d = AppUtils.d(com.xunmeng.pinduoduo.arch.vita.b.a.B().getApplicationContext());
        com.xunmeng.pinduoduo.aop_defensor.j.o(intent.setPackage(com.xunmeng.pinduoduo.aop_defensor.l.F(com.xunmeng.pinduoduo.arch.vita.b.a.B().getApplicationContext())).setAction(s).putExtra("intent_key_event_type", str), "comp_info", localComponentInfo).putExtra("sub_process_name", d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vr\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d, str, localComponentInfo);
        com.xunmeng.pinduoduo.arch.vita.utils.d.b(com.xunmeng.pinduoduo.arch.vita.b.a.C(), intent);
    }

    private void z() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4448).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yY", "0");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final List<LocalComponentInfo> B = B(true);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.l, localComponentInfo.uniqueName, localComponentInfo);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072zo\u0005\u0007%s", "0", localComponentInfo);
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#checkFileSeparate", new Runnable(B) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.e

            /* renamed from: a  reason: collision with root package name */
            private final List f8477a;

            @Override // java.lang.Runnable
            public void run() {
                d.q(this.f8477a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8477a = B;
            }
        });
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#verifyManifest", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.f

            /* renamed from: a  reason: collision with root package name */
            private final d f8478a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8478a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8478a = this;
            }
        });
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zp\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public Collection<LocalComponentInfo> a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 4435);
        if (c.f1422a) {
            return (Collection) c.b;
        }
        m();
        return new ArrayList(this.l.values());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public LocalComponentInfo b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, k, false, 4436);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        m();
        if (ac.d(str)) {
            return null;
        }
        return (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean c(LocalComponentInfo localComponentInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{localComponentInfo}, this, k, false, 4437);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        m();
        this.u.f("addLocalComponent");
        localComponentInfo.setInstallTime(System.currentTimeMillis());
        List<LocalComponentInfo> B = B(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(localComponentInfo);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) V.next();
            if (!TextUtils.equals(localComponentInfo2.uniqueName, localComponentInfo.uniqueName)) {
                arrayList.add(localComponentInfo2);
            }
        }
        boolean C = C(arrayList);
        if (C) {
            LocalComponentInfo localComponentInfo3 = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, localComponentInfo.uniqueName);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.l, localComponentInfo.uniqueName, localComponentInfo);
            y(localComponentInfo, "upgrade_type_event");
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(o());
            while (V2.hasNext()) {
                a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                if (interfaceC0470a != null) {
                    if (localComponentInfo3 != null) {
                        if (v.b(localComponentInfo3.version, localComponentInfo.version)) {
                            interfaceC0470a.e(localComponentInfo3, localComponentInfo, true);
                        } else if (v.d(localComponentInfo3.version, localComponentInfo.version)) {
                            interfaceC0470a.f(localComponentInfo3, localComponentInfo, true);
                        }
                    } else {
                        interfaceC0470a.d(localComponentInfo, true);
                    }
                }
            }
        }
        this.u.g("addLocalComponent");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vy\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.uniqueName, Boolean.valueOf(C));
        return C;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public LocalComponentInfo d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, k, false, 4438);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        m();
        this.u.f("removeLocalComponent");
        List<LocalComponentInfo> B = B(false);
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
        LocalComponentInfo localComponentInfo = null;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) V.next();
            if (!TextUtils.equals(localComponentInfo2.uniqueName, str)) {
                arrayList.add(localComponentInfo2);
            } else {
                localComponentInfo = localComponentInfo2;
            }
        }
        if (localComponentInfo == null) {
            this.u.g("removeLocalComponent");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072w3\u0005\u0007%s", "0", str);
            return null;
        }
        boolean C = C(arrayList);
        Logger.i("Vita.DefaultLocalCompInfoManager", "uninstall comp: " + str, new Throwable());
        LocalComponentInfo remove = this.l.remove(str);
        if (remove != null) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(o());
            while (V2.hasNext()) {
                a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                if (interfaceC0470a != null) {
                    interfaceC0470a.b(remove, true);
                }
            }
        } else {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().f("memLocalDiffWhenRemove", str);
        }
        y(localComponentInfo, "remove_event");
        this.u.g("removeLocalComponent");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072we\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(C));
        return localComponentInfo;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public LocalComponentInfo e(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, k, false, 4439);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        if (TextUtils.isEmpty(str2)) {
            return d(str);
        }
        m();
        this.u.f("removeLocalComponent");
        List<LocalComponentInfo> B = B(false);
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
        LocalComponentInfo localComponentInfo = null;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) V.next();
            if (!TextUtils.equals(localComponentInfo2.uniqueName, str)) {
                arrayList.add(localComponentInfo2);
            } else if (!TextUtils.equals(localComponentInfo2.getCompVersion(), str2)) {
                arrayList.add(localComponentInfo2);
            } else {
                localComponentInfo = localComponentInfo2;
            }
        }
        if (localComponentInfo == null) {
            this.u.g("removeLocalComponent");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072wE\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return null;
        }
        boolean C = C(arrayList);
        Logger.i("Vita.DefaultLocalCompInfoManager", "uninstall comp: " + str + ",version:" + str2, new Throwable());
        LocalComponentInfo localComponentInfo3 = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, str);
        if (localComponentInfo3 != null && TextUtils.equals(localComponentInfo3.getCompVersion(), str2)) {
            this.l.remove(str);
            if (localComponentInfo3 != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(o());
                while (V2.hasNext()) {
                    a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                    if (interfaceC0470a != null) {
                        interfaceC0470a.b(localComponentInfo3, true);
                    }
                }
            } else {
                com.xunmeng.pinduoduo.arch.vita.b.a.e().f("memLocalDiffWhenRemove", str);
            }
            y(localComponentInfo, "remove_check_version_event");
            this.u.g("removeLocalComponent");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072xc\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, Boolean.valueOf(C));
            return localComponentInfo;
        }
        this.u.g("removeLocalComponent");
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072wJ\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean f(String str, String str2, String str3) {
        LocalComponentInfo localComponentInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, this, k, false, 4440);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        m();
        this.u.f("updateLocalCompWithAbsFilesDir");
        List<LocalComponentInfo> B = B(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
        boolean z = false;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) V.next();
            if (TextUtils.equals(localComponentInfo2.uniqueName, str) && TextUtils.equals(localComponentInfo2.version, str2)) {
                localComponentInfo2.setAbsFilesDir(str3);
                z = true;
            }
        }
        if (!z) {
            this.u.g("updateLocalCompWithAbsFilesDir");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072xi\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return false;
        }
        boolean C = C(B);
        if (C && (localComponentInfo = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, str)) != null && TextUtils.equals(localComponentInfo.getCompVersion(), str2)) {
            LocalComponentInfo copyLocalComponentInfo = LocalComponentInfo.copyLocalComponentInfo(localComponentInfo);
            localComponentInfo.setAbsFilesDir(str3);
            if (copyLocalComponentInfo != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(o());
                while (V2.hasNext()) {
                    a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                    if (interfaceC0470a != null) {
                        interfaceC0470a.g(copyLocalComponentInfo, localComponentInfo, true);
                    }
                }
            }
            y(localComponentInfo, "update_abs_files_dir_event");
        }
        this.u.g("updateLocalCompWithAbsFilesDir");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xP\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, Boolean.valueOf(C));
        return C;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean g(LocalComponentInfo localComponentInfo) {
        LocalComponentInfo localComponentInfo2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{localComponentInfo}, this, k, false, 4441);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        m();
        this.u.f("updateLocalCompWithDir");
        List<LocalComponentInfo> B = B(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
        boolean z = false;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo3 = (LocalComponentInfo) V.next();
            if (TextUtils.equals(localComponentInfo3.uniqueName, localComponentInfo.uniqueName) && TextUtils.equals(localComponentInfo3.version, localComponentInfo.version) && (!TextUtils.equals(localComponentInfo3.dirName, localComponentInfo.dirName) || localComponentInfo3.useNewDir != localComponentInfo.useNewDir)) {
                localComponentInfo3.dirName = localComponentInfo.dirName;
                localComponentInfo3.useNewDir = localComponentInfo.useNewDir;
                z = true;
            }
        }
        if (!z) {
            this.u.g("updateLocalCompWithDir");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072xV\u0005\u0007%s", "0", localComponentInfo);
            return true;
        }
        boolean C = C(B);
        if (C && (localComponentInfo2 = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, localComponentInfo.uniqueName)) != null) {
            LocalComponentInfo copyLocalComponentInfo = LocalComponentInfo.copyLocalComponentInfo(localComponentInfo2);
            localComponentInfo2.dirName = localComponentInfo.dirName;
            localComponentInfo2.useNewDir = localComponentInfo.useNewDir;
            if (copyLocalComponentInfo != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(o());
                while (V2.hasNext()) {
                    a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                    if (interfaceC0470a != null) {
                        interfaceC0470a.h(localComponentInfo2, true);
                    }
                }
            }
            y(localComponentInfo2, "update_event");
        }
        this.u.g("updateLocalCompWithDir");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yr\u0005\u0007%s", "0", localComponentInfo);
        return C;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public boolean h(Collection<LocalComponentInfo> collection) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, k, false, 4442);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        m();
        this.u.f("updateLocalComponents");
        List<LocalComponentInfo> B = B(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
        boolean z2 = false;
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            for (LocalComponentInfo localComponentInfo2 : collection) {
                if (TextUtils.equals(localComponentInfo.uniqueName, localComponentInfo2.uniqueName)) {
                    if (localComponentInfo.schemas != null && localComponentInfo2.schemas != null) {
                        Collections.sort(localComponentInfo.schemas);
                        Collections.sort(localComponentInfo2.schemas);
                        z = !j$$ExternalSynthetic0.m0(localComponentInfo.schemas, localComponentInfo2.schemas);
                    } else if (localComponentInfo.schemas == null && localComponentInfo2.schemas == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (localComponentInfo.upgradeType != localComponentInfo2.upgradeType || !j$$ExternalSynthetic0.m0(localComponentInfo.mcmGroupEnName, localComponentInfo2.mcmGroupEnName) || !j$$ExternalSynthetic0.m0(localComponentInfo.basicInfoMd5, localComponentInfo2.basicInfoMd5) || z || localComponentInfo.isFileSeparatePatching != localComponentInfo2.isFileSeparatePatching || localComponentInfo.isUsedFileSeparatePatch != localComponentInfo2.isUsedFileSeparatePatch) {
                        localComponentInfo.upgradeType = localComponentInfo2.upgradeType;
                        localComponentInfo.mcmGroupEnName = localComponentInfo2.mcmGroupEnName;
                        localComponentInfo.basicInfoMd5 = localComponentInfo2.basicInfoMd5;
                        localComponentInfo.schemas = localComponentInfo2.schemas;
                        localComponentInfo.isFileSeparatePatching = localComponentInfo2.isFileSeparatePatching;
                        localComponentInfo.isUsedFileSeparatePatch = localComponentInfo2.isUsedFileSeparatePatch;
                        z2 = true;
                    }
                }
            }
        }
        if (!z2) {
            this.u.g("updateLocalComponents");
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072yx\u0005\u0007%s", "0", collection);
            return false;
        }
        boolean C = C(B);
        if (C) {
            for (LocalComponentInfo localComponentInfo3 : collection) {
                LocalComponentInfo localComponentInfo4 = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, localComponentInfo3.uniqueName);
                if (localComponentInfo4 != null) {
                    localComponentInfo4.upgradeType = localComponentInfo3.upgradeType;
                    localComponentInfo4.mcmGroupEnName = localComponentInfo3.mcmGroupEnName;
                    localComponentInfo4.basicInfoMd5 = localComponentInfo3.basicInfoMd5;
                    localComponentInfo4.schemas = localComponentInfo3.schemas;
                    localComponentInfo4.isFileSeparatePatching = localComponentInfo3.isFileSeparatePatching;
                    localComponentInfo4.isUsedFileSeparatePatch = localComponentInfo3.isUsedFileSeparatePatch;
                }
                if (localComponentInfo4 != null) {
                    y(localComponentInfo4, "update_event");
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(o());
                while (V2.hasNext()) {
                    a.InterfaceC0470a interfaceC0470a = (a.InterfaceC0470a) V2.next();
                    if (interfaceC0470a != null) {
                        interfaceC0470a.h(localComponentInfo3, true);
                    }
                }
            }
        }
        this.u.g("updateLocalComponents");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yT\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(collection.size()), Boolean.valueOf(C));
        return C;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public void i(String str, boolean z, Boolean bool) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), bool}, this, k, false, 4456).f1422a) {
            return;
        }
        b.a(this, str, z, bool);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a
    public void j(a.InterfaceC0470a interfaceC0470a) {
        if (com.android.efix.d.c(new Object[]{interfaceC0470a}, this, k, false, 4444).f1422a) {
            return;
        }
        synchronized (this.w) {
            this.w.add(interfaceC0470a);
        }
    }

    public synchronized void m() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 4447).f1422a) {
            return;
        }
        if (this.v) {
            return;
        }
        this.v = true;
        z();
    }

    public File n(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, k, false, 4451);
        if (c.f1422a) {
            return (File) c.b;
        }
        return new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str2), str + File.separator + str2 + ".manifest");
    }

    public List<a.InterfaceC0470a> o() {
        ArrayList arrayList;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 4455);
        if (c.f1422a) {
            return (List) c.b;
        }
        synchronized (this.w) {
            arrayList = new ArrayList(this.w);
        }
        return arrayList;
    }

    public d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.t = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("Vita", true, null);
        x();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072uU\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        j(new a.InterfaceC0470a() { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.d.1
            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void b(LocalComponentInfo localComponentInfo, boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072vw\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void d(LocalComponentInfo localComponentInfo, boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072uS\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void e(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072vt\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, localComponentInfo2, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void f(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072vu\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, localComponentInfo2, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void h(LocalComponentInfo localComponentInfo, boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072w8\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, Boolean.valueOf(z));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void g(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                c.e(this, localComponentInfo, localComponentInfo2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            com.xunmeng.pinduoduo.arch.vita.b.a.d().p().a(localComponentInfo.getCompId()).d();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Aa\u0005\u0007%s", "0", localComponentInfo.getCompIdMd5());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void q(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (localComponentInfo.isUsedFileSeparatePatch && t.a() && !com.xunmeng.pinduoduo.arch.vita.b.a.j().c(localComponentInfo.uniqueName)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072AC\u0005\u0007%s", "0", localComponentInfo.uniqueName);
                com.xunmeng.pinduoduo.arch.vita.b.a.m().A(localComponentInfo.uniqueName);
            }
        }
    }
}
