package com.xunmeng.pinduoduo.c_pnet;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.pnet.jni.struct.StPreConnectConfig;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PnetPreConnectConfigManager {
    private static volatile PnetPreConnectConfigManager e;
    private volatile HashMap<String, StPreConnectConfig> d = new HashMap<>();

    public void a(String str, boolean z) {
        PnetPreConnectConfigMap pnetPreConnectConfigMap;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072PE\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
        if (!TextUtils.isEmpty(str) && (pnetPreConnectConfigMap = (PnetPreConnectConfigMap) JSONFormatUtils.fromJson(str, PnetPreConnectConfigMap.class)) != null && pnetPreConnectConfigMap.configMap != null) {
            this.d = pnetPreConnectConfigMap.configMap;
            if (!z) {
                b.d().m(pnetPreConnectConfigMap.configMap);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class PnetPreConnectConfigMap {
        HashMap<String, StPreConnectConfig> configMap = null;

        private PnetPreConnectConfigMap() {
        }
    }

    public static PnetPreConnectConfigManager b() {
        if (e == null) {
            synchronized (PnetPreConnectConfigManager.class) {
                if (e == null) {
                    e = new PnetPreConnectConfigManager();
                }
            }
        }
        return e;
    }

    private PnetPreConnectConfigManager() {
        a(Configuration.getInstance().getConfiguration("pnet.pre_connect_config_68900", com.pushsdk.a.d), true);
        Configuration.getInstance().registerListener("pnet.pre_connect_config_68900", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.c_pnet.PnetPreConnectConfigManager.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("pnet.pre_connect_config_68900", str)) {
                    PnetPreConnectConfigManager.this.a(str3, false);
                }
            }
        });
    }

    public StPreConnectConfig c(String str) {
        HashMap<String, StPreConnectConfig> hashMap;
        if (TextUtils.isEmpty(str) || (hashMap = this.d) == null || !hashMap.containsKey(str)) {
            return null;
        }
        return (StPreConnectConfig) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, str);
    }
}
