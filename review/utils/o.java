package com.xunmeng.pinduoduo.review.utils;

import android.net.Uri;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Set;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    public static String a(String str, String str2) {
        return ShareService.getInstance().getShareDomain() + "/" + (ImString.get(R.string.app_review_share_detail_url) + "&goods_id=" + p.c(str) + "&review_id=" + p.c(str2));
    }

    public static String c(String str, String str2, boolean z, boolean z2) {
        String str3;
        Uri.Builder path = new Uri.Builder().path(ImString.get(R.string.app_review_pgc_share_url));
        Uri.Builder appendQueryParameter = path.appendQueryParameter("pgc_id", p.c(str2)).appendQueryParameter("goods_id", p.c(str)).appendQueryParameter("channel", "2");
        String str4 = "1";
        if (z2) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("show_single_review", str3);
        if (!z) {
            str4 = "0";
        }
        appendQueryParameter2.appendQueryParameter("is_share_single_review", str4);
        return path.toString();
    }

    public static String d(String str, String str2, String str3, String str4, boolean z) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("title", str);
            jSONObject.put("type", 4);
            jSONObject.put("thumb_url", str3);
            jSONObject2.put("sub_title", str2);
            jSONObject2.put("link_url", str4);
            jSONObject.put("extra", jSONObject2);
            jSONObject.put("pxq_friends_info", f(str, str2, str3, str4, z));
        } catch (Exception e) {
            Logger.logE("GoodsComment.ReviewShareHelper", String.valueOf(e), "0");
        }
        return jSONObject.toString();
    }

    public static String e(boolean z) {
        int i;
        if (z) {
            i = R.string.app_review_comment_share_url;
        } else {
            i = R.string.app_review_pgc_share_url;
        }
        return ImString.get(i);
    }

    private static JSONObject f(String str, String str2, String str3, String str4, boolean z) {
        JSONObject jSONObject = new JSONObject();
        JSONObject g = g(str4, z);
        try {
            jSONObject.put("type", 8);
            g.put("msg_type", "page_share");
            g.put("title", str);
            g.put("description", str2);
            g.put("thumb_url", str3);
            g.put("link_url", str4);
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, g);
        } catch (Exception e) {
            Logger.logE("GoodsComment.ReviewShareHelper", String.valueOf(e), "0");
        }
        return jSONObject;
    }

    private static JSONObject g(String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.review.c.a.f())) {
            try {
                jSONObject.put("path", e(z));
            } catch (Exception e) {
                Logger.logE("GoodsComment.ReviewShareHelper", String.valueOf(e), "0");
            }
            return jSONObject;
        }
        try {
            Uri parse = Uri.parse(str);
            jSONObject.put("path", parse.getPath());
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                for (String str2 : queryParameterNames) {
                    jSONObject.put(str2, parse.getQueryParameter(str2));
                }
            }
        } catch (Exception e2) {
            Logger.logE("GoodsComment.ReviewShareHelper", String.valueOf(e2), "0");
        }
        return jSONObject;
    }

    public static String b(String str, String str2) {
        return ImString.getString(R.string.app_review_share_detail_url_mini_final, Uri.encode(ImString.getString(R.string.app_review_share_detail_url_mini, Uri.encode(a(str, str2)))));
    }
}
