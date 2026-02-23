package com.xunmeng.pinduoduo.fastjs.b;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.fastjs.d.a;
import com.xunmeng.pinduoduo.fastjs.utils.q;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static volatile c d;
    private final Map<String, Long> e = new HashMap();

    private boolean m(File file) {
        if (file == null || !l.G(file)) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        boolean b = q.b(file);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073nZ\u0005\u0007%s\u0005\u0007%b", "0", absolutePath, Boolean.valueOf(b));
        MMKVCompat.m(MMKVModuleSource.Web, "fastjs_web_clear_check_module", true).putLong("fastjs_clear_large_file_last_time", System.currentTimeMillis());
        return b;
    }

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    d = new c();
                }
            }
        }
        return d;
    }

    private boolean g() {
        if (System.currentTimeMillis() - MMKVCompat.m(MMKVModuleSource.Web, "fastjs_web_clear_check_module", true).getLong("fastjs_clear_large_file_last_time", 0L) > com.xunmeng.pinduoduo.fastjs.d.a.a().d()) {
            return true;
        }
        return false;
    }

    private List<Pair<File, Long>> h(File file) {
        if (file != null && l.G(file) && file.isDirectory()) {
            return j(Arrays.asList(file.listFiles()), true);
        }
        return null;
    }

    private void k(Pair<File, Long> pair) {
        File file = (File) pair.first;
        if (file != null && l.G(file)) {
            l(file.getAbsolutePath(), (Long) pair.second);
        }
    }

    private long n(File file) {
        if (file != null) {
            Long l = (Long) l.h(this.e, file.getAbsolutePath());
            if (l != null) {
                return p.c(l);
            }
        }
        long b = com.xunmeng.pinduoduo.fastjs.d.a.a().b();
        if (b <= 0) {
            return 1073741824L;
        }
        return b;
    }

    private c() {
    }

    private void f(List<Pair<File, Long>> list) {
        File file;
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(list)) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Pair<File, Long> pair = (Pair) V.next();
            if (pair != null && (file = (File) pair.first) != null && l.G(file)) {
                k(pair);
            }
        }
    }

    private List<Pair<File, Long>> i() {
        return j(o(), false);
    }

    private List<Pair<File, Long>> j(List<File> list, boolean z) {
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            File file = (File) V.next();
            if (l.G(file)) {
                if (z) {
                    long a2 = q.a(file);
                    if (a2 >= n(file)) {
                        arrayList.add(Pair.create(file, Long.valueOf(a2)));
                    }
                } else {
                    arrayList.add(Pair.create(file, 0L));
                }
            }
        }
        return arrayList;
    }

    private void l(String str, Long l) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "path_sub_file_0", str);
        l.I(hashMap2, "length_sub_file_0", l);
        com.aimi.android.common.cmt.a.a().E(10833L, null, hashMap, hashMap2);
    }

    private List<File> o() {
        List<String> e = com.xunmeng.pinduoduo.fastjs.d.a.a().e();
        if (e.isEmpty()) {
            return null;
        }
        String e2 = a.e();
        if (TextUtils.isEmpty(e2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(e);
        while (V.hasNext()) {
            arrayList.add(new File(e2 + File.separator + ((String) V.next())));
        }
        return arrayList;
    }

    private List<File> p() {
        String e = a.e();
        ArrayList arrayList = null;
        if (!TextUtils.isEmpty(e)) {
            List<String> c = com.xunmeng.pinduoduo.fastjs.d.a.a().c();
            if (!c.isEmpty()) {
                arrayList = new ArrayList();
                Iterator V = l.V(c);
                while (V.hasNext()) {
                    File file = new File(e + File.separator + ((String) V.next()));
                    if (l.G(file) && file.isDirectory()) {
                        arrayList.add(file);
                    }
                }
            }
            List<a.C0635a> f = com.xunmeng.pinduoduo.fastjs.d.a.a().f();
            if (!f.isEmpty()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Iterator V2 = l.V(f);
                while (V2.hasNext()) {
                    a.C0635a c0635a = (a.C0635a) V2.next();
                    String str = e + File.separator + c0635a.a();
                    File file2 = new File(str);
                    if (l.G(file2) && file2.isDirectory()) {
                        arrayList.add(file2);
                        l.I(this.e, str, Long.valueOf(c0635a.b()));
                    }
                }
            }
        }
        return arrayList;
    }

    public void b() {
        if (!h.g(m.j().y("mc_enable_clear_web_max_cache_5940", "false"))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073nw", "0");
        } else {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("WebClearCheckHelper#tryClearUselessWebFile", new Runnable(this) { // from class: com.xunmeng.pinduoduo.fastjs.b.d

                /* renamed from: a  reason: collision with root package name */
                private final c f14902a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14902a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14902a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        File file;
        try {
            if (!g()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073od", "0");
                return;
            }
            List<Pair<File, Long>> i = i();
            if (!com.xunmeng.pinduoduo.fastjs.utils.b.a(i)) {
                for (Pair<File, Long> pair : i) {
                    if (pair != null && (file = (File) pair.first) != null && file.exists()) {
                        boolean m = m(file);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073oG\u0005\u0007%b", "0", Boolean.valueOf(m));
                        if (m) {
                            l(file.getAbsolutePath(), 0L);
                        }
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073oH", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073oI", "0");
            List<File> p = p();
            if (!com.xunmeng.pinduoduo.fastjs.utils.b.a(p)) {
                for (File file2 : p) {
                    f(h(file2));
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073oJ", "0");
            }
        } catch (Throwable th) {
            Logger.e("FastJs.WebClearCheckHelper", "tryClearUselessWebFile", th);
        }
    }
}
