package com.xunmeng.pinduoduo.common_upgrade.report;

import android.content.Context;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private final com.xunmeng.pinduoduo.common_upgrade.report.a.a c;
    private final b d;

    public void a(PatchReportAction patchReportAction, long j, QuickCall.b<Void> bVar, Map<String, String> map) {
        this.d.a(patchReportAction, j, bVar, map);
        this.c.a(patchReportAction, j, map);
    }

    public void b(long j) {
        this.c.b(j);
        if (j > 0) {
            this.c.c(j);
        }
    }

    public a(Context context) {
        this.c = new com.xunmeng.pinduoduo.common_upgrade.report.a.a(context);
        this.d = new b(context);
    }
}
