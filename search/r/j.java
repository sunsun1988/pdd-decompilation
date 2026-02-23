package com.xunmeng.pinduoduo.search.r;

import com.xunmeng.pinduoduo.entity.Goods;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends com.xunmeng.pinduoduo.app_search_common.f.b {
    private final int i;
    private String j;
    private Map<String, String> k;

    /* JADX WARN: Removed duplicated region for block: B:38:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0126  */
    @Override // com.xunmeng.pinduoduo.app_search_common.f.b, com.xunmeng.pinduoduo.app_search_common.f.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.r.j.a(android.content.Context):void");
    }

    public j(Goods goods, int i, String str, int i2) {
        super(goods, i, str);
        this.i = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(Map map, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, (String) entry.getKey(), (String) entry.getValue());
        }
    }

    public void f(String str) {
        this.j = str;
    }

    public void g(Map<String, String> map) {
        this.k = map;
    }
}
