package com.xunmeng.pinduoduo.push_plugin_init.external;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.push.ILocalNotificationExternalApi;
import com.xunmeng.pinduoduo.push.NotificationDurationInfo;
import com.xunmeng.pinduoduo.push_plugin_init.a;
import com.xunmeng.pinduoduo.push_plugin_init.interfaces.CommonConst;
import com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.c_push.PluginNotificationDurationInfo;
import com.xunmeng.pinduoduo.push_plugin_init.interfaces.service.IResidentNotificationService;
import com.xunmeng.router.ModuleService;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LocalNotificationExternalApiImpl implements ILocalNotificationExternalApi, ModuleService {
    private static final String TAG = CommonConst.getTag("LocalNotificationExternalApiImpl");
    private IResidentNotificationService mResidentNotificationService;

    private Map<Integer, NotificationDurationInfo> convert(Map<Integer, PluginNotificationDurationInfo> map) {
        NotificationDurationInfo convert;
        if (map == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Integer num : map.keySet()) {
            PluginNotificationDurationInfo pluginNotificationDurationInfo = (PluginNotificationDurationInfo) l.h(map, num);
            if (pluginNotificationDurationInfo == null) {
                convert = null;
            } else {
                convert = pluginNotificationDurationInfo.convert();
            }
            l.I(hashMap, num, convert);
        }
        return hashMap;
    }

    private boolean ensureResidentNotificationService() {
        Object h;
        if (this.mResidentNotificationService == null && (h = a.e().h("resident_notification_service")) != null) {
            this.mResidentNotificationService = (IResidentNotificationService) h;
        }
        if (this.mResidentNotificationService != null) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.push.ILocalNotificationExternalApi
    public Map<Integer, NotificationDurationInfo> getNotificationDurationInfo() {
        if (ensureResidentNotificationService()) {
            return convert(this.mResidentNotificationService.getNotificationDurationInfo());
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.push.ILocalNotificationExternalApi
    public boolean isLocalNotification(int i) {
        if (ensureResidentNotificationService()) {
            return this.mResidentNotificationService.isLocalNotification(i);
        }
        return false;
    }
}
