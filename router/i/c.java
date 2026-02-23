package com.xunmeng.pinduoduo.router.i;

import android.os.Build;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final String f20025a;
    private final boolean b;

    private void c() {
        HashMap hashMap = new HashMap(16);
        l.K(hashMap, "activity_name", this.f20025a);
        l.K(hashMap, "privacy_passed", String.valueOf(this.b));
        l.K(hashMap, "first_api_level", String.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.c.f()));
        l.K(hashMap, "internal_no", String.valueOf(com.xunmeng.pinduoduo.arch.foundation.c.c().e().d()));
        l.K(hashMap, "version_change", com.xunmeng.pinduoduo.f.a.c.b(com.aimi.android.common.build.a.n));
        l.K(hashMap, "sdk_int", String.valueOf(Build.VERSION.SDK_INT));
        l.K(hashMap, "market_model", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
        l.K(hashMap, "manufacturer", Build.MANUFACTURER.toLowerCase());
        l.K(hashMap, "channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30509).o(61800).p("first activity is not splash").B(hashMap).F());
    }

    public c(String str, boolean z) {
        this.f20025a = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        c();
    }
}
