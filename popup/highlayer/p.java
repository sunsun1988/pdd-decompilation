package com.xunmeng.pinduoduo.popup.highlayer;

import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p implements com.xunmeng.pinduoduo.popup.template.base.l {

    /* renamed from: a  reason: collision with root package name */
    private a f19440a;
    private e j;

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i, String str) {
        this.j.b(this.f19440a, i, str);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
        this.j.e(this.f19440a, popupState, popupState2);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void i(com.xunmeng.pinduoduo.popup.base.c cVar, String str, String str2) {
        this.j.f(this.f19440a, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(a aVar, e eVar) {
        this.f19440a = aVar;
        this.j = eVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void d(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z, int i) {
        com.xunmeng.pinduoduo.popup.template.base.m.g(this, cVar, z, i);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
        com.xunmeng.pinduoduo.popup.template.base.m.f(this, cVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void b(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
        com.xunmeng.pinduoduo.popup.template.base.m.a(this, cVar, forwardModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
        com.xunmeng.pinduoduo.popup.template.base.m.b(this, cVar, i);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void e(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z) {
        com.xunmeng.pinduoduo.popup.template.base.m.c(this, cVar, z);
    }
}
