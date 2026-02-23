package com.xunmeng.pinduoduo.search.s;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class w {
    public static SpannableStringBuilder a(List<com.xunmeng.pinduoduo.search.entity.m> list, int i) {
        String c;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i2 = 0;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.search.entity.m mVar = (com.xunmeng.pinduoduo.search.entity.m) V.next();
                if (mVar != null && (c = mVar.c()) != null && !c.isEmpty()) {
                    spannableStringBuilder.append((CharSequence) c);
                    int m = com.xunmeng.pinduoduo.aop_defensor.l.m(c) + i2;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(mVar.a(), i)), i2, m, 33);
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(mVar.b(), true), i2, m, 33);
                    i2 = m;
                }
            }
            return spannableStringBuilder;
        }
        return null;
    }
}
