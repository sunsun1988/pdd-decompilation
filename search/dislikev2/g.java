package com.xunmeng.pinduoduo.search.dislikev2;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.c.a.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.DislikeEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends a.b {
    private final ImageView d;
    private final View e;
    private final View f;
    private final TextView g;

    @Override // com.xunmeng.android_ui.c.a.a.b
    public void b(DislikeEntity dislikeEntity, int i) {
        if (dislikeEntity != null) {
            l.O(this.g, dislikeEntity.getTips());
        }
        if (dislikeEntity instanceof b) {
            GlideUtils.with(this.itemView.getContext()).load(((b) dislikeEntity).a()).transform(new com.xunmeng.pinduoduo.glide.d(this.itemView.getContext(), ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(0.5f), 436207616)).into(this.d);
        }
    }

    public void c(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (!z) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074K0", "0");
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (z2) {
            f = 58.0f;
        } else {
            f = 68.0f;
        }
        layoutParams.height = ScreenUtil.dip2px(f);
        this.itemView.setLayoutParams(layoutParams);
        View view = this.itemView;
        if (z2) {
            f2 = 4.0f;
        } else {
            f2 = 6.0f;
        }
        view.setPadding(ScreenUtil.dip2px(f2), this.itemView.getPaddingTop(), this.itemView.getPaddingRight(), this.itemView.getPaddingBottom());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        float f8 = 50.0f;
        if (z2) {
            f3 = 50.0f;
        } else {
            f3 = 56.0f;
        }
        marginLayoutParams.leftMargin = ScreenUtil.dip2px(f3);
        this.e.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f.getLayoutParams();
        if (z2) {
            f4 = 47.0f;
        } else {
            f4 = 53.0f;
        }
        marginLayoutParams2.leftMargin = ScreenUtil.dip2px(f4);
        this.f.setLayoutParams(marginLayoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.g.getLayoutParams();
        if (z2) {
            f5 = 12.0f;
        } else {
            f5 = 17.0f;
        }
        marginLayoutParams3.leftMargin = ScreenUtil.dip2px(f5);
        this.g.setLayoutParams(marginLayoutParams3);
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        if (z2) {
            f6 = 50.0f;
        } else {
            f6 = 56.0f;
        }
        marginLayoutParams4.width = ScreenUtil.dip2px(f6);
        if (!z2) {
            f8 = 56.0f;
        }
        marginLayoutParams4.height = ScreenUtil.dip2px(f8);
        this.d.setLayoutParams(marginLayoutParams4);
        TextView textView = this.g;
        if (z2) {
            f7 = 14.0f;
        } else {
            f7 = 15.0f;
        }
        textView.setTextSize(1, f7);
    }

    public g(View view) {
        super(view);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(4.0f));
        view.setBackgroundDrawable(gradientDrawable);
        this.d = (ImageView) view.findViewById(R.id.similar_good_img);
        View findViewById = view.findViewById(R.id.similar_good_img_bg1);
        this.e = findViewById;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(ScreenUtil.dip2px(3.0f));
        gradientDrawable2.setColor(-1184275);
        findViewById.setBackgroundDrawable(gradientDrawable2);
        View findViewById2 = view.findViewById(R.id.similar_good_img_bg2);
        this.f = findViewById2;
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(ScreenUtil.dip2px(3.0f));
        gradientDrawable3.setColor(-3355444);
        findViewById2.setBackgroundDrawable(gradientDrawable3);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091827);
    }

    @Override // com.xunmeng.android_ui.c.a.a.b
    protected void a() {
    }
}
