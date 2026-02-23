package com.xunmeng.pinduoduo.c_pnet;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PnetQuicConfigManager {
    private static volatile PnetQuicConfigManager e;
    private volatile HashMap<String, StQuicConfig> d = new HashMap<>();

    private void f(String str, boolean z) {
        PnetQuicConfigMap pnetQuicConfigMap;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pu\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
        if (!TextUtils.isEmpty(str) && (pnetQuicConfigMap = (PnetQuicConfigMap) JSONFormatUtils.fromJson(str, PnetQuicConfigMap.class)) != null && pnetQuicConfigMap.configMap != null) {
            this.d = pnetQuicConfigMap.configMap;
            if (!z) {
                b.d().i(pnetQuicConfigMap.configMap);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class PnetQuicConfigMap {
        HashMap<String, StQuicConfig> configMap = null;

        private PnetQuicConfigMap() {
        }
    }

    public static PnetQuicConfigManager a() {
        if (e == null) {
            synchronized (PnetQuicConfigManager.class) {
                if (e == null) {
                    e = new PnetQuicConfigManager();
                }
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        f(AbTest.getStringValue("exp_pnet_quic_config_68900", com.pushsdk.a.d), false);
    }

    private PnetQuicConfigManager() {
        f(AbTest.getStringValue("exp_pnet_quic_config_68900", com.pushsdk.a.d), true);
        AbTest.registerKeyChangeListener("exp_pnet_quic_config_68900", false, new com.xunmeng.core.ab.api.d(this) { // from class: com.xunmeng.pinduoduo.c_pnet.j

            /* renamed from: a  reason: collision with root package name */
            private final PnetQuicConfigManager f8913a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                this.f8913a.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8913a = this;
            }
        });
    }

    public StQuicConfig b(String str) {
        HashMap<String, StQuicConfig> hashMap;
        if (TextUtils.isEmpty(str) || (hashMap = this.d) == null || !hashMap.containsKey(str)) {
            return null;
        }
        return (StQuicConfig) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, str);
    }
}
