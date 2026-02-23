package com.xunmeng.pinduoduo.goods.dynamic.b;

import android.text.TextUtils;
import android.util.SparseArray;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.goods.util.ab;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static boolean a(com.xunmeng.pinduoduo.goods.b.a.a aVar, m mVar, int i) {
        com.xunmeng.pinduoduo.goods.holder.a.b bVar;
        int i2 = 0;
        if (mVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ak", "0");
            return false;
        }
        List<GoodsDynamicSection> t = n.t(mVar);
        if (t == null) {
            GoodsResponse a2 = ab.a(mVar);
            IntegrationRenderResponse b = ab.b(mVar);
            Logger.logE("GoodsDynamicParser", "generateDynamicFlex2, goodsDynamicSection=null, renderResponse=" + b + ", goodsResponse=" + a2, "0");
            return false;
        }
        int i3 = -1;
        Iterator V = l.V(t);
        while (V.hasNext()) {
            GoodsDynamicSection goodsDynamicSection = (GoodsDynamicSection) V.next();
            if (i > 0 && i3 == i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073AJ", "0");
            } else if (goodsDynamicSection == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073AK", "0");
            } else {
                String sectionId = goodsDynamicSection.getSectionId();
                String reUseSectionId = goodsDynamicSection.getReUseSectionId();
                if (!TextUtils.isEmpty(reUseSectionId)) {
                    sectionId = reUseSectionId;
                }
                Integer b2 = e.b(sectionId);
                SparseArray<com.xunmeng.pinduoduo.goods.holder.a.b> b3 = com.xunmeng.pinduoduo.goods.holder.a.d.b();
                if (b2 == null) {
                    bVar = null;
                } else {
                    bVar = b3.get(p.b(b2));
                }
                if (b.a(goodsDynamicSection, mVar.w())) {
                    Logger.logI("GoodsDynamicParser", "lego sectionId=" + sectionId, "0");
                    com.xunmeng.pinduoduo.goods.helper.b template = goodsDynamicSection.getTemplate();
                    if (template != null && template.e == 1 && bVar != null) {
                        if (bVar.o(mVar)) {
                            aVar.g(p.b(b2)).with(com.xunmeng.pinduoduo.goods.dynamic.c.a.c(goodsDynamicSection));
                            i3 = p.b(b2);
                        }
                    } else {
                        aVar.g(16514816).with(com.xunmeng.pinduoduo.goods.dynamic.c.a.c(goodsDynamicSection));
                        i3 = 16514816;
                    }
                } else if (b2 == null) {
                    Logger.logE("GoodsDynamicParser", "no mapping, sectionId=" + sectionId, "0");
                } else if (bVar == null || bVar.o(mVar)) {
                    if (d(p.b(b2))) {
                        if (goodsDynamicSection.getData() != null) {
                            aVar.g(16515070).with(com.xunmeng.pinduoduo.goods.dynamic.c.a.c(goodsDynamicSection));
                            i3 = 16515070;
                        } else if (i3 != p.b(b2)) {
                            aVar.g(p.b(b2)).with(com.xunmeng.pinduoduo.goods.dynamic.c.a.c(goodsDynamicSection));
                            i3 = p.b(b2);
                        }
                    } else {
                        mVar.an(p.b(b2), goodsDynamicSection);
                        if (b(p.b(b2))) {
                            aVar.g(p.b(b2)).with(com.xunmeng.pinduoduo.goods.dynamic.c.a.c(goodsDynamicSection));
                            i3 = p.b(b2);
                        } else {
                            com.xunmeng.pinduoduo.goods.holder.a.b bVar2 = com.xunmeng.pinduoduo.goods.holder.a.d.b().get(p.b(b2));
                            if (bVar2 == null) {
                                Logger.logE("GoodsDynamicParser", "no mapping binder, viewType=" + b2, "0");
                            } else {
                                if (c(p.b(b2))) {
                                    if (i2 >= 1) {
                                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073AY", "0");
                                    } else {
                                        i2++;
                                    }
                                }
                                aVar.g(p.b(b2)).with(bVar2.b());
                                i3 = p.b(b2);
                                List<com.xunmeng.pinduoduo.goods.dynamic.d.b> h = bVar2.h();
                                if (h != null && !h.isEmpty()) {
                                    Iterator V2 = l.V(h);
                                    while (V2.hasNext()) {
                                        com.xunmeng.pinduoduo.goods.dynamic.d.b bVar3 = (com.xunmeng.pinduoduo.goods.dynamic.d.b) V2.next();
                                        if (bVar3 != null) {
                                            aVar.g(bVar3.g()).with(bVar3.b());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073AZ", "0");
        return true;
    }

    private static boolean b(int i) {
        if (i != 16515071) {
            switch (i) {
                case 16450305:
                case 16450306:
                case 16450307:
                case 16450308:
                case 16450309:
                    return true;
                default:
                    switch (i) {
                        case 16450311:
                        case 16450312:
                        case 16450313:
                        case 16450314:
                        case 16450315:
                        case 16450316:
                        case 16450317:
                        case 16450318:
                        case 16450319:
                        case 16450320:
                        case 16450321:
                        case 16450322:
                            return true;
                        default:
                            return false;
                    }
            }
        }
        return true;
    }

    private static boolean c(int i) {
        if (i == 16454912) {
            return true;
        }
        return false;
    }

    private static boolean d(int i) {
        if (i == 16515071) {
            return true;
        }
        return false;
    }
}
