package com.xunmeng.pinduoduo.timeline.service;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a l;

    public void g(int i) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075o8\u0005\u0007%s", "0", Integer.valueOf(i));
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putInt("MOMENTS_FIRST_GUID_TIMELINE_STATE_KEY_" + com.aimi.android.common.auth.b.N(), i);
    }

    public static a a() {
        if (l == null) {
            synchronized (a.class) {
                if (l == null) {
                    l = new a();
                }
            }
        }
        return l;
    }

    public void c(int i) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putInt("MOMENTS_FIRST_GUID_TYPE_KEY_" + com.aimi.android.common.auth.b.N(), i);
    }

    public void d(JSONObject jSONObject) {
        boolean z;
        String optString = jSONObject.optString("scid");
        if (!TextUtils.isEmpty(optString)) {
            com.xunmeng.pinduoduo.timeline.manager.q.n().b = optString;
            com.xunmeng.pinduoduo.timeline.extension.b.b.c(optString);
        }
        int optInt = jSONObject.optInt("timeline_privacy_strategy");
        boolean optBoolean = jSONObject.optBoolean("timeline_privacy_is_selected");
        String optString2 = jSONObject.optString("timeline_agree_url");
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putInt("FIRST_GUIDE_PRIVACY_STRATEGY" + com.aimi.android.common.auth.b.g(), optInt);
        f.putBoolean("first_guide_element_is_selected" + com.aimi.android.common.auth.b.g(), optBoolean);
        f.putString("first_guide_element_agree_url" + com.aimi.android.common.auth.b.g(), optString2);
        boolean optBoolean2 = jSONObject.optBoolean("withdraw_friend_request_enabled");
        com.xunmeng.pinduoduo.mmkv.a f2 = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f2.putBoolean("moments_can_withdraw_request" + com.aimi.android.common.auth.b.g(), optBoolean2);
        c(jSONObject.optInt("timeline_guide_type", -1));
        int a2 = com.xunmeng.pinduoduo.timeline.extension.interfaces.g.a(jSONObject.optInt("timeline_publish", -2));
        boolean z2 = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nt\u0005\u0007%s", "0", Integer.valueOf(a2));
        com.xunmeng.pinduoduo.timeline.badge.a.m().y(a2);
        com.xunmeng.pinduoduo.social.common.util.y.e(jSONObject.optBoolean("contacts_friends_enabled", true));
        JSONObject optJSONObject = jSONObject.optJSONObject("user_info");
        if (optJSONObject != null) {
            String optString3 = optJSONObject.optString("nick_name");
            if (!TextUtils.isEmpty(optString3)) {
                com.xunmeng.pinduoduo.timeline.extension.b.a.a(optString3);
            }
        }
        if (jSONObject.has("deduct_type")) {
            int optInt2 = jSONObject.optInt("deduct_type");
            di.ai(optInt2);
            if (optInt2 != 0) {
                z = true;
            } else {
                z = false;
            }
            di.ak(z);
        } else {
            di.ak(false);
        }
        boolean optBoolean3 = jSONObject.optBoolean("hide_entrance");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nu\u0005\u0007%s", "0", Boolean.valueOf(optBoolean3));
        com.xunmeng.pinduoduo.social.common.util.y.z(optBoolean3);
        com.xunmeng.pinduoduo.social.common.util.y.B(jSONObject.optBoolean("hit_algo_entrance_grey"));
        if (jSONObject.optInt("rec_timeline_style") != 1) {
            z2 = false;
        }
        com.xunmeng.pinduoduo.social.common.util.y.D(z2);
    }

    public void e() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.remove("MOMENTS_FIRST_GUID_TIMELINE_STATE_KEY_" + com.aimi.android.common.auth.b.N());
        f.remove("MOMENTS_FIRST_GUID_TYPE_KEY_" + com.aimi.android.common.auth.b.N());
    }

    public int f() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        int i = f.getInt("MOMENTS_FIRST_GUID_TIMELINE_STATE_KEY_" + com.aimi.android.common.auth.b.N(), 0);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nT\u0005\u0007%s", "0", Integer.valueOf(i));
        return i;
    }

    public int h() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getInt("FIRST_GUIDE_PRIVACY_STRATEGY" + com.aimi.android.common.auth.b.g(), 0);
    }

    public boolean i() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        if (f.getInt("FIRST_GUIDE_PRIVACY_STRATEGY" + com.aimi.android.common.auth.b.g(), 0) != 4) {
            return false;
        }
        return true;
    }

    public String j() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getString("first_guide_element_agree_url" + com.aimi.android.common.auth.b.g(), com.pushsdk.a.d);
    }

    public boolean k() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getBoolean("first_guide_element_is_selected" + com.aimi.android.common.auth.b.g(), false);
    }

    public void b(final CMTCallback<JSONObject> cMTCallback) {
        if (!com.aimi.android.common.auth.b.K()) {
            return;
        }
        HttpCall.get().method("post").header(com.xunmeng.pinduoduo.aj.c.b()).retryCnt(2).url(com.xunmeng.pinduoduo.timeline.constant.b.X()).callback(new dv<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.a.1
            @Override // com.xunmeng.pinduoduo.timeline.service.dv
            /* renamed from: c */
            public void d(int i, JSONObject jSONObject) {
                if (jSONObject != null) {
                    a.this.d(jSONObject);
                }
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseSuccess(i, jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onFailure(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onPreCall() {
                super.onPreCall();
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onPreCall();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onFailure(null);
                }
            }
        }).build().execute();
    }
}
