package com.xunmeng.pinduoduo.web_network_tool;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private Map<String, String> d;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f26159a = new b();
    }

    private void e() {
        HashMap hashMap;
        try {
            if (this.d != null) {
                return;
            }
            String t = m.j().t("web_network_tool.auto_repair_host_map", com.pushsdk.a.d);
            Logger.logI("WebNetTool.WebAutoPairConfigService", "hostConfig init: " + t, "0");
            if (!TextUtils.isEmpty(t) && (hashMap = (HashMap) JSONFormatUtils.b(new JSONObject(t), new TypeToken<HashMap<String, List<String>>>() { // from class: com.xunmeng.pinduoduo.web_network_tool.WebAutoPairConfigService$1
            })) != null && hashMap.size() > 0) {
                HashMap hashMap2 = new HashMap();
                for (String str : hashMap.keySet()) {
                    List<String> list = (List) hashMap.get(str);
                    if (list != null) {
                        for (String str2 : list) {
                            hashMap2.put(str2, str);
                        }
                    }
                }
                this.d = Collections.unmodifiableMap(hashMap2);
            }
        } catch (Exception e) {
            Logger.logE("WebNetTool.WebAutoPairConfigService", "WebAutoPairConfigService error : " + l.s(e), "0");
        }
    }

    public String b(String str) {
        Map<String, String> map = this.d;
        if (map == null) {
            return str;
        }
        String str2 = (String) l.h(map, str);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str2;
    }

    public String c(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        if (this.d == null) {
            return str;
        }
        String host = r.a(str).getHost();
        if (host == null) {
            return str;
        }
        String str2 = (String) l.h(this.d, host);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str.replaceFirst(host, str2);
    }

    private b() {
        this.d = null;
        e();
    }

    public static b a() {
        return a.f26159a;
    }
}
