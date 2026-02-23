package com.xunmeng.pinduoduo.order.c;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.rich.CenterLocalAndNetImageSpan;
import com.xunmeng.pinduoduo.util.r;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends RecyclerView.ViewHolder {
    private TextView c;

    public static boolean a(List<com.xunmeng.pinduoduo.order.entity.b> list) {
        return (list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 0 || com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0) == null || ((com.xunmeng.pinduoduo.order.entity.b) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).f18749a == 0) ? false : true;
    }

    public void b(List<com.xunmeng.pinduoduo.order.entity.b> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i = 0;
        boolean z = false;
        int i2 = 0;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.order.entity.b bVar = (com.xunmeng.pinduoduo.order.entity.b) V.next();
            if (bVar != null) {
                if (bVar.f18749a == 1 && bVar.b != 0 && bVar.d != null && com.xunmeng.pinduoduo.aop_defensor.l.m(bVar.d) != 0) {
                    spannableStringBuilder.append((CharSequence) bVar.d);
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(bVar.b, true), i2, com.xunmeng.pinduoduo.aop_defensor.l.m(bVar.d) + i2, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(r.b(bVar.c, -10987173)), i2, com.xunmeng.pinduoduo.aop_defensor.l.m(bVar.d) + i2, 33);
                    i2 += com.xunmeng.pinduoduo.aop_defensor.l.m(bVar.d);
                    z = true;
                }
                if (bVar.f18749a == 2 && bVar.g != 0 && bVar.f != 0 && !TextUtils.isEmpty(bVar.e)) {
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(new CenterLocalAndNetImageSpan(this.c, bVar.e, ScreenUtil.dip2px(bVar.f), ScreenUtil.dip2px(bVar.g), ScreenUtil.dip2px(bVar.b)), i2, i2 + 1, 33);
                    i2 += 2;
                    z = true;
                }
            }
        }
        TextView textView = this.c;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, spannableStringBuilder);
    }

    public i(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0919db);
    }
}
