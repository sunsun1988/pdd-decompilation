package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.checkout_core.data.ConcentratedTransportationVo;
import com.xunmeng.pinduoduo.checkout_core.data.additionalService.AdditionalSrvItem;
import com.xunmeng.pinduoduo.checkout_core.data.additionalService.CellDisplayItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class cy {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21157a;

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q b(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21157a, true, 12680);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q) c.b;
        }
        if (aVar == null || aVar.u == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q qVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q();
        com.xunmeng.pinduoduo.checkout_core.data.i iVar = aVar.u;
        if (iVar != null) {
            qVar.f21360a = iVar;
            qVar.b = iVar.c;
            List<com.xunmeng.pinduoduo.checkout_core.data.f.a> d = iVar.d();
            if (d != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.checkout_core.data.f.a aVar2 = (com.xunmeng.pinduoduo.checkout_core.data.f.a) V.next();
                    if (aVar2 != null && aVar2.b) {
                        qVar.c = aVar2.c;
                    }
                }
            }
        }
        return qVar;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a d(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21157a, true, 12681);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a) c.b;
        }
        if (aVar == null || aVar.w == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a aVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a();
        aVar2.j(aVar.w);
        return aVar2;
    }

    public static void e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, List<String> list, String str) {
        List<CellDisplayItem> list2 = null;
        if (!com.android.efix.d.c(new Object[]{bVar, list, str}, null, f21157a, true, 12682).f1422a && bVar != null && list != null && !list.isEmpty()) {
            List list3 = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.v).h(cz.f21158a).j(null);
            if (list3 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list3) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list3);
                while (true) {
                    if (!V.hasNext()) {
                        break;
                    }
                    AdditionalSrvItem additionalSrvItem = (AdditionalSrvItem) V.next();
                    if (additionalSrvItem != null && TextUtils.equals(str, additionalSrvItem.getType())) {
                        list2 = additionalSrvItem.getCellDisplayItemList();
                        break;
                    }
                }
            }
            if (list2 != null && !list2.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                while (V2.hasNext()) {
                    CellDisplayItem cellDisplayItem = (CellDisplayItem) V2.next();
                    if (cellDisplayItem != null) {
                        if (cellDisplayItem.isSelected()) {
                            cellDisplayItem.setSelected(false);
                        }
                        if (list.contains(cellDisplayItem.getItemId())) {
                            cellDisplayItem.setSelected(true);
                        }
                    }
                }
            }
        }
    }

    public static void f(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, ConcentratedTransportationVo.ConsoServiceProviderInfo consoServiceProviderInfo) {
        if (!com.android.efix.d.c(new Object[]{bVar, consoServiceProviderInfo}, null, f21157a, true, 12683).f1422a && bVar != null && consoServiceProviderInfo != null) {
            ConcentratedTransportationVo concentratedTransportationVo = (ConcentratedTransportationVo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.w).h(da.f21159a).j(null);
            if (concentratedTransportationVo != null) {
                concentratedTransportationVo.setConsoServiceProviderInfo(consoServiceProviderInfo);
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a aVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.w).j(null);
            if (aVar != null) {
                aVar.j(aVar.f21233a);
            }
        }
    }

    public static List<String> g(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        CellDisplayItem cellDisplayItem;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21157a, true, 12684);
        if (c.f1422a) {
            return (List) c.b;
        }
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(db.f21160a).h(dc.f21161a).j(null);
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                List list2 = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c((AdditionalSrvItem) V.next()).h(dd.f21162a).j(null);
                if (list2 != null && !list2.isEmpty()) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V2.hasNext()) {
                        cellDisplayItem = (CellDisplayItem) V2.next();
                        if (cellDisplayItem != null && cellDisplayItem.isSelected()) {
                            break;
                        }
                    }
                }
                cellDisplayItem = null;
                if (cellDisplayItem != null) {
                    arrayList.add(cellDisplayItem.getItemId());
                }
            }
        }
        return arrayList;
    }

    public static Object h(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q qVar;
        if (bVar == null || (qVar = bVar.u) == null) {
            return null;
        }
        return qVar.c;
    }

    public static void k(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, String str) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q qVar;
        List<com.xunmeng.pinduoduo.checkout_core.data.f.a> list = null;
        if (com.android.efix.d.c(new Object[]{bVar, str}, null, f21157a, true, 12685).f1422a || bVar == null || TextUtils.isEmpty(str) || (qVar = bVar.u) == null) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.data.i iVar = qVar.f21360a;
        if (iVar != null) {
            list = iVar.d();
        }
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.data.f.a aVar = (com.xunmeng.pinduoduo.checkout_core.data.f.a) V.next();
                if (aVar != null) {
                    aVar.b = TextUtils.equals(str, aVar.f13184a);
                }
            }
        }
    }

    public static AdditionalDisplayVo c(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar != null && aVar.v != null) {
            return aVar.v;
        }
        return null;
    }

    public static void i(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, String str) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q qVar;
        if (bVar == null || (qVar = bVar.u) == null) {
            return;
        }
        qVar.b = str;
    }

    public static void j(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, Object obj) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q qVar;
        if (bVar == null || (qVar = bVar.u) == null) {
            return;
        }
        qVar.c = obj;
    }
}
