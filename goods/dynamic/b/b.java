package com.xunmeng.pinduoduo.goods.dynamic.b;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.h;
import com.xunmeng.pinduoduo.goods.helper.f;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static boolean a(GoodsDynamicSection goodsDynamicSection, String str) {
        boolean z;
        if (goodsDynamicSection == null) {
            return false;
        }
        String sectionId = goodsDynamicSection.getSectionId();
        com.xunmeng.pinduoduo.goods.helper.b template = goodsDynamicSection.getTemplate();
        JsonObject data = goodsDynamicSection.getData();
        c(template, str);
        if (!TextUtils.isEmpty(sectionId) && template != null && template.b != null && data != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && NewAppConfig.e()) {
            com.xunmeng.pinduoduo.goods.m.a.c.a(53800, "checkValid()", "sectionId = " + sectionId);
            return false;
        }
        return z;
    }

    public static GoodsDynamicSection b(m mVar, int i) {
        if (mVar != null) {
            return mVar.ao(i);
        }
        return null;
    }

    public static void c(com.xunmeng.pinduoduo.goods.helper.b bVar, String str) {
        String str2;
        if (bVar != null && j.N()) {
            if (!TextUtils.isEmpty(bVar.b)) {
                Logger.logI("GoodsDynamicHelper", "lego from backend: " + bVar.f15883a, "0");
                com.xunmeng.pinduoduo.goods.helper.e.a(bVar.c, bVar.b);
                if (com.xunmeng.pinduoduo.goods.a.c.h()) {
                    f.b(bVar.f15883a, bVar.c, bVar.b);
                }
            } else if (str != null && !TextUtils.isEmpty(str)) {
                String b = com.xunmeng.pinduoduo.goods.helper.e.d(str).b(bVar.c);
                if (!TextUtils.isEmpty(b)) {
                    bVar.b = b;
                    return;
                }
                if (!TextUtils.isEmpty(bVar.f15883a)) {
                    str2 = bVar.f15883a;
                } else {
                    str2 = " ";
                }
                if (com.xunmeng.pinduoduo.goods.a.c.h()) {
                    String c = f.c(str2, bVar.c);
                    if (!TextUtils.isEmpty(c)) {
                        com.xunmeng.pinduoduo.goods.helper.e.a(bVar.c, c);
                        bVar.b = c;
                        Logger.logI("GoodsDynamicHelper", "obtain lego from mmkv: " + bVar.f15883a, "0");
                        return;
                    }
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ab", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.a(53800, "checkValid(), get null templateContent", "templateId: " + str2 + "," + Arrays.toString(Thread.currentThread().getStackTrace()));
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ac", "0");
                com.xunmeng.pinduoduo.goods.m.a.c.a(53800, "checkTemplateCache(), get null preloadSessionId", Arrays.toString(Thread.currentThread().getStackTrace()));
            }
        }
    }

    public static b.a g(Context context, h hVar) {
        HashMap<String, Object> a2 = com.xunmeng.pinduoduo.goods.util.h.a(hVar.b);
        b.a b = com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(com.xunmeng.pinduoduo.basekit.commonutil.b.a(hVar.f15808a));
        for (Map.Entry<String, Object> entry : a2.entrySet()) {
            if (entry != null) {
                b.i(entry.getKey(), entry.getValue());
            }
        }
        return b;
    }

    public static void h(final List<GoodsDynamicSection> list) {
        if (list != null && !list.isEmpty()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Goods, "GoodsDynamicHelper#parseDynamicAsync", new Runnable(list) { // from class: com.xunmeng.pinduoduo.goods.dynamic.b.c

                /* renamed from: a  reason: collision with root package name */
                private final List f15724a;

                @Override // java.lang.Runnable
                public void run() {
                    b.i(this.f15724a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15724a = list;
                }
            });
        }
    }

    public static void i(List<GoodsDynamicSection> list) {
        Class<?> c;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                GoodsDynamicSection goodsDynamicSection = (GoodsDynamicSection) V.next();
                if (goodsDynamicSection != null && (c = e.c(goodsDynamicSection.getSectionId())) != null) {
                    goodsDynamicSection.parseDataOnce(c);
                }
            }
        }
    }

    public static void j(final GoodsUIResponse goodsUIResponse, final boolean z) {
        if (goodsUIResponse != null) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Goods, "GoodsDynamicHelper#parseDynamicAsync", new Runnable(goodsUIResponse, z) { // from class: com.xunmeng.pinduoduo.goods.dynamic.b.d

                /* renamed from: a  reason: collision with root package name */
                private final GoodsUIResponse f15725a;
                private final boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    b.k(this.f15725a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15725a = goodsUIResponse;
                    this.b = z;
                }
            });
        }
    }

    public static void d(Context context, List<h> list) {
        if (x.a(context) && list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                h hVar = (h) V.next();
                if (hVar != null) {
                    Logger.logI("GoodsDynamicHelper", "pageElSn:" + hVar.f15808a, "0");
                    Logger.logD("GoodsDynamicHelper", "extra:" + hVar.b, "0");
                    g(context, hVar).o().p();
                }
            }
        }
    }

    public static void e(Context context, h hVar) {
        if (!x.a(context) || hVar == null) {
            return;
        }
        Logger.logI("GoodsDynamicHelper", "pageElSn:" + hVar.f15808a, "0");
        Logger.logD("GoodsDynamicHelper", "extra:" + hVar.b, "0");
        g(context, hVar).o().p();
    }

    public static void f(Context context, h hVar) {
        if (!x.a(context) || hVar == null) {
            return;
        }
        Logger.logI("GoodsDynamicHelper", "pageElSn:" + hVar.f15808a, "0");
        Logger.logD("GoodsDynamicHelper", "extra:" + hVar.b, "0");
        g(context, hVar).n().p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(GoodsUIResponse goodsUIResponse, boolean z) {
        if (goodsUIResponse.isNewBottomLego()) {
            goodsUIResponse.getNewBottomSection(GoodsDynamicSection.class, z);
        } else {
            goodsUIResponse.getNewBottomSection(com.xunmeng.pinduoduo.goods.navigation.a.a.class, z);
        }
    }
}
