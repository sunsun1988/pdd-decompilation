package com.xunmeng.pinduoduo.almighty.f;

import com.xunmeng.almighty.report.AlmightyReporter;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements com.xunmeng.almighty.report.a.d {

    /* renamed from: a  reason: collision with root package name */
    private final AlmightyReporter f6336a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "set") != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int d(int r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            if (r5 != 0) goto L6
            r5 = 1
            goto L7
        L6:
            r5 = 0
        L7:
            r2 = -1
            int r3 = com.xunmeng.pinduoduo.aop_defensor.l.i(r6)
            switch(r3) {
                case -1411068134: goto L4b;
                case -934610812: goto L41;
                case -680975498: goto L37;
                case 113762: goto L2e;
                case 109757538: goto L24;
                case 318006854: goto L1a;
                case 1661360744: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L55
        L10:
            java.lang.String r0 = "sortData"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L55
            r0 = 4
            goto L56
        L1a:
            java.lang.String r0 = "onDataSorted"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L55
            r0 = 6
            goto L56
        L24:
            java.lang.String r0 = "start"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L55
            r0 = 0
            goto L56
        L2e:
            java.lang.String r3 = "set"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r3)
            if (r6 == 0) goto L55
            goto L56
        L37:
            java.lang.String r0 = "triggerSort"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L55
            r0 = 5
            goto L56
        L41:
            java.lang.String r0 = "remove"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L55
            r0 = 3
            goto L56
        L4b:
            java.lang.String r0 = "append"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L55
            r0 = 2
            goto L56
        L55:
            r0 = -1
        L56:
            switch(r0) {
                case 0: goto L87;
                case 1: goto L7f;
                case 2: goto L77;
                case 3: goto L6f;
                case 4: goto L67;
                case 5: goto L5f;
                case 6: goto L5a;
                default: goto L59;
            }
        L59:
            return r1
        L5a:
            if (r5 == 0) goto L5e
            r1 = 29
        L5e:
            return r1
        L5f:
            if (r5 == 0) goto L64
            r5 = 28
            goto L66
        L64:
            r5 = 111(0x6f, float:1.56E-43)
        L66:
            return r5
        L67:
            if (r5 == 0) goto L6c
            r5 = 24
            goto L6e
        L6c:
            r5 = 107(0x6b, float:1.5E-43)
        L6e:
            return r5
        L6f:
            if (r5 == 0) goto L74
            r5 = 27
            goto L76
        L74:
            r5 = 110(0x6e, float:1.54E-43)
        L76:
            return r5
        L77:
            if (r5 == 0) goto L7c
            r5 = 26
            goto L7e
        L7c:
            r5 = 109(0x6d, float:1.53E-43)
        L7e:
            return r5
        L7f:
            if (r5 == 0) goto L84
            r5 = 25
            goto L86
        L84:
            r5 = 108(0x6c, float:1.51E-43)
        L86:
            return r5
        L87:
            if (r5 == 0) goto L8c
            r5 = 23
            goto L8e
        L8c:
            r5 = 105(0x69, float:1.47E-43)
        L8e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.almighty.f.f.d(int, java.lang.String):int");
    }

    @Override // com.xunmeng.almighty.report.a.d
    public void u(String str, String str2) {
        b(str, str2, 0, com.pushsdk.a.d);
    }

    private void b(String str, String str2, int i, String str3) {
        if (i != 0 && (l.R("sortData", str2) || l.R("triggerSort", str2))) {
            this.f6336a.reportKV(10208, g.a().b(26).c("key", str).c("operation", str2).c("errCode", Integer.valueOf(i)).c("errMsg", str3).d());
        }
        int d = d(i, str2);
        if (d == 0) {
            return;
        }
        this.f6336a.reportCount(c(i), d);
    }

    private int c(int i) {
        if (i == 0) {
            return 90485;
        }
        return 90483;
    }

    @Override // com.xunmeng.almighty.report.a.d
    public void s() {
        this.f6336a.reportCount(90483, 22);
    }

    @Override // com.xunmeng.almighty.report.a.d
    public void t() {
        this.f6336a.reportCount(90485, 11);
    }

    public f(AlmightyReporter almightyReporter) {
        this.f6336a = almightyReporter;
    }
}
