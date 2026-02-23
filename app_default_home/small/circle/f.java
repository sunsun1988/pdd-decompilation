package com.xunmeng.pinduoduo.app_default_home.small.circle;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.SmallCircleInfo;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static SmallCircleInfo c;

    public static SmallCircleInfo b() {
        if (c == null) {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("home.small_circle_lite_data", "{\"title\":\"拼小圈\",\"type\":0,\"desc\":\"查看好友动态\",\"route_url\":\"timeline.html?timeline_state=0&soc_from=6\",\"use_large_avatar\":false,\"track_info\":{\"is_degraded\":0,\"timeline_status\":19,\"test_id\":0}}");
            if (!TextUtils.isEmpty(y)) {
                c = (SmallCircleInfo) JSONFormatUtils.fromJson(y, SmallCircleInfo.class);
            }
        }
        return c;
    }

    public static boolean a() {
        return NewAppConfig.e();
    }
}
