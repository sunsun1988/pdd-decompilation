package com.xunmeng.pinduoduo.pddplaycontrol.a;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.effect_core_api.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pddplaycontrol.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0775a {
        void a(String str);
    }

    public static void a(String str, String str2, String str3, final InterfaceC0775a interfaceC0775a) {
        long b = b.b(q.a(r.a(str), "t"));
        long b2 = d.f2813a.b();
        if (b2 == 0) {
            b2 = System.currentTimeMillis();
        }
        long j = b2 / 1000;
        if (b < j && b != 0) {
            HashMap hashMap = new HashMap();
            l.K(hashMap, "feed_id", str2);
            l.K(hashMap, "page_from", str3);
            l.K(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, str);
            HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.t.a.a() + "/api/melon/list/play_url/short_video/refresh").header(com.xunmeng.pinduoduo.t.a.c()).params(new JSONObject(hashMap).toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.pddplaycontrol.a.a.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    if (jSONObject != null) {
                        Logger.logI("PlayControlLinkRefreshUtil", "onResponseSuccess " + jSONObject, "0");
                        try {
                            String string = jSONObject.getJSONObject("result").getString(BaseFragment.EXTRA_KEY_PUSH_URL);
                            if (!TextUtils.isEmpty(string)) {
                                InterfaceC0775a.this.a(string);
                            }
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    Logger.logI("PlayControlLinkRefreshUtil", "onFailure " + Log.getStackTraceString(exc), "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    super.onResponseError(i, httpError);
                    Logger.logI("PlayControlLinkRefreshUtil", "onResponseError " + i, "0");
                }
            }).build().execute();
            return;
        }
        Logger.logI("PlayControlLinkRefreshUtil", "time stamp check return " + b + " ntpTime " + j, "0");
    }
}
