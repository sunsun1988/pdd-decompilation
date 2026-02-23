package com.xunmeng.pinduoduo.popup.h;

import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q implements j {
    private com.xunmeng.pinduoduo.popup.s.a b;

    public q(com.xunmeng.pinduoduo.popup.s.a aVar) {
        this.b = aVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (popupEntity.getDisplayType() != 0) {
            return lVar.c(popupEntity);
        }
        com.xunmeng.pinduoduo.popup.base.c showingFullscreenTemplate = this.b.getShowingFullscreenTemplate();
        com.xunmeng.pinduoduo.popup.s.a aVar = this.b;
        if (aVar instanceof com.xunmeng.pinduoduo.popup.s.d) {
            if (showingFullscreenTemplate == null) {
                return lVar.c(popupEntity);
            }
            if (com.xunmeng.pinduoduo.popup.u.d.j(showingFullscreenTemplate.getPopupEntity()) && com.xunmeng.pinduoduo.popup.u.d.j(popupEntity)) {
                return lVar.c(popupEntity);
            }
            return f.i;
        } else if (aVar instanceof com.xunmeng.pinduoduo.popup.s.c) {
            if (showingFullscreenTemplate != null) {
                return f.i;
            }
            FragmentActivity activity = ((com.xunmeng.pinduoduo.popup.s.c) aVar).getHostFragment().getActivity();
            if (activity == null) {
                return f.f;
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(com.xunmeng.pinduoduo.popup.j.v().d(activity, com.xunmeng.pinduoduo.popup.u.f.a(activity)).getAllPopLayers());
            while (V.hasNext()) {
                if (com.xunmeng.pinduoduo.popup.constant.a.c(((com.xunmeng.pinduoduo.popup.container.b) V.next()).d())) {
                    return f.n;
                }
            }
            return lVar.c(popupEntity);
        } else {
            return lVar.c(popupEntity);
        }
    }
}
