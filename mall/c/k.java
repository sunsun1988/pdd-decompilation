package com.xunmeng.pinduoduo.mall.c;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    public static boolean b(List<com.xunmeng.pinduoduo.mall.combiner_order.z> list) {
        return list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 30;
    }

    public static void a(String str, String str2, boolean z) {
        Message0 message0 = new Message0(str);
        message0.put("goods_id", str2);
        message0.put("is_selected", Boolean.valueOf(z));
        MessageCenter.getInstance().send(message0);
    }
}
