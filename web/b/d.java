package com.xunmeng.pinduoduo.web.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.b.a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.m;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    private i i;
    private boolean j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f25935a = new d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(List list, String str) {
        String str2;
        String str3;
        String str4;
        String str5 = "0";
        if (list != null && l.u(list) != 0) {
            if (FileTypeUtils.a(r.a(str).getPath()) != FileTypeUtils.FileType.html) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Q0", "0");
                return;
            }
            long m = l.m(str);
            long u = l.u(list);
            String obj = list.toString();
            long m2 = l.m(obj);
            k();
            i iVar = this.i;
            if (iVar == null) {
                str2 = "0";
                str3 = str2;
            } else {
                if (iVar.b == -1 || m <= this.i.b) {
                    str4 = "0";
                } else {
                    str4 = "1";
                }
                if (this.i.d == -1 || u <= this.i.d) {
                    str3 = "0";
                } else {
                    str3 = "1";
                }
                if (this.i.c == -1 || m2 <= this.i.c) {
                    str2 = "0";
                    str5 = str4;
                } else {
                    str5 = str4;
                    str2 = "1";
                }
            }
            c.a(new a.C0944a().s("1").k(str5).l(str2).m(str3).n(str).p(m).q(u).r(obj).t());
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075PZ", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, String str2, String str3) {
        this.j = false;
    }

    private void k() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.i = new i();
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.header_length_limits", com.pushsdk.a.d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075P0\u0005\u0007%s", "0", y);
        try {
            if (!TextUtils.isEmpty(y)) {
                this.i = (i) com.xunmeng.pinduoduo.apm.common.utils.g.d(y, i.class);
                com.xunmeng.pinduoduo.apollo.a.l().w("web.header_length_limits", new com.xunmeng.pinduoduo.apollo.g.f(this) { // from class: com.xunmeng.pinduoduo.web.b.e

                    /* renamed from: a  reason: collision with root package name */
                    private final d f25936a;

                    @Override // com.xunmeng.pinduoduo.apollo.g.f
                    public void onConfigChanged(String str, String str2, String str3) {
                        this.f25936a.h(str, str2, str3);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25936a = this;
                    }
                });
            }
        } catch (Exception unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075P8", "0");
        }
    }

    private d() {
        this.j = false;
    }

    public void b(final List<m> list, final String str) {
        if (!c.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075P9", "0");
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "HeaderInterceptorModel#monitorRequestCookie", new Runnable(this, list, str) { // from class: com.xunmeng.pinduoduo.web.b.f

                /* renamed from: a  reason: collision with root package name */
                private final d f25937a;
                private final List b;
                private final String c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25937a.g(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25937a = this;
                    this.b = list;
                    this.c = str;
                }
            });
        }
    }

    public void c(final Map<String, String> map, final String str) {
        if (!c.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PQ", "0");
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "HeaderInterceptorModel#monitorRequestHeaders", new Runnable(this, str, map) { // from class: com.xunmeng.pinduoduo.web.b.g

                /* renamed from: a  reason: collision with root package name */
                private final d f25938a;
                private final String b;
                private final Map c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25938a.f(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25938a = this;
                    this.b = str;
                    this.c = map;
                }
            });
        }
    }

    public void d(final String str, final List<m> list) {
        if (!c.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PR", "0");
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "HeaderInterceptorModel#monitorSetCookieFromResponse", new Runnable(this, str, list) { // from class: com.xunmeng.pinduoduo.web.b.h

                /* renamed from: a  reason: collision with root package name */
                private final d f25939a;
                private final String b;
                private final List c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25939a.e(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25939a = this;
                    this.b = str;
                    this.c = list;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str, List list) {
        k();
        i iVar = this.i;
        if (iVar != null && iVar.e != null) {
            HashSet hashSet = new HashSet(this.i.e);
            if (str != null && list != null) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    m mVar = (m) V.next();
                    if (TextUtils.equals(mVar.g(), "/")) {
                        c.b("2", str, mVar);
                    }
                    if (hashSet.contains(mVar.a())) {
                        c.b(GalerieService.APPID_C, str, mVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(String str, Map map) {
        String str2;
        String str3;
        long m = l.m(map.toString());
        long m2 = l.m(str);
        k();
        i iVar = this.i;
        String str4 = "0";
        if (iVar == null) {
            str2 = "0";
        } else {
            if (iVar.f25940a == -1 || m <= this.i.f25940a) {
                str3 = "0";
            } else {
                str3 = "1";
            }
            if (this.i.b != -1 && m2 > this.i.b) {
                str4 = str3;
                str2 = "1";
            } else {
                str4 = str3;
                str2 = "0";
            }
        }
        c.a(new a.C0944a().s("1").j(str4).k(str2).n(str).o(m).p(m2).t());
    }

    public static d a() {
        return a.f25935a;
    }
}
