package com.xunmeng.pinduoduo.popup.j;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apollo.g.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements a {
    private JSONArray d;

    @Override // com.xunmeng.pinduoduo.popup.j.a
    public boolean b(Map<String, String> map, JSONArray jSONArray) {
        if (map == null) {
            return false;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object opt = jSONArray.opt(i);
            if (opt != null && e(map, opt)) {
                return true;
            }
        }
        return false;
    }

    private boolean e(Map<String, String> map, Object obj) {
        if (obj instanceof Integer) {
            return TextUtils.equals((String) l.h(map, "page_sn"), String.valueOf(obj));
        }
        if (obj instanceof Double) {
            return TextUtils.equals((String) l.h(map, "page_sn"), String.valueOf(((Double) obj).intValue()));
        }
        if (obj instanceof String) {
            return TextUtils.equals((String) l.h(map, "page_sn"), (String) obj);
        }
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        HashMap<String, String> json2Map = JSONFormatUtils.json2Map((JSONObject) obj);
        if (json2Map == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074wW", "0");
            return false;
        }
        for (Map.Entry<String, String> entry : json2Map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (TextUtils.equals("ab", key)) {
                if (!com.xunmeng.pinduoduo.apollo.a.l().s(value, false)) {
                    Logger.logV(com.pushsdk.a.d, "\u0005\u00074xA\u0005\u0007%s", "0", value);
                    return false;
                }
                Logger.logV(com.pushsdk.a.d, "\u0005\u00074yg\u0005\u0007%s", "0", value);
            } else if (!map.containsKey(key) || !TextUtils.equals(value, (CharSequence) l.h(map, key))) {
                return false;
            }
        }
        return true;
    }

    private JSONArray f() {
        JSONArray jSONArray = this.d;
        if (jSONArray != null) {
            return jSONArray;
        }
        this.d = g();
        com.xunmeng.pinduoduo.apollo.a.l().w("uni_popup.page_context_configs", new f(this) { // from class: com.xunmeng.pinduoduo.popup.j.c

            /* renamed from: a  reason: collision with root package name */
            private final b f19441a;

            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                this.f19441a.c(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19441a = this;
            }
        });
        JSONArray jSONArray2 = this.d;
        if (jSONArray2 == null) {
            return new JSONArray();
        }
        return jSONArray2;
    }

    @Override // com.xunmeng.pinduoduo.popup.j.a
    public boolean a(Map<String, String> map) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074tA", "0");
        if (map == null) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074u9", "0");
            return false;
        }
        String str = (String) l.h(map, "page_sn");
        if (TextUtils.isEmpty(str)) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074uH", "0");
            return false;
        } else if (TextUtils.equals(str, "10002")) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074vj", "0");
            return true;
        } else if (b(map, f())) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074vU\u0005\u0007%s", "0", str);
            return true;
        } else {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074wo\u0005\u0007%s", "0", str);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, String str2, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074za", "0");
        this.d = g();
    }

    private JSONArray g() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("uni_popup.page_context_configs", "[]");
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074z9\u0005\u0007%s", "0", y);
        try {
            return k.c(y);
        } catch (JSONException unused) {
            return new JSONArray();
        }
    }
}
