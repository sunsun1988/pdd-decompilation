package com.xunmeng.pinduoduo.chat.api.service;

import android.content.Context;
import com.xunmeng.pinduoduo.push.PushEntity;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface INotificationModelService extends ModuleService {
    boolean checkArrived(Context context, String str);

    int genNotificationId(PushEntity pushEntity);

    void onLoginStatusChanged(boolean z);

    void onNotificationClick(String str, String str2);

    void onReceivePush(String str, String str2, String str3, PushEntity pushEntity);

    void refreshNotificationUnreadCount();
}
