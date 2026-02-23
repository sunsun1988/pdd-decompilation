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
/* loaded from: classes.dex */
public class d extends b {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f13848a = new d();
    }

    @Override // com.xunmeng.pinduoduo.common.upload.task.b
    void e() {
        this.c = UploadFileConstant.UploadTaskType.FILE_UPLOAD;
    }

    private d() {
        e();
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
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dI\u0005\u0007%s\u0005\u0007%b\u0005\u0007%b", "0", dVar.toString(), Boolean.valueOf(K), Boolean.valueOf(z));
        dVar.as(System.currentTimeMillis());
        o(dVar);
        k f = f(dVar, true);
        if (f != null) {
            com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, f);
            r(f, dVar, null);
            return null;
        }
        if (TextUtils.equals(dVar.ax(), GalerieService.APPID_C) && !TextUtils.isEmpty(dVar.aA()) && !dVar.bh()) {
            dVar.bb(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dL", "0");
        } else {
            dVar.bb(false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dM", "0");
        }
        File file = new File(dVar.aC());
        long length = file.length();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dN\u0005\u0007%d", "0", Long.valueOf(length));
        dVar.bf(length);
        if (dVar.ay() != 1 && (dVar.ay() == 2 || length <= com.xunmeng.pinduoduo.common.upload.a.a.o().y())) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eb", "0");
            dVar.c = 1;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ec", "0");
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
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eg\u0005\u0007%s", "0", b);
            Pair<String, h> b2 = com.xunmeng.pinduoduo.common.upload.c.k.a().b(b, length, file.lastModified());
            String str = (String) b2.first;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eh\u0005\u0007%s", "0", str);
            dVar.cB(str);
            h hVar = (h) b2.second;
            if (!TextUtils.isEmpty(b) && !l.R((String) b2.first, UploadFileConstant.SearchBreakPointStatus.MD5_IN_USE.getStrValue())) {
                if (hVar != null && !TextUtils.isEmpty(hVar.k())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073eL\u0005\u0007%s", "0", hVar.toString());
                    if (!TextUtils.isEmpty(dVar.aL()) && !TextUtils.equals(dVar.aL(), hVar.m())) {
                        Logger.logI("Galerie.Upload.UploadFileTask", "upload host conflict " + dVar.aL() + ", " + hVar.m(), "0");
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
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073eK", "0");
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
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073eP\u0005\u0007%s", "0", Integer.valueOf(dVar.aQ()));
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
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fh\u0005\u0007%s", "0", Integer.valueOf(dVar.aQ()));
            F = F(dVar);
        }
        if (!TextUtils.isEmpty((CharSequence) F.first)) {
            r(F.second == null ? this.b : (k) F.second, dVar, F.first);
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

    public Pair<String, k> F(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        if (dVar.cs()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fi", "0");
            return l(dVar);
        }
        if (!dVar.ba()) {
            Pair<String, k> g = g(dVar);
            if (!TextUtils.isEmpty((CharSequence) g.first)) {
                dVar.aZ((String) g.first);
            } else {
                return new Pair<>(null, (k) g.second);
            }
        }
        if (dVar.c == 1) {
            return k(dVar);
        }
        return j(dVar);
    }

    public static d D() {
        return a.f13848a;
    }
}
