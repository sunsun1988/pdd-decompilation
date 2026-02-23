package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p extends SimpleHolder<a.C0422a> {
    private TextView b;
    private TextView c;
    private ImageView d;

    public p(View view) {
        super(view);
        this.b = (TextView) findById(R.id.pdd_res_0x7f09187a);
        this.c = (TextView) findById(R.id.pdd_res_0x7f0918e4);
        this.d = (ImageView) findById(R.id.pdd_res_0x7f090b8c);
    }

    public void a(a.C0422a c0422a, View.OnClickListener onClickListener) {
        if (c0422a.isTemporarySelected()) {
            this.itemView.setSelected(true);
            this.b.setTextColor(-2085340);
            this.c.setTextColor(-38045);
        } else {
            this.itemView.setSelected(false);
            this.b.setTextColor(-15395562);
            this.c.setTextColor(-6513508);
        }
        String str = c0422a.f7800a;
        int i = 8;
        if (this.d != null) {
            if (TextUtils.isEmpty(c0422a.f)) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 0);
                GlideUtils.with(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).decodeDesiredSize(com.xunmeng.pinduoduo.search.d.b.I, com.xunmeng.pinduoduo.search.d.b.I).load(c0422a.f).into(this.d);
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
        TextView textView = this.c;
        if (!TextUtils.isEmpty(str)) {
            i = 0;
        }
        textView.setVisibility(i);
        if ((this.b.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (this.c.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.b.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.c.getLayoutParams();
            if (this.c.getVisibility() == 0) {
                layoutParams.topMargin = com.xunmeng.pinduoduo.search.d.b.ag;
                layoutParams2.bottomMargin = com.xunmeng.pinduoduo.search.d.b.ag;
                layoutParams2.topMargin = com.xunmeng.pinduoduo.search.d.b.g;
                layoutParams.bottomToBottom = -1;
            } else {
                layoutParams.topMargin = com.xunmeng.pinduoduo.search.d.b.p;
                layoutParams.bottomMargin = com.xunmeng.pinduoduo.search.d.b.p;
                layoutParams.bottomToBottom = 0;
            }
            ImageView imageView = this.d;
            if (imageView != null && imageView.getVisibility() == 0) {
                layoutParams.leftMargin = com.xunmeng.pinduoduo.search.d.b.m;
            } else {
                layoutParams.leftMargin = com.xunmeng.pinduoduo.search.d.b.p;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, c0422a.getDisplayText());
        this.itemView.setTag(c0422a);
        this.itemView.setOnClickListener(onClickListener);
    }
}
