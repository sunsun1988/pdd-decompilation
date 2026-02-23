package com.xunmeng.pinduoduo.app_subjects;

import android.content.res.ColorStateList;
import android.net.Uri;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_subjects.d.b;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static ColorStateList k(int i, int i2) {
        int[][] iArr = {new int[]{16842919}, new int[0]};
        if (i2 == -1) {
            i2 = i;
        }
        return new ColorStateList(iArr, new int[]{i2, i});
    }

    public static String e(String str, Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder(str);
            if (!str.contains("?")) {
                sb.append("?");
            } else {
                sb.append('&');
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append('=');
                sb.append(entry.getValue());
                sb.append('&');
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }
        return str;
    }

    public static Map<String, String> g(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        Set<Map.Entry<String, JsonElement>> entrySet = jsonObject.entrySet();
        HashMap hashMap = new HashMap(entrySet.size());
        for (Map.Entry<String, JsonElement> entry : entrySet) {
            try {
                hashMap.put(entry.getKey(), r.d(h(entry.getValue()), "UTF-8"));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return hashMap;
    }

    public static String h(JsonElement jsonElement) {
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsString();
        }
        return jsonElement.toString();
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    public static String l(String str, String str2, String str3, String str4) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str3)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072ih", "0");
            return com.pushsdk.a.d;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                str = com.pushsdk.a.d;
            }
            String path = Uri.parse(str3).getPath();
            Map<String, String> b = com.xunmeng.pinduoduo.basekit.util.r.b(str3);
            jSONObject2.put("title", str);
            jSONObject2.put("type", 4);
            jSONObject2.put("thumb_url", str4);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("link_url", str3);
            jSONObject2.put("extra", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("show_create_group", true);
            jSONObject4.put("type", 8);
            if (b != null) {
                jSONObject = new JSONObject(b);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("msg_type", "page_share");
            jSONObject.put("path", path);
            jSONObject.put("title", str);
            jSONObject.put("description", str2);
            jSONObject.put("thumb_url", str4);
            jSONObject.put("link_url", str3);
            jSONObject4.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject);
            jSONObject2.put("pxq_friends_info", jSONObject4);
        } catch (Exception e) {
            b.b("share_error", l.s(e));
        }
        return jSONObject2.toString();
    }

    public static boolean a(String str) {
        return TextUtils.equals(com.xunmeng.pinduoduo.apollo.a.l().y(str, "1"), "1");
    }

    public static String b(String str, BaseFragment baseFragment) {
        if (!TextUtils.equals(com.xunmeng.pinduoduo.apollo.a.l().y("subjects.enable_tab_pass_through_4410", "1"), "1")) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return e(str, m(baseFragment));
    }

    public static String c(String str, JsonObject jsonObject) {
        if (!TextUtils.isEmpty(str) && jsonObject != null) {
            Map<String, String> g = g(jsonObject);
            try {
                Uri parse = Uri.parse(str);
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                Uri.Builder clearQuery = parse.buildUpon().clearQuery();
                for (String str2 : queryParameterNames) {
                    if (str2 != null && !TextUtils.isEmpty((CharSequence) l.h(g, str2))) {
                        clearQuery.appendQueryParameter(str2, (String) l.h(g, str2));
                    } else {
                        clearQuery.appendQueryParameter(str2, parse.getQueryParameter(str2));
                    }
                }
                return clearQuery.build().toString();
            } catch (Exception e) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00072hL", "0");
                b.b("overwrite tab data error", l.s(e));
            }
        }
        return str;
    }

    public static String d(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    Set<String> queryParameterNames2 = Uri.parse(str).getQueryParameterNames();
                    HashMap hashMap = new HashMap();
                    for (String str3 : queryParameterNames) {
                        if (!queryParameterNames2.contains(str3)) {
                            hashMap.put(str3, parse.getQueryParameter(str3));
                        }
                    }
                    if (hashMap.size() > 0) {
                        str = e(str, hashMap);
                    }
                }
            } catch (Exception e) {
                PLog.e("PddHome.SubjectsUtil", "mergeUrl error ", e);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hP\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        }
        return str;
    }

    public static String f(String str, JsonObject jsonObject) {
        return e(str, g(jsonObject));
    }

    public static void j(BaseActivity baseActivity, String str, String str2, String str3, String str4, String str5) {
        baseActivity.updatePageStackTitle(str);
        baseActivity.updatePageStack(0, str2);
        baseActivity.updatePageStack(4, str3);
        baseActivity.updatePageStack(1, str4);
        baseActivity.updatePageStack(6, str5);
        baseActivity.getPageStack().notifyUpdate();
    }

    private static Map<String, String> m(BaseFragment baseFragment) {
        Map<String, String> passThroughContext = baseFragment.getPassThroughContext();
        HashMap hashMap = new HashMap();
        if (passThroughContext != null) {
            hashMap.putAll(passThroughContext);
        }
        return hashMap;
    }
}
