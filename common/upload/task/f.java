package com.xunmeng.pinduoduo.common.upload.task;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.entity.a;
import com.xunmeng.pinduoduo.common.upload.entity.k;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final f f13853a = new f();
    }

    public String E(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        k kVar;
        k kVar2;
        List list;
        dVar.cb(true);
        dVar.cf(true);
        boolean K = com.xunmeng.pinduoduo.common.upload.a.a.o().K();
        List<String> u = com.xunmeng.pinduoduo.common.upload.a.a.o().u();
        if (u != null && !TextUtils.isEmpty(dVar.aL()) && u.contains(dVar.aL())) {
            z = true;
        } else {
            z = false;
        }
        if (!K && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        dVar.bH(z2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dF\u0005\u0007%s\u0005\u0007%b\u0005\u0007%b", "0", dVar.toString(), Boolean.valueOf(K), Boolean.valueOf(z));
        dVar.as(System.currentTimeMillis());
        o(dVar);
        k f = f(dVar, false);
        if (f != null) {
            com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, f);
            r(f, dVar, null);
            return null;
        }
        dVar.bb(false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dR", "0");
        if (w() != null && (list = (List) l.h(w(), "exclude_multi_point")) != null && !list.contains(dVar.aD())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z() && z3 && dVar.bt() && TextUtils.isEmpty(dVar.aL())) {
            Pair<String, k> h = h(dVar);
            while (TextUtils.isEmpty((CharSequence) h.first) && h.second != null) {
                com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, (k) h.second);
                if (dVar.aQ() < dVar.aV() && !dVar.am()) {
                    dVar.aR();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073e7\u0005\u0007%s", "0", Integer.valueOf(dVar.aQ()));
                    h = h(dVar);
                } else {
                    r((k) h.second, dVar, null);
                    return null;
                }
            }
            if (!TextUtils.isEmpty((CharSequence) h.first)) {
                a.C0601a ae = dVar.ae();
                if (ae != null) {
                    ae.d = true;
                }
                dVar.aM((String) h.first);
            }
        }
        Pair<String, k> F = F(dVar);
        while (TextUtils.isEmpty((CharSequence) F.first) && F.second != null) {
            com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, (k) F.second);
            if (!dVar.cq() && dVar.aQ() < dVar.aV() && !dVar.am() && !dVar.bJ()) {
                dVar.aR();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ek\u0005\u0007%s", "0", Integer.valueOf(dVar.aQ()));
                F = F(dVar);
            } else {
                r((k) F.second, dVar, null);
                return null;
            }
        }
        if (!TextUtils.isEmpty((CharSequence) F.first)) {
            if (F.second == null) {
                kVar2 = this.b;
            } else {
                kVar2 = (k) F.second;
            }
            r(kVar2, dVar, F.first);
            return (String) F.first;
        }
        if (F.second == null) {
            kVar = this.b;
        } else {
            kVar = (k) F.second;
        }
        r(kVar, dVar, null);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.task.b
    void e() {
        this.c = UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.task.b
    Pair<String, k> s(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        boolean z;
        com.xunmeng.pinduoduo.common.upload.a.c cVar = new com.xunmeng.pinduoduo.common.upload.a.c(dVar, this.c, this.f13840a);
        dVar.cr(true);
        while (!dVar.cl()) {
            Pair<Integer, k> g = cVar.g(dVar.bC());
            if (p.b((Integer) g.first) <= 0) {
                return new Pair<>(null, (k) g.second);
            }
            dVar.ck().decrementAndGet();
        }
        if (dVar.ci()) {
            return n(dVar);
        }
        if (com.xunmeng.pinduoduo.common.upload.a.a.o().F()) {
            z = com.xunmeng.pinduoduo.common.upload.a.b.a().e();
        } else {
            z = true;
        }
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eG", "0");
            dVar.bX(new CountDownLatch(1));
            for (int i = 0; i < 3; i++) {
                com.xunmeng.pinduoduo.common.upload.a.b.a().d(new com.xunmeng.pinduoduo.common.upload.task.a(dVar, cVar, this.c));
            }
            try {
                try {
                    if (!(true ^ dVar.bW().await(3600000L, TimeUnit.MILLISECONDS))) {
                        com.xunmeng.pinduoduo.common.upload.a.b.a().f();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073eT", "0");
                        if (cVar.c() && cVar.e() != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eU", "0");
                            return new Pair<>(null, cVar.e());
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073eV", "0");
                        return n(dVar);
                    }
                    throw new Exception("latch wait too long");
                } catch (Exception e) {
                    dVar.al();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073eS", "0");
                    Pair<String, k> pair = new Pair<>(null, k.a.h().i(25).j("Parallel Latch Exception").m(e).p());
                    com.xunmeng.pinduoduo.common.upload.a.b.a().f();
                    return pair;
                }
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.common.upload.a.b.a().f();
                throw th;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073eW", "0");
        while (!dVar.ci()) {
            Pair<Integer, k> g2 = cVar.g(dVar.bC());
            if (p.b((Integer) g2.first) <= 0) {
                return new Pair<>(null, (k) g2.second);
            }
            dVar.ck().decrementAndGet();
        }
        return n(dVar);
    }

    private f() {
        e();
    }

    private Pair<String, k> F(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        Pair<String, k> g = g(dVar);
        if (!TextUtils.isEmpty((CharSequence) g.first)) {
            dVar.aZ((String) g.first);
            if (dVar.cE() && !TextUtils.isEmpty(dVar.cF())) {
                Pair<String, k> i = i(dVar);
                if (!TextUtils.isEmpty((CharSequence) i.first)) {
                    dVar.cI(true);
                    return i;
                } else if (((k) i.second).b() == 7) {
                    return i;
                } else {
                    Pair<String, k> g2 = g(dVar);
                    if (!TextUtils.isEmpty((CharSequence) g2.first)) {
                        dVar.aZ((String) g2.first);
                    } else {
                        return new Pair<>(null, (k) g2.second);
                    }
                }
            }
            return k(dVar);
        }
        return new Pair<>(null, (k) g.second);
    }

    public static f D() {
        return a.f13853a;
    }
}
