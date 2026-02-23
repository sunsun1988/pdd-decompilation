package com.xunmeng.pinduoduo.c_pnet;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PnetDisableRetryConfigManager {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8888a;
    private static final Object f = new Object();
    private static volatile PnetDisableRetryConfigManager g;
    private HashMap<String, List<Integer>> e = new HashMap<>();

    public static PnetDisableRetryConfigManager c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8888a, true, 4822);
        if (c.f1422a) {
            return (PnetDisableRetryConfigManager) c.b;
        }
        if (g == null) {
            synchronized (f) {
                if (g == null) {
                    g = new PnetDisableRetryConfigManager();
                }
            }
        }
        return g;
    }

    public void b(String str, boolean z) {
        PnetDisableRetryConfigMap pnetDisableRetryConfigMap;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8888a, false, 4819).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072P1\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
        if (!TextUtils.isEmpty(str) && (pnetDisableRetryConfigMap = (PnetDisableRetryConfigMap) JSONFormatUtils.fromJson(str, PnetDisableRetryConfigMap.class)) != null && pnetDisableRetryConfigMap.configMap != null) {
            this.e = pnetDisableRetryConfigMap.configMap;
            if (!z) {
                b.d().o(pnetDisableRetryConfigMap.configMap);
            }
        }
    }

    public List<Integer> d(String str) {
        HashMap<String, List<Integer>> hashMap;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8888a, false, 4825);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (TextUtils.isEmpty(str) || (hashMap = this.e) == null || !hashMap.containsKey(str)) {
            return null;
        }
        return (List) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class PnetDisableRetryConfigMap {
        public static com.android.efix.a efixTag;
        HashMap<String, List<Integer>> configMap = null;

        private PnetDisableRetryConfigMap() {
        }
    }

    private PnetDisableRetryConfigManager() {
        b(AbTest.getStringValue("exp_pnet_disable_retry_code_list_config_69900", com.pushsdk.a.d), true);
        AbTest.registerKeyChangeListener("exp_pnet_disable_retry_code_list_config_69900", false, new com.xunmeng.core.ab.api.d() { // from class: com.xunmeng.pinduoduo.c_pnet.PnetDisableRetryConfigManager.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8889a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f8889a, false, 4813).f1422a) {
                    return;
                }
                PnetDisableRetryConfigManager.this.b(AbTest.getStringValue("exp_pnet_disable_retry_code_list_config_69900", com.pushsdk.a.d), false);
            }
        });
    }
}
