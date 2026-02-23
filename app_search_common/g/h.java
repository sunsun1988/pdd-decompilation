package com.xunmeng.pinduoduo.app_search_common.g;

import android.content.Context;
import com.google.gson.JsonElement;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.app_search_common.hot.ShadeQueryEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7803a;

    public static Map<String, String> b(Context context, ShadeQueryEntity shadeQueryEntity, int i, IEventTrack.Op op) {
        JsonElement jsonElement;
        String str;
        String str2;
        Integer num;
        String str3 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, shadeQueryEntity, new Integer(i), op}, null, f7803a, true, 4074);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (context == null) {
            return null;
        }
        if (shadeQueryEntity != null) {
            jsonElement = shadeQueryEntity.getQ_search();
        } else {
            jsonElement = null;
        }
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(context).pageElSn(501846);
        if (shadeQueryEntity != null) {
            str = shadeQueryEntity.getQueryReason();
        } else {
            str = null;
        }
        EventTrackSafetyUtils.Builder appendSafely = pageElSn.appendSafely("query_reason", str);
        if (shadeQueryEntity != null) {
            str2 = shadeQueryEntity.getQuery();
        } else {
            str2 = null;
        }
        EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("target_query", str2);
        if (shadeQueryEntity != null) {
            num = Integer.valueOf(i);
        } else {
            num = null;
        }
        EventTrackSafetyUtils.Builder appendSafely3 = appendSafely2.appendSafely("query_type", (Object) num);
        if (jsonElement != null) {
            str3 = jsonElement.toString();
        }
        return appendSafely3.appendSafely("q_search", str3).mainSection().op(op).track();
    }
}
