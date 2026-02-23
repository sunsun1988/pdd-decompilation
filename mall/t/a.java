package com.xunmeng.pinduoduo.mall.t;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String a(String str, String str2) {
        com.xunmeng.pinduoduo.arch.vita.fs.d.a x = k.a().x(str);
        String str3 = null;
        if (x != null) {
            File f = x.f(str2);
            if (f != null) {
                try {
                    str3 = com.xunmeng.pinduoduo.basekit.d.a.a(f.getCanonicalPath());
                } catch (IOException e) {
                    Logger.i("ComponentDataUtil", e);
                }
            }
            x.k();
            return str3;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Va", "0");
        return null;
    }

    public static void b(final com.xunmeng.pinduoduo.mall.a.c cVar, final List<String> list) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Mall, "ComponentDataUtil#fetchCollectAssistanceLegoV3", new Runnable(list, cVar) { // from class: com.xunmeng.pinduoduo.mall.t.b

            /* renamed from: a  reason: collision with root package name */
            private final List f17871a;
            private final com.xunmeng.pinduoduo.mall.a.c b;

            @Override // java.lang.Runnable
            public void run() {
                a.c(this.f17871a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17871a = list;
                this.b = cVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(List list, final com.xunmeng.pinduoduo.mall.a.c cVar) {
        com.xunmeng.pinduoduo.arch.vita.fs.d.a x = k.a().x("com.xunmeng.pinduoduo.androidMallResource");
        final ArrayList arrayList = new ArrayList();
        if (x != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                File f = x.f((String) V.next());
                if (f != null) {
                    try {
                        arrayList.add(com.xunmeng.pinduoduo.basekit.d.a.a(f.getCanonicalPath()));
                    } catch (Throwable th) {
                        arrayList.add(com.pushsdk.a.d);
                        Logger.i("ComponentDataUtil", th);
                    }
                }
            }
            x.k();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Vb", "0");
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "ComponentDataUtil#fetchCollectAssistanceLegoV3", new Runnable(cVar, arrayList) { // from class: com.xunmeng.pinduoduo.mall.t.c

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.mall.a.c f17872a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f17872a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17872a = cVar;
                this.b = arrayList;
            }
        });
    }
}
