package com.xunmeng.pinduoduo.goods.bottom;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.bottom.section.p;
import com.xunmeng.pinduoduo.goods.util.j;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15687a;

    public static com.xunmeng.pinduoduo.goods.bottom.a.b b(ProductDetailFragment productDetailFragment, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        String str;
        e c = com.android.efix.d.c(new Object[]{productDetailFragment, bVar, layoutInflater, viewGroup}, null, f15687a, true, 7123);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.bottom.a.b) c.b;
        }
        String sectionId = bVar.getSectionId();
        if (TextUtils.isEmpty(sectionId)) {
            return null;
        }
        boolean R = l.R("lego_fav_full_discount_section", sectionId);
        if (R && !j.ap()) {
            return null;
        }
        if (com.xunmeng.pinduoduo.goods.dynamic.b.b.a(bVar, productDetailFragment.ak()) && !R) {
            str = "bottom_lego_section";
        } else {
            str = sectionId;
        }
        p c2 = c(productDetailFragment, bVar, str, sectionId);
        if (c2 == null) {
            return null;
        }
        return new com.xunmeng.pinduoduo.goods.bottom.a.b(c2, layoutInflater, viewGroup, bVar, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e3, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r10, "drop_activity_dialog_section") != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xunmeng.pinduoduo.goods.bottom.section.p c(com.xunmeng.pinduoduo.goods.ProductDetailFragment r8, com.xunmeng.pinduoduo.goods.entity.section.a.b r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.bottom.b.c(com.xunmeng.pinduoduo.goods.ProductDetailFragment, com.xunmeng.pinduoduo.goods.entity.section.a.b, java.lang.String, java.lang.String):com.xunmeng.pinduoduo.goods.bottom.section.p");
    }
}
