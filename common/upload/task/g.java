package com.xunmeng.pinduoduo.common.upload.task;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.entity.a;
import com.xunmeng.pinduoduo.common.upload.entity.h;
import com.xunmeng.pinduoduo.common.upload.entity.k;
import java.io.File;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends b {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final g f13854a = new g();
    }

    public String E(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        k kVar;
        List list;
        List list2;
        dVar.cb(true);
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
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dD\u0005\u0007%s\u0005\u0007%b\u0005\u0007%b", "0", dVar.toString(), Boolean.valueOf(K), Boolean.valueOf(z));
        dVar.as(System.currentTimeMillis());
        o(dVar);
        k f = f(dVar, true);
        if (f != null) {
            com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, f);
            r(f, dVar, null);
            return null;
        }
        dVar.bb(false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dU", "0");
        File file = new File(dVar.aC());
        long length = file.length();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dV\u0005\u0007%d", "0", Long.valueOf(length));
        dVar.bf(length);
        if (dVar.ay() != 1 && (dVar.ay() == 2 || length <= com.xunmeng.pinduoduo.common.upload.a.a.o().y())) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073e4", "0");
            dVar.c = 1;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073e5", "0");
            dVar.c = 2;
        }
        if (v() != null && (list2 = (List) l.h(v(), "enable_break_point")) != null && list2.contains(dVar.aD())) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (A() && z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        dVar.cz(z5);
        if (A() && z4 && dVar.c == 1) {
            String b = com.xunmeng.pinduoduo.common.upload.c.b.b(file);
            dVar.cv(b);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073en\u0005\u0007%s", "0", b);
            Pair<String, h> b2 = com.xunmeng.pinduoduo.common.upload.c.k.a().b(b, length, file.lastModified());
            String str = (String) b2.first;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eo\u0005\u0007%s", "0", str);
            dVar.cB(str);
            h hVar = (h) b2.second;
            if (!TextUtils.isEmpty(b) && !l.R((String) b2.first, UploadFileConstant.SearchBreakPointStatus.MD5_IN_USE.getStrValue())) {
                if (hVar != null && !TextUtils.isEmpty(hVar.k())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073eD\u0005\u0007%s", "0", hVar.toString());
                    if (!TextUtils.isEmpty(dVar.aL()) && !TextUtils.equals(dVar.aL(), hVar.m())) {
                        Logger.logI("Galerie.Upload.UploadVideoTask", "upload host conflict " + dVar.aL() + ", " + hVar.m(), "0");
                    } else {
                        dVar.ct(true);
                        dVar.cx(hVar);
                        dVar.bd(hVar.k());
                        if (z() && dVar.bt() && !TextUtils.isEmpty(hVar.m())) {
                            dVar.aM(hVar.m());
                        }
                    }
                }
            } else {
                dVar.cz(false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073eC", "0");
            }
        }
        if (w() != null && (list = (List) l.h(w(), "exclude_multi_point")) != null && !list.contains(dVar.aD())) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z() && z6 && dVar.bt() && !dVar.cs() && TextUtils.isEmpty(dVar.aL())) {
            Pair<String, k> h = h(dVar);
            while (TextUtils.isEmpty((CharSequence) h.first) && h.second != null) {
                com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, (k) h.second);
                if (dVar.aQ() < dVar.aV() && !dVar.am()) {
                    dVar.aR();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073eZ\u0005\u0007%s", "0", Integer.valueOf(dVar.aQ()));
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
            if (dVar.aQ() >= dVar.aV() || dVar.am() || dVar.bJ()) {
                r((k) F.second, dVar, null);
                return null;
            }
            dVar.aR();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fb\u0005\u0007%s", "0", Integer.valueOf(dVar.aQ()));
            F = F(dVar);
        }
        if (!TextUtils.isEmpty((CharSequence) F.first)) {
            if (F.second == null) {
                kVar = this.b;
            } else {
                kVar = (k) F.second;
            }
            r(kVar, dVar, F.first);
            return (String) F.first;
        }
        r(F.second == null ? this.b : (k) F.second, dVar, null);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.task.b
    void e() {
        this.c = UploadFileConstant.UploadTaskType.VIDEO_UPLOAD;
    }

    private g() {
        e();
    }

    public Pair<String, k> F(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        if (dVar.cs()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fx", "0");
            return l(dVar);
        }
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
            if (dVar.c == 1) {
                return k(dVar);
            }
            return j(dVar);
        }
        return new Pair<>(null, (k) g.second);
    }

    public static g D() {
        return a.f13854a;
    }
}
