package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.PopupManager;
import com.xunmeng.pinduoduo.popup.base.PopupTemplateConfig;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t implements j {
    private PopupManager b;

    public t(PopupManager popupManager) {
        this.b = popupManager;
    }

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        PopupTemplateConfig e = com.xunmeng.pinduoduo.popup.config.b.e(popupEntity.getPopupName());
        if (e != null && e.enableFilterByHost) {
            com.xunmeng.pinduoduo.popup.page.a delegate = this.b.getDelegate();
            if (delegate == null) {
                return lVar.c(popupEntity);
            }
            PopupLoadResult cC = delegate.cC(popupEntity);
            if (cC == PopupLoadResult.LOAD_LATER) {
                return f.r;
            }
            if (cC == PopupLoadResult.DISCARD) {
                return f.o;
            }
            return lVar.c(popupEntity);
        }
        return lVar.c(popupEntity);
    }
}
