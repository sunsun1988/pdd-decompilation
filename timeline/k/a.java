package com.xunmeng.pinduoduo.timeline.k;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.social.common.util.y;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.aw;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a(Map<String, String> map, Map<String, String> map2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ev", "0");
        if (map == null && map2 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075eW", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075eX", "0");
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (map.containsKey("_x_cid")) {
                    jSONObject.put("_x_cid", l.h(map, "_x_cid"));
                }
                if (map.containsKey("_x_occasion")) {
                    jSONObject.put("_x_occasion", l.h(map, "_x_occasion"));
                }
                if (map.containsKey("_x_msgid")) {
                    jSONObject.put("_x_msgid", l.h(map, "_x_msgid"));
                }
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
                return;
            }
        }
        if (map2 != null) {
            if (map2.containsKey("refer_cid")) {
                jSONObject.put("refer_cid", l.h(map2, "refer_cid"));
            }
            if (map2.containsKey("refer_occasion")) {
                jSONObject.put("refer_occasion", l.h(map2, "refer_occasion"));
            }
            if (map2.containsKey("refer_page_sn")) {
                jSONObject.put("refer_page_sn", l.h(map2, "refer_page_sn"));
            }
            if (map2.containsKey("refer_page_el_sn")) {
                jSONObject.put("refer_page_el_sn", l.h(map2, "refer_page_el_sn"));
            }
            if (map2.containsKey("refer_channel_msgid")) {
                jSONObject.put("refer_channel_msgid", l.h(map2, "refer_channel_msgid"));
            }
            if (map2.containsKey("refer_msgid")) {
                jSONObject.put("refer_msgid", l.h(map2, "refer_msgid"));
            }
        }
        d(com.xunmeng.pinduoduo.timeline.constant.b.aC(), jSONObject.toString());
    }

    public static void c() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fz", "0");
        HttpCall.get().tag(StringUtil.get32UUID()).url(com.xunmeng.pinduoduo.timeline.constant.b.aQ()).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.k.a.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: a */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                boolean z;
                if (jSONObject != null && jSONObject.optBoolean("executed")) {
                    z = true;
                } else {
                    z = false;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075eY\u0005\u0007%s", "0", Boolean.valueOf(z));
                if (z) {
                    aw.r(0, 6);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075f4", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075f5", "0");
            }
        }).build().execute();
    }

    public static void b() {
        boolean K = com.aimi.android.common.auth.b.K();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075f6\u0005\u0007%s", "0", Boolean.valueOf(K));
        if (!K) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075f7", "0");
        HttpCall.get().tag(StringUtil.get32UUID()).url(com.xunmeng.pinduoduo.timeline.constant.b.aH()).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<Object>() { // from class: com.xunmeng.pinduoduo.timeline.k.a.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075f0", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075f1", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            public void onResponseSuccess(int i, Object obj) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075eZ", "0");
            }
        }).build().execute();
    }

    private static void d(final String str, String str2) {
        HttpCall.get().tag(StringUtil.get32UUID()).url(str).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).params(str2).retryCnt(3).callback(new CMTCallback<Object>() { // from class: com.xunmeng.pinduoduo.timeline.k.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (TextUtils.equals(str, com.xunmeng.pinduoduo.timeline.constant.b.aC())) {
                    MessageCenter.getInstance().send(new Message0("moments_mark_timeline_view_failed"));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            public void onResponseSuccess(int i, Object obj) {
                if (ap.ao()) {
                    if (y.A()) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075et", "0");
                        return;
                    } else {
                        aw.r(0, 5);
                        return;
                    }
                }
                aw.r(0, 5);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
            }
        }).build().execute();
    }
}
