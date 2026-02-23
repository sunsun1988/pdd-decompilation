package com.xunmeng.pinduoduo.popup.fragment.web;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnWebMountedEvent;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.base.c;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.u.b;
import com.xunmeng.pinduoduo.util.ac;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UniPopupWebSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnLoadUrlEvent, OnWebMountedEvent {
    private com.xunmeng.pinduoduo.popup.template.base.a template;

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        String a2 = b.a(this.page.l(), "uni_popup_template_id", null);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sV\u0005\u0007%s", "0", a2);
        if (!ac.d(a2)) {
            c k = j.c().k(a2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074tp\u0005\u0007%s\u0005\u0007%s", "0", k, a2);
            if (k instanceof com.xunmeng.pinduoduo.popup.template.base.a) {
                this.template = (com.xunmeng.pinduoduo.popup.template.base.a) k;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(String str) {
        com.xunmeng.pinduoduo.popup.template.base.a aVar = this.template;
        if (aVar == null) {
            return;
        }
        if (aVar.getRenderId() == 0 || com.xunmeng.pinduoduo.popup.constant.b.a(this.template.getRenderId())) {
            this.template.getPopupEntity().getPopupSession().c().a("RENDER_CONTAINER_LOAD_URL");
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnWebMountedEvent
    public boolean onWebMounted() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tq", "0");
        com.xunmeng.pinduoduo.popup.template.base.a aVar = this.template;
        if (aVar != null && aVar.getPopupState() == PopupState.LOADING && this.template.getRenderId() == 0) {
            this.template.show();
        }
        return false;
    }
}
