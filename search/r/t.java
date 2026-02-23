package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t extends com.xunmeng.pinduoduo.app_search_common.f.a<String> {
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> b;

    public t(String str, List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> list) {
        super(com.pushsdk.a.d, str);
        this.b = list;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        String str;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.e eVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.e) V.next();
            if (eVar != null) {
                EventTrackSafetyUtils.Builder impr = EventTrackSafetyUtils.with(context).pageElSn(97038).impr();
                String str2 = "1";
                if (!eVar.isSelected()) {
                    str = "0";
                } else if (eVar.e) {
                    str = "1";
                } else {
                    str = "2";
                }
                EventTrackSafetyUtils.Builder append = impr.append("select_origin", str).append("promotion", eVar.d);
                if (!eVar.isSelected()) {
                    str2 = "0";
                }
                append.append("check", str2).track();
            }
        }
    }
}
