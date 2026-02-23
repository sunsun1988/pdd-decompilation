package com.xunmeng.pinduoduo.pmm.utils;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;
import java.net.URL;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ApiReportFilter {
    private static ApiReportFilterConfig c;

    static {
        a();
        Configuration.getInstance().registerListener("pmm.api_filter_config", new d() { // from class: com.xunmeng.pinduoduo.pmm.utils.ApiReportFilter.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "pmm.api_filter_config")) {
                    ApiReportFilter.a();
                }
            }
        });
    }

    public static void a() {
        String configuration = Configuration.getInstance().getConfiguration("pmm.api_filter_config", "{\n    \"api_filter_list\": [\n        \".png\",\n        \".gif\",\n        \".apk\",\n        \".cl\",\n        \"/api/cmt\",\n        \"/api/page\",\n        \"/api/pmm\",\n        \"/titan/heartbeat\"\n    ]\n}");
        Logger.logI("PddReport.PMMTransferUtil", "parseApiFilterConfig, configStr:" + configuration, "0");
        c = (ApiReportFilterConfig) JSONFormatUtils.fromJson(configuration, ApiReportFilterConfig.class);
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str) || com.xunmeng.pinduoduo.pmm.request.b.b().h(str)) {
            return true;
        }
        try {
            ApiReportFilterConfig apiReportFilterConfig = c;
            if (apiReportFilterConfig != null && !ac.a(apiReportFilterConfig.apiFilterList)) {
                String path = new URL(str).getPath();
                for (String str2 : apiReportFilterConfig.apiFilterList) {
                    if (path.contains(str2)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074pi\u0005\u0007%s\u0005\u0007%s", "0", th.toString(), str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ApiReportFilterConfig {
        @SerializedName("api_filter_list")
        List<String> apiFilterList;

        ApiReportFilterConfig() {
        }
    }
}
