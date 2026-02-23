package com.xunmeng.pinduoduo.arch.vita.inner;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p implements com.xunmeng.pinduoduo.arch.vita.n.m {
    @Override // com.xunmeng.pinduoduo.arch.vita.n.m
    public void a(String str, int i, String str2, Map<String, String> map) {
        ErrorReportParams.a q = new ErrorReportParams.a().o(i).q(100346);
        if (str2 == null) {
            str2 = com.pushsdk.a.d;
        }
        ErrorReportParams.a v = q.p(str2).v(com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        if (map == null) {
            map = new HashMap<>();
        }
        ITracker.PMMReport().errorReport(v.B(map).F());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.m
    public void e(int i, String str, Map map) {
        com.xunmeng.pinduoduo.arch.vita.n.n.d(this, i, str, map);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.m
    public void f(String str, int i, String str2) {
        com.xunmeng.pinduoduo.arch.vita.n.n.e(this, str, i, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.m
    public void c(int i, String str) {
        com.xunmeng.pinduoduo.arch.vita.n.n.b(this, i, str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.m
    public void d(String str, int i) {
        com.xunmeng.pinduoduo.arch.vita.n.n.c(this, str, i);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.m
    public void b(int i) {
        com.xunmeng.pinduoduo.arch.vita.n.n.a(this, i);
    }
}
