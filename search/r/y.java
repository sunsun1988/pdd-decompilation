package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.search.entity.header.c;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class y extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.search.entity.header.c> {
    public final String b;

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        c.a aVar;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(((com.xunmeng.pinduoduo.search.entity.header.c) this.t).a());
        while (V.hasNext() && (aVar = (c.a) V.next()) != null) {
            if (aVar.h() == 2) {
                NewEventTrackerUtils.with(context).impr().pageElSn(1932388).append("billboard_id", aVar.g()).track();
            } else {
                NewEventTrackerUtils.with(context).impr().pageElSn(92315).append("scene_name", aVar.f()).appendSafely("ad", (Object) aVar.a()).track();
            }
        }
    }

    public y(com.xunmeng.pinduoduo.search.entity.header.c cVar, String str) {
        super(cVar, str);
        this.b = str;
    }
}
