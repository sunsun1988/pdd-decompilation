package com.xunmeng.pinduoduo.apm.common.d;

import com.xunmeng.pinduoduo.apm.common.b.g;
import com.xunmeng.pinduoduo.common.upload.b.e;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void a(String str);

        void b(long j, long j2, String str);

        void c(int i, String str, String str2, String str3);
    }

    public static String a(final String str, final a aVar, boolean z, String str2) {
        int i;
        g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        String q = o.q();
        e eVar = new e() { // from class: com.xunmeng.pinduoduo.apm.common.d.c.1
            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void b(d dVar) {
                a.this.a(str);
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void c(long j, long j2, d dVar) {
                a.this.b(j, j2, str);
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void d(int i2, String str3, d dVar, String str4) {
                a.this.c(i2, str3, str, str4);
            }
        };
        d.a M = d.a.M();
        com.xunmeng.pinduoduo.common.upload.b.a B = o.B();
        if (B != null) {
            M.au(B);
        }
        d.a X = M.V(str).W(o.C()).Z(o.D()).as("papm").X(str2);
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        String syncUpload = GalerieService.getInstance().syncUpload(X.Q(i).P(o.a()).ar(o.m()).S(q).T(true).ag(eVar).N());
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.FileUpload", "uploadFileService syncUpload resp is: " + syncUpload);
        return syncUpload;
    }
}
