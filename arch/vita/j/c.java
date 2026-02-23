package com.xunmeng.pinduoduo.arch.vita.j;

import android.net.Uri;
import android.os.SystemClock;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.vita.ac;
import com.xunmeng.pinduoduo.arch.vita.af;
import com.xunmeng.pinduoduo.arch.vita.am;
import com.xunmeng.pinduoduo.arch.vita.an;
import com.xunmeng.pinduoduo.arch.vita.database.uri.UriInfo;
import com.xunmeng.pinduoduo.arch.vita.j.c;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.n.t;
import com.xunmeng.pinduoduo.arch.vita.utils.w;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements ac {
    public static com.android.efix.a b;
    private final an l;
    private final am m;
    private final t n;
    private final com.xunmeng.pinduoduo.arch.vita.fs.b.a o;
    private final com.xunmeng.pinduoduo.arch.vita.n.m p;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private class a implements ac.a {
        public static com.android.efix.a c;
        private final b e = new b();

        @Override // com.xunmeng.pinduoduo.arch.vita.ac.a
        public com.xunmeng.pinduoduo.arch.vita.model.c b(String str) {
            com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, c, false, 4486);
            if (c2.f1422a) {
                return (com.xunmeng.pinduoduo.arch.vita.model.c) c2.b;
            }
            this.e.b = Collections.singletonList(str);
            return (com.xunmeng.pinduoduo.arch.vita.model.c) com.xunmeng.pinduoduo.aop_defensor.l.h(c.this.c(this.e), str);
        }

        public a() {
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.ac.a
        public ac.a a(String str) {
            this.e.c = str;
            return this;
        }
    }

    private void r(final b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, b, false, 4481).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaUriLoaderImpl#mainThreadBlockedReport", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.arch.vita.j.i

            /* renamed from: a  reason: collision with root package name */
            private final c f8559a;
            private final c.b b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8559a.f(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8559a = this;
                this.b = bVar;
            }
        });
    }

    private String t(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 4484);
        if (c.f1422a) {
            return (String) c.b;
        }
        Uri a2 = r.a(str);
        String str2 = a2.getHost() + a2.getPath();
        if (!str2.startsWith("../") && !str2.contains("/../")) {
            return str2;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072Cx\u0005\u0007%s", "0", str2);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.ac
    public ac.a a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 4478);
        if (c.f1422a) {
            return (ac.a) c.b;
        }
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(UriInfo uriInfo, String str, long j, long j2, long j3, long j4) {
        u(uriInfo.relativePath, uriInfo.absolutePath, uriInfo.compId, null, str, true, j - j2, j3 - j4);
    }

    private Map<String, com.xunmeng.pinduoduo.arch.vita.model.c> q(List<Pair<String, UriInfo>> list, final long j, Queue<Runnable> queue) {
        HashMap hashMap;
        long j2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Long(j), queue}, this, b, false, 4480);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap2 = new HashMap();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Pair pair = (Pair) V.next();
            final long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            String str = (String) pair.first;
            final UriInfo uriInfo = (UriInfo) pair.second;
            final String scheme = r.a(str).getScheme();
            queue.add(new Runnable(scheme) { // from class: com.xunmeng.pinduoduo.arch.vita.j.e

                /* renamed from: a  reason: collision with root package name */
                private final String f8555a;

                @Override // java.lang.Runnable
                public void run() {
                    p.b("onReadNewProcessBegin", this.f8555a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8555a = scheme;
                }
            });
            if (uriInfo.compId != null && uriInfo.relativePath != null && uriInfo.absolutePath != null && uriInfo.version != null) {
                if (!this.n.a(uriInfo.compId, uriInfo.version)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072Bk\u0005\u0007%s", "0", uriInfo);
                } else {
                    File file = new File(uriInfo.absolutePath);
                    if (!file.isFile()) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072Bl\u0005\u0007%s", "0", uriInfo);
                        queue.add(new Runnable(scheme, uriInfo) { // from class: com.xunmeng.pinduoduo.arch.vita.j.f

                            /* renamed from: a  reason: collision with root package name */
                            private final String f8556a;
                            private final UriInfo b;

                            @Override // java.lang.Runnable
                            public void run() {
                                p.d("fileNotFound", this.f8556a, this.b.compId);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f8556a = scheme;
                                this.b = uriInfo;
                            }
                        });
                    } else if (uriInfo.length != -1 && uriInfo.length != file.length()) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072Bq\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(file.length()), uriInfo);
                        queue.add(new Runnable(scheme, uriInfo) { // from class: com.xunmeng.pinduoduo.arch.vita.j.g

                            /* renamed from: a  reason: collision with root package name */
                            private final String f8557a;
                            private final UriInfo b;

                            @Override // java.lang.Runnable
                            public void run() {
                                p.d("lengthValidateFail", this.f8557a, this.b.compId);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f8557a = scheme;
                                this.b = uriInfo;
                            }
                        });
                    } else {
                        LocalComponentInfo b2 = this.o.b(uriInfo.compId);
                        if (b2 != null && j$$ExternalSynthetic0.m0(uriInfo.version, b2.version)) {
                            j2 = b2.getInstallTime();
                        } else {
                            j2 = 0;
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, str, new com.xunmeng.pinduoduo.arch.vita.model.c(uriInfo, j2));
                        final long currentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
                        final long uptimeMillis = SystemClock.uptimeMillis();
                        hashMap = hashMap2;
                        queue.add(new Runnable(this, uriInfo, scheme, currentThreadTimeMillis2, currentThreadTimeMillis, uptimeMillis, j) { // from class: com.xunmeng.pinduoduo.arch.vita.j.h

                            /* renamed from: a  reason: collision with root package name */
                            private final c f8558a;
                            private final UriInfo b;
                            private final String c;
                            private final long d;
                            private final long e;
                            private final long f;
                            private final long g;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f8558a.g(this.b, this.c, this.d, this.e, this.f, this.g);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f8558a = this;
                                this.b = uriInfo;
                                this.c = scheme;
                                this.d = currentThreadTimeMillis2;
                                this.e = currentThreadTimeMillis;
                                this.f = uptimeMillis;
                                this.g = j;
                            }
                        });
                    }
                }
            } else {
                hashMap = hashMap2;
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072AG\u0005\u0007%s", "0", uriInfo);
            }
            hashMap2 = hashMap;
        }
        return hashMap2;
    }

    private Map<String, com.xunmeng.pinduoduo.arch.vita.model.c> s(List<String> list, final String str, final long j, Queue<Runnable> queue) {
        String str2;
        HashMap hashMap;
        Queue<Runnable> queue2;
        c cVar = this;
        String str3 = str;
        Queue<Runnable> queue3 = queue;
        int i = 1;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str3, new Long(j), queue3}, cVar, b, false, 4482);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap2 = new HashMap();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str4 = (String) V.next();
            final long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            if (str4 != null) {
                str2 = r.a(str4).getScheme();
            } else {
                str2 = null;
            }
            final String str5 = str2;
            queue3.add(new Runnable(str5) { // from class: com.xunmeng.pinduoduo.arch.vita.j.j

                /* renamed from: a  reason: collision with root package name */
                private final String f8560a;

                @Override // java.lang.Runnable
                public void run() {
                    p.b("onReadOldProcessBegin", this.f8560a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8560a = str5;
                }
            });
            if (str4 != null && !TextUtils.isEmpty(str4)) {
                final String t = cVar.t(str4);
                if (t != null) {
                    if (!TextUtils.isEmpty(t)) {
                        com.xunmeng.pinduoduo.arch.vita.model.c b2 = cVar.m.b(str3, t);
                        if (b2 != null) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, str4, b2);
                        } else {
                            File y = com.xunmeng.pinduoduo.arch.vita.b.a.y();
                            File file = new File(y, str3 + File.separator + t);
                            if (TextUtils.equals(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_opt_uri_loader_is_file_6910", "false"), "true")) {
                                if (file.length() <= 0) {
                                    Object[] objArr = new Object[i];
                                    objArr[0] = t;
                                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072C2\u0005\u0007%s", "0", objArr);
                                } else {
                                    final String absolutePath = file.getAbsolutePath();
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, str4, new com.xunmeng.pinduoduo.arch.vita.model.c(absolutePath));
                                    final long currentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
                                    final long uptimeMillis = SystemClock.uptimeMillis();
                                    hashMap = hashMap2;
                                    queue2 = queue3;
                                    queue2.add(new Runnable(this, t, absolutePath, str, str5, currentThreadTimeMillis2, currentThreadTimeMillis, uptimeMillis, j) { // from class: com.xunmeng.pinduoduo.arch.vita.j.k

                                        /* renamed from: a  reason: collision with root package name */
                                        private final c f8561a;
                                        private final String b;
                                        private final String c;
                                        private final String d;
                                        private final String e;
                                        private final long f;
                                        private final long g;
                                        private final long h;
                                        private final long i;

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            this.f8561a.d(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
                                        }

                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        {
                                            this.f8561a = this;
                                            this.b = t;
                                            this.c = absolutePath;
                                            this.d = str;
                                            this.e = str5;
                                            this.f = currentThreadTimeMillis2;
                                            this.g = currentThreadTimeMillis;
                                            this.h = uptimeMillis;
                                            this.i = j;
                                        }
                                    });
                                }
                            } else if (!file.isFile()) {
                                Object[] objArr2 = new Object[i];
                                objArr2[0] = t;
                                Logger.logW(com.pushsdk.a.d, "\u0005\u00072C2\u0005\u0007%s", "0", objArr2);
                            } else {
                                final String absolutePath2 = file.getAbsolutePath();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, str4, new com.xunmeng.pinduoduo.arch.vita.model.c(absolutePath2));
                                final long currentThreadTimeMillis22 = SystemClock.currentThreadTimeMillis();
                                final long uptimeMillis2 = SystemClock.uptimeMillis();
                                hashMap = hashMap2;
                                queue2 = queue3;
                                queue2.add(new Runnable(this, t, absolutePath2, str, str5, currentThreadTimeMillis22, currentThreadTimeMillis, uptimeMillis2, j) { // from class: com.xunmeng.pinduoduo.arch.vita.j.k

                                    /* renamed from: a  reason: collision with root package name */
                                    private final c f8561a;
                                    private final String b;
                                    private final String c;
                                    private final String d;
                                    private final String e;
                                    private final long f;
                                    private final long g;
                                    private final long h;
                                    private final long i;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        this.f8561a.d(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.f8561a = this;
                                        this.b = t;
                                        this.c = absolutePath2;
                                        this.d = str;
                                        this.e = str5;
                                        this.f = currentThreadTimeMillis22;
                                        this.g = currentThreadTimeMillis;
                                        this.h = uptimeMillis2;
                                        this.i = j;
                                    }
                                });
                            }
                        }
                    }
                } else {
                    cVar = this;
                    str3 = str;
                }
            } else {
                hashMap = hashMap2;
                queue2 = queue3;
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072BX", "0");
            }
            cVar = this;
            queue3 = queue2;
            hashMap2 = hashMap;
            i = 1;
            str3 = str;
        }
        return hashMap2;
    }

    private void u(String str, String str2, String str3, String str4, String str5, boolean z, long j, long j2) {
        String str6;
        List<String> d;
        if (com.android.efix.d.c(new Object[]{str, str2, str3, str4, str5, new Byte(z ? (byte) 1 : (byte) 0), new Long(j), new Long(j2)}, this, b, false, 4485).f1422a || str2 == null) {
            return;
        }
        if (TextUtils.isEmpty(str3) && (d = af.a().d(str4, str)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(d) == 1) {
            str6 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(d, 0);
        } else {
            str6 = str3;
        }
        af.a().b(str6, str);
        com.xunmeng.pinduoduo.arch.vita.inner.k.a().d(str6, str);
        com.xunmeng.pinduoduo.arch.vita.b.a.m().E(str6, str2, str);
        p.c(z ? "onReadNewProcessFinish" : "onReadOldProcessFinish", str5, str6, j, j2);
    }

    public Map<String, com.xunmeng.pinduoduo.arch.vita.model.c> c(b bVar) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, this, b, false, 4479);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072A7\u0005\u0007%s", "0", bVar);
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = new HashMap();
        final Queue<Runnable> linkedList = new LinkedList<>();
        List<Pair<String, UriInfo>> linkedList2 = new LinkedList<>();
        List<String> linkedList3 = new LinkedList<>();
        List<String> list = bVar.b;
        if (list != null && !list.isEmpty()) {
            if (!this.l.b() && z.c()) {
                linkedList3.addAll(list);
                r(bVar);
            } else {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    String str2 = (String) V.next();
                    if (str2 != null) {
                        String scheme = r.a(str2).getScheme();
                        String t = t(str2);
                        if (!TextUtils.isEmpty(scheme) && !TextUtils.isEmpty(t)) {
                            if (com.xunmeng.pinduoduo.aop_defensor.l.R("http", scheme)) {
                                scheme = "https";
                            }
                            String str3 = scheme + "://" + t;
                            com.xunmeng.pinduoduo.arch.vita.model.c a2 = this.m.a(str3);
                            if (a2 != null) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str2, a2);
                            } else {
                                UriInfo c2 = this.l.c(str3);
                                if (c2 != null) {
                                    linkedList2.add(new Pair<>(str2, c2));
                                } else {
                                    linkedList3.add(str2);
                                }
                            }
                        }
                    }
                }
            }
            if (!linkedList2.isEmpty()) {
                hashMap.putAll(q(linkedList2, uptimeMillis, linkedList));
            }
            if (!linkedList3.isEmpty() && (str = bVar.c) != null) {
                hashMap.putAll(s(linkedList3, str, uptimeMillis, linkedList));
            }
            if (!linkedList.isEmpty()) {
                ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaUriLoaderImpl#loadPathByUri", new Runnable(linkedList) { // from class: com.xunmeng.pinduoduo.arch.vita.j.d

                    /* renamed from: a  reason: collision with root package name */
                    private final Queue f8554a;

                    @Override // java.lang.Runnable
                    public void run() {
                        c.k(this.f8554a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8554a = linkedList;
                    }
                });
            }
            if (w.b()) {
                com.xunmeng.pinduoduo.arch.vita.b.a.d().r().f(com.xunmeng.pinduoduo.arch.vita.h.a.a.b(hashMap.values()));
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072AE\u0005\u0007%s\u0005\u0007%s", "0", bVar, hashMap);
            return hashMap;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072A8", "0");
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, String str2, String str3, String str4, long j, long j2, long j3, long j4) {
        u(str, str2, null, str3, str4, false, j - j2, j3 - j4);
    }

    public c(an anVar, am amVar, t tVar, com.xunmeng.pinduoduo.arch.vita.fs.b.a aVar, com.xunmeng.pinduoduo.arch.vita.n.m mVar) {
        this.l = anVar;
        this.m = amVar;
        this.n = tVar;
        this.o = aVar;
        this.p = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(Queue queue) {
        Iterator it = queue.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(b bVar) {
        com.xunmeng.pinduoduo.arch.vita.model.c value;
        for (Map.Entry<String, com.xunmeng.pinduoduo.arch.vita.model.c> entry : c(bVar).entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && value.b() != null) {
                this.p.f(value.b(), 39, entry.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8552a;
        public List<String> b;
        public String c;

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8552a, false, 4483);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "Params{uris=" + this.b + ", defaultDirectory='" + this.c + "'}";
        }

        private b() {
        }
    }
}
