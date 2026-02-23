package com.xunmeng.pinduoduo.almighty.f;

import com.xunmeng.almighty.report.AlmightyReporter;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.xunmeng.almighty.report.a.a {

    /* renamed from: a  reason: collision with root package name */
    private final AlmightyReporter f6334a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "setString") != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int c(int r5, java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.almighty.f.c.c(int, java.lang.String):int");
    }

    @Override // com.xunmeng.almighty.report.a.a
    public void w(String str, String str2) {
        v(str, str2, 0, com.pushsdk.a.d);
    }

    private int b(int i) {
        if (i == 0) {
            return 90485;
        }
        return 90483;
    }

    @Override // com.xunmeng.almighty.report.a.a
    public void v(String str, String str2, int i, String str3) {
        if (i != 0) {
            this.f6334a.reportKV(10208, g.a().b(25).c("key", str).c("operation", str2).c("errCode", Integer.valueOf(i)).c("errMsg", str3).d());
        }
        int c = c(i, str2);
        if (c == 0) {
            return;
        }
        this.f6334a.reportCount(b(i), c);
    }

    public c(AlmightyReporter almightyReporter) {
        this.f6334a = almightyReporter;
    }
}
