package com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.sku_checkout.d.br;
import com.xunmeng.pinduoduo.sku_checkout.entity.FavMallResponse;
import com.xunmeng.pinduoduo.sku_checkout.entity.t;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0864a f21282a;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a b;
    private boolean h;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.b.a i;
    private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.a g = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.a();
    private final String j = "_oc_source";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0864a {
        boolean K();

        void bv(String str);
    }

    public void e(com.xunmeng.pinduoduo.sku_checkout.g.a aVar, FavMallResponse favMallResponse, int i) {
        if (i >= 2) {
            aVar.cf(favMallResponse);
            f();
        }
    }

    public void f() {
        this.h = false;
    }

    private void k(final com.xunmeng.pinduoduo.sku_checkout.g.a aVar, final com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar, JsonElement jsonElement, String str, String str2, final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2) {
        String str3;
        String str4;
        com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar3;
        JsonElement jsonElement2;
        Map<String, String> B;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wm", "0");
        com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar4 = null;
        if (bVar2 != null && bVar2.aU() && bVar2.b != null && (B = bVar2.b.B()) != null && B.containsKey("_oc_source")) {
            str3 = (String) l.h(B, "_oc_source");
        } else {
            str3 = null;
        }
        if (aVar != null) {
            String str5 = aVar.aZ().d;
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar2 = aVar.aZ().r;
            if (aVar2 != null) {
                bVar4 = aVar2.f;
            }
            str4 = str5;
            bVar3 = bVar4;
            jsonElement2 = aVar.m.X();
        } else {
            str4 = com.pushsdk.a.d;
            bVar3 = null;
            jsonElement2 = null;
        }
        br.c(bVar3, str4, str, jsonElement, str3, str2, br.a(), jsonElement2, new t() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a.3
            @Override // com.xunmeng.pinduoduo.sku_checkout.entity.t
            public void e(boolean z, JsonElement jsonElement3, JsonElement jsonElement4, String str6, int i, String str7) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar5;
                Logger.logI("CouponWindowPresent", "[takeCouponCallback]:" + z, "0");
                if (!a.this.f21282a.K()) {
                    return;
                }
                if (z) {
                    if (jsonElement3 != null && !jsonElement3.isJsonNull() && (bVar5 = bVar) != null) {
                        bVar5.y(true);
                        bVar.x(false);
                        bVar.m(jsonElement3);
                        if (a.this.b != null) {
                            a.this.b.b = true;
                        }
                    }
                    if (jsonElement4 != null && !jsonElement4.isJsonNull() && a.this.b != null) {
                        a.this.b.b = true;
                    }
                    if (com.xunmeng.pinduoduo.sku_checkout.i.a.bp() && bVar2 != null && aVar != null) {
                        if (!TextUtils.isEmpty(str6)) {
                            a.this.f21282a.bv(str6);
                        }
                        bVar2.aO(1005);
                        aVar.bg();
                    }
                }
                a.this.f();
            }
        }, this.g.f21280a, true);
    }

    public void c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, InterfaceC0864a interfaceC0864a) {
        this.i = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.b.a();
        this.f21282a = interfaceC0864a;
        this.g.c(bVar);
    }

    public void d(final com.xunmeng.pinduoduo.sku_checkout.g.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2, String str) {
        JsonElement jsonElement;
        String str2;
        String str3;
        int i;
        if (this.h) {
            return;
        }
        this.h = true;
        this.b = bVar.q;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar3 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) f.c(bVar.q).h(b.f21287a).j(null);
        if (bVar2 != null) {
            JsonElement jsonElement2 = bVar2.b;
            String al = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(jsonElement2);
            i = bVar2.f;
            String str4 = bVar2.e;
            jsonElement = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.av(jsonElement2);
            str3 = str4;
            str2 = al;
        } else {
            jsonElement = null;
            str2 = null;
            str3 = null;
            i = 0;
        }
        if (bVar.aT()) {
            if (jsonElement == null && TextUtils.isEmpty(str)) {
                f();
            } else {
                k(aVar, bVar3, jsonElement, str, str3, bVar);
            }
        } else if (bVar3 != null && (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str))) {
            if (!TextUtils.isEmpty(str2) && str2 != null && i == 31) {
                final int[] iArr = {0};
                final FavMallResponse[] favMallResponseArr = {null};
                if (!TextUtils.isEmpty(str)) {
                    l(bVar3, null, str, str3, bVar.d, bVar.aU(), bVar.b, bVar.K, new t() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a.1
                        @Override // com.xunmeng.pinduoduo.sku_checkout.entity.t
                        public void e(boolean z, JsonElement jsonElement3, JsonElement jsonElement4, String str5, int i2, String str6) {
                            int[] iArr2 = iArr;
                            iArr2[0] = iArr2[0] + 1;
                            a.this.e(aVar, favMallResponseArr[0], iArr2[0]);
                        }
                    });
                } else {
                    iArr[0] = l.b(iArr, 0) + 1;
                }
                this.i.a(str2, str3, new CMTCallback<FavMallResponse>() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a.2
                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: e */
                    public void onResponseSuccess(int i2, FavMallResponse favMallResponse) {
                        FavMallResponse[] favMallResponseArr2 = favMallResponseArr;
                        favMallResponseArr2[0] = favMallResponse;
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + 1;
                        a.this.e(aVar, favMallResponseArr2[0], iArr2[0]);
                    }
                });
                return;
            }
            l(bVar3, str2, str, str3, bVar.d, bVar.aU(), bVar.b, bVar.K, null);
        } else {
            f();
        }
    }

    private void l(final com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar, String str, String str2, String str3, String str4, boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar, String str5, final t tVar) {
        String str6;
        Map<String, String> B;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wn", "0");
        if (z && aVar != null && (B = aVar.B()) != null && B.containsKey("_oc_source")) {
            str6 = (String) l.h(B, "_oc_source");
        } else {
            str6 = null;
        }
        br.b(str2, str, str6, str3, str4, br.a(), new t() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a.4
            @Override // com.xunmeng.pinduoduo.sku_checkout.entity.t
            public void e(boolean z2, JsonElement jsonElement, JsonElement jsonElement2, String str7, int i, String str8) {
                Logger.logI("CouponWindowPresent", "[takeCouponCallback]:" + z2, "0");
                if (!a.this.f21282a.K()) {
                    return;
                }
                t tVar2 = tVar;
                if (tVar2 != null) {
                    tVar2.e(z2, jsonElement, jsonElement2, str7, i, str8);
                }
                if (z2) {
                    if (jsonElement != null && !jsonElement.isJsonNull()) {
                        bVar.y(true);
                        bVar.x(false);
                        bVar.m(jsonElement);
                        if (a.this.b != null) {
                            a.this.b.b = true;
                        }
                    }
                    if (jsonElement2 != null && !jsonElement2.isJsonNull() && a.this.b != null) {
                        a.this.b.b = true;
                    }
                }
                a.this.f();
            }
        }, this.g.f21280a, str5);
    }
}
