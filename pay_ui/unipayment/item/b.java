package com.xunmeng.pinduoduo.pay_ui.unipayment.item;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.ChannelExtraDataVO;
import com.xunmeng.pinduoduo.pay_core.entity.pay.DdPayCardInfoVo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.pay_core.unipayment.item.d {
    public final Runnable A;
    public DdPayCardInfoVo B;
    private com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.b C;

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.item.d
    public com.xunmeng.pinduoduo.pay_core.unipayment.item.b u() {
        if (this.C == null) {
            this.C = new com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.b(this);
        }
        return this.C;
    }

    public b(int i, String str, Runnable runnable, ChannelExtraDataVO channelExtraDataVO) {
        super(i, str);
        List<DdPayCardInfoVo> list;
        this.A = runnable;
        if (channelExtraDataVO != null && (list = channelExtraDataVO.duoDuoBindCardVOList) != null && !list.isEmpty()) {
            this.B = (DdPayCardInfoVo) l.y(list, 0);
        }
    }
}
