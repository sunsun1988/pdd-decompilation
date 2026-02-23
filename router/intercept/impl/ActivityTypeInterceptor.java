package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.router.RouteRequest;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ActivityTypeInterceptor implements com.xunmeng.core.config.d, com.xunmeng.pinduoduo.router.intercept.a {
    private List<List<String>> b = new LinkedList();
    private List<List<Rules>> c = new LinkedList();

    private boolean g(Rules rules) {
        if (rules == null || TextUtils.isEmpty(rules.dst)) {
            return false;
        }
        if (!TextUtils.isEmpty(rules.minVersion) && VersionUtils.versionCompare(com.aimi.android.common.build.a.h, rules.minVersion)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ik", "0");
            return false;
        } else if (!TextUtils.isEmpty(rules.maxVersion) && VersionUtils.versionCompare(rules.maxVersion, com.aimi.android.common.build.a.h)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ir", "0");
            return false;
        } else if ((rules.lite != 1 || NewAppConfig.e()) && (rules.lite != 2 || !NewAppConfig.e())) {
            return true;
        } else {
            Logger.logI("ActivityTypeInterceptor", "rules ignore, dst: " + rules.dst + " ,isLite: " + NewAppConfig.e() + ", rules.lite: " + rules.lite, "0");
            return false;
        }
    }

    private void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074HO", "0");
        String configuration = Configuration.getInstance().getConfiguration("router.activity_type_rewrite_config", "[{\"srcs\":[\"create_address\"],\"rules\":[{\"dst\":\"create_address_lego\",\"lite\":2,\"min_version\":\"6.92.0\"}]}]");
        if (TextUtils.isEmpty(configuration)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074HP", "0");
        } else {
            f(configuration, this.b, this.c);
        }
    }

    private void f(String str, List<List<String>> list, List<List<Rules>> list2) {
        JSONArray optJSONArray;
        try {
            Logger.logI("ActivityTypeInterceptor", "config: " + str, "0");
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("srcs")) != null) {
                    LinkedList linkedList = new LinkedList();
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        String optString = optJSONArray.optString(i2);
                        if (!TextUtils.isEmpty(optString)) {
                            linkedList.add(optString);
                        }
                    }
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("rules");
                    if (optJSONArray2 != null) {
                        LinkedList linkedList2 = new LinkedList();
                        for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                            JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i3);
                            if (optJSONObject2 != null) {
                                Rules rules = (Rules) JSONFormatUtils.fromJson(optJSONObject2, Rules.class);
                                if (!g(rules)) {
                                    Logger.logI("ActivityTypeInterceptor", "activity type rewrite rule check false rules at " + i + " " + i3, "0");
                                } else {
                                    linkedList2.add(rules);
                                }
                            }
                        }
                        if (!linkedList.isEmpty() && !linkedList2.isEmpty()) {
                            list.add(linkedList);
                            list2.add(linkedList2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e("ActivityTypeInterceptor", th);
        }
    }

    private List<Rules> h(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        int i = 0;
        boolean z = false;
        while (V.hasNext()) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V((List) V.next());
            while (true) {
                if (!V2.hasNext()) {
                    break;
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, (String) V2.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                break;
            }
            i++;
        }
        if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            return Collections.emptyList();
        }
        return (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
    }

    @Override // com.xunmeng.core.config.d
    public void onConfigChanged(String str, String str2, String str3) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("router.activity_type_rewrite_config", str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074HJ", "0");
            e();
        }
    }

    public ActivityTypeInterceptor() {
        e();
        Configuration.getInstance().registerListener("router.activity_type_rewrite_config", this);
    }

    private void d(List<Rules> list, RouteRequest routeRequest, String str) {
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(list)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hm", "0");
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Rules rules = (Rules) V.next();
            if (!TextUtils.isEmpty(rules.ab)) {
                if (com.xunmeng.pinduoduo.router.utils.b.d(rules.ab, false)) {
                    Logger.logI("ActivityTypeInterceptor", "ab " + rules.ab + " hit " + str + " --> " + rules.dst, "0");
                    routeRequest.setUri(r.a(rules.dst));
                    return;
                }
                Logger.logI("ActivityTypeInterceptor", "ab " + rules.ab + ": false", "0");
            } else {
                Logger.logI("ActivityTypeInterceptor", "default rules hit " + str + " --> " + rules.dst, "0");
                routeRequest.setUri(r.a(rules.dst));
                return;
            }
        }
    }

    public ForwardProps a(RouteRequest routeRequest) {
        return com.xunmeng.pinduoduo.router.intercept.b.a(this, routeRequest);
    }

    @Override // com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        String uri;
        ForwardProps a2 = a(routeRequest);
        if (a2 != null) {
            uri = a2.getType();
            if (uri != null && com.xunmeng.pinduoduo.router.utils.a.i()) {
                uri = com.xunmeng.pinduoduo.router.f.j(uri);
            }
            Logger.logI("ActivityTypeInterceptor", "originType from forwardProps , originType: " + uri + " forwardProps.getType(): " + a2.getType(), "0");
        } else {
            uri = routeRequest.getUri().toString();
            Logger.logI("ActivityTypeInterceptor", "originType from routeRequest, originType: " + uri + " routeRequest.getUri(): " + routeRequest.getUri(), "0");
        }
        if (TextUtils.isEmpty(uri)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hh", "0");
            return false;
        }
        d(h(uri), routeRequest, uri);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Rules {
        private String ab;
        private String dst;
        @SerializedName("lite")
        private int lite;
        @SerializedName("max_version")
        private String maxVersion;
        @SerializedName("min_version")
        private String minVersion;
        @SerializedName("post")
        private int post;
        @SerializedName("query")
        private List<Object> queryList;
        @SerializedName("url_param")
        private String urlParam;

        private Rules() {
        }
    }
}
