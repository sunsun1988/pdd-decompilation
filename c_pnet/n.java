package com.xunmeng.pinduoduo.c_pnet;

import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n {
    private static volatile n e;
    private PnetNovaConfig d = null;

    public void a(String str, boolean z) {
        PnetNovaConfig pnetNovaConfig;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072PW\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
        if (!TextUtils.isEmpty(str) && (pnetNovaConfig = (PnetNovaConfig) JSONFormatUtils.fromJson(str, PnetNovaConfig.class)) != null && pnetNovaConfig.gslbTimeout >= 0 && pnetNovaConfig.httpdnsTimeout >= 0) {
            this.d = pnetNovaConfig;
        }
    }

    public static n b() {
        if (e == null) {
            synchronized (n.class) {
                if (e == null) {
                    e = new n();
                }
            }
        }
        return e;
    }

    private n() {
        a(Configuration.getInstance().getConfiguration("pnet.nova_config_66700", com.pushsdk.a.d), true);
        Configuration.getInstance().registerListener("pnet.nova_config_66700", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.c_pnet.n.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("pnet.nova_config_66700", str)) {
                    n.this.a(str3, false);
                }
            }
        });
    }

    public PnetNovaConfig c() {
        return this.d;
    }
}
