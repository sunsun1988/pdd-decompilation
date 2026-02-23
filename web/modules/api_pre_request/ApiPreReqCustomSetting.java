package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ApiPreReqCustomSetting {
    private static final String API_PRE_REQ_CUSTOM_SETTING_PREFIX = "__PREFIX_API_PRE_REQ_";
    private static final String API_PRE_REQ_MMKV_MODULE = "__API_PRE_REQ_";
    private static final String TAG = "ApiPreReqCustomSetting";
    private int minVersion = 0;
    private transient String preRequestKey;

    private static void update(String str, ApiPreReqCustomSetting apiPreReqCustomSetting) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075YP\u0005\u0007%s\u0005\u0007%s", "0", str, apiPreReqCustomSetting);
        if (ac.d(str)) {
            return;
        }
        if (apiPreReqCustomSetting == null) {
            com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d(API_PRE_REQ_MMKV_MODULE, false, "Web");
            d.putString(API_PRE_REQ_CUSTOM_SETTING_PREFIX + str, com.pushsdk.a.d);
            return;
        }
        com.xunmeng.pinduoduo.mmkv.a d2 = com.xunmeng.pinduoduo.ag.a.d(API_PRE_REQ_MMKV_MODULE, false, "Web");
        d2.putString(API_PRE_REQ_CUSTOM_SETTING_PREFIX + str, JSONFormatUtils.toJson(apiPreReqCustomSetting));
    }

    public String toString() {
        return "ApiPreReqCustomSetting{minVersion=" + this.minVersion + '}';
    }

    public static ApiPreReqCustomSetting get(String str) {
        if (ac.d(str)) {
            return null;
        }
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d(API_PRE_REQ_MMKV_MODULE, false, "Web");
        ApiPreReqCustomSetting apiPreReqCustomSetting = (ApiPreReqCustomSetting) JSONFormatUtils.fromJson(d.b(API_PRE_REQ_CUSTOM_SETTING_PREFIX + str), ApiPreReqCustomSetting.class);
        if (apiPreReqCustomSetting != null) {
            apiPreReqCustomSetting.preRequestKey = str;
        }
        return apiPreReqCustomSetting;
    }

    public static void setMinVersion(String str, int i) {
        ApiPreReqCustomSetting apiPreReqCustomSetting = get(str);
        if (apiPreReqCustomSetting == null) {
            apiPreReqCustomSetting = new ApiPreReqCustomSetting();
        }
        apiPreReqCustomSetting.minVersion = i;
        update(str, apiPreReqCustomSetting);
    }

    public int getMinVersion() {
        return this.minVersion;
    }

    public String getPreRequestKey() {
        return this.preRequestKey;
    }
}
