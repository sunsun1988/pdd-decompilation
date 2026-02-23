package com.xunmeng.pinduoduo.checkout_core.view.paymentchannel;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.checkout_core.data.h;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.e;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private List<PayButtonContent> A;
    private List<PayButtonContent> B;

    /* renamed from: a  reason: collision with root package name */
    public PayChannel f13214a;
    public PayMethod b;
    public PayChannel.a c;
    public String d;
    public PayChannel.a e;
    public PayChannel.a f;
    public PayChannel.a g;
    public h h;
    public e i;
    public com.xunmeng.pinduoduo.checkout_core.data.pay.h j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public String p;
    public com.xunmeng.pinduoduo.checkout_core.data.b.a q;
    public PayChannel.c r;
    public int s = 0;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.b.equals(((b) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public PayChannel.a t() {
        if (this.e == null && this.f == null) {
            return null;
        }
        return this.g;
    }

    public void w() {
        int i = this.s;
        int i2 = 2;
        if (i == 0) {
            if (!y()) {
                i2 = 1;
            }
            this.s = i2;
            return;
        }
        if (i != 1) {
            i2 = 1;
        }
        this.s = i2;
    }

    public boolean x() {
        int i = this.s;
        if (i == 0) {
            return y();
        }
        if (i == 1) {
            return true;
        }
        return false;
    }

    public boolean y() {
        com.xunmeng.pinduoduo.checkout_core.data.pay.h hVar = this.j;
        if (hVar != null && (hVar.b == null || !p.g(this.j.b))) {
            return true;
        }
        return false;
    }

    public int z() {
        if (this.j == null) {
            return -1;
        }
        int i = this.s;
        if (i == 0) {
            if (y()) {
                return 2;
            }
            return 0;
        } else if (i == 1 || !y()) {
            return 2;
        } else {
            return 3;
        }
    }

    public b(PayMethod payMethod, PayChannel payChannel) {
        this.b = payMethod;
        this.f13214a = payChannel;
        if (payChannel != null) {
            this.c = payChannel.getPayContentVO();
            this.d = payChannel.getPayIconContent();
            this.h = payChannel.getOrderVO();
            this.e = payChannel.getPaySubContentVO();
            this.f = payChannel.getDisableContent();
            this.g = payChannel.getPreShowSubContentVo();
            this.l = payChannel.isExpanding();
            this.m = payChannel.isRefresh();
            this.i = payChannel.getExtInfo();
            this.A = payChannel.getButtonContent();
            this.r = payChannel.getPayButtonContentVo();
            this.B = payChannel.getSkuContent();
            this.n = payChannel.isSign();
            this.k = payChannel.getDisableAppendContent();
        }
    }

    public List<PayButtonContent> u() {
        return this.A;
    }

    public List<PayButtonContent> v() {
        return this.B;
    }
}
