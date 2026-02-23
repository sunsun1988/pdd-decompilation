package com.xunmeng.pinduoduo.search.voice;

import android.net.Uri;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.pinduoduo.app_search_common.g.n;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.aq;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    public static void a(CMTCallback<p> cMTCallback, String str, String str2, int i) {
        HashMap hashMap = new HashMap(2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "voiceId", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "bizId", "10003");
        if (i == 2) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "ext", Uri.encode("{ \"search_type\": \"mall\"}"));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "ext", Uri.encode("{ \"search_type\": \"goods\"}"));
        }
        n.a l = com.xunmeng.pinduoduo.app_search_common.g.n.b().l("file", str, "audio/AMR", ".amr");
        l.f(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/search/call_asr?" + aq.a(hashMap)).h(true).n().d(cMTCallback);
    }
}
