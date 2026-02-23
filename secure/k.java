package com.xunmeng.pinduoduo.secure;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {
    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject a(Map<String, String> map) {
        int length;
        try {
            String configuration = Configuration.getInstance().getConfiguration("RiskControl.check_config", null);
            Object[] objArr = new Object[1];
            if (configuration == null) {
                length = -1;
            } else {
                length = configuration.length();
            }
            objArr[0] = Integer.valueOf(length);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074M2\u0005\u0007%s", "0", objArr);
            JSONObject a2 = t.a(configuration);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Mz\u0005\u0007%s", "0", a2);
            if (!map.containsKey("version")) {
                a2.put("version", 2);
            }
            for (String str : map.keySet()) {
                a2.put(str, com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
            }
            return a2;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }
}
