package com.xunmeng.pinduoduo.sku_checkout.checkout.components.h;

import android.view.View;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a {
    private LoadingViewHolder e;

    public void a() {
        this.e.showLoading(i(), com.pushsdk.a.d, LoadingType.BLACK, true);
    }

    public void b(String str) {
        if (str != null && str.contains("\n")) {
            this.e.showLoading(i(), str, LoadingType.MULTILINE_MESSAGE);
        } else {
            this.e.showLoading(i(), str, LoadingType.MESSAGE);
        }
    }

    public void c() {
        this.e.hideLoading();
    }

    public a(View view, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
        this.e = new LoadingViewHolder();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    protected void d(View view) {
    }
}
