package com.xunmeng.pinduoduo.app_favorite_mall.f;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.aimi.android.common.stat.IEvent;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    public static EventTrackSafetyUtils.Builder a(Fragment fragment) {
        if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 3) {
            return EventTrackSafetyUtils.with(fragment).append("fllw_page_source", 1).append("refer_fllw_page", 1);
        }
        if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 1) {
            return EventTrackSafetyUtils.with(fragment).append("fllw_page_source", 2).append("refer_fllw_page", 2);
        }
        return EventTrackSafetyUtils.with(fragment).append("fllw_page_source", 0);
    }

    public static EventTrackSafetyUtils.Builder b(Context context) {
        if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 3) {
            return EventTrackSafetyUtils.with(context).append("fllw_page_source", 1).append("refer_fllw_page", 1);
        }
        if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 1) {
            return EventTrackSafetyUtils.with(context).append("fllw_page_source", 2).append("refer_fllw_page", 2);
        }
        return EventTrackSafetyUtils.with(context).append("fllw_page_source", 0);
    }

    public static void c(Fragment fragment, IEvent iEvent, Map<String, String> map) {
        if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 3) {
            if (map != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "fllw_page_source", "1");
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_fllw_page", "1");
            }
            EventTrackSafetyUtils.trackEvent(fragment, iEvent, map);
        } else if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 1) {
            if (map != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "fllw_page_source", "2");
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_fllw_page", "2");
            }
            EventTrackSafetyUtils.trackEvent(fragment, iEvent, map);
        } else {
            if (map != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "fllw_page_source", "0");
            }
            EventTrackSafetyUtils.trackEvent(fragment, iEvent, map);
        }
    }

    public static void d(Context context, IEvent iEvent, Map<String, String> map) {
        if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 3) {
            if (map != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "fllw_page_source", "1");
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_fllw_page", "1");
            }
            EventTrackSafetyUtils.trackEvent(context, iEvent, map);
        } else if (com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b() == 1) {
            if (map != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "fllw_page_source", "2");
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_fllw_page", "2");
            }
            EventTrackSafetyUtils.trackEvent(context, iEvent, map);
        } else {
            if (map != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "fllw_page_source", "0");
            }
            EventTrackSafetyUtils.trackEvent(context, iEvent, map);
        }
    }
}
