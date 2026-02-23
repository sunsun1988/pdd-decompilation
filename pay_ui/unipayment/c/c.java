package com.xunmeng.pinduoduo.pay_ui.unipayment.c;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_ui.unipayment.c.a;
import com.xunmeng.pinduoduo.ui.widget.rich.RichTextUtil;
import java.util.ArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends k {
    private final TextView f;

    public c(View view) {
        super(view);
        if (view instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) view;
            TextView textView = new TextView(view.getContext());
            this.f = textView;
            textView.setId(R.id.pdd_res_0x7f090275);
            textView.setDuplicateParentStateEnabled(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = ScreenUtil.dip2px(-2.0f);
            layoutParams.bottomMargin = ScreenUtil.dip2px(13.0f);
            layoutParams.leftMargin = ScreenUtil.dip2px(44.0f);
            linearLayout.setBackgroundResource(R.drawable.pdd_res_0x7f070fc5);
            linearLayout.addView(textView, linearLayout.getChildCount() - 1, layoutParams);
            return;
        }
        this.f = null;
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.k
    public void d(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar, a.C0772a c0772a) {
        SpannableStringBuilder styleTextAndImageFromNet;
        super.d(dVar, c0772a);
        if (dVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.b) {
            com.xunmeng.pinduoduo.pay_ui.unipayment.item.b bVar = (com.xunmeng.pinduoduo.pay_ui.unipayment.item.b) dVar;
            if (this.f != null) {
                ArrayList arrayList = new ArrayList();
                if (bVar.B != null) {
                    if (bVar.B.bankContent != null) {
                        arrayList.addAll(bVar.B.bankContent);
                    }
                    if (bVar.B.bankSubContent != null) {
                        arrayList.addAll(bVar.B.bankSubContent);
                    }
                }
                boolean z = true;
                int i = 0;
                if (!arrayList.isEmpty() && (styleTextAndImageFromNet = RichTextUtil.getStyleTextAndImageFromNet(com.xunmeng.pinduoduo.pay_ui.unipayment.b.b.g(arrayList, true), this.f)) != null && styleTextAndImageFromNet.length() > 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, styleTextAndImageFromNet);
                } else {
                    z = false;
                }
                TextView textView = this.f;
                if (!z) {
                    i = 8;
                }
                textView.setVisibility(i);
            }
        }
    }
}
