package com.xunmeng.pinduoduo.web.interceptor.impl;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25979a;
    private static final Set<String> f = new HashSet();
    private volatile boolean g;
    private volatile boolean h;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final f f25980a = new f();
    }

    private void i() {
        if (com.android.efix.d.c(new Object[0], this, f25979a, false, 18651).f1422a) {
            return;
        }
        try {
            String y = m.j().y("key_risk_control_resource_prefix", com.pushsdk.a.d);
            if (TextUtils.isEmpty(y)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(y);
            this.g = jSONObject.optBoolean("enable_report", false);
            this.h = jSONObject.optBoolean("enable_intercept", false);
            JSONArray optJSONArray = jSONObject.optJSONArray("js_list");
            if (optJSONArray == null) {
                return;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                f.add(optJSONArray.getString(i));
            }
        } catch (Exception e) {
            Logger.logE("WebNetTool.RiskControlResourceSwitchService", "RiskControlResourceRequestInterceptor error : " + l.s(e), "0");
        }
    }

    public boolean c(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f25979a, false, 18653);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        for (String str2 : f) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private f() {
        i();
    }

    public static f b() {
        return a.f25980a;
    }

    public boolean d() {
        return this.g;
    }

    public boolean e() {
        return this.h;
    }
}
