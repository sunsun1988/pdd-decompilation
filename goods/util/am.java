package com.xunmeng.pinduoduo.goods.util;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GoodsDetailTransitionExt;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.model.ag;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class am {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a();

        void b();
    }

    public static boolean e(com.xunmeng.pinduoduo.goods.model.m mVar, Map<String, String> map) {
        com.xunmeng.pinduoduo.goods.model.ag agVar;
        PostcardExt postcardExt;
        if (mVar == null || (agVar = mVar.P) == null || (postcardExt = mVar.f) == null) {
            return false;
        }
        if (map == null) {
            map = new HashMap<>(4);
        }
        Map<String, String> ocMap = postcardExt.getOcMap();
        HashMap hashMap = new HashMap(4);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (ocMap != null && ocMap.containsKey(key)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, key, postcardExt.getOcValue(key));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, key, null);
            }
            postcardExt.putOc(key, value);
        }
        agVar.j(ag.b.k(2).o(new GoodsDetailTransitionExt(false, false)).l(postcardExt.getGroupOrderId()).m(postcardExt).p(map));
        Map<String, String> ocMap2 = postcardExt.getOcMap();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            String str = (String) entry2.getKey();
            String str2 = (String) entry2.getValue();
            if (str2 == null && ocMap2 != null) {
                ocMap2.remove(str);
            } else {
                postcardExt.putOc(str, str2);
            }
        }
        return true;
    }

    public static void a(Activity activity, CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, a aVar) {
        if (activity != null && mVar != null && combineGroup != null && mVar.d() != null) {
            if (ag.s(mVar)) {
                ag.t(activity, null);
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.goods.model.ag agVar = mVar.P;
            if (agVar != null) {
                ag.b l = ag.b.k(3).m(mVar.f).n(1).l(combineGroup.getGroupOrderId());
                if (j.bR() && combineGroup.getEnhanceButtonTagIcon() != null) {
                    GoodsDetailTransitionExt goodsDetailTransitionExt = new GoodsDetailTransitionExt();
                    goodsDetailTransitionExt.putPassMap("enhance_success_group", "1");
                    l.o(goodsDetailTransitionExt);
                }
                agVar.j(l);
                if (aVar != null) {
                    aVar.b();
                }
            }
        }
    }

    public static void f(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        com.xunmeng.pinduoduo.goods.model.ag agVar;
        PostcardExt postcardExt;
        if (mVar == null || com.xunmeng.pinduoduo.goods.model.n.c(mVar) == null || (agVar = mVar.P) == null || !agVar.o() || (postcardExt = mVar.f) == null) {
            return;
        }
        String groupOrderId = postcardExt.getGroupOrderId();
        GoodsDetailTransitionExt goodsDetailTransitionExt = new GoodsDetailTransitionExt(false, false);
        if (!TextUtils.isEmpty(str)) {
            goodsDetailTransitionExt.putPassMap("sku_id", str);
        }
        agVar.j(ag.b.k(2).o(goodsDetailTransitionExt).l(groupOrderId).m(postcardExt));
    }

    public static void b(Context context, com.xunmeng.pinduoduo.goods.model.m mVar, CombineGroup combineGroup, Map<String, String> map) {
        if (com.xunmeng.pinduoduo.util.x.a(context) && combineGroup != null) {
            if (mVar != null && ag.s(mVar)) {
                ag.t(context, null);
            } else if (mVar != null && (context instanceof Activity) && !combineGroup.isSelfGroup()) {
                com.xunmeng.pinduoduo.goods.widget.aj.g(null, (Activity) context, combineGroup, mVar);
            } else {
                String groupOrderId = combineGroup.getGroupOrderId();
                if (!TextUtils.isEmpty(groupOrderId)) {
                    RouterService.getInstance().builder(context, "group7.html?group_order_id=" + groupOrderId + "&ts=" + TimeStamp.getRealLocalTime()).t(map).E().r();
                }
            }
        }
    }

    public static void c(String str, Context context, com.xunmeng.pinduoduo.goods.model.m mVar, String str2, int i, String str3, CombineGroup combineGroup) {
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.router.e.a(context, RouterService.getInstance().url2ForwardProps(str), null);
        } else if (mVar != null && mVar.f != null) {
            com.xunmeng.pinduoduo.goods.model.ag agVar = mVar.P;
            if (i > 0) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(i).c(str3).n().p();
            }
            if (agVar != null) {
                ag.b n = ag.b.k(4).l(str2).n(0);
                if (j.bR() && combineGroup != null && combineGroup.getEnhanceButtonTagIcon() != null) {
                    GoodsDetailTransitionExt goodsDetailTransitionExt = new GoodsDetailTransitionExt();
                    goodsDetailTransitionExt.putPassMap("enhance_success_group", "1");
                    n.o(goodsDetailTransitionExt);
                }
                agVar.j(n);
            }
        }
    }

    public static void d(Context context, com.xunmeng.pinduoduo.goods.model.m mVar, int i, CombineGroup combineGroup) {
        if (!com.xunmeng.pinduoduo.util.x.a(context) || mVar == null || mVar.f == null) {
            return;
        }
        com.xunmeng.pinduoduo.goods.model.ag agVar = mVar.P;
        if (i > 0) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(i).n().p();
        }
        if (agVar != null) {
            ag.b n = ag.b.k(5).n(0);
            if (j.bR() && combineGroup != null && combineGroup.getEnhanceButtonTagIcon() != null) {
                GoodsDetailTransitionExt goodsDetailTransitionExt = new GoodsDetailTransitionExt();
                goodsDetailTransitionExt.putPassMap("enhance_success_group", "1");
                n.o(goodsDetailTransitionExt);
            }
            agVar.j(n);
        }
    }
}
