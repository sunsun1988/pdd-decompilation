package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends e {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f25356a;
    private final TextView c;

    public c(View view, com.xunmeng.pinduoduo.wallet.common.base.services.c cVar) {
        super(view, cVar);
        this.f25356a = (TextView) view.findViewById(R.id.pdd_res_0x7f091914);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091915);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.e
    public void b(CardBindInfo cardBindInfo, int i) {
        TextView textView;
        TextView textView2;
        RichTextData recommendBankInfo = cardBindInfo.getRecommendBankInfo();
        boolean isForeignCardStyle = cardBindInfo.isForeignCardStyle();
        if (isForeignCardStyle) {
            textView = this.c;
        } else {
            textView = this.f25356a;
        }
        if (isForeignCardStyle) {
            textView2 = this.f25356a;
        } else {
            textView2 = this.c;
        }
        textView2.setVisibility(8);
        if (recommendBankInfo != null) {
            textView.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            com.xunmeng.pinduoduo.wallet.common.accountbiz.i.a(spannableStringBuilder, textView, recommendBankInfo);
            l.O(textView, spannableStringBuilder);
            return;
        }
        textView.setVisibility(8);
    }
}
