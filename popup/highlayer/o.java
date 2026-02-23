package com.xunmeng.pinduoduo.popup.highlayer;

import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o implements a {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.popup.template.highlayer.a f19439a;
    private Map<e, p> b = new HashMap();

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public void addHighLayerListener(e eVar) {
        if (eVar == null) {
            return;
        }
        p pVar = new p(this, eVar);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, eVar, pVar);
        this.f19439a.addTemplateListener(pVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public void dismiss() {
        this.f19439a.dismiss();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public void dismiss(int i) {
        this.f19439a.dismiss(i);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public Object getCompleteResult() {
        return this.f19439a.getCompleteResult();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public String getId() {
        return this.f19439a.getId();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public PopupEntity getPopupEntity() {
        return this.f19439a.getPopupEntity();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public PopupState getPopupState() {
        return this.f19439a.getPopupState();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public boolean getUserVisibleHint() {
        return this.f19439a.getUserVisibleHint();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public boolean onBackPressed() {
        return this.f19439a.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public void removeHighLayerListener(e eVar) {
        this.f19439a.removeTemplateListener((p) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, eVar));
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public void sendNotification(String str, JSONObject jSONObject) {
        this.f19439a.sendNotification(str, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public void setUserVisibleHint(boolean z) {
        this.f19439a.setUserVisibleHint(z);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a
    public void setVisibility(boolean z) {
        this.f19439a.setBusinessVisibility(z);
    }

    public o(com.xunmeng.pinduoduo.popup.template.highlayer.a aVar) {
        this.f19439a = aVar;
    }
}
