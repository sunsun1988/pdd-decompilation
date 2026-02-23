package com.xunmeng.pinduoduo.chat.api.c;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static boolean a() {
        String y;
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        if (l.u(b) > 0) {
            PageStack pageStack = (PageStack) l.y(b, l.u(b) - 1);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_use_global_window_black_list_v5440", true)) {
                y = com.xunmeng.pinduoduo.apollo.a.l().y("chat.global_window_black_list_v5440", "[\"pdd_capture.html\"]");
            } else {
                y = com.xunmeng.pinduoduo.apollo.a.l().y("chat.global_window_black_list", "[\"pdd_chat_list\",\"pdd_chat_list_v2\",\"chat_list\",\"ChatCameraActivity\",\"pdd_chat_live_expert\",\"chat\",\"ViewChatImageActivity\",\"pdd_live_publish_home\",\"pdd_live_publish_show\",\"pdd_chat_combined_payment_v2\",\"pdd_chat_combined_payment\",\"app_chat_voice_call\",\"pdd_live_publish_room\"]");
            }
            try {
                JSONArray c = k.c(y);
                if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_forbid_global_window_on_order_5440", false)) {
                    try {
                        JSONArray jSONArray = new JSONArray(com.xunmeng.pinduoduo.apollo.a.l().y("chat.global_window_forbid_checkout_page", "[\"order_checkout.html\", \"order.html\", \"vgt_checkout.html\"]"));
                        for (int i = 0; i < jSONArray.length(); i++) {
                            c.put(jSONArray.get(i).toString());
                        }
                    } catch (Exception e) {
                        PLog.e("NotificationBlackListUtil", "orderPageConig json error: ", e);
                    }
                }
                for (int i2 = 0; i2 < c.length(); i2++) {
                    if (TextUtils.equals(c.get(i2).toString(), pageStack.page_type)) {
                        PLog.logI("NotificationBlackListUtil", "page_type in black list, global notification not show  topPage.page_type " + pageStack.page_type, "0");
                        return true;
                    } else if (!TextUtils.isEmpty(pageStack.page_url) && TextUtils.equals(b(pageStack.page_url), c.get(i2).toString())) {
                        PLog.logI("NotificationBlackListUtil", "page_url in black list, global notification not show  topPage.page_url " + pageStack.page_url, "0");
                        return true;
                    }
                }
            } catch (JSONException e2) {
                PLog.logE("NotificationBlackListUtil", "global_window_black_list json error: " + Log.getStackTraceString(e2), "0");
            }
        }
        return false;
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        try {
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path) && path.startsWith("/")) {
                return path.substring(1);
            }
            return path;
        } catch (Exception e) {
            PLog.logE("NotificationBlackListUtil", "getHost Exception " + l.s(e), "0");
            return com.pushsdk.a.d;
        }
    }
}
