package com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.GroupPaymentLegaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f21442a = 0;
    private List<b> e;

    public List<GroupPaymentLegaData.MergeRecord> d() {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(this.e);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            arrayList.add(new GroupPaymentLegaData.MergeRecord(bVar.e() + com.pushsdk.a.d, bVar.f()));
        }
        return arrayList;
    }

    public a(List<b> list) {
        this.e = list;
    }

    public void b(List<b> list) {
        this.e = list;
    }

    public List<b> c() {
        return this.e;
    }
}
