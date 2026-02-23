package com.xunmeng.pinduoduo.mall.n;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.entity.ai;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static final a d = f.f17807a;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        ImageSpan b(TextView textView, ai.a aVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void b(TextView textView, SpannableStringBuilder spannableStringBuilder);
    }

    public static CharSequence b(TextView textView, List<ai.a> list, b bVar, a aVar) {
        String str;
        SpannableStringBuilder spannableStringBuilder = null;
        if (list != null && l.u(list) != 0) {
            if (textView == null) {
                return null;
            }
            spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < l.u(list); i++) {
                ai.a aVar2 = (ai.a) l.y(list, i);
                if (aVar2 != null) {
                    if (spannableStringBuilder.length() > 0 && bVar != null) {
                        bVar.b(textView, spannableStringBuilder);
                    }
                    int length = spannableStringBuilder.length();
                    if (aVar2.f17563a == 3) {
                        String str2 = "IMG" + i;
                        spannableStringBuilder.append((CharSequence) str2);
                        spannableStringBuilder.setSpan(aVar.b(textView, aVar2), length, l.m(str2) + length, 33);
                    } else {
                        String j = aVar2.j();
                        int k = aVar2.k();
                        if (!TextUtils.isEmpty(j)) {
                            spannableStringBuilder.append((CharSequence) j);
                            if (aVar2.l() != null) {
                                str = aVar2.l();
                            } else {
                                str = "#58595b";
                            }
                            spannableStringBuilder.setSpan(new d_3(ac.b(str), k), length, l.m(j) + length, 33);
                        }
                    }
                }
            }
        }
        return spannableStringBuilder;
    }

    public static CharSequence a(TextView textView, List<ai.a> list) {
        return b(textView, list, null, d);
    }
}
