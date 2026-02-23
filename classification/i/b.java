package com.xunmeng.pinduoduo.classification.i;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends Trackable<String> {
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> b;
    private String c;

    public b(String str, String str2, List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> list) {
        super(com.pushsdk.a.d, str);
        this.c = str2;
        this.b = list;
    }

    public void a(Context context) {
        String str;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.e eVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.e) V.next();
            if (eVar != null) {
                EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).pageElSn(97038).impr().append("opt_id", this.c).append("promotion", eVar.d);
                if (eVar.isSelected()) {
                    str = "1";
                } else {
                    str = "0";
                }
                append.append("check", str).track();
            }
        }
    }
}
