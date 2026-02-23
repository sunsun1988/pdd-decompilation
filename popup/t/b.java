package com.xunmeng.pinduoduo.popup.t;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements i {
    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void a(com.xunmeng.pinduoduo.popup.network.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074uJ\u0005\u0007%s", "0", bVar.u());
        com.xunmeng.pinduoduo.popup.r.f.a(bVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void b(PopupEntity popupEntity) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vd\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getReadableKey(), Long.valueOf(popupEntity.getRequestTime()));
        com.xunmeng.pinduoduo.popup.r.f.b(popupEntity);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void g(PopupEntity popupEntity, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wj\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getReadableKey(), str);
        com.xunmeng.pinduoduo.popup.r.f.e(popupEntity, str);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void h(PopupEntity popupEntity, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wk\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getReadableKey(), str);
        com.xunmeng.pinduoduo.popup.r.f.f(popupEntity, str);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void i(PopupEntity popupEntity, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ws\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getReadableKey(), Integer.valueOf(i), Long.valueOf(popupEntity.getLandPageLoadTime()));
        com.xunmeng.pinduoduo.popup.r.f.k(popupEntity, i);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void j(com.xunmeng.pinduoduo.popup.container.b bVar, boolean z) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "conflict", String.valueOf(z));
        l.I(hashMap, "popup_layer_name", bVar.a());
        l.I(hashMap, "priority", String.valueOf(bVar.c()));
        l.I(hashMap, "display_type", String.valueOf(bVar.d()));
        l.I(hashMap2, "frame", String.valueOf(bVar.b()));
        com.xunmeng.pinduoduo.popup.container.c f = bVar.f();
        if (f instanceof UniPopupContainer) {
            l.I(hashMap, "page_sn", ((UniPopupContainer) f).getPageSn());
            l.I(hashMap2, "layers", f.getAllPopLayers().toString());
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wS\u0005\u0007%s\u0005\u0007%s", "0", String.valueOf(hashMap), String.valueOf(hashMap2));
        com.aimi.android.common.cmt.a.a().I(10767L, hashMap, hashMap2);
    }

    private void k(PopupEntity popupEntity) {
        String w = popupEntity.getPopupRequest().w();
        if (!TextUtils.isEmpty(w)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074vo\u0005\u0007%s", "0", w);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
        PopupEntity popupEntity = cVar.getPopupEntity();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ve\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getReadableKey(), Integer.valueOf(i));
        com.xunmeng.pinduoduo.popup.r.f.d(cVar, i);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void d(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
        PopupEntity popupEntity = cVar.getPopupEntity();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getPopupName(), Long.valueOf(popupEntity.getLoadTime()), Integer.valueOf(i));
        if (com.xunmeng.pinduoduo.popup.base.a.b()) {
            k(popupEntity);
        }
        com.xunmeng.pinduoduo.popup.r.e.a(cVar, i);
        com.xunmeng.pinduoduo.popup.r.f.h(popupEntity, i);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void e(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
        PopupEntity popupEntity = cVar.getPopupEntity();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getPopupName(), Long.valueOf(popupEntity.getConfirmImprDuration()));
        com.xunmeng.pinduoduo.popup.r.e.b(cVar, forwardModel);
        com.xunmeng.pinduoduo.popup.r.f.j(popupEntity, forwardModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.i
    public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
        PopupEntity popupEntity = cVar.getPopupEntity();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vY\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getReadableKey(), Long.valueOf(popupEntity.getCloseImprDuration()), Integer.valueOf(i));
        com.xunmeng.pinduoduo.popup.r.e.c(cVar, i);
        com.xunmeng.pinduoduo.popup.r.f.i(popupEntity, i);
    }
}
