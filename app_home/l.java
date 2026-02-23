package com.xunmeng.pinduoduo.app_home;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l extends com.xunmeng.pinduoduo.popup.template.base.g {
    @Override // com.xunmeng.pinduoduo.popup.template.base.g
    public void a(PopupInfoModel popupInfoModel, PopupState popupState, PopupState popupState2) {
        super.a(popupInfoModel, popupState, popupState2);
        if (popupInfoModel != null && popupInfoModel.getDisplayType() == 0) {
            PLog.logI("HomePopupListener", "model.globalId = " + popupInfoModel.globalId, "0");
            if (!com.xunmeng.pinduoduo.app_default_home.d.a.a().f()) {
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_render_popup_view", "1");
            } else {
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_popup_view_after_render_end", "1");
            }
        }
    }
}
