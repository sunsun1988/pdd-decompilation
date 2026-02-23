package com.xunmeng.pinduoduo.data_reporter;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.data_reporter.j;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
    private static volatile j d = e();

    public static boolean a() {
        if (d != null) {
            return true;
        }
        return false;
    }

    public static boolean b(String str, long j) {
        j jVar = d;
        if (jVar != null && !jVar.a(str, j)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073gB", "0");
        d = e();
    }

    static {
        m.j().p("cstrk.filter_6650", false, l.f13898a);
    }

    private static j e() {
        String y = m.j().y("cstrk.filter_6650", "{\"time\":1683907200000,\"ver\":\"6.59.0\"}");
        j.a aVar = (j.a) JSONFormatUtils.fromJson(y, j.a.class);
        Logger.logI("DataReporter.TrackFilter", "get " + aVar + " from " + y, "0");
        if (aVar != null) {
            return new j(aVar);
        }
        return null;
    }
}
