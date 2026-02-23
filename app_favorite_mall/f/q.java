package com.xunmeng.pinduoduo.app_favorite_mall.f;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class q {
    private static final Map<String, Boolean> d = new HashMap();

    private static boolean e(String str, boolean z, boolean z2) {
        if (z2 && NewAppConfig.debuggable()) {
            return true;
        }
        Map<String, Boolean> map = d;
        if (!map.containsKey(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s(str, z)));
        }
        Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        return bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    public static boolean a() {
        boolean e = e("ab_fav_mall_show_pin_friend_label_5240", true, false);
        PLog.logI("FavoriteMallAbUtils", "showPinFriendLabel == " + e, "0");
        return e;
    }

    public static boolean b() {
        boolean e = e("ab_fav_mall_remove_old_live_end_icon_5240", true, false);
        PLog.logI("FavoriteMallAbUtils", "removeEndLiveIcon == " + e, "0");
        return e;
    }

    public static void c() {
        d.clear();
    }
}
