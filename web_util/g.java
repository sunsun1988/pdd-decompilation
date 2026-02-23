package com.xunmeng.pinduoduo.web_util;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.cache.a;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static g f26173a = new g();
    private com.xunmeng.pinduoduo.basekit.cache.a f;

    private void g() {
        try {
            File file = new File(com.xunmeng.pinduoduo.aop_defensor.l.E(NewBaseApplication.getContext()), "remote_resource_preload_cache");
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.web_util.c_6#a");
            }
            this.f = com.xunmeng.pinduoduo.basekit.cache.a.j(file, 1, 1, 2097152L);
        } catch (IOException e) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00076bi\u0005\u0007%s", "0", Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str, String str2) {
        OutputStream outputStream = null;
        try {
            try {
            } catch (Exception e) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u00076bZ\u0005\u0007%s", "0", Log.getStackTraceString(e));
            }
            if (TextUtils.equals(c(str), str2)) {
                return;
            }
            a.C0485a r = this.f.r(h(str));
            if (r != null) {
                outputStream = r.c(0);
                outputStream.write(str2.getBytes());
                r.e();
            }
            this.f.x();
        } finally {
            com.android.meco.base.utils.c.a(outputStream);
        }
    }

    private String h(String str) {
        return MD5Utils.digest(str) + com.pushsdk.a.d;
    }

    private static String i(List<String> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str)) {
                    sb.append(",,");
                    sb.append(str);
                }
            }
            return sb.substring(com.xunmeng.pinduoduo.aop_defensor.l.m(",,"));
        }
        return com.pushsdk.a.d;
    }

    public void b(final String str, List<String> list) {
        com.xunmeng.pinduoduo.basekit.cache.a aVar = this.f;
        if (aVar != null && !aVar.p()) {
            if (list == null) {
                list = new ArrayList<>();
            }
            final String i = i(list);
            ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "ComponentPreloadConfigDiskLruCache#saveToDisk", new Runnable(this, str, i) { // from class: com.xunmeng.pinduoduo.web_util.h

                /* renamed from: a  reason: collision with root package name */
                private final g f26174a;
                private final String b;
                private final String c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26174a.e(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26174a = this;
                    this.b = str;
                    this.c = i;
                }
            });
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076bj", "0");
    }

    public List<String> d(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        String c = c(str);
        if (TextUtils.isEmpty(c)) {
            return arrayList;
        }
        return Arrays.asList(com.xunmeng.pinduoduo.aop_defensor.l.k(c, ",,"));
    }

    private g() {
        g();
    }

    public String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            a.b n = this.f.n(h(str));
            if (n == null) {
                return null;
            }
            return n.d(0);
        } catch (Exception e) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00076bT\u0005\u0007%s", "0", Log.getStackTraceString(e));
            return null;
        }
    }
}
