package com.xunmeng.pinduoduo.search.q;

import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.r.af;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    public static void a(BaseFragment baseFragment, Context context, boolean z, List<com.xunmeng.pinduoduo.search.q.a.d> list, String str) {
        com.xunmeng.pinduoduo.search.q.a.d dVar;
        int i;
        Iterator V = l.V(list);
        while (V.hasNext() && (dVar = (com.xunmeng.pinduoduo.search.q.a.d) V.next()) != null) {
            int i2 = dVar.f7785a;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 11) {
                        af.f(baseFragment).pageElSn(1932183).append("q_search", (Object) dVar.b).impr().track();
                    }
                } else {
                    com.xunmeng.pinduoduo.search.q.a.b h = dVar.h();
                    if (h != null) {
                        af.f(baseFragment).pageElSn(792026).appendSafely("scene_name", h.i()).appendSafely("req_id", str).impr().track();
                    }
                }
            } else {
                com.xunmeng.pinduoduo.search.common_mall.c g = dVar.g();
                if (g != null) {
                    EventTrackSafetyUtils.Builder f = af.f(baseFragment);
                    if (z) {
                        i = 1032239;
                    } else {
                        i = 524348;
                    }
                    f.pageElSn(i).pageSection("rec_query_list").append("mall_id", g.getMallId()).appendSafely("q_search", (Object) g.a()).appendSafely("req_id", str).appendSafely("mall_type", g.getMallType()).impr().track();
                }
            }
        }
    }
}
