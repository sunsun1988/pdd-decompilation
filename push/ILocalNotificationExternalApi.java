package com.xunmeng.pinduoduo.push;

import com.xunmeng.router.ModuleService;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface ILocalNotificationExternalApi extends ModuleService {
    Map<Integer, NotificationDurationInfo> getNotificationDurationInfo();

    boolean isLocalNotification(int i);
}
