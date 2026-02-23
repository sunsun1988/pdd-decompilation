package com.xunmeng.pinduoduo.goods.share;

import android.net.Uri;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {
    public static String a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("title", str);
            jSONObject.put("type", 4);
            jSONObject.put("thumb_url", str3);
            jSONObject2.put("sub_title", str2);
            jSONObject2.put("link_url", str4);
            jSONObject.put("extra", jSONObject2);
            jSONObject.put("pxq_friends_info", b(str, str2, str3, str4));
        } catch (Exception e) {
            Logger.logE("GoodsDetail.GoodsPgcShareUtils", String.valueOf(e), "0");
        }
        return jSONObject.toString();
    }

    private static JSONObject b(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        JSONObject c = c(str4);
        try {
            jSONObject.put("type", 8);
            c.put("msg_type", "page_share");
            c.put("title", str);
            c.put("description", str2);
            c.put("thumb_url", str3);
            c.put("link_url", str4);
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, c);
        } catch (Exception e) {
            Logger.logE("GoodsDetail.GoodsPgcShareUtils", String.valueOf(e), "0");
        }
        return jSONObject;
    }

    private static JSONObject c(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri parse = Uri.parse(str);
            jSONObject.put("path", parse.getPath());
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                for (String str2 : queryParameterNames) {
                    jSONObject.put(str2, parse.getQueryParameter(str2));
                }
            }
        } catch (Exception e) {
            Logger.logE("GoodsDetail.GoodsPgcShareUtils", String.valueOf(e), "0");
        }
        return jSONObject;
    }
}
