package com.xunmeng.pinduoduo.lego.v8.view;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoTitleBarView extends FrameLayout implements View.OnClickListener {
    private RelativeLayout e;
    private View f;
    private IconView g;
    private IconView h;
    private LinearLayout i;
    private LinearLayout j;
    private LinearLayout k;
    private TextView l;
    private ImageView m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private a r;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void H(View view);

        void I(View view);
    }

    public LegoTitleBarView(Context context) {
        this(context, null);
    }

    public LegoTitleBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void s(int i, boolean z) {
        if (this.e.getContext() instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) this.e.getContext();
            if (!baseActivity.isSuitForDarkMode()) {
                i = -16777216;
            }
            baseActivity.changeStatusBarColor(i, z);
        }
    }

    public void a() {
        View view = this.f;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
    }

    public void b() {
        View view = this.f;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    public String getTitle() {
        TextView textView = this.l;
        if (textView != null) {
            return textView.getText().toString();
        }
        return com.pushsdk.a.d;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        RelativeLayout relativeLayout = this.e;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(i);
            s(i, this.n);
            this.o = i;
            if (this.f != null && this.q == com.xunmeng.pinduoduo.aop_defensor.h.a("#D2D2D2") && !c(i, -1)) {
                setDividerColor(i);
            }
        }
    }

    public void setDividerColor(int i) {
        View view = this.f;
        if (view != null) {
            view.setBackgroundColor(i);
            this.q = i;
        }
    }

    public void setIconColor(int i) {
        IconView iconView = this.g;
        if (iconView != null) {
            iconView.setTextColor(i);
        }
        if (this.i != null) {
            for (int i2 = 0; i2 < this.i.getChildCount(); i2++) {
                View childAt = this.i.getChildAt(i2);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setTextColor(i);
                } else if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setColorFilter(i);
                }
            }
        }
        if (this.j != null) {
            for (int i3 = 0; i3 < this.j.getChildCount(); i3++) {
                View childAt2 = this.j.getChildAt(i3);
                if (childAt2 instanceof TextView) {
                    ((TextView) childAt2).setTextColor(i);
                } else if (childAt2 instanceof ImageView) {
                    ((ImageView) childAt2).setColorFilter(i);
                }
            }
        }
        this.p = i;
    }

    public void setShareVisibility(boolean z) {
        int i;
        IconView iconView = this.h;
        if (iconView != null) {
            int i2 = 0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            iconView.setVisibility(i);
            LinearLayout linearLayout = this.j;
            if (!z) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
        }
    }

    public void setStatusBarDarkMode(boolean z) {
        this.n = z;
        BarUtils.t((Activity) this.e.getContext(), z);
    }

    public void setTitleAlpha(float f) {
        TextView textView = this.l;
        if (textView != null) {
            textView.setAlpha(f);
        }
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setAlpha(f);
        }
    }

    public void setTitleColor(int i) {
        TextView textView = this.l;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setTitleTextColor(int i) {
        TextView textView = this.l;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setTitleTextSize(int i) {
        TextView textView = this.l;
        if (textView != null) {
            textView.setTextSize(1, i);
        }
    }

    public LegoTitleBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = true;
        this.o = -1;
        this.p = com.xunmeng.pinduoduo.aop_defensor.h.a("#333333");
        this.q = com.xunmeng.pinduoduo.aop_defensor.h.a("#D2D2D2");
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.e = relativeLayout;
        relativeLayout.setId(R.id.pdd_res_0x7f09051a);
        this.e.setBackgroundColor(getResources().getColor(R.color.pdd_res_0x7f060321));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.k = linearLayout;
        linearLayout.setId(R.id.pdd_res_0x7f090dd7);
        this.k.setGravity(16);
        this.k.setMinimumWidth(getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800e6));
        this.k.setOrientation(0);
        this.k.setPadding(getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800e3), 0, 0, 0);
        IconView iconView = new IconView(getContext());
        this.g = iconView;
        iconView.setId(R.id.pdd_res_0x7f090afc);
        this.g.setTextColor(getResources().getColorStateList(R.drawable.pdd_res_0x7f070081));
        this.g.setText(getResources().getText(R.string.app_base_back_icon));
        this.g.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800e7));
        this.g.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        this.k.addView(this.g, layoutParams);
        this.e.addView(this.k, new RelativeLayout.LayoutParams(-2, -1));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.i = linearLayout2;
        linearLayout2.setId(R.id.pdd_res_0x7f090eb0);
        this.i.setGravity(16);
        this.i.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(17, R.id.pdd_res_0x7f090dd7);
        }
        layoutParams2.addRule(1, R.id.pdd_res_0x7f090dd7);
        this.e.addView(this.i, layoutParams2);
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setGravity(17);
        linearLayout3.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        this.m = imageView;
        imageView.setId(R.id.pdd_res_0x7f090c48);
        this.m.setScaleType(ImageView.ScaleType.CENTER_CROP);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.m, 8);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(ScreenUtil.dip2px(21.0f), ScreenUtil.dip2px(21.0f));
        layoutParams3.rightMargin = ScreenUtil.dip2px(8.0f);
        layoutParams3.topMargin = ScreenUtil.dip2px(0.5f);
        linearLayout3.addView(this.m, layoutParams3);
        TextView textView = new TextView(getContext());
        this.l = textView;
        textView.setId(R.id.tv_title);
        this.l.setGravity(17);
        this.l.setSingleLine(true);
        this.l.setTextColor(getResources().getColor(R.color.pdd_res_0x7f060368));
        this.l.setTextSize(1, 17.0f);
        this.l.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, com.pushsdk.a.d);
        this.l.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout3.addView(this.l, new LinearLayout.LayoutParams(-2, -1));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams4.addRule(14);
        int dip2px = ScreenUtil.dip2px(60.0f);
        layoutParams4.rightMargin = dip2px;
        layoutParams4.leftMargin = dip2px;
        this.e.addView(linearLayout3, layoutParams4);
        LinearLayout linearLayout4 = new LinearLayout(getContext());
        this.j = linearLayout4;
        linearLayout4.setId(R.id.pdd_res_0x7f090f41);
        this.j.setGravity(21);
        this.j.setMinimumWidth(getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800e6));
        this.j.setOrientation(0);
        this.j.setPadding(0, 0, ScreenUtil.dip2px(5.0f), 0);
        IconView iconView2 = new IconView(getContext());
        this.h = iconView2;
        iconView2.setId(R.id.pdd_res_0x7f090c02);
        this.h.setText(getResources().getText(R.string.app_base_share_icon));
        this.h.setTextColor(getResources().getColorStateList(R.drawable.pdd_res_0x7f070081));
        this.h.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800e7));
        this.h.setVisibility(8);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 16;
        this.j.addView(this.h, layoutParams5);
        IconView iconView3 = new IconView(getContext());
        iconView3.setId(R.id.pdd_res_0x7f090bd6);
        iconView3.setTextColor(getResources().getColorStateList(R.drawable.pdd_res_0x7f070081));
        iconView3.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800e7));
        iconView3.setVisibility(8);
        this.j.addView(iconView3, new LinearLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -1);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams6.addRule(21);
        }
        layoutParams6.addRule(11);
        this.e.addView(this.j, layoutParams6);
        View view = new View(getContext());
        this.f = view;
        view.setId(R.id.pdd_res_0x7f090c47);
        this.f.setBackgroundColor(getResources().getColor(R.color.pdd_res_0x7f060325));
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, 1);
        layoutParams7.addRule(12);
        this.e.addView(this.f, layoutParams7);
        addView(this.e, new FrameLayout.LayoutParams(-1, -1));
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.lego.v8.view.b

            /* renamed from: a  reason: collision with root package name */
            private final LegoTitleBarView f16965a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f16965a.d(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16965a = this;
            }
        });
        this.g.setVisibility(0);
        this.l.setVisibility(0);
        this.h.setVisibility(0);
    }

    public static boolean c(int i, int i2) {
        if ((i & 16777215) == (i2 & 16777215)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        if (getContext() instanceof Activity) {
            ((Activity) getContext()).onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        a aVar2;
        if (view.getId() == R.id.pdd_res_0x7f090dd7 && (aVar2 = this.r) != null) {
            aVar2.H(view);
        } else if (view.getId() == R.id.pdd_res_0x7f090f41 && (aVar = this.r) != null) {
            aVar.I(view);
        }
    }

    public void setTitle(String str) {
        TextView textView;
        if (!TextUtils.isEmpty(str) && (textView = this.l) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        }
    }

    public void setOnTitleBarListener(a aVar) {
        this.r = aVar;
    }

    public int getBackgroundColor() {
        return this.o;
    }

    public int getTitleBarIconColor() {
        return this.p;
    }
}
