package com.xunmeng.pinduoduo.comment.b;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.comment_base.extension.e;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class x {
    private final ConstraintLayout g;
    private final NearbyViewWithText h;
    private final TextView i;
    private final RoundedImageView j;
    private Context k;
    private com.xunmeng.pinduoduo.comment_base.extension.e l;

    public void a(CommentGoodsEntity.a aVar, Context context) {
        if (context == null) {
            return;
        }
        if (!TextUtils.isEmpty(aVar.b())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, aVar.b());
            this.i.setVisibility(0);
            this.g.setVisibility(0);
        }
        String c = aVar.c();
        if (!TextUtils.isEmpty(c)) {
            GlideUtils.with(context).load(c).placeHolder(R.color.pdd_res_0x7f060089).build().into(this.j);
            this.j.setVisibility(0);
        }
        if (this.h != null && com.xunmeng.pinduoduo.aop_defensor.l.u(aVar.d()) != 0) {
            this.h.setVisibility(0);
            this.h.o(aVar.d(), null);
        }
    }

    public void b(com.xunmeng.pinduoduo.comment_base.extension.e eVar, boolean z, int i) {
        int i2;
        float f;
        float f2;
        this.l = eVar;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i3 = 8;
        if (eVar.f13779a != null && com.xunmeng.pinduoduo.aop_defensor.l.u(eVar.f13779a) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(eVar.f13779a);
            while (V.hasNext()) {
                e.a aVar = (e.a) V.next();
                if (aVar != null) {
                    if (aVar.f13780a == 0) {
                        if (aVar.c != null && aVar.c.f13782a != null) {
                            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(aVar.c.f13782a);
                            if (aVar.c.c == 0) {
                                i2 = 15;
                            } else {
                                i2 = aVar.c.c;
                            }
                            spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.rich.g.a(aVar.c.f13782a).h(0, m, i2).f(0, m, com.xunmeng.pinduoduo.util.r.b(aVar.c.b, -10987173)).r());
                        }
                    } else if (aVar.f13780a == 1) {
                        if (aVar.b != null) {
                            if (i == 4 && !TextUtils.isEmpty(aVar.b.f13781a)) {
                                spannableStringBuilder.append((CharSequence) " ");
                                spannableStringBuilder.setSpan(new GlideCenterImageSpan(this.i, com.xunmeng.pinduoduo.comment_base.c.c.d(aVar.b.f13781a, aVar.b.b, aVar.b.c, 0, 0, 1), null), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            } else {
                                if (aVar.b.c == 0) {
                                    f = 16.0f;
                                } else {
                                    f = aVar.b.c;
                                }
                                int dip2px = ScreenUtil.dip2px(f);
                                if (aVar.b.b == 0) {
                                    f2 = 13.0f;
                                } else {
                                    f2 = aVar.b.b;
                                }
                                spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.rich.g.a(" ").k(0, 1, this.i, new j.a().c(aVar.b.f13781a).e(dip2px).d(ScreenUtil.dip2px(f2)).f(ScreenUtil.dip2px(4.0f)).o()).r());
                            }
                        }
                    } else if (aVar.f13780a == 2 && this.h != null && aVar.d != null) {
                        this.h.setVisibility(0);
                        this.h.o(aVar.d, null);
                    }
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, spannableStringBuilder);
            this.i.setVisibility(0);
            ConstraintLayout constraintLayout = this.g;
            if (d(z)) {
                i3 = 0;
            }
            constraintLayout.setVisibility(i3);
            return;
        }
        this.g.setVisibility(8);
    }

    public void c(boolean z) {
        int i;
        ConstraintLayout constraintLayout = this.g;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        constraintLayout.setVisibility(i);
    }

    public boolean d(boolean z) {
        com.xunmeng.pinduoduo.comment_base.extension.e eVar = this.l;
        if (eVar == null) {
            return false;
        }
        if ((eVar.b == 2 && !z) || this.l.f13779a == null || com.xunmeng.pinduoduo.aop_defensor.l.u(this.l.f13779a) <= 0) {
            return false;
        }
        return true;
    }

    @Deprecated
    public boolean e() {
        if (this.g.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    public int f() {
        return this.g.getVisibility();
    }

    public x(View view) {
        this.g = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0914b8);
        NearbyViewWithText nearbyViewWithText = (NearbyViewWithText) view.findViewById(R.id.pdd_res_0x7f090572);
        this.h = nearbyViewWithText;
        if (nearbyViewWithText != null) {
            nearbyViewWithText.q(20, 0, 0, true);
        }
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f0917cc);
        this.j = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090a34);
        this.k = view.getContext();
    }
}
