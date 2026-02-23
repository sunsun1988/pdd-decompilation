package com.xunmeng.pinduoduo.chat.api.service.globalNotificationService;

import android.app.Activity;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IGlobalNotificationViewHolderService extends ModuleService {
    void addNotificationClickListener(int i, a aVar);

    void bindActivity(Activity activity);

    void hide();

    void removeNotificationClickListener(int i);

    void showMsg(ViewGroup viewGroup, GlobalEntity globalEntity, int i, a aVar);
}
