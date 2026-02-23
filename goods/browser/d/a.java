package com.xunmeng.pinduoduo.goods.browser.d;

import android.content.Context;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.goods.browser.b.d;
import com.xunmeng.pinduoduo.goods.browser.view.e;
import com.xunmeng.pinduoduo.goods.model.m;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private e p;
    private d q;

    public void a(e eVar) {
        this.p = eVar;
        this.q = new com.xunmeng.pinduoduo.goods.browser.b.a(this);
    }

    public void b(Context context, PhotoBrowserConfig photoBrowserConfig, ForwardProps forwardProps) {
        this.q.a(context, photoBrowserConfig, forwardProps);
    }

    public void c(int i) {
        this.q.b(i);
        this.q.k(i);
        this.p.b(this.q.c(), this.q.d());
    }

    public int d() {
        return this.q.c();
    }

    public int e() {
        return this.q.d();
    }

    public boolean f() {
        return this.q.e();
    }

    public List<String> g() {
        return this.q.g();
    }

    public String h() {
        return this.q.h();
    }

    public com.xunmeng.pinduoduo.api_review.entity.d i() {
        return this.q.i();
    }

    public String j() {
        return this.q.j();
    }

    public boolean k() {
        return this.q.m();
    }

    public void l(Context context) {
        this.q.n(context);
    }

    public void m() {
        this.p.d();
    }

    public void n() {
        this.p.c();
    }

    public m o() {
        return this.q.p();
    }
}
