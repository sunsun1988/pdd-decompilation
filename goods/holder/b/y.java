package com.xunmeng.pinduoduo.goods.holder.b;

import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.InsuranceResponse;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y extends c {
    private InsuranceResponse D;

    @Override // com.xunmeng.pinduoduo.goods.holder.b.c, com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: B */
    public void l(com.xunmeng.pinduoduo.goods.entity.section.data.c cVar) {
        if (!this.w) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(573709).o().p();
            this.w = true;
        }
        super.l(cVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.c, com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.x = com.xunmeng.pinduoduo.goods.utils.a.t;
        this.y = com.xunmeng.pinduoduo.goods.utils.a.t;
        super.k(view);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.c, android.view.View.OnClickListener
    public void onClick(View view) {
        InsuranceResponse insuranceResponse;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cz", "0");
        if (!com.xunmeng.pinduoduo.util.aa.a() && (insuranceResponse = this.D) != null) {
            this.m = insuranceResponse.getSkipUrl();
            if (TextUtils.isEmpty(this.m)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073CA", "0");
                return;
            }
            com.xunmeng.pinduoduo.router.e.j(this.d, this.m);
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(573709).n().p();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.c, com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: A */
    public com.xunmeng.pinduoduo.goods.entity.section.data.c j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        InsuranceResponse insuranceResponse = (InsuranceResponse) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar.t()).h(z.f15944a).j(null);
        this.D = insuranceResponse;
        if (insuranceResponse == null) {
            return null;
        }
        return new com.xunmeng.pinduoduo.goods.entity.section.data.c(insuranceResponse.getIconUrl(), this.D.getInsuranceDesc(), this.D.getText(), null, null, null);
    }
}
