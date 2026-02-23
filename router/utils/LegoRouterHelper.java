package com.xunmeng.pinduoduo.router.utils;

import android.app.PddActivityThread;
import android.os.Build;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.template.app.activity.ActivityPopupDataEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LegoRouterHelper {
    private static final Map<String, String> c;

    public static boolean b(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            String versionName = VersionUtils.getVersionName(PddActivityThread.getApplication().getApplicationContext());
            for (int i = 0; i < jSONArray.length(); i++) {
                if (l.R(jSONArray.optString(i), versionName)) {
                    return true;
                }
            }
        }
        return false;
    }

    static {
        HashMap hashMap = new HashMap();
        c = hashMap;
        l.I(hashMap, "spike", "pdd_spike");
        l.I(hashMap, "v2", "lego_container");
        l.I(hashMap, "v3", "pdd_lego_v3_container");
        l.I(hashMap, ActivityPopupDataEntity.ActivityElementConfigData.ELEMENT_POPUP, "lego_template_popup");
        l.I(hashMap, "v8", "pdd_lego_v8_container");
    }

    public static String a(String str, String str2, String str3) {
        String str4;
        if (NewAppConfig.e()) {
            return "web";
        }
        String configuration = Configuration.getInstance().getConfiguration("lego.lego_router_blacklist", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration)) {
            String str5 = str + "?" + str3;
            try {
                JSONArray c2 = k.c(configuration);
                for (int i = 0; i < c2.length(); i++) {
                    JSONObject optJSONObject = c2.optJSONObject(i);
                    if (optJSONObject != null && b(optJSONObject.optJSONArray("versions")) && !TextUtils.isEmpty(optJSONObject.optString("pattern")) && Pattern.matches(optJSONObject.optString("pattern"), str5)) {
                        return "web";
                    }
                }
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            Map<String, String> map = c;
            if (map.containsKey(str2)) {
                str4 = (String) l.h(map, str2);
            }
            str4 = "web";
        } else {
            String configuration2 = Configuration.getInstance().getConfiguration("lego.lego_router_config", com.pushsdk.a.d);
            try {
                if (!TextUtils.isEmpty(configuration2)) {
                    List<LegoRouterMapping> fromJson2List = JSONFormatUtils.fromJson2List(configuration2, LegoRouterMapping.class);
                    if (fromJson2List.size() > 0) {
                        for (LegoRouterMapping legoRouterMapping : fromJson2List) {
                            if (legoRouterMapping != null && str.equals(legoRouterMapping.url) && legoRouterMapping.on) {
                                str4 = legoRouterMapping.type;
                                break;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
                Logger.logW("LegoRouterHelper", "lego router exception, path:" + str, "0");
            }
            str4 = "web";
        }
        if (!l.R("pdd_lego_v8_container", str4) && Build.VERSION.SDK_INT <= 19) {
            return "web";
        }
        return str4;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class LegoRouterMapping {
        @SerializedName("on")
        boolean on;
        @SerializedName("type")
        String type;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        String url;

        private LegoRouterMapping() {
        }
    }
}
