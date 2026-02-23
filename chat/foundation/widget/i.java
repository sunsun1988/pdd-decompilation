package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public static final int f11406a = com.xunmeng.pinduoduo.aop_defensor.h.a("#58595b");
    public static final int b = com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24");
    public TextView c;
    public View d;

    public i(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091bdc);
        this.d = view.findViewById(R.id.pdd_res_0x7f091cd2);
    }

    public void e(String str, List<Integer> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) == com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                int i = 0;
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                int i2 = -1;
                while (V.hasNext()) {
                    if (p.b((Integer) V.next()) == 0) {
                        if (i > i2 && i2 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(b), i2, i, 33);
                        }
                        i2 = -1;
                    } else if (i2 == -1) {
                        i2 = i;
                    }
                    i++;
                }
                if (i2 > -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(b), i2, i, 33);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, spannableStringBuilder);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
    }
}
