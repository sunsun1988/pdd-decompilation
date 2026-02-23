package com.xunmeng.pinduoduo.popup.s;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a {
    com.xunmeng.pinduoduo.popup.entity.b getDisplayTips();

    int getExposureCount();

    String getPageSn();

    com.xunmeng.pinduoduo.popup.page.c getPopupPage();

    @Deprecated
    List<com.xunmeng.pinduoduo.popup.base.c> getShowingFloatTemplates();

    @Deprecated
    com.xunmeng.pinduoduo.popup.base.c getShowingFullscreenTemplate();

    List<String> getShowingList();

    List<com.xunmeng.pinduoduo.popup.base.c> getShowingTemplates();

    Map<PopupEntity, Long> getShownPopups();

    com.xunmeng.pinduoduo.popup.i.e getTemplateHost();

    List<PopupEntity> getWaitingPool();

    void refreshWaitingPool(List<PopupEntity> list);
}
