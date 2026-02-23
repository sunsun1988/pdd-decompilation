package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes3.dex */
public class PddTitleBar extends RelativeLayout implements View.OnClickListener {
    private TextView f;
    private IconSVGView g;
    private IconSVGView h;
    private IconSVGView i;
    private LinearLayout j;
    private LinearLayout k;
    private LinearLayout l;
    private LinearLayout m;
    private View n;
    private ImageView o;
    private View p;
    private Context q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private String v;
    private OnTitleBarListener w;

    /* loaded from: classes3.dex */
    public interface OnTitleBarListener {
        void onBack(View view);

        void onClickRightIcon(View view);

        void onClickTitle(View view);

        void onShare(View view);
    }

    private void x(Context context) {
        int i;
        int i2;
        int i3;
        this.q = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00b1, this);
        this.f = (TextView) inflate.findViewById(R.id.tv_title);
        this.g = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f090afc);
        this.h = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f090c02);
        this.i = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f090bd6);
        this.j = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090dd7);
        this.k = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090eb0);
        this.l = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090f8e);
        this.n = inflate.findViewById(R.id.pdd_res_0x7f09165f);
        this.m = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090f41);
        this.o = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090c48);
        this.p = inflate.findViewById(R.id.pdd_res_0x7f090c47);
        this.g.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        LinearLayout linearLayout = this.l;
        int i4 = 0;
        if (this.t) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        IconSVGView iconSVGView = this.g;
        if (this.r) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        iconSVGView.setVisibility(i2);
        IconSVGView iconSVGView2 = this.h;
        if (this.s) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        iconSVGView2.setVisibility(i3);
        View view = this.p;
        if (!this.u) {
            i4 = 8;
        }
        l.T(view, i4);
        l.O(this.f, this.v);
        this.n.setContentDescription(this.v);
        y();
    }

    private void y() {
        post(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.1
            @Override // java.lang.Runnable
            public void run() {
                int width = PddTitleBar.this.j.getWidth() + PddTitleBar.this.k.getWidth();
                int width2 = PddTitleBar.this.m.getWidth();
                int dip2px = ScreenUtil.dip2px(18.0f);
                int displayWidthV2 = ScreenUtil.getDisplayWidthV2(PddTitleBar.this.q) - ((Math.max(width, width2) + dip2px) * 2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) PddTitleBar.this.l.getLayoutParams();
                marginLayoutParams.width = displayWidthV2;
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                PddTitleBar.this.l.setLayoutParams(marginLayoutParams);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.w == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090afc) {
            this.w.onBack(view);
        } else if (id == R.id.pdd_res_0x7f090c02) {
            this.w.onShare(view);
        } else if (id == R.id.pdd_res_0x7f090bd6) {
            this.w.onClickRightIcon(view);
        } else if (id == R.id.pdd_res_0x7f09165f) {
            this.w.onClickTitle(view);
        }
    }

    public void setDividerVisibility(boolean z) {
        int i;
        View view = this.p;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(view, i);
    }

    public void setLeftIconText(String str) {
        this.g.setText(str);
        if (this.g.getVisibility() == 0) {
            y();
        }
    }

    public void setLeftIconVisibility(boolean z) {
        int i;
        IconSVGView iconSVGView = this.g;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        y();
    }

    public void setRightIconText(String str) {
        this.i.setText(str);
        if (this.i.getVisibility() == 0) {
            y();
        }
    }

    public void setRightIconVisibility(boolean z) {
        int i;
        IconSVGView iconSVGView = this.i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        y();
    }

    public void setShareText(String str) {
        this.h.setText(str);
        if (this.h.getVisibility() == 0) {
            y();
        }
    }

    public void setShareVisibility(boolean z) {
        int i;
        IconSVGView iconSVGView = this.h;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        y();
    }

    public void setTitle(String str) {
        l.O(this.f, str);
        this.n.setContentDescription(str);
        y();
    }

    public void setTitleVisibility(boolean z) {
        int i;
        LinearLayout linearLayout = this.l;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        y();
    }

    public PddTitleBar(Context context) {
        super(context);
        x(context);
    }

    public PddTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bY);
        this.r = obtainStyledAttributes.getBoolean(0, true);
        this.s = obtainStyledAttributes.getBoolean(1, false);
        this.t = obtainStyledAttributes.getBoolean(2, false);
        this.u = obtainStyledAttributes.getBoolean(4, true);
        this.v = obtainStyledAttributes.getString(3);
        obtainStyledAttributes.recycle();
        x(context);
    }

    public PddTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        x(context);
    }

    public void setOnTitleBarListener(OnTitleBarListener onTitleBarListener) {
        this.w = onTitleBarListener;
    }

    public void setRightBackgroundResource(String str) {
        setRightIconText(str);
    }

    public TextView getTitleView() {
        return this.f;
    }
}
