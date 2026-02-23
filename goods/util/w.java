package com.xunmeng.pinduoduo.goods.util;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.goods.entity.f;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class w {
    public static void a(String str, boolean z, int i, aq aqVar) {
        Message0 message0 = new Message0(str);
        message0.put("isSku", Boolean.valueOf(z));
        if (aqVar != null) {
            message0.put("check_value", aqVar.f);
            SkuItem l = aqVar.l(i);
            if (l != null) {
                message0.put("sku_item_key", l.key);
                message0.put("sku_item_value", l.desc);
            }
        }
        MessageCenter.getInstance().send(message0);
    }

    public static void b(String str, int i, aq aqVar, int i2) {
        com.xunmeng.pinduoduo.goods.entity.f fVar;
        if (aqVar == null || (fVar = aqVar.d) == null) {
            return;
        }
        Message0 message0 = new Message0(str);
        List<f.a> b = fVar.b();
        if (i2 == 0) {
            f.a aVar = fVar.f15805a;
            if (aVar == null) {
                return;
            }
            message0.put("selected_goods_id", aVar.f15806a);
            message0.put("params", aVar.c);
        } else if (i2 == 2 && b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(b) > i && i >= 0) {
            message0.put("selected_goods_id", ((f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i)).f15806a);
            message0.put("params", ((f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i)).c);
        }
        MessageCenter.getInstance().send(message0);
    }

    public static void c(String str, int i, int i2) {
        Message0 message0 = new Message0(str);
        message0.put("page", Integer.valueOf(i));
        message0.put("identify", Integer.valueOf(i2));
        MessageCenter.getInstance().send(message0);
    }
}
