package com.xunmeng.pinduoduo.social.topic.b;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import com.xunmeng.pinduoduo.timeline.extension.cmt.a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static final boolean l = ci.ab();

    public static void a(String str, JSONObject jSONObject) {
        if (!l) {
            return;
        }
        m(str, jSONObject).h("success", "1").q("TopicCMTReportHelper");
    }

    public static void b(String str, JSONObject jSONObject, int i, String str2) {
        if (!l) {
            return;
        }
        m(str, jSONObject).h("success", "0").m(Consts.ERRPR_CODE, String.valueOf(i)).j(Consts.ERROR_MSG, str2).q("TopicCMTReportHelper");
    }

    public static void e(JSONObject jSONObject) {
        if (!l) {
            return;
        }
        n(jSONObject).h("success", "1").q("TopicCMTReportHelper");
    }

    public static void f(JSONObject jSONObject, int i, String str) {
        if (!l) {
            return;
        }
        n(jSONObject).h("success", "0").m(Consts.ERRPR_CODE, String.valueOf(i)).j(Consts.ERROR_MSG, str).q("TopicCMTReportHelper");
    }

    public static void h(Context context, String str) {
        if (!l) {
            return;
        }
        a.C0904a a2 = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TOPIC.getBizType(), "topic_image_click");
        if (context != null) {
            a2.m("page_sn", o(context));
        }
        a2.j("post_sn", str);
        a2.q("TopicCMTReportHelper");
    }

    public static void i(Context context, String str, String str2, String str3) {
        if (!l) {
            return;
        }
        a.C0904a a2 = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TOPIC.getBizType(), "topic_show_comment_dialog");
        if (context != null) {
            a2.m("page_sn", o(context));
        }
        a2.m("click_type", str).j("post_sn", str2).j("comment_sn", str3);
        a2.q("TopicCMTReportHelper");
    }

    public static void j(String str) {
        if (!l) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TOPIC.getBizType(), "topic_to_publish").m("tab_id", str).q("TopicCMTReportHelper");
    }

    private static a.C0904a m(String str, JSONObject jSONObject) {
        a.C0904a a2 = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TOPIC.getBizType(), "topic_api_request");
        if (!TextUtils.isEmpty(str)) {
            a2.m(BaseFragment.EXTRA_KEY_PUSH_URL, str.replace(com.xunmeng.pinduoduo.social.common.constant.a.a(), com.pushsdk.a.d));
        }
        if (jSONObject.has(Consts.PAGE_SOURCE)) {
            a2.m(Consts.PAGE_SOURCE, String.valueOf(jSONObject.optInt(Consts.PAGE_SOURCE)));
            jSONObject.remove(Consts.PAGE_SOURCE);
        }
        if (jSONObject.has(BaseFragment.EXTRA_KEY_SCENE)) {
            a2.m(BaseFragment.EXTRA_KEY_SCENE, String.valueOf(jSONObject.optInt(BaseFragment.EXTRA_KEY_SCENE)));
            jSONObject.remove(BaseFragment.EXTRA_KEY_SCENE);
        }
        if (jSONObject.has("quote_post_source")) {
            a2.m(Consts.PAGE_SOURCE, String.valueOf(jSONObject.optInt("quote_post_source")));
            jSONObject.remove("quote_post_source");
        }
        if (jSONObject.has("quote_post_scene")) {
            a2.m(BaseFragment.EXTRA_KEY_SCENE, String.valueOf(jSONObject.optInt("quote_post_scene")));
            jSONObject.remove("quote_post_scene");
        }
        a2.j("extra", jSONObject.toString());
        return a2;
    }

    private static a.C0904a n(JSONObject jSONObject) {
        return com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TOPIC.getBizType(), "topic_home_request").m("tab_id", jSONObject.optString("tab_id")).m("soc_from", jSONObject.optString("soc_from")).j("post_sn", jSONObject.optString("source_post_sn", com.pushsdk.a.d)).j("comment_sn", jSONObject.optString("source_comment_sn", com.pushsdk.a.d)).j("main_comment_sn", jSONObject.optString("source_main_comment_sn", com.pushsdk.a.d)).j("post_list_array", jSONObject.optString("top_posts", com.pushsdk.a.d));
    }

    private static String o(Context context) {
        if (context instanceof BaseActivity) {
            Fragment currentFragment = ((BaseActivity) context).currentFragment();
            if (currentFragment instanceof BaseFragment) {
                return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((BaseFragment) currentFragment).getPageContext()).h(d.f22373a).j(com.pushsdk.a.d);
            }
        }
        return com.pushsdk.a.d;
    }

    public static void c(String str, String str2) {
        try {
            a(str, com.xunmeng.pinduoduo.aop_defensor.k.a(str2));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public static void d(String str, String str2, int i, String str3) {
        try {
            b(str, com.xunmeng.pinduoduo.aop_defensor.k.a(str2), i, str3);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public static void g(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        if (!l) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TOPIC.getBizType(), "topic_home_top").m("tab_id", str).m("soc_from", str2).i("success", z).j("post_sn", str3).j("comment_sn", str4).j("main_comment_sn", str5).j("post_list_array", str6).j("reason", str7).q("TopicCMTReportHelper");
    }
}
