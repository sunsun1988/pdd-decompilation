package com.xunmeng.pinduoduo.sku_checkout.checkout.components.l;

import com.xunmeng.pinduoduo.checkout_core.data.additionalService.AdditionalSrvItem;
import com.xunmeng.pinduoduo.checkout_core.data.additionalService.CellDisplayItem;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21344a;
    public AdditionalSrvItem b;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g;
    public int h;

    public void i(AdditionalSrvItem additionalSrvItem) {
        CellDisplayItem cellDisplayItem;
        if (com.android.efix.d.c(new Object[]{additionalSrvItem}, this, f21344a, false, 12866).f1422a) {
            return;
        }
        this.b = additionalSrvItem;
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(additionalSrvItem).h(b.f21345a).j(null);
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                cellDisplayItem = (CellDisplayItem) V.next();
                if (cellDisplayItem != null && cellDisplayItem.isSelected()) {
                    break;
                }
            }
        }
        cellDisplayItem = null;
        CellDisplayItem.TitleDesc titleDesc = (CellDisplayItem.TitleDesc) com.xunmeng.pinduoduo.arch.foundation.b.f.c(cellDisplayItem).h(c.f21346a).j(null);
        CellDisplayItem.TitleDesc titleDesc2 = (CellDisplayItem.TitleDesc) com.xunmeng.pinduoduo.arch.foundation.b.f.c(cellDisplayItem).h(g.f21350a).j(null);
        this.c = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(titleDesc).h(h.f21351a).j(null);
        this.d = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(titleDesc2).h(i.f21352a).j(null);
        this.e = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(titleDesc).h(j.f21353a).h(k.f21354a).j("#151516");
        this.f = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(titleDesc2).h(l.f21355a).h(m.f21356a).j("#9C9C9C");
        this.g = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(titleDesc).h(n.f21357a).h(d.f21347a).j(14));
        this.h = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(titleDesc2).h(e.f21348a).h(f.f21349a).j(13));
    }
}
