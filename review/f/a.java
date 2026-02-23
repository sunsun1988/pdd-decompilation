package com.xunmeng.pinduoduo.review.f;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.comment.ReviewSummary;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ViewHolder {
    private final View d;
    private final TextView e;
    private final TextView f;
    private final TextView g;
    private final View h;
    private ReviewSummary i;

    public void b(ReviewSummary reviewSummary) {
        this.i = reviewSummary;
        if (reviewSummary != null && !TextUtils.isEmpty(reviewSummary.c)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, reviewSummary.f15802a);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, reviewSummary.b);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, reviewSummary.c);
            int i = reviewSummary.f;
            if (reviewSummary.foldStat && i > 0) {
                this.g.setMaxLines(i);
                com.xunmeng.pinduoduo.goods.util.ae.m(this.g, this.d, null, i);
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.d, 8);
                com.xunmeng.pinduoduo.goods.utils.b.x(this.g, Integer.MAX_VALUE);
            }
            if (reviewSummary.d && (this.h.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
                marginLayoutParams.topMargin = ScreenUtil.dip2px(12.0f);
                this.h.setLayoutParams(marginLayoutParams);
                return;
            } else if (this.h.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
                marginLayoutParams2.topMargin = ScreenUtil.dip2px(4.0f);
                this.h.setLayoutParams(marginLayoutParams2);
                return;
            } else {
                return;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        ReviewSummary reviewSummary = this.i;
        if (reviewSummary != null && reviewSummary.foldStat) {
            this.i.foldStat = false;
            com.xunmeng.pinduoduo.goods.utils.b.j(this.d, 8);
            com.xunmeng.pinduoduo.goods.utils.b.x(this.g, Integer.MAX_VALUE);
        }
    }

    public a(View view) {
        super(view);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f09014d);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09014c);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f09014b);
        this.h = view.findViewById(R.id.pdd_res_0x7f0915d1);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e2f);
        this.d = findViewById;
        if (findViewById != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.f.b

                /* renamed from: a  reason: collision with root package name */
                private final a f19807a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f19807a.c(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19807a = this;
                }
            });
        }
    }

    public static a a(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c043a, viewGroup, false));
    }
}
