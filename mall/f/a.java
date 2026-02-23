package com.xunmeng.pinduoduo.mall.f;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.pinduoduo.popup.j;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements b {
    private final String b;
    private WeakReference<com.xunmeng.pinduoduo.popup.highlayer.a> c;

    @Override // com.xunmeng.pinduoduo.mall.f.b
    public void a(Context context) {
        com.xunmeng.pinduoduo.popup.highlayer.a aVar;
        WeakReference<com.xunmeng.pinduoduo.popup.highlayer.a> weakReference = this.c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.dismiss();
        }
        if (context instanceof Activity) {
            com.xunmeng.pinduoduo.popup.highlayer.a.b w = j.w();
            this.c = new WeakReference<>(w.b("pdd_mall_lego_pages.html?lego_minversion=5.78.0&minversion=5.78.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fpdd_mall_lego_pages%2Fget_config%2Fpdd_mall_detail_layer&mall_id=" + this.b).c("mall_detail").i().l().o(500).A((Activity) context));
        }
    }

    public a(String str) {
        this.b = str;
    }
}
