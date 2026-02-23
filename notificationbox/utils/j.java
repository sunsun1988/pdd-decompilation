package com.xunmeng.pinduoduo.notificationbox.utils;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    public static void a(Map<String, String> map, String str) {
        if (map != null) {
            String a2 = k.a(str);
            if (!TextUtils.isEmpty(a2)) {
                l.I(map, "rec_goods_id", a2);
            }
            String b = k.b(str);
            if (!TextUtils.isEmpty(b)) {
                l.I(map, "p_rec", b);
            }
        }
    }

    public static void b(EventTrackSafetyUtils.Builder builder, String str) {
        if (builder != null) {
            String a2 = k.a(str);
            if (!TextUtils.isEmpty(a2)) {
                builder.append("rec_goods_id", a2);
            }
            String b = k.b(str);
            if (!TextUtils.isEmpty(b)) {
                builder.append("p_rec", b);
            }
        }
    }

    public static String c(NotificationItem notificationItem) {
        if (notificationItem != null && notificationItem.pushEntity != null) {
            String num = Integer.toString(notificationItem.pushEntity.getMsg_group());
            if (l.R("0", num)) {
                return "685278";
            }
            if (l.R("5", num)) {
                return "2285620";
            }
            if (l.R("6", num) && notificationItem.getWalletRedPackage() != null) {
                return "4049649";
            }
            if (notificationItem.hasSubArticles()) {
                return "57225";
            }
            return "98995";
        }
        return com.pushsdk.a.d;
    }
}
