package com.xunmeng.pinduoduo.web.thirdparty;

import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private static final boolean c;
    private static final boolean d;
    private List<String> e;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static b f26122a = new b();
    }

    public void b(ForwardProps forwardProps) {
        String str = com.pushsdk.a.d;
        if (forwardProps == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765L", "0");
        } else if (!TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                if (!jSONObject.has("third_party_biz")) {
                    h();
                } else {
                    str = jSONObject.optString("third_party_biz");
                }
                if (c && g(str)) {
                    if (d) {
                        jSONObject.put("web_sub_process_key", 1);
                    } else {
                        jSONObject.put("use_sub_process", true);
                    }
                } else if (d) {
                    jSONObject.put("web_sub_process_key", 0);
                } else {
                    jSONObject.put("use_sub_process", false);
                }
                forwardProps.setProps(jSONObject.toString());
            } catch (Throwable th) {
                Logger.e("TPW.ThirdPartyWebInterceptor", "interceptor: ", th);
            }
        }
    }

    static {
        String str;
        m j = m.j();
        if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
            str = "true";
        } else {
            str = "false";
        }
        c = h.g(j.y("mc_third_party_web_support_sub_process_6380", str));
        d = AbTest.instance().isFlowControl("ab_change_sub_process_key_6550", com.xunmeng.pinduoduo.operation.a.a.f18618a);
    }

    private b() {
        this.e = new ArrayList();
        f();
    }

    private void f() {
        String[] k;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("uno.third_party_biz_white_list", ThirdPartyWebBiz.CHAT.getName());
        if (!TextUtils.isEmpty(y) && (k = l.k(y, ",")) != null && k.length > 0) {
            this.e = Arrays.asList(k);
        }
    }

    private boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765Q", "0");
            return false;
        }
        List<String> list = this.e;
        if (list != null && list.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765R\u0005\u0007%s", "0", str);
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765S\u0005\u0007%s", "0", str);
        return false;
    }

    private void h() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_stack_report_6210", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766K", "0");
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(new Throwable());
        }
    }

    public static b a() {
        return a.f26122a;
    }
}
