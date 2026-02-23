package com.xunmeng.pinduoduo.app_default_home.icon;

import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h extends Trackable<QuickEntrance> {

    /* renamed from: a  reason: collision with root package name */
    public int f7243a;
    public int b;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public String toString() {
        if (this.t != 0) {
            return ((QuickEntrance) this.t).name;
        }
        return PayChannel.IconContentVO.TYPE_ICON;
    }

    public h(QuickEntrance quickEntrance, int i, int i2, String str) {
        super(quickEntrance, str);
        this.f7243a = i;
        this.b = i2;
    }
}
