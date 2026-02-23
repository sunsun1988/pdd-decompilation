package com.xunmeng.pinduoduo.v;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static final Map<String, Integer> b = f.a("cs_data_tracker_sample_config_6040");

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        private final Map<String, String> f = new HashMap();
        private final e g = new e();

        public a a(long j) {
            this.g.b(j);
            return this;
        }

        public a b(String str) {
            l.I(this.f, "op", str);
            return this;
        }

        public a c(String str) {
            l.I(this.f, "sub_op", str);
            return this;
        }

        public a d(String str, String str2) {
            l.I(this.f, str, str2);
            return this;
        }

        public void e() {
            this.g.d(this.f);
            c.a(this.g);
        }
    }

    public static void a(e eVar) {
        if (!AbTest.instance().isFlowControl("ab_cs_data_tracker_enable_6000", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fY", "0");
        } else if (!f.b(b, String.valueOf(eVar.a()))) {
            Logger.logI("Pdd.CsDataTracker", "not enable " + eVar.a(), "0");
        } else {
            try {
                Logger.logI("Pdd.CsDataTracker", eVar.toString(), "0");
                ITracker.PMMReport().customReport(new c.a().q(eVar.a()).n(eVar.c()).v());
                if (AbTest.instance().isFlowControl("ab_cs_data_tracker_enable_report_group_id_6030", false)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073gz", "0");
                    ErrorReportParams.a z = new ErrorReportParams.a().q(91066).o(900001).z("callerClass", "CsDataTracker");
                    ITracker.PMMReport().errorReport(z.z(GroupMemberFTSPO.GROUP_ID, eVar.a() + com.pushsdk.a.d).F());
                }
            } catch (Throwable th) {
                Logger.logE("Pdd.CsDataTracker", "track data error : " + l.r(th), "0");
            }
        }
    }
}
