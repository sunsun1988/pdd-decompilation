package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements j {
    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        com.xunmeng.pinduoduo.popup.network.b popupRequest = popupEntity.getPopupRequest();
        if (popupRequest == null) {
            return f.s("request is null");
        }
        if (popupRequest.A() && com.xunmeng.pinduoduo.aa.a.a().d()) {
            return f.c;
        }
        if (!popupRequest.A() && !com.xunmeng.pinduoduo.aa.a.a().d()) {
            return f.b;
        }
        if (!com.xunmeng.pinduoduo.aa.a.a().d() && !com.xunmeng.pinduoduo.popup.u.d.g(popupEntity)) {
            return f.s("background only allow clipboard cipher");
        }
        return lVar.c(popupEntity);
    }
}
