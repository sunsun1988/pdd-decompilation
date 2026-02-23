package com.xunmeng.pinduoduo.third_party_web;

import android.view.View;
import android.widget.ViewSwitcher;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.model.ErrorViewContent;
import com.xunmeng.pinduoduo.meepo.core.model.HeaderRefreshConfig;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j implements com.xunmeng.pinduoduo.meepo.core.base.g {
    private View D;
    private LoadingViewHolder E = new LoadingViewHolder();
    private FastJsWebView F;

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void k(String str) {
        l(str, null);
    }

    private void G() {
        throw new RuntimeException("暂不支持");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void f(String str) {
        this.F.s(str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void g(String str, Map<String, String> map) {
        this.F.t(str, map);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void l(String str, String str2) {
        this.E.showLoading(this.D, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void m() {
        this.E.hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(View view) {
        this.D = view;
        this.F = (FastJsWebView) view.findViewById(R.id.pdd_res_0x7f091695);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public ViewSwitcher C() {
        return com.xunmeng.pinduoduo.meepo.core.base.h.j(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public com.xunmeng.pinduoduo.meepo.core.base.b u() {
        return com.xunmeng.pinduoduo.meepo.core.base.h.c(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public View x(View view) {
        return com.xunmeng.pinduoduo.meepo.core.base.h.e(this, view);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void e(HeaderRefreshConfig headerRefreshConfig) {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void h(int i) {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void o(ErrorViewContent errorViewContent) {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void t(com.xunmeng.pinduoduo.meepo.core.base.b bVar) {
        com.xunmeng.pinduoduo.meepo.core.base.h.b(this, bVar);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void A() {
        com.xunmeng.pinduoduo.meepo.core.base.h.h(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void B() {
        com.xunmeng.pinduoduo.meepo.core.base.h.i(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public boolean a() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void b() {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void c() {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void d() {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public View i() {
        return this.D;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public View j() {
        return this.F;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void n() {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void p() {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void q() {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public com.xunmeng.pinduoduo.meepo.core.base.m r() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void s() {
        G();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void v() {
        com.xunmeng.pinduoduo.meepo.core.base.h.a(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void w() {
        com.xunmeng.pinduoduo.meepo.core.base.h.d(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void y() {
        com.xunmeng.pinduoduo.meepo.core.base.h.f(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.g
    public void z() {
        com.xunmeng.pinduoduo.meepo.core.base.h.g(this);
    }
}
