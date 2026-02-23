package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.util.ao;
import com.xunmeng.router.RouteRequest;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j implements com.xunmeng.pinduoduo.router.intercept.a {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, String> f20029a = new LinkedHashMap(4);
    private final HashMap<String, String> c = new LinkedHashMap(4);
    private final HashMap<String, String> d = new LinkedHashMap(4);

    private ForwardProps h(ForwardProps forwardProps, JSONObject jSONObject, String str) throws Exception {
        String str2 = null;
        if (forwardProps == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            Logger.logI("Router.PassThroughInterceptor", "original url: " + str, "0");
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            this.f20029a.putAll(this.c);
            this.f20029a.putAll(this.d);
            buildUpon.encodedQuery(com.xunmeng.pinduoduo.router.utils.b.b(this.f20029a));
            str2 = buildUpon.toString();
            Logger.logI("Router.PassThroughInterceptor", "merged url: " + str2, "0");
        }
        if (!TextUtils.isEmpty(str2)) {
            forwardProps.setUrl(str2);
            if (jSONObject != null) {
                jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, str2);
                for (String str3 : this.f20029a.keySet()) {
                    if (!jSONObject.has(str3)) {
                        jSONObject.put(str3, this.f20029a.get(str3));
                    }
                }
                forwardProps.setProps(jSONObject.toString());
            }
        }
        Logger.logI("Router.PassThroughInterceptor", "ForwardProps.props merged: " + forwardProps, "0");
        return forwardProps;
    }

    private void f(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("msgid", key)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(this.c, "_x_msgid", entry.getValue());
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("refer_share_id", key)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(this.c, "_x_share_id", entry.getValue());
                    } else if (key.startsWith("_ex_")) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(this.c, key.replaceFirst("_ex_", "_x_"), entry.getValue());
                    }
                }
            }
        }
    }

    public boolean b(Context context, Bundle bundle) throws Exception {
        JSONObject jSONObject;
        String str;
        this.f20029a.clear();
        this.c.clear();
        this.d.clear();
        if (bundle != null && bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            Serializable serializable = bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            ForwardProps forwardProps = null;
            if (serializable instanceof ForwardProps) {
                forwardProps = (ForwardProps) serializable;
                String props = forwardProps.getProps();
                if (!TextUtils.isEmpty(props)) {
                    JSONObject jSONObject2 = new JSONObject(props);
                    Logger.logI("Router.PassThroughInterceptor", "ForwardProps.props origin: " + props, "0");
                    jSONObject = jSONObject2;
                } else {
                    jSONObject = new JSONObject();
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074H9", "0");
                }
                str = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                if (TextUtils.isEmpty(str)) {
                    str = forwardProps.getUrl();
                }
            } else {
                jSONObject = null;
                str = null;
            }
            if (context instanceof com.aimi.android.common.interfaces.c) {
                com.aimi.android.common.interfaces.c cVar = (com.aimi.android.common.interfaces.c) context;
                e(cVar);
                f(cVar.getExPassThroughContext());
            }
            Serializable serializable2 = bundle.getSerializable("_x_");
            if (serializable2 instanceof Map) {
                this.c.putAll((Map) serializable2);
            }
            Serializable serializable3 = bundle.getSerializable("_ex_");
            if (serializable3 instanceof Map) {
                this.d.putAll((Map) serializable3);
            }
            g(str);
            bundle.putSerializable("_x_", this.c);
            bundle.putSerializable("_ex_", this.d);
            bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, h(forwardProps, jSONObject, str));
            if ((context instanceof com.xunmeng.pinduoduo.base.activity.b) && (context instanceof com.xunmeng.pinduoduo.base.activity.a)) {
                String sourceApplication = ((com.xunmeng.pinduoduo.base.activity.b) context).getSourceApplication();
                if (!TextUtils.isEmpty(sourceApplication) && bundle.getBoolean("from_splash", false)) {
                    bundle.putString("source_application", sourceApplication);
                }
            }
        }
        return false;
    }

    private void e(com.aimi.android.common.interfaces.c cVar) {
        Map<String, String> passThroughContext = cVar.getPassThroughContext();
        if (passThroughContext != null) {
            this.c.putAll(passThroughContext);
        }
    }

    private void g(String str) {
        Map<String, String> a2;
        if (!TextUtils.isEmpty(str) && (a2 = ao.a(str, this.c, this.d)) != null) {
            this.f20029a.putAll(a2);
        }
    }

    @Override // com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        try {
            return b(context, routeRequest.getExtras());
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }
}
