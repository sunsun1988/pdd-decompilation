package com.xunmeng.pinduoduo.timeline.helper;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(JSONObject jSONObject);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final j f23397a = new j();
    }

    public void b(Context context, Moment moment, final a aVar) {
        if (moment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dB", "0");
        } else {
            d(context, moment, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.helper.j.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    aVar.a(jSONObject);
                }
            });
        }
    }

    public void c(Context context, String str) {
        PLog.logI("Pdd.MomentProfileNeedLikeHelper", "showSuccessNoticeHighLayer: " + str, "0");
        String configuration = Configuration.getInstance().getConfiguration("timeline.profile_page_need_like_banner_url", "pxq_lego_gain_like_red_packet_remind_popup.html?lego_type=v8&lego_ssr_api=/api/social_lego_gmv/get_config/pxq_lego_gain_like_red_packet_remind_popup&lego_minversion=6.5.0&minversion=6.5.0&pageName=pxq_lego_gain_like_red_packet_remind_popup&rp=0&_pdd_fs=1");
        if ((context instanceof Activity) && x.a(context)) {
            com.xunmeng.pinduoduo.popup.j.w().b(configuration).d(str).j().k(false).c("needLikeNoticeBanner").A((Activity) context);
        }
    }

    private void d(Context context, Moment moment, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        String momentScid = moment.getMomentScid();
        if (TextUtils.isEmpty(momentScid)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("friend_scid", momentScid);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.R()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    private j() {
    }

    public static j a() {
        return b.f23397a;
    }
}
