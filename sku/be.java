package com.xunmeng.pinduoduo.sku;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.threadpool.PddHandler;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class be {
    private SkuSection.YellowLabel e;
    private SkuEntity f;
    private String g;
    private ISkuView h;
    private CharSequence i;
    private CharSequence j;
    private PddHandler k;

    public boolean a() {
        SkuSection.YellowLabel yellowLabel;
        if (this.h == null || (yellowLabel = this.e) == null) {
            return false;
        }
        SkuEntity skuEntity = this.f;
        if (skuEntity == null) {
            if (TextUtils.isEmpty(yellowLabel.getEndTime())) {
                return c(this.e.getSkuUnSelectLabel());
            }
            return b(this.e.getSkuUnSelectLabel(), this.e.getEndTime());
        } else if (TextUtils.isEmpty(skuEntity.getYellowEndTime())) {
            return c(this.f.getYellowLabel());
        } else {
            return b(this.f.getYellowLabel(), this.f.getYellowEndTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public be(ISkuView iSkuView, com.xunmeng.pinduoduo.goods.model.aa aaVar, SkuEntity skuEntity, String str, CharSequence charSequence, CharSequence charSequence2, PddHandler pddHandler) {
        this.h = iSkuView;
        this.e = d(aaVar);
        this.f = skuEntity;
        this.g = str;
        this.i = charSequence;
        this.j = charSequence2;
        this.k = pddHandler;
    }

    public static SkuSection.YellowLabel d(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        return (SkuSection.YellowLabel) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(aaVar)).h(bf.f20884a).j(null);
    }

    public boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.h == null || this.k == null) {
            return false;
        }
        com.xunmeng.pinduoduo.sku.f.a aVar = new com.xunmeng.pinduoduo.sku.f.a(str, str2);
        if (TextUtils.isEmpty(aVar.b())) {
            this.h.B(this.j);
            this.h.C(0, null, this.g);
            return false;
        }
        this.h.B(this.i);
        this.h.C(5, aVar.b(), this.g);
        if (aVar.e() > 0) {
            this.k.sendEmptyMessageDelayed("handleCountDownPromotions", 0, aVar.e());
            return true;
        }
        return true;
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ISkuView iSkuView = this.h;
        if (iSkuView != null) {
            iSkuView.C(5, str, this.g);
            return true;
        }
        return true;
    }
}
