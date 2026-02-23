package com.xunmeng.pinduoduo.search.s;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.net.Uri;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aq;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class z {
    public static boolean a(com.xunmeng.pinduoduo.search.k.b bVar) {
        List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> b;
        if (bVar == null || bVar.getDynamicFilterBars() == null || (b = bVar.getDynamicFilterBars().b()) == null || b.isEmpty()) {
            return true;
        }
        return bVar.isHideSortBar();
    }

    public static boolean f(JSONArray jSONArray) {
        Object obj;
        if (jSONArray == null || jSONArray.length() == 0) {
            return false;
        }
        String str = com.aimi.android.common.build.a.h;
        if (str == null || str.isEmpty()) {
            return true;
        }
        boolean z = false;
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                obj = jSONArray.get(i);
            } catch (JSONException unused) {
                z = true;
            }
            if (!(obj instanceof String) || g(str, (String) obj)) {
                return true;
            }
        }
        return z;
    }

    public static boolean g(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        try {
            return m(str, str2) == 0;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    public static boolean h(String str) {
        String str2;
        if (str == null || str.isEmpty() || (str2 = com.aimi.android.common.build.a.h) == null || str2.isEmpty()) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, str)) {
            return true;
        }
        try {
            return m(str2, str) >= 0;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static String b(Map<String, String> map, int i) {
        HashMap hashMap = new HashMap(map);
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "q");
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "q", Uri.encode(str));
        }
        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "flip");
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "flip", Uri.encode(str2));
        }
        String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "index_param");
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "index_param", Uri.encode(str3));
        }
        if (i == 0) {
            return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/search?" + aq.a(hashMap);
        } else if (i == 2) {
            return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + ImString.get(R.string.app_search_common_api_search_malls) + "?" + aq.a(hashMap);
        } else {
            return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/search?" + aq.a(hashMap);
        }
    }

    public static MainSearchViewModel c(Context context) {
        return (MainSearchViewModel) ViewModelProviders.of((FragmentActivity) context).get(MainSearchViewModel.class);
    }

    public static void d(TextView textView) {
        if (textView != null) {
            textView.getPaint().setFakeBoldText(true);
        }
    }

    public static void e(TextView textView, boolean z) {
        if (textView != null) {
            textView.getPaint().setFakeBoldText(z);
        }
    }

    private static int m(String str, String str2) throws NumberFormatException {
        int i;
        int i2;
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
        String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "\\.");
        int max = Math.max(k.length, k2.length);
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 < k.length) {
                i = Integer.parseInt(k[i3]);
            } else {
                i = 0;
            }
            Integer valueOf = Integer.valueOf(i);
            if (i3 < k2.length) {
                i2 = Integer.parseInt(k2[i3]);
            } else {
                i2 = 0;
            }
            int compareTo = valueOf.compareTo(Integer.valueOf(i2));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public static void j(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (next != null) {
                Object opt = jSONObject.opt(next);
                Object opt2 = jSONObject2.opt(next);
                if (opt2 != null && (opt2 instanceof JSONObject) && (opt instanceof JSONObject)) {
                    j((JSONObject) opt, (JSONObject) opt2);
                    jSONObject2.put(next, opt2);
                } else {
                    jSONObject2.put(next, opt);
                }
            }
        }
    }

    public static void k(JsonObject jsonObject, JsonObject jsonObject2) {
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                JsonElement jsonElement = jsonObject2.get(key);
                if (jsonElement != null && (jsonElement instanceof JsonObject) && (value instanceof JsonObject)) {
                    k((JsonObject) value, (JsonObject) jsonElement);
                } else {
                    jsonObject2.add(key, value);
                }
            }
        }
    }

    public static void l(JSONObject jSONObject, JsonObject jsonObject) {
        JsonObject jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jSONObject.toString(), JsonObject.class);
        if (jsonObject2 != null) {
            k(jsonObject2, jsonObject);
        }
    }

    public static boolean i() {
        return com.aimi.android.common.build.a.q;
    }
}
