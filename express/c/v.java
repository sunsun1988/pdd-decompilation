package com.xunmeng.pinduoduo.express.c;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.util.ak;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v extends RecyclerView.ViewHolder {
    private TextView e;
    private TextView f;
    private TextView g;
    private View.OnClickListener h;
    private View.OnClickListener i;
    private TextView[] j;
    private LinearLayout k;
    private ConstraintLayout l;
    private LinearLayout m;
    private TextView n;
    private TextView o;

    public void b(boolean z) {
        if (z) {
            this.itemView.setBackgroundResource(R.drawable.pdd_res_0x7f0701ee);
        }
    }

    public v(View view, final com.xunmeng.pinduoduo.express.interfaces.b bVar) {
        super(view);
        this.l = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09123a);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091a60);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091a63);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091a62);
        this.m = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091239);
        this.k = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09123b);
        this.j = new TextView[]{(TextView) view.findViewById(R.id.pdd_res_0x7f09123c), (TextView) view.findViewById(R.id.pdd_res_0x7f09123d)};
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091a61);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091a64);
        this.h = new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.express.c.w

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.express.interfaces.b f14783a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                v.d(this.f14783a, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14783a = bVar;
            }
        };
        this.i = new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.express.c.x

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.express.interfaces.b f14784a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                v.c(this.f14784a, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14784a = bVar;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(com.xunmeng.pinduoduo.express.interfaces.b bVar, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            bVar.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(com.xunmeng.pinduoduo.express.interfaces.b bVar, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            bVar.J();
        }
    }

    public void a(NewShipping newShipping) {
        int i;
        GradientDrawable gradientDrawable;
        if (!com.xunmeng.pinduoduo.express.util.c.g(newShipping)) {
            com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
            return;
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
        if (com.xunmeng.pinduoduo.express.util.a.l()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams();
            ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(newShipping.getPostManTagList()) > 0) {
                this.k.setVisibility(0);
                marginLayoutParams.height = ScreenUtil.dip2px(63.0f);
                layoutParams.height = ScreenUtil.dip2px(63.0f);
                List<NewShipping.d> postManTagList = newShipping.getPostManTagList();
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(postManTagList);
                i = 0;
                for (int i2 = 0; i2 < this.j.length; i2++) {
                    if (i2 < u && com.xunmeng.pinduoduo.aop_defensor.l.y(postManTagList, i2) != null) {
                        NewShipping.d dVar = (NewShipping.d) com.xunmeng.pinduoduo.aop_defensor.l.y(postManTagList, i2);
                        if (dVar != null) {
                            this.j[i2].setVisibility(0);
                            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j[i2], dVar.b);
                            this.j[i2].setTextColor(com.xunmeng.pinduoduo.x.a.c(dVar.c, -14306029));
                            i = (int) ((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(254.0f)) - (ak.b(this.j[0], dVar.b) * 2.0f));
                            Drawable background = this.j[i2].getBackground();
                            if (background instanceof GradientDrawable) {
                                gradientDrawable = (GradientDrawable) background;
                            } else {
                                gradientDrawable = new GradientDrawable();
                            }
                            gradientDrawable.setStroke(ScreenUtil.dip2px(0.5f), com.xunmeng.pinduoduo.util.r.b(dVar.c, -14306029));
                            gradientDrawable.setCornerRadius(ScreenUtil.dip2px(2.0f));
                            android.support.v4.view.u.U(this.j[i2], gradientDrawable);
                        }
                    } else {
                        this.j[i2].setVisibility(8);
                    }
                }
            } else {
                this.k.setVisibility(8);
                marginLayoutParams.height = ScreenUtil.dip2px(59.0f);
                layoutParams.height = ScreenUtil.dip2px(59.0f);
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, newShipping.postmanInfo);
            if (Math.min((int) ((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(242.0f)) - ak.b(this.e, newShipping.postmanInfo)), i) < 0) {
                marginLayoutParams.height = ScreenUtil.dip2px(95.0f);
                layoutParams.height = ScreenUtil.dip2px(95.0f);
                this.m.setVisibility(0);
                this.f.setVisibility(8);
                this.n.setOnClickListener(this.h);
                if (com.xunmeng.pinduoduo.express.util.c.i(newShipping)) {
                    this.o.setVisibility(0);
                    NewShipping.PostmanReward postmanReward = newShipping.postmanReward;
                    if (postmanReward != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, postmanReward.postmanRewardTitle);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, com.pushsdk.a.d);
                    }
                    this.o.setOnClickListener(this.i);
                    return;
                }
                this.o.setVisibility(8);
                return;
            }
            this.m.setVisibility(8);
            this.f.setVisibility(0);
            this.f.setOnClickListener(this.h);
            if (com.xunmeng.pinduoduo.express.util.c.i(newShipping)) {
                this.g.setVisibility(0);
                NewShipping.PostmanReward postmanReward2 = newShipping.postmanReward;
                if (postmanReward2 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, postmanReward2.postmanRewardTitle);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, com.pushsdk.a.d);
                }
                this.g.setOnClickListener(this.i);
                return;
            }
            this.g.setVisibility(8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, newShipping.postmanInfo);
        this.f.setOnClickListener(this.h);
        if (com.xunmeng.pinduoduo.express.util.c.i(newShipping)) {
            this.g.setVisibility(0);
            NewShipping.PostmanReward postmanReward3 = newShipping.postmanReward;
            if (postmanReward3 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, postmanReward3.postmanRewardTitle);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, com.pushsdk.a.d);
            }
            this.g.setOnClickListener(this.i);
            return;
        }
        this.g.setVisibility(8);
    }
}
