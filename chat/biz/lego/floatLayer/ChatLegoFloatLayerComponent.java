package com.xunmeng.pinduoduo.chat.biz.lego.floatLayer;

import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.item.PopupComponent;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatLegoFloatLayerComponent extends PopupComponent<BaseProps, com.xunmeng.pinduoduo.chat.biz.lego.c, a, e> {
    public com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a clickAction;
    public com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a clickActionContext;
    private com.xunmeng.pinduoduo.chat.biz.lego.c model;
    private e presenter;
    private a view;

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.AbsComponent, com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
    public boolean handleEvent(Event event) {
        if (event == null) {
            return false;
        }
        notifyOutListener(event);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.c
    public com.xunmeng.pinduoduo.chat.biz.lego.c getModel() {
        if (this.model == null) {
            this.model = new com.xunmeng.pinduoduo.chat.biz.lego.c();
        }
        return this.model;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.c
    public e getPresenter() {
        if (this.presenter == null) {
            this.presenter = new e(getView(), getModel(), getProps());
        }
        return this.presenter;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.c
    public a getView() {
        if (this.view == null) {
            ad adVar = new ad();
            adVar.e = this.clickActionContext;
            adVar.j = this.clickAction;
            this.view = adVar;
        }
        return this.view;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public String getName() {
        return "LegoInvoiceComponent";
    }
}
