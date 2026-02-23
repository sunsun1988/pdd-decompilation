package com.xunmeng.pinduoduo.pmm.utils;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PMMTransferUtil {
    private static PMMTransferConfig c;

    public static boolean b(long j) {
        PMMTransferConfig pMMTransferConfig = c;
        if (pMMTransferConfig != null && !ac.a(pMMTransferConfig.customReportList)) {
            return pMMTransferConfig.customReportList.contains(Long.valueOf(j));
        }
        return false;
    }

    static {
        a();
        Configuration.getInstance().registerListener("pmm.pmm_migrate_map", new d() { // from class: com.xunmeng.pinduoduo.pmm.utils.PMMTransferUtil.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "pmm.pmm_migrate_map")) {
                    PMMTransferUtil.a();
                }
            }
        });
    }

    public static void a() {
        String configuration = Configuration.getInstance().getConfiguration("pmm.pmm_migrate_map", com.pushsdk.a.d);
        Logger.logI("PddReport.PMMTransferUtil", "parsePMMTransferConfig, configStr:" + configuration, "0");
        c = (PMMTransferConfig) JSONFormatUtils.fromJson(configuration, PMMTransferConfig.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class PMMTransferConfig {
        @SerializedName("400")
        List<Long> customReportList;
        @SerializedName("502")
        List<String> errorReportList;

        PMMTransferConfig() {
        }
    }
}
