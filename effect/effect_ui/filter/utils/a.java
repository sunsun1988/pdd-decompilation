package com.xunmeng.pinduoduo.effect.effect_ui.filter.utils;

import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.pinduoduo.effect.effect_ui.font.utils.b;
import java.io.File;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final String b = b.a("FilterParser");

    public static HashMap<String, String> a(String str) {
        JSONObject optJSONObject;
        JSONObject jSONObject;
        HashMap<String, String> hashMap = new HashMap<>();
        if (TextUtils.isEmpty(str)) {
            d.a().LOG().j(b, "parseFilterPathName rooFolder is null!");
            return hashMap;
        }
        String str2 = str + File.separator + "config.json";
        d.a().LOG().f(b, "filterSettingPath is: %s", str2);
        try {
            optJSONObject = new JSONObject(com.xunmeng.pinduoduo.apm.common.utils.d.d(str2)).optJSONObject("effect");
        } catch (Exception e) {
            d.a().LOG().m(b, "parseFilterPathName failed!", e);
        }
        if (optJSONObject == null) {
            return hashMap;
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("renderList");
        if (optJSONArray == null) {
            return hashMap;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
            if (optJSONObject2 != null && TextUtils.equals(optJSONObject2.optString("type"), "BgVideoFilter")) {
                if (!TextUtils.isEmpty(optJSONObject2.optString("path"))) {
                    String str3 = str + File.separator + optJSONObject2.optString("path");
                    String str4 = str3 + File.separator + new JSONObject(com.xunmeng.pinduoduo.apm.common.utils.d.d(str3 + File.separator + "video.json")).optString("videoPath");
                    if (new File(str4).exists()) {
                        hashMap.put("video", str4);
                    }
                    String str5 = str3 + File.separator + jSONObject.optString("video_vertexShader");
                    String e2 = com.xunmeng.pinduoduo.apm.common.utils.d.e(str5, true);
                    String e3 = com.xunmeng.pinduoduo.apm.common.utils.d.e(str3 + File.separator + jSONObject.optString("video_fragmentShader"), true);
                    if (!TextUtils.isEmpty(e2) && !TextUtils.isEmpty(e3)) {
                        hashMap.put("vshader", e2);
                        hashMap.put("fshader", e3);
                    }
                }
                return hashMap;
            }
        }
        return hashMap;
    }
}
