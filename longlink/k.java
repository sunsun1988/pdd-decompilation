package com.xunmeng.pinduoduo.longlink;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k implements com.xunmeng.basiccomponent.titan.f {
    private static int d(int i, Map<String, String> map) {
        if (map != null && TextUtils.equals("1", (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "t_ipv6"))) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073SE\u0005\u0007%d", "0", Integer.valueOf(i));
            if (i != 10119) {
                if (i != 10456) {
                    if (i != 10458) {
                        if (i != 70064) {
                            if (i != 10450) {
                                if (i != 10451) {
                                    i = -1;
                                } else {
                                    i = 10420;
                                }
                            } else {
                                i = 10418;
                            }
                        } else {
                            i = 10422;
                        }
                    } else {
                        i = 10421;
                    }
                } else {
                    i = 10423;
                }
            } else {
                i = 10413;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073T7\u0005\u0007%d", "0", Integer.valueOf(i));
        }
        return i;
    }

    @Override // com.xunmeng.basiccomponent.titan.f
    public void c(int i, int i2, String str, Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30304).o(i2).p(str).B(map).F());
    }

    @Override // com.xunmeng.basiccomponent.titan.f
    public void b(int i, int i2, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        String str;
        int c = com.xunmeng.basiccomponent.titan.c.a.c(i, i2);
        if (c == 10119) {
            return;
        }
        if (c == 10456 && map != null) {
            if (!com.xunmeng.pinduoduo.basekit.f.a.a().c()) {
                str = "0";
            } else {
                str = "1";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "t_new_install", str);
        }
        if (AbTest.instance().isFlowControl("ab_enable_convert_ipv6_group_report_61100", false)) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00073Sa", "0");
            int d = d(c, map);
            if (d != -1) {
                ITracker.PMMReport().customReport(new c.a().q(d).l(map).n(map2).o(map4).v());
            }
        }
        PLog.logV(com.pushsdk.a.d, "\u0005\u00073Sw\u0005\u0007%d", "0", Integer.valueOf(c));
        ITracker.PMMReport().customReport(new c.a().q(c).l(map).n(map2).o(map4).v());
    }
}
