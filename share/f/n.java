package com.xunmeng.pinduoduo.share.f;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.share.aa;
import com.xunmeng.pinduoduo.share.aj;
import com.xunmeng.pinduoduo.share.utils.ac;
import com.xunmeng.pinduoduo.share.utils.v;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n {
    private final int n;
    private final com.xunmeng.pinduoduo.share.b.a o;

    private void p(Context context, String str, aa<aj> aaVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Tn\u0005\u0007%s", "0", str);
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074To", "0");
            aaVar.a(aj.h(2));
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setClassName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI");
        intent.setFlags(1073741824);
        intent.setType("text/*");
        intent.putExtra("android.intent.extra.TEXT", str);
        u(context, intent, aaVar);
    }

    private void q(final Context context, String str, final aa<aj> aaVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074U0\u0005\u0007%s", "0", str);
        final Intent intent = new Intent("android.intent.action.SEND");
        intent.setClassName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI");
        intent.setType("image/*");
        t(Collections.singletonList(str), new com.xunmeng.pinduoduo.share.a.c(this, intent, context, aaVar) { // from class: com.xunmeng.pinduoduo.share.f.o
            private final n b;
            private final Intent c;
            private final Context d;
            private final aa e;

            @Override // com.xunmeng.pinduoduo.share.a.c
            public void a(Object obj) {
                this.b.m(this.c, this.d, this.e, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = intent;
                this.d = context;
                this.e = aaVar;
            }
        });
    }

    private void r(final Context context, List<String> list, final aa<aj> aaVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074U4\u0005\u0007%s", "0", list);
        final Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setClassName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI");
        intent.setType("image/*");
        t(list, new com.xunmeng.pinduoduo.share.a.c(this, intent, context, aaVar) { // from class: com.xunmeng.pinduoduo.share.f.p
            private final n b;
            private final Intent c;
            private final Context d;
            private final aa e;

            @Override // com.xunmeng.pinduoduo.share.a.c
            public void a(Object obj) {
                this.b.l(this.c, this.d, this.e, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = intent;
                this.d = context;
                this.e = aaVar;
            }
        });
    }

    private void s(final Context context, String str, String str2, final aa<aj> aaVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074U5\u0005\u0007%s\u0005\u0007%s", "0", str2, str);
        final Intent intent = new Intent("android.intent.action.SEND");
        intent.setClassName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareToTimeLineUI");
        intent.setType("image/*");
        intent.putExtra("Kdescription", str);
        t(Collections.singletonList(str2), new com.xunmeng.pinduoduo.share.a.c(this, intent, context, aaVar) { // from class: com.xunmeng.pinduoduo.share.f.q
            private final n b;
            private final Intent c;
            private final Context d;
            private final aa e;

            @Override // com.xunmeng.pinduoduo.share.a.c
            public void a(Object obj) {
                this.b.k(this.c, this.d, this.e, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = intent;
                this.d = context;
                this.e = aaVar;
            }
        });
    }

    private void t(final List<String> list, final com.xunmeng.pinduoduo.share.a.c<List<Uri>> cVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074U6\u0005\u0007%s", "0", list);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            v.c(new com.xunmeng.pinduoduo.share.a.b() { // from class: com.xunmeng.pinduoduo.share.f.n.1
                @Override // com.xunmeng.pinduoduo.share.a.b
                public void f() {
                    n.this.f(list, cVar);
                }

                @Override // com.xunmeng.pinduoduo.share.a.b
                public void g() {
                    cVar.a(null);
                }
            });
        } else {
            f(list, cVar);
        }
    }

    public static n a(int i, com.xunmeng.pinduoduo.share.b.a aVar) {
        return new n(i, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(List list, final List list2, final com.xunmeng.pinduoduo.share.a.c cVar) {
        final CountDownLatch countDownLatch = new CountDownLatch(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            v.f((String) V.next(), new com.xunmeng.pinduoduo.share.a.c(list2, countDownLatch) { // from class: com.xunmeng.pinduoduo.share.f.t
                private final List b;
                private final CountDownLatch c;

                @Override // com.xunmeng.pinduoduo.share.a.c
                public void a(Object obj) {
                    n.j(this.b, this.c, (com.xunmeng.pinduoduo.sensitive_api.storage.j) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = list2;
                    this.c = countDownLatch;
                }
            });
        }
        try {
            countDownLatch.await();
        } catch (Exception e) {
            Logger.e("AppShare.WXSystemShare", "await failed", e);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) != com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074UH\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list2)));
            list2.clear();
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("WXSystemShare#getSingleUri#1", new Runnable(cVar, list2) { // from class: com.xunmeng.pinduoduo.share.f.u

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.share.a.c f20764a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f20764a.a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20764a = cVar;
                this.b = list2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(List list, CountDownLatch countDownLatch, com.xunmeng.pinduoduo.sensitive_api.storage.j jVar) {
        Logger.logI("AppShare.WXSystemShare", "callback, uri:" + jVar.c, "0");
        if (!TextUtils.isEmpty(jVar.c)) {
            list.add(com.xunmeng.pinduoduo.aop_defensor.r.a(jVar.c));
        }
        countDownLatch.countDown();
    }

    private void u(final Context context, final Intent intent, final aa<aj> aaVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074UD", "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "AppShare#startActivity", new Runnable(this, context, intent, aaVar) { // from class: com.xunmeng.pinduoduo.share.f.s

            /* renamed from: a  reason: collision with root package name */
            private final n f20763a;
            private final Context b;
            private final Intent c;
            private final aa d;

            @Override // java.lang.Runnable
            public void run() {
                this.f20763a.g(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20763a = this;
                this.b = context;
                this.c = intent;
                this.d = aaVar;
            }
        });
    }

    public void f(final List<String> list, final com.xunmeng.pinduoduo.share.a.c<List<Uri>> cVar) {
        final ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT < 24) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                arrayList.add(Uri.fromFile(new File((String) V.next())));
            }
            cVar.a(arrayList);
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "WXSystemShare#getSingleUri", new Runnable(list, arrayList, cVar) { // from class: com.xunmeng.pinduoduo.share.f.r

            /* renamed from: a  reason: collision with root package name */
            private final List f20762a;
            private final List b;
            private final com.xunmeng.pinduoduo.share.a.c c;

            @Override // java.lang.Runnable
            public void run() {
                n.h(this.f20762a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20762a = list;
                this.b = arrayList;
                this.c = cVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Context context, Intent intent, aa aaVar) {
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.share.wx.WXSystemShare#lambda$startActivity$6$WXSystemShare");
            ac.b(this.n, this.o, false);
            aaVar.a(aj.h(1));
        } catch (Exception e) {
            Logger.e("AppShare.WXSystemShare", "start activity failed", e);
            aaVar.a(aj.i(2, 5));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Intent intent, Context context, aa aaVar, List list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0 && com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0) != null) {
            intent.putExtra("android.intent.extra.STREAM", (Parcelable) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            u(context, intent, aaVar);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vh", "0");
        aaVar.a(aj.i(2, 2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Intent intent, Context context, aa aaVar, List list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", (ArrayList) list);
            u(context, intent, aaVar);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vi", "0");
        aaVar.a(aj.i(2, 4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(Intent intent, Context context, aa aaVar, List list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0 && com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0) != null) {
            intent.putExtra("android.intent.extra.STREAM", (Parcelable) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            u(context, intent, aaVar);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vh", "0");
        aaVar.a(aj.i(2, 2));
    }

    private n(int i, com.xunmeng.pinduoduo.share.b.a aVar) {
        this.n = i;
        this.o = aVar;
    }

    public void e(Context context, String str, String str2, aa<aj> aaVar) {
        s(context, str, str2, aaVar);
    }

    public void b(Context context, String str, aa<aj> aaVar) {
        p(context, str, aaVar);
    }

    public void c(Context context, String str, aa<aj> aaVar) {
        q(context, str, aaVar);
    }

    public void d(Context context, List<String> list, aa<aj> aaVar) {
        r(context, list, aaVar);
    }
}
