package com.xunmeng.pinduoduo.goods.bottom.section;

import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.group.YellowBarGroup;
import com.xunmeng.pinduoduo.goods.util.am;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z extends n {
    @Override // com.xunmeng.pinduoduo.goods.bottom.section.n
    protected void O() {
        CombineGroup groupInfo;
        if (this.I != null && (groupInfo = this.I.getGroupInfo()) != null && !this.J) {
            this.J = true;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(99503).c("expiring_group_prompt").h("group_order_id", groupInfo.getGroupOrderId()).o().p();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.n, com.xunmeng.pinduoduo.goods.bottom.section.a
    protected void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        YellowBarGroup yellowBarGroup = (YellowBarGroup) bVar.getSectionData(YellowBarGroup.class);
        if (yellowBarGroup == null) {
            yellowBarGroup = com.xunmeng.pinduoduo.goods.model.n.z(mVar);
        }
        if (yellowBarGroup == null) {
            r(8);
            return;
        }
        this.I = yellowBarGroup;
        N(yellowBarGroup);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.n, android.view.View.OnClickListener
    public void onClick(View view) {
        CombineGroup groupInfo;
        if (com.xunmeng.pinduoduo.util.aa.a() || this.I == null || (groupInfo = this.I.getGroupInfo()) == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073zY", "0");
        am.b(this.f15692a, this.d, groupInfo, com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(99503).c("expiring_group_prompt").h("group_order_id", groupInfo.getGroupOrderId()).n().p());
    }

    public z(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }
}
