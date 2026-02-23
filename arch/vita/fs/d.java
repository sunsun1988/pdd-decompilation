package com.xunmeng.pinduoduo.arch.vita.fs;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.fs.c.e;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.n.m;
import com.xunmeng.pinduoduo.arch.vita.utils.k;
import com.xunmeng.pinduoduo.arch.vita.utils.q;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private final Map<String, a> d = new ConcurrentHashMap();
    private final List<String> e = new ArrayList();
    private final e f = e.a(new File(com.xunmeng.pinduoduo.arch.vita.b.a.A(), "gc.vlock"));
    private final al g;
    private final com.xunmeng.pinduoduo.arch.vita.fs.b.a h;
    private final m i;

    private void k(String str) {
        com.xunmeng.pinduoduo.arch.vita.b.a.k().a("deletableManualComponents", null, q.a("deletedFile", str).c(), null, null);
    }

    public a a(String str) {
        a aVar;
        a aVar2 = (a) l.h(this.d, str);
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (str.intern()) {
            aVar = (a) l.h(this.d, str);
            if (aVar == null) {
                aVar = new a(this, this.h, this.g, str, this.e.contains(str), this.i);
                l.I(this.d, str, aVar);
            }
        }
        return aVar;
    }

    public void b() {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072uZ", "0");
        if (!c().e("componentFileSystem#gc", 1000L)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072v0", "0");
            return;
        }
        Collection<LocalComponentInfo> a2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().a();
        if (a2.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072vg", "0");
            c().g("componentFileSystem#gc");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vE\u0005\u0007%s", "0", Integer.valueOf(a2.size()));
        HashSet hashSet = new HashSet();
        for (LocalComponentInfo localComponentInfo : a2) {
            if (localComponentInfo.useNewDir) {
                if (localComponentInfo.uniqueName != null && localComponentInfo.dirName != null) {
                    hashSet.add(localComponentInfo.uniqueName);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072vF\u0005\u0007%s", "0", localComponentInfo.dirName);
                }
                File[] listFiles = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z(), localComponentInfo.uniqueName).listFiles();
                if (listFiles != null && listFiles.length != 0) {
                    for (File file : listFiles) {
                        if (file.isFile()) {
                            com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, "com.xunmeng.pinduoduo.arch.vita.fs.ComponentFileSystem");
                            k(file.getAbsolutePath());
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072wj\u0005\u0007%s", "0", file.getAbsolutePath());
                        }
                        if (!l(localComponentInfo.getCompId(), file.getName())) {
                            com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, "com.xunmeng.pinduoduo.arch.vita.fs.ComponentFileSystem");
                            k(file.getAbsolutePath());
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072wy\u0005\u0007%s\u0005\u0007%s", "0", file.getAbsolutePath(), localComponentInfo.getCompId());
                        }
                    }
                    if (k.a(localComponentInfo.uniqueName)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072wz\u0005\u0007%s", "0", localComponentInfo.uniqueName);
                    } else {
                        com.xunmeng.pinduoduo.arch.vita.fs.manifest.a a3 = com.xunmeng.pinduoduo.arch.vita.b.a.t().a(localComponentInfo.uniqueName);
                        if (a3 != null && !a3.a().isEmpty()) {
                            z.e(new File(com.xunmeng.pinduoduo.arch.vita.b.a.z(), localComponentInfo.dirName), new HashSet(a3.a()));
                        } else {
                            Logger.logW(com.pushsdk.a.d, "\u0005\u00072wO", "0");
                        }
                    }
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072vX\u0005\u0007%s", "0", localComponentInfo.uniqueName);
                }
            }
        }
        File[] listFiles2 = com.xunmeng.pinduoduo.arch.vita.b.a.z().listFiles();
        if (listFiles2 != null && listFiles2.length != 0) {
            for (File file2 : listFiles2) {
                if (file2.isFile()) {
                    com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file2, "com.xunmeng.pinduoduo.arch.vita.fs.ComponentFileSystem");
                    k(file2.getAbsolutePath());
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072wQ\u0005\u0007%s", "0", file2.getAbsolutePath());
                } else {
                    String name = file2.getName();
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (l.R((String) it.next(), name)) {
                                z = false;
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file2, "com.xunmeng.pinduoduo.arch.vita.fs.ComponentFileSystem");
                        k(file2.getAbsolutePath());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072x4\u0005\u0007%s", "0", file2.getAbsolutePath());
                    }
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072x5", "0");
            c().g("componentFileSystem#gc");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072wP", "0");
        c().g("componentFileSystem#gc");
    }

    public d(com.xunmeng.pinduoduo.arch.vita.fs.b.a aVar, al alVar, m mVar) {
        this.g = alVar;
        this.h = aVar;
        this.i = mVar;
        j();
    }

    private void j() {
        List fromJson2List = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.arch.vita.b.a.h().b("component.vita_comp_file_check_white_list", com.pushsdk.a.d), String.class);
        if (!ac.a(fromJson2List)) {
            this.e.addAll(fromJson2List);
        }
    }

    private boolean l(String str, String str2) {
        LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(str);
        if (b != null && !com.xunmeng.pinduoduo.vita.patch.b.d.b(b.version) && l.R(b.version, str2)) {
            return true;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.d().z().d(str, str2);
    }

    public e c() {
        return this.f;
    }
}
