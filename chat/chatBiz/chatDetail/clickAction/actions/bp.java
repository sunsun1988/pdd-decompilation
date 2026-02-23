package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bp extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.d.a(getValue("mall_id"), aVar.e(), new com.xunmeng.pinduoduo.chat.api.foundation.h(this, aVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.bq
            private final bp b;
            private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.h
            public boolean a(Object obj, Map map) {
                return this.b.j(this.c, (Boolean) obj, map);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean j(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Boolean bool, Map map) {
        if (map != null) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("error", com.xunmeng.pinduoduo.aop_defensor.l.h(map, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)) && !com.xunmeng.pinduoduo.aop_defensor.l.R("fail", com.xunmeng.pinduoduo.aop_defensor.l.h(map, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION))) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("click", com.xunmeng.pinduoduo.aop_defensor.l.h(map, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION))) {
                    NewEventTrackerUtils.with(aVar.e()).pageElSn(1186042).click().track();
                    return false;
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("show", com.xunmeng.pinduoduo.aop_defensor.l.h(map, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION))) {
                    NewEventTrackerUtils.with(aVar.e()).pageElSn(1186041).impr().track();
                    return false;
                } else {
                    return false;
                }
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", getValue("mall_id"));
            if (aVar.e() != null) {
                com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.a aVar2 = new com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.a.a(aVar.e(), R.style.pdd_res_0x7f110223, hashMap);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.coupon.CouponDialog");
                aVar2.f();
                return false;
            }
            return false;
        }
        return false;
    }
}
