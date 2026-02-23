package com.xunmeng.pinduoduo.timeline.redenvelope.c;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m {
    public static void a(int i, int i2) {
        com.xunmeng.pinduoduo.timeline.extension.cmt.a.a("redpacket", "moment_redpacket_opened").h("envelope_type", "moment_envelope").m("envelope_sub_type", String.valueOf(i)).h("receive_result", String.valueOf(i2)).p(b(), "redpacket");
    }

    private static int b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.red_detail_cmt_sampling", "50"), 50);
    }
}
