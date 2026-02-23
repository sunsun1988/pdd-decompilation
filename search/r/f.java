package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.c;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.app_search_common.filter.c> {
    public static com.android.efix.a b;

    public static void c(Context context, com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        String searchFilterParam;
        if (!com.android.efix.d.c(new Object[]{context, cVar}, null, b, true, 11680).f1422a && cVar != null && context != null) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> d = d(cVar);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(d);
            for (int i = 0; i < u; i++) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(d, i);
                if (aVar != null) {
                    sb.append(aVar.e);
                    sb2.append(aVar.o());
                    sb2.append(",");
                    boolean isEmpty = aVar.p().isEmpty();
                    String str = com.pushsdk.a.d;
                    if (isEmpty) {
                        if (aVar.getSearchFilterParam() != null) {
                            str = aVar.getSearchFilterParam();
                        }
                        sb3.append(str);
                    } else {
                        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(aVar.p()); i2++) {
                            c.a aVar2 = (c.a) com.xunmeng.pinduoduo.aop_defensor.l.y(aVar.p(), i2);
                            if (aVar2 != null) {
                                if (i2 != 0) {
                                    sb3.append("#");
                                }
                                if (aVar2.getSearchFilterParam() == null) {
                                    searchFilterParam = com.pushsdk.a.d;
                                } else {
                                    searchFilterParam = aVar2.getSearchFilterParam();
                                }
                                sb3.append(searchFilterParam);
                            }
                        }
                    }
                    if (i < u - 1) {
                        sb.append(",");
                        sb3.append(";");
                    }
                }
            }
            int length = sb2.length();
            if (length > 1) {
                sb2.deleteCharAt(length - 1);
            }
            EventTrackSafetyUtils.with(context).pageElSn(213946).appendSafely("prop_list", sb.toString()).append("style_list", sb2.toString()).appendSafely("impr_ref_val_list", sb3.toString()).impr().track();
        }
    }

    public static List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> d(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, null, b, true, 11683);
        if (c.f1422a) {
            return (List) c.b;
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(cVar.k()); i++) {
            com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(cVar.k(), i);
            if (aVar != null && !TextUtils.isEmpty(aVar.getDisplayText())) {
                linkedList.add(aVar);
            }
        }
        return linkedList;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, b, false, 11678).f1422a) {
            return;
        }
        c(context, (com.xunmeng.pinduoduo.app_search_common.filter.c) this.t);
    }

    public f(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, String str) {
        super(cVar, str);
    }
}
