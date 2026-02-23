package com.xunmeng.pinduoduo.chat.messagebox.external;

import android.content.Context;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.pinduoduo.chat.api.service.INotificationModelService;
import com.xunmeng.pinduoduo.push.PushEntity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MessageboxMainProcessService implements INotificationModelService {
    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public boolean checkArrived(Context context, String str) {
        return context != null && com.xunmeng.pinduoduo.chat.messagebox.service.a.b().v(str) > 0;
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public int genNotificationId(PushEntity pushEntity) {
        if (pushEntity == null) {
            return 0;
        }
        return RandomUtils.getInstance().nextInt();
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void onLoginStatusChanged(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void refreshNotificationUnreadCount() {
        com.xunmeng.pinduoduo.chat.messagebox.sync.a.a.b();
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void onNotificationClick(String str, String str2) {
        com.xunmeng.pinduoduo.chat.messagebox.sync.a.a.a(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.INotificationModelService
    public void onReceivePush(String str, String str2, String str3, PushEntity pushEntity) {
    }
}
