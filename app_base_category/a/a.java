package com.xunmeng.pinduoduo.app_base_category.a;

import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.android_ui.SimpleNearbyView;
import com.xunmeng.android_ui.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.RankingListTag;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends j {

    /* renamed from: a  reason: collision with root package name */
    protected View f6943a;
    protected View b;
    protected View c;
    protected SimpleNearbyView d;
    protected AppCompatTextView e;
    protected AppCompatTextView f;

    public void J(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    public void g(com.xunmeng.pinduoduo.app_base_category.entity.a aVar) {
        RankingListTag rankingListTag;
        if (this.f6943a == null) {
            return;
        }
        this.b.setTag(aVar);
        b bVar = null;
        if (aVar == null) {
            rankingListTag = null;
        } else {
            rankingListTag = aVar.rankingListTag;
        }
        if (aVar != null) {
            bVar = aVar.b;
        }
        if (rankingListTag != null && !TextUtils.isEmpty(rankingListTag.getText())) {
            l.T(this.c, 8);
            l.T(this.f6943a, 0);
            this.f.setText(rankingListTag.getText());
        } else if (bVar != null) {
            l.T(this.c, 0);
            l.T(this.f6943a, 8);
            this.e.setText(bVar.f6944a);
            this.d.setAvatars(bVar.b());
        } else {
            l.T(this.f6943a, 8);
            l.T(this.c, 8);
        }
    }

    public a(View view, int i) {
        super(view, i);
        this.c = view.findViewById(R.id.pdd_res_0x7f090455);
        this.d = (SimpleNearbyView) view.findViewById(R.id.pdd_res_0x7f09109d);
        this.e = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091beb);
        this.f6943a = view.findViewById(R.id.pdd_res_0x7f0912e6);
        this.b = view.findViewById(R.id.pdd_res_0x7f0912e4);
        this.f = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f0912e7);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(com.xunmeng.android_ui.a.a.f);
        gradientDrawable.setColor(-200722);
        if (Build.VERSION.SDK_INT >= 16) {
            this.b.setBackground(gradientDrawable);
        } else {
            this.b.setBackgroundDrawable(gradientDrawable);
        }
        this.d.a(view.getContext().getResources().getColor(R.color.pdd_res_0x7f060086), ScreenUtil.dip2px(1.0f));
    }
}
