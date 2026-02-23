package com.xunmeng.pinduoduo.pddplaycontrol.player;

import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PDDLiveBackPlayConfig {
    @SerializedName("black_model_brand")
    private List<String> blackList;
    @SerializedName("default_need_refresh")
    private boolean defaultNeedRefresh = false;
    private Boolean isNeedRefresh;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isNeedRefresh() {
        /*
            r4 = this;
            java.lang.Boolean r0 = r4.isNeedRefresh
            if (r0 != 0) goto L42
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.isNeedRefresh = r0
            boolean r0 = r4.defaultNeedRefresh
            r1 = 1
            if (r0 == 0) goto L17
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r4.isNeedRefresh = r0
            return r1
        L17:
            java.util.List<java.lang.String> r0 = r4.blackList
            if (r0 == 0) goto L42
            java.util.Iterator r0 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
        L1f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L42
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = android.os.Build.BRAND
            boolean r3 = android.text.TextUtils.equals(r2, r3)
            if (r3 != 0) goto L3b
            java.lang.String r3 = android.os.Build.MODEL
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L1f
        L3b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r4.isNeedRefresh = r0
            return r1
        L42:
            java.lang.Boolean r0 = r4.isNeedRefresh
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.p.g(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.pddplaycontrol.player.PDDLiveBackPlayConfig.isNeedRefresh():boolean");
    }

    public static PDDLiveBackPlayConfig getDynamicConfig() {
        String configuration = Configuration.getInstance().getConfiguration("live.back_play_config", com.pushsdk.a.d);
        PDDLiveBackPlayConfig pDDLiveBackPlayConfig = new PDDLiveBackPlayConfig();
        if (!TextUtils.isEmpty(configuration)) {
            Logger.logI("SpecGiftConfig", "black list is " + configuration, "0");
            try {
                return (PDDLiveBackPlayConfig) JSONFormatUtils.fromJson(new JSONObject(configuration).optString("back_play_config"), PDDLiveBackPlayConfig.class);
            } catch (Exception e) {
                Logger.logE("Constraints", Log.getStackTraceString(e), "0");
                ThrowableExtension.printStackTrace(e);
                return pDDLiveBackPlayConfig;
            }
        }
        return pDDLiveBackPlayConfig;
    }
}
