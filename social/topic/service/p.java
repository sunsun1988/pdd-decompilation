package com.xunmeng.pinduoduo.social.topic.service;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.config.Configuration;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {
    private JSONObject e;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final p f22680a = new p();
    }

    public int b() {
        int optInt;
        JSONObject jSONObject = this.e;
        if (jSONObject != null && (optInt = jSONObject.optInt("topic_home_page_limit")) > 0) {
            return optInt;
        }
        return 10;
    }

    public int c() {
        int optInt;
        JSONObject jSONObject = this.e;
        if (jSONObject != null && (optInt = jSONObject.optInt("topic_home_page_pre_offset")) > 0) {
            return optInt;
        }
        return 20;
    }

    public int d() {
        int optInt;
        JSONObject jSONObject = this.e;
        if (jSONObject != null && (optInt = jSONObject.optInt("topic_home_page_request_count")) > 0) {
            return optInt;
        }
        return 5;
    }

    public p() {
        String configuration = Configuration.getInstance().getConfiguration("timeline.topic_config", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration)) {
            try {
                this.e = com.xunmeng.pinduoduo.aop_defensor.k.a(configuration);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        if (this.e == null) {
            this.e = new JSONObject();
        }
    }

    public static p a() {
        return a.f22680a;
    }
}
