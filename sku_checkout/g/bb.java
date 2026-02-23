package com.xunmeng.pinduoduo.sku_checkout.g;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bb {

    /* renamed from: a  reason: collision with root package name */
    public static int f21683a = 5000;
    private SkuSection.YellowLabel g;
    private List<com.xunmeng.pinduoduo.sku_service.entity.h> h;
    private final a i;
    private SkuEntity j;
    private com.xunmeng.pinduoduo.sku_checkout.view.c k;
    private PddHandler l;

    public boolean d(String str) {
        return e(str, null);
    }

    private boolean m() {
        SkuEntity skuEntity = this.j;
        if (skuEntity == null) {
            return this.k.bb(this.h);
        }
        return this.k.bb(skuEntity.getYellowLabelList());
    }

    private boolean n() {
        SkuSection.YellowLabel yellowLabel;
        if (this.k == null || (yellowLabel = this.g) == null) {
            return false;
        }
        SkuEntity skuEntity = this.j;
        if (skuEntity == null) {
            if (TextUtils.isEmpty(yellowLabel.getEndTime())) {
                return d(this.g.getSkuUnSelectLabel());
            }
            return c(this.g.getSkuUnSelectLabel(), this.g.getEndTime());
        } else if (TextUtils.isEmpty(skuEntity.getYellowEndTime())) {
            return d(this.j.getYellowLabel());
        } else {
            return c(this.j.getYellowLabel(), this.j.getYellowEndTime());
        }
    }

    public boolean b(boolean z) {
        if (z) {
            return m();
        }
        return n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bb(a aVar, com.xunmeng.pinduoduo.sku_checkout.view.c cVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, SkuEntity skuEntity, PddHandler pddHandler) {
        this.i = aVar;
        this.k = cVar;
        this.g = f(aaVar);
        this.h = o(aaVar);
        this.j = skuEntity;
        this.l = pddHandler;
    }

    public static SkuSection.YellowLabel f(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        return (SkuSection.YellowLabel) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(aaVar)).h(bc.f21684a).j(null);
    }

    private List<com.xunmeng.pinduoduo.sku_service.entity.h> o(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(aaVar)).h(bd.f21685a).j(null);
    }

    public boolean c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.k == null || this.l == null) {
            return false;
        }
        com.xunmeng.pinduoduo.sku.f.a aVar = new com.xunmeng.pinduoduo.sku.f.a(str, str2);
        if (TextUtils.isEmpty(aVar.b())) {
            this.k.aw(this.i.W(true, false), this.i.W(true, true));
            this.k.ay(0, null);
            return false;
        }
        this.k.aw(this.i.W(false, false), this.i.W(false, true));
        this.k.ay(5, aVar.b());
        int i = f21683a;
        if (i > 0) {
            this.l.sendEmptyMessageDelayed("SkuCheckPromotionsPresenter#handleCountDownPromotions", 0, i);
        }
        return true;
    }

    public boolean e(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.k.ay(5, str);
        return true;
    }
}
