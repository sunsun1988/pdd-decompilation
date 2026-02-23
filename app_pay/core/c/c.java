package com.xunmeng.pinduoduo.app_pay.core.c;

import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends a {
    @Override // com.xunmeng.pinduoduo.app_pay.core.c.a
    public void d() {
        if (this.b.getPrepayInfo() != null) {
            this.f7674a.b(CommandConfig.VIDEO_DUMP, this.b.getPrepayInfo(), this.c);
        } else {
            this.c.f(0, null, null, 6004202, "创单且预支付成功但预支付信息为空");
        }
    }

    public c(com.xunmeng.pinduoduo.app_pay.core.b.d dVar, PayParam payParam, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        super(dVar, payParam, cVar);
    }
}
