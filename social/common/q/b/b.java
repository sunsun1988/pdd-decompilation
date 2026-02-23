package com.xunmeng.pinduoduo.social.common.q.b;

import com.xunmeng.pinduoduo.social.common.util.MarmotErrorEvent;
import com.xunmeng.pinduoduo.social.common.util.ci;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static boolean b = ci.j();

    @Deprecated
    public static void a(MarmotErrorEvent marmotErrorEvent, Map<String, String> map) {
        if (b) {
            com.xunmeng.pinduoduo.common.track.a.a().e(30040).d(marmotErrorEvent.getErrorCode()).g(map).l();
        }
    }
}
