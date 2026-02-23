package com.xunmeng.pinduoduo.popup.v;

import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.base.c;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements l {
    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public final void b(c cVar, ForwardModel forwardModel) {
        String str;
        a aVar = (a) cVar;
        if (forwardModel != null) {
            str = forwardModel.getUrl();
        } else {
            str = com.pushsdk.a.d;
        }
        j(aVar, str);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public final void c(c cVar, int i) {
        k((a) cVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public final void f(c cVar, int i, String str) {
        l((a) cVar, i, str);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public final void g(c cVar, PopupState popupState, PopupState popupState2) {
        b((a) cVar, popupState, popupState2);
    }

    public void b(a aVar, PopupState popupState, PopupState popupState2) {
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void d(c cVar, boolean z, int i) {
        m.g(this, cVar, z, i);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void i(c cVar, String str, String str2) {
        m.h(this, cVar, str, str2);
    }

    public void l(a aVar, int i, String str) {
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void h(c cVar) {
        m.f(this, cVar);
    }

    public void k(a aVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.l
    public void e(c cVar, boolean z) {
        m.c(this, cVar, z);
    }

    public void j(a aVar, String str) {
    }
}
