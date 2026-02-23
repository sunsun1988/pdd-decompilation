package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.PopupManager;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v implements j {
    private PopupManager b;

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (this.b.getHost() == null) {
            return f.s("host fragment null");
        }
        if (!this.b.getHost().isAdded()) {
            return f.s("host fragment not added");
        }
        if (this.b.getActivity().isFinishing()) {
            return f.f;
        }
        if (popupEntity.getDisplayType() == 0 || (popupEntity.getDisplayType() == 1 && com.xunmeng.pinduoduo.popup.j.o().f(popupEntity))) {
            if (!com.xunmeng.pinduoduo.aa.a.a().d()) {
                return f.b;
            }
            if (c()) {
                if (System.currentTimeMillis() - com.xunmeng.pinduoduo.popup.template.cipher.a.LAST_CIPHER_FORWARD_TIME < 2000) {
                    return f.e;
                }
                return f.d;
            }
        }
        return lVar.c(popupEntity);
    }

    public v(PopupManager popupManager) {
        this.b = popupManager;
    }

    private boolean c() {
        return !com.xunmeng.pinduoduo.popup.j.o().e(this.b.getHostFragment());
    }
}
