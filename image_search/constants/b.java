package com.xunmeng.pinduoduo.image_search.constants;

import android.os.Build;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static Map<String, String> a(String str) {
        if (str != null) {
            HashMap hashMap = new HashMap(1);
            l.I(hashMap, Consts.PAGE_SOURCE, str);
            return hashMap;
        }
        return null;
    }

    public static String d(boolean z, JSONObject jSONObject, String str) {
        if (z) {
            String i = com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_image_search_sdk_api), null);
            String str2 = "0";
            if (jSONObject != null) {
                str2 = jSONObject.optString(Build.BRAND.toUpperCase(), "0");
            }
            return i.concat(str2);
        }
        return com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_image_search_upload_merge_api), a(str));
    }

    public static String b(String str) {
        return com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_image_search_upload_merge_api), a(str));
    }

    public static String c() {
        return com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_image_search_upload_api), null);
    }

    public static String e() {
        return com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_image_search_capture_focus_api), null);
    }
}
