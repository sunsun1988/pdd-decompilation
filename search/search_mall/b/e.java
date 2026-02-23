package com.xunmeng.pinduoduo.search.search_mall.b;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends Trackable<List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e>> {
    public void a(Context context) {
        if (this.t != 0 && !((List) this.t).isEmpty()) {
            int i = 0;
            Iterator V = l.V((List) this.t);
            while (V.hasNext()) {
                NewEventTrackerUtils.with(context).pageElSn(3251453).appendSafely("is_selected", (Object) Integer.valueOf(((com.xunmeng.pinduoduo.app_search_common.filter.entity.e) V.next()).isSelected() ? 1 : 0)).impr().track();
                if (i <= 1) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public e(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> list) {
        super(list);
    }
}
