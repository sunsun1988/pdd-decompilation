package com.xunmeng.pinduoduo.popup.h;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m implements j {
    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (popupEntity.getRenderId() == 3 && com.xunmeng.pinduoduo.bridge.a.e() && ((TextUtils.equals(popupEntity.getTemplateId(), "300") || TextUtils.equals(popupEntity.getTemplateId(), "309")) && !com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.y("start_up.force_login_open", true)))) {
            return f.s("force login disable by htj");
        }
        if (popupEntity.getModuleId().startsWith("lo_") && com.xunmeng.pinduoduo.bridge.a.e() && !com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.y("start_up.force_login_open", true))) {
            return f.s("force login disable by htj");
        }
        return lVar.c(popupEntity);
    }
}
