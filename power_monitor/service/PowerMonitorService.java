package com.xunmeng.pinduoduo.power_monitor.service;

import android.text.TextUtils;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.power_api.service.IPowerMonitorService;
import com.xunmeng.pinduoduo.power_api.service.PowerSceneType;
import com.xunmeng.pinduoduo.power_monitor.e.d;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PowerMonitorService implements IPowerMonitorService {
    @Override // com.xunmeng.pinduoduo.power_api.service.IPowerMonitorService
    public boolean startMonitor(PowerSceneType powerSceneType, String str) {
        return startMonitor(powerSceneType, str, null);
    }

    @Override // com.xunmeng.pinduoduo.power_api.service.IPowerMonitorService
    public boolean startMonitor(PowerSceneType powerSceneType, String str, JSONObject jSONObject) {
        if (powerSceneType != null && str != null && !TextUtils.isEmpty(str)) {
            if (checkParamValid(powerSceneType, str)) {
                return d.e().i(powerSceneType, str);
            }
            return false;
        }
        Logger.logI(a.d, "\u0005\u00074A2", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.power_api.service.IPowerMonitorService
    public boolean stopMonitor(PowerSceneType powerSceneType, String str) {
        return stopMonitor(powerSceneType, str, null);
    }

    @Override // com.xunmeng.pinduoduo.power_api.service.IPowerMonitorService
    public boolean stopMonitor(PowerSceneType powerSceneType, String str, JSONObject jSONObject) {
        if (powerSceneType != null && str != null && !TextUtils.isEmpty(str)) {
            if (checkParamValid(powerSceneType, str)) {
                return d.e().j(powerSceneType, str);
            }
            return false;
        }
        Logger.logI(a.d, "\u0005\u00074A3", "0");
        return false;
    }

    private boolean checkParamValid(PowerSceneType powerSceneType, String str) {
        if (!powerSceneType.getName().contains("@") && !str.contains("@")) {
            return true;
        }
        Logger.logI(a.d, "\u0005\u00074Ay", "0");
        return false;
    }
}
