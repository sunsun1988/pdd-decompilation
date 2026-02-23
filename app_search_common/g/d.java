package com.xunmeng.pinduoduo.app_search_common.g;

import android.app.Activity;
import android.content.Context;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static void a(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.api.a.c.c(activity, EventTrackSafetyUtils.with(activity).pageElSn(294115).click().track(), str);
    }

    public static void b(Activity activity, String str, Map<String, String> map) {
        if (activity == null) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.api.a.c.c(activity, map, str);
    }

    public static void c(Context context, JSONObject jSONObject, Map<String, String> map, j jVar) {
        if (jVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072gH", "0");
            return;
        }
        ForwardProps forwardProps = new ForwardProps(PageUrlJoint.search("search"));
        forwardProps.setType("search");
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                Logger.logE("Search#PageJumpUtils", "forwardSearchWithFadingTransition, exception = " + e, "0");
            }
        }
        jSONObject.put("options", jVar.f7804a);
        forwardProps.setProps(jSONObject.toString());
        com.xunmeng.pinduoduo.router.e.e(context, forwardProps, map, null, null, false, R.anim.pdd_res_0x7f01007d, 17432577);
    }
}
