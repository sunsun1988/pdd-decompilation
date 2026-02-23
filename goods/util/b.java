package com.xunmeng.pinduoduo.goods.util;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TypefaceSpan;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.goods.entity.bubble.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static SpannableStringBuilder a(List<a.C0663a> list, TextView textView, boolean z, boolean z2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list == null) {
            return spannableStringBuilder;
        }
        int i = 0;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i2++) {
            a.C0663a c0663a = (a.C0663a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
            if (c0663a != null) {
                if (c0663a.f15796a != null) {
                    a.C0663a.b bVar = c0663a.f15796a;
                    spannableStringBuilder.append((CharSequence) "#");
                    RoundedCornersTransformation roundedCornersTransformation = new RoundedCornersTransformation(textView.getContext(), ScreenUtil.dip2px(bVar.d), 0);
                    com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, bVar.c, ScreenUtil.dip2px(bVar.b), ScreenUtil.dip2px(bVar.f15798a), roundedCornersTransformation);
                    eVar.d = com.xunmeng.pinduoduo.goods.utils.a.c;
                    spannableStringBuilder.setSpan(eVar, i, spannableStringBuilder.length(), 33);
                } else if (c0663a.b != null) {
                    com.xunmeng.pinduoduo.goods.entity.l lVar = c0663a.b;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(lVar);
                    spannableStringBuilder.append(ae.e(arrayList));
                } else if (c0663a.c != null && z) {
                    a.C0663a.C0664a c0664a = c0663a.c;
                    long j = c0664a.f15797a;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (1000 * j > currentTimeMillis) {
                        ArrayList arrayList2 = new ArrayList();
                        if (c0664a.d != null) {
                            arrayList2.add(c0664a.d);
                        }
                        String a2 = af.a(DateUtil.getMills(j), currentTimeMillis, z2, true);
                        if (!TextUtils.isEmpty(a2)) {
                            com.xunmeng.pinduoduo.goods.entity.l lVar2 = new com.xunmeng.pinduoduo.goods.entity.l();
                            lVar2.f15812a = a2;
                            lVar2.d = c0664a.c;
                            lVar2.b = c0664a.b;
                            arrayList2.add(lVar2);
                            spannableStringBuilder.append(ae.e(arrayList2));
                            if (z2) {
                                int length = spannableStringBuilder.length();
                                if (length >= 1) {
                                    spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length - 1, length, 17);
                                }
                                if (length >= 4) {
                                    spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length - 4, length - 2, 17);
                                }
                            }
                            if (c0664a.e != null) {
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(c0664a.e);
                                spannableStringBuilder.append(ae.e(arrayList3));
                            }
                        }
                    }
                }
                i = spannableStringBuilder.length();
            }
        }
        return spannableStringBuilder;
    }

    public static boolean b(List<a.C0663a> list) {
        if (list == null) {
            return false;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            a.C0663a c0663a = (a.C0663a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (c0663a != null && c0663a.c != null && c0663a.c.f15797a > 0) {
                return true;
            }
        }
        return false;
    }
}
