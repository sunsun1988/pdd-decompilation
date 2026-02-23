package com.xunmeng.pinduoduo.pay_ui.unipayment.helper;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f implements com.xunmeng.pinduoduo.pay_core.common.b.a {
    private final BaseFragment h;
    private final PayBiz i;

    private boolean j() {
        if (this.i == PayBiz.ORDER) {
            return true;
        }
        return false;
    }

    public f(BaseFragment baseFragment, PayBiz payBiz) {
        this.h = baseFragment;
        this.i = payBiz;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.common.b.a
    public void a() {
        if (j()) {
            ITracker.event().with(this.h).pageElSn(4965258).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.common.b.a
    public void b(int i) {
        if (j() && 10 == i) {
            ITracker.event().with(this.h).pageElSn(4965260).append("way", 1).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.common.b.c
    public void d(int i) {
        if (j() && 10 == i) {
            ITracker.event().with(this.h).pageElSn(4965259).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.common.b.c
    public void e(int i) {
        if (j() && 10 == i) {
            ITracker.event().with(this.h).pageElSn(4965259).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.common.b.a
    public void c() {
        com.xunmeng.pinduoduo.pay_core.common.b.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.common.b.c
    public void f() {
        com.xunmeng.pinduoduo.pay_core.common.b.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.common.b.c
    public void g() {
        com.xunmeng.pinduoduo.pay_core.common.b.b.b(this);
    }
}
