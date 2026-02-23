package com.xunmeng.pinduoduo.web.prerender.config;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.apollo.g.f;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PreRenderTemplateControl {
    private static volatile PreRenderTemplateControl h;
    private volatile JSONObject i;
    private volatile JSONObject j;
    private volatile JSONObject k;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class Result implements Serializable {
        public int errorCode;
        public String rightTemplateUrl;

        public String toString() {
            return "TemplateScopeResult{rightTemplateUrl='" + this.rightTemplateUrl + "', errorCode=" + this.errorCode + '}';
        }

        public Result(String str, int i) {
            this.rightTemplateUrl = str;
            this.errorCode = i;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    class a implements f {
        a() {
        }

        @Override // com.xunmeng.pinduoduo.apollo.g.f
        public void onConfigChanged(String str, String str2, String str3) {
            if (!TextUtils.equals("pre_render.templates_config", str)) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007611\u0005\u0007%s", "0", str);
            PreRenderTemplateControl.this.b(str3);
        }
    }

    public String f(String str, String str2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000762N\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return m(str, str2, this.k);
    }

    public Result g(String str, String str2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000762O\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return n(str, str2, this.j);
    }

    public static synchronized PreRenderTemplateControl a() {
        PreRenderTemplateControl preRenderTemplateControl;
        synchronized (PreRenderTemplateControl.class) {
            if (h == null) {
                synchronized (PreRenderTemplateControl.class) {
                    if (h == null) {
                        h = new PreRenderTemplateControl();
                    }
                }
            }
            preRenderTemplateControl = h;
        }
        return preRenderTemplateControl;
    }

    private void l() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000761q", "0");
        this.i = null;
        this.j = null;
        this.k = null;
    }

    private Result n(String str, String str2, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000762Q", "0");
            return o(null, 61000);
        } else if (TextUtils.isEmpty(str2)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000762R", "0");
            return o(null, 61007);
        } else if (jSONObject != null && jSONObject.has(str2)) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray(str2);
                if (optJSONArray != null && optJSONArray.length() != 0) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("monica");
                            String optString2 = optJSONObject.optString("ab");
                            String optString3 = optJSONObject.optString("templateUrl");
                            if (PreRenderUtil.x(str, optString3)) {
                                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(m.j().D(optString))) {
                                    boolean parseBoolean = Boolean.parseBoolean(m.j().y(optString, "false"));
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u000763f\u0005\u0007%b", "0", Boolean.valueOf(parseBoolean));
                                    if (parseBoolean) {
                                        return o(optString3, 0);
                                    }
                                    return o(null, 61002);
                                }
                                boolean s = com.xunmeng.pinduoduo.apollo.a.l().s(optString2, false);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u000763v\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", optString3, optString2, Boolean.valueOf(s));
                                if (s) {
                                    return o(optString3, 0);
                                }
                                return o(null, 61002);
                            } else if (TextUtils.equals(optString3, "*")) {
                                boolean s2 = com.xunmeng.pinduoduo.apollo.a.l().s(optString2, false);
                                String i2 = PreRenderConfigCenter.d().i(str);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u000763w\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", i2, optString2, Boolean.valueOf(s2));
                                if (s2 && !TextUtils.isEmpty(i2)) {
                                    return o(i2, 0);
                                }
                                if (!s2) {
                                    return o(null, 61002);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    PLog.logD(com.pushsdk.a.d, "\u0005\u000763Q", "0");
                    return o(null, 61001);
                }
                PLog.logD("Web.PreRenderTemplateControl", "inTemplateScope false, grayArray is null, pageSn : " + str2, "0");
                return o(null, 61001);
            } catch (Throwable th) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763P\u0005\u0007%s", "0", Log.getStackTraceString(th));
                return o(null, 60009);
            }
        } else {
            PLog.logD("Web.PreRenderTemplateControl", "inTemplateScope false, config not contain pageSn : " + str2, "0");
            return o(null, 61003);
        }
    }

    private Result o(String str, int i) {
        return new Result(str, i);
    }

    public String d(String str) {
        boolean z;
        if (this.i != null && this.i.has(str)) {
            JSONArray optJSONArray = this.i.optJSONArray(str);
            if (optJSONArray != null && optJSONArray.length() != 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("templateUrl");
                        String optString2 = optJSONObject.optString("monica");
                        if (!TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(m.j().D(optString2))) {
                            boolean g = h.g(m.j().y(optString2, "false"));
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000762q\u0005\u0007%b", "0", Boolean.valueOf(g));
                            if (g && !TextUtils.isEmpty(optString)) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u000762J\u0005\u0007%s\u0005\u0007%s", "0", optString, optString2);
                                return optString;
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            continue;
                        } else {
                            String optString3 = optJSONObject.optString("ab");
                            if (com.xunmeng.pinduoduo.apollo.a.l().s(optString3, false) && !TextUtils.isEmpty(optString)) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u000762K\u0005\u0007%s\u0005\u0007%s", "0", optString, optString3);
                                return optString;
                            }
                        }
                    }
                }
                PLog.logD(com.pushsdk.a.d, "\u0005\u000762L", "0");
                return null;
            }
            PLog.logD("Web.PreRenderTemplateControl", "templatesGray grayArray is null, pageSn : " + str, "0");
            return null;
        }
        PLog.logD("Web.PreRenderTemplateControl", "templatesGray not contain pageSn : " + str, "0");
        return null;
    }

    public boolean e(String str, String str2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000762M", "0");
        return !TextUtils.isEmpty(f(str, str2));
    }

    private PreRenderTemplateControl() {
        com.xunmeng.pinduoduo.apollo.a.l().w("pre_render.templates_config", new a());
        b(com.xunmeng.pinduoduo.apollo.a.l().y("pre_render.templates_config", null));
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("pre_render.templates_config", null);
        if (TextUtils.isEmpty(y)) {
            return false;
        }
        try {
            List<String> asList = Arrays.asList("templatesGray", "jsApiTemplates", "nativeTemplates");
            JSONObject jSONObject = new JSONObject(y);
            for (String str2 : asList) {
                JSONObject optJSONObject = jSONObject.optJSONObject(str2);
                if (optJSONObject != null) {
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray(keys.next());
                        if (optJSONArray != null && optJSONArray.length() > 0) {
                            for (int i = 0; i < optJSONArray.length(); i++) {
                                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                                if (optJSONObject2 != null && PreRenderUtil.x(str, optJSONObject2.optString("templateUrl"))) {
                                    String optString = optJSONObject2.optString("monica");
                                    if (com.xunmeng.pinduoduo.apollo.a.l().s(optJSONObject2.optString("ab"), false) || Boolean.parseBoolean(m.j().y(optString, "false"))) {
                                        PLog.logI(com.pushsdk.a.d, "\u0005\u000761L\u0005\u0007%s", "0", str);
                                        return true;
                                    }
                                }
                            }
                            continue;
                        }
                    }
                    continue;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000762a\u0005\u0007%s", "0", str);
        } catch (Throwable th) {
            PLog.e("Web.PreRenderTemplateControl", "isOpportunityTempByEntranceConfig", th);
        }
        return false;
    }

    private String m(String str, String str2, JSONObject jSONObject) {
        Result n = n(str, str2, jSONObject);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000762P\u0005\u0007%s", "0", n);
        if (n == null) {
            return null;
        }
        return n.rightTemplateUrl;
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            l();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761c", "0");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.i = jSONObject.optJSONObject("templatesGray");
            this.j = jSONObject.optJSONObject("jsApiTemplates");
            this.k = jSONObject.optJSONObject("nativeTemplates");
        } catch (Throwable th) {
            l();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761d\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
    }
}
