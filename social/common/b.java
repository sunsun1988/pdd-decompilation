package com.xunmeng.pinduoduo.social.common;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.h;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void b(Context context) {
        c(context, null);
    }

    public static void f(Context context, JSONObject jSONObject) {
        g(context, jSONObject, null);
    }

    public static void a(Context context, int i) {
        if (context != null) {
            ForwardProps forwardProps = new ForwardProps("friends_conatct_list.html");
            forwardProps.setType("pdd_contact_friends_list");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("soc_from", i);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            forwardProps.setProps(jSONObject.toString());
            com.xunmeng.pinduoduo.router.e.a(context, forwardProps, null);
        }
    }

    public static void c(Context context, Map<String, String> map) {
        if (context != null) {
            ForwardProps forwardProps = new ForwardProps("my_qr_code.html");
            forwardProps.setType("pdd_social_qr_code");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("activity_style_", 2);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            forwardProps.setProps(jSONObject.toString());
            com.xunmeng.pinduoduo.router.e.a(context, forwardProps, map);
        }
    }

    public static void d(Context context, Moment moment, int i) {
        if (moment != null && moment.getUser() != null && !TextUtils.isEmpty(moment.getUser().getScid())) {
            User user = moment.getUser();
            Map<String, String> track = h.c(context, moment).pageElSn(i).click().track();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", user.getScid());
                jSONObject.put("display_name", user.getDisplayName());
                jSONObject.put("avatar", user.getAvatar());
                g(context, jSONObject, track);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public static void e(Context context, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", str);
            jSONObject.put("display_name", str2);
            jSONObject.put("avatar", str3);
            f(context, jSONObject);
        } catch (JSONException e) {
            PLog.e("SocialForwardUtil", "forwardUserProfilePage", e);
        }
    }

    public static void g(Context context, JSONObject jSONObject, Map<String, String> map) {
        if (context != null && jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("other_scid"))) {
            ForwardProps forwardProps = new ForwardProps(l(jSONObject.optString("other_scid")));
            forwardProps.setType("pdd_timeline_user_profile_v2");
            forwardProps.setProps(jSONObject.toString());
            com.xunmeng.pinduoduo.router.e.a(context, forwardProps, map);
        }
    }

    public static void h(View view, Moment moment, User user) {
        if (moment != null && user != null) {
            Context context = view.getContext();
            String scid = user.getScid();
            if (!TextUtils.isEmpty(scid)) {
                Map<String, String> track = h.c(context, moment).pageElSn(99182).append("scid", scid).click().track();
                if (context != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("other_scid", scid);
                        jSONObject.put("display_name", user.getDisplayName());
                        jSONObject.put("avatar", user.getAvatar());
                        g(context, jSONObject, track);
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
        }
    }

    public static void i(Context context, String str, Map<String, String> map) {
        if (context != null) {
            ForwardProps forwardProps = new ForwardProps("friends_recommends.html");
            forwardProps.setType("pdd_recommended_friends");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("list_id", str);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            forwardProps.setProps(jSONObject.toString());
            com.xunmeng.pinduoduo.router.e.a(context, forwardProps, map);
        }
    }

    public static void j(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", str);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        RouterService.getInstance().builder(context, PageUrlJoint.pageUrlWithSuffix("friends_requests.html") + "ts=" + System.currentTimeMillis()).s(jSONObject).r();
    }

    public static void k(Context context, JsonObject jsonObject) {
        Uri build = r.a("pdd_moments_rec_history.html").buildUpon().appendQueryParameter("algo_history_timeline_info", jsonObject.toString()).build();
        PLog.logI("SocialForwardUtil", "forwardMomentsRecHistory: url = " + build.toString(), "0");
        RouterService.getInstance().builder(context, build.toString()).r();
    }

    private static String l(String str) {
        return m("timeline_user_profile.html") + "other_scid=" + str + "&ts=" + System.currentTimeMillis();
    }

    private static String m(String str) {
        String str2 = "?";
        if (str.contains("?")) {
            if (str.endsWith("?")) {
                str2 = com.pushsdk.a.d;
            } else {
                str2 = "&";
            }
        }
        return str + str2;
    }
}
