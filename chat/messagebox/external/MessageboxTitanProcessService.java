package com.xunmeng.pinduoduo.chat.messagebox.external;

import android.content.Context;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.pinduoduo.chat.api.service.INotificationModelService;
import com.xunmeng.pinduoduo.push.PushEntity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MessageboxTitanProcessService implements INotificationModelService {
    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public boolean checkArrived(Context context, String str) {
        if (com.xunmeng.pinduoduo.chat.messagebox.service.a.b().v(str) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public int genNotificationId(PushEntity pushEntity) {
        return RandomUtils.getInstance().nextInt();
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void onLoginStatusChanged(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void refreshNotificationUnreadCount() {
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void onNotificationClick(String str, String str2) {
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void onReceivePush(String str, String str2, String str3, PushEntity pushEntity) {
    }
}
