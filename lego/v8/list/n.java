package com.xunmeng.pinduoduo.lego.v8.list;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    static int f16921a = 1;
    private AtomicInteger c = new AtomicInteger(10);
    private Map<String, Integer> d = new ConcurrentHashMap();

    public int b(String str, int i, int i2) {
        Integer num;
        if (str == null) {
            com.xunmeng.pinduoduo.lego.log.d.b("LegoV8ItemTypeHelper", "cellType is empty which is not allowed, please check. section = " + i + ", position = " + i2);
            return f16921a;
        } else if (this.d.containsKey(str) && (num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.d, str)) != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b(num);
        } else {
            int andIncrement = this.c.getAndIncrement();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, str, Integer.valueOf(andIncrement));
            return andIncrement;
        }
    }
}
