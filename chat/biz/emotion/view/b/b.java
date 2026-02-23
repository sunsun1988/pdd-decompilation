package com.xunmeng.pinduoduo.chat.biz.emotion.view.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.emotion.b.b.d;
import com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.e;
import com.xunmeng.pinduoduo.deprecated.chat.entity.GifPack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static List<a> a(String str, String str2, List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Integer num = (Integer) V.next();
            if (num != null) {
                if (p.b(num) == 1) {
                    arrayList.add(com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.a.i());
                } else if (p.b(num) == 2) {
                    arrayList.addAll(c(str2));
                }
            }
        }
        return m.b.i(arrayList).o(c.f9171a).k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean b(a aVar) {
        if (aVar != null) {
            return true;
        }
        return false;
    }

    private static List<a> c(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(new ArrayList(d.a().b(str)));
        while (V.hasNext()) {
            GifPack.GifGroup gifGroup = (GifPack.GifGroup) V.next();
            if (gifGroup != null) {
                arrayList.add(new e(gifGroup));
            }
        }
        return arrayList;
    }
}
