package com.xunmeng.pinduoduo.app_bubble;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BubbleViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final int f7047a;
    public final View b;
    public final RoundedImageView c;
    public final TextView d;
    public final TextView e;
    public final IconView f;
    private boolean k = false;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface BubbleType {
    }

    private static int l(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (!NewAppConfig.debuggable()) {
                        return 0;
                    }
                    throw new IllegalArgumentException("Not support viewType=" + i);
                }
                return R.layout.pdd_res_0x7f0c070f;
            }
            return R.layout.pdd_res_0x7f0c0710;
        }
        return R.layout.pdd_res_0x7f0c00c9;
    }

    public boolean h(boolean z) {
        int i = this.f7047a;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            j(z);
            return true;
        }
        i(z);
        return true;
    }

    public void i(boolean z) {
        if (this.k != z && this.e != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.c.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.d.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = null;
            IconView iconView = this.f;
            if (iconView != null) {
                layoutParams3 = (LinearLayout.LayoutParams) iconView.getLayoutParams();
            }
            if (z) {
                this.c.getLayoutParams().height = ScreenUtil.dip2px(24.0f);
                layoutParams.leftMargin = ScreenUtil.dip2px(6.0f);
                layoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
                this.c.setCornerRadius(ScreenUtil.dip2px(12.0f));
                this.e.setVisibility(0);
                layoutParams2.rightMargin = ScreenUtil.dip2px(2.0f);
                IconView iconView2 = this.f;
                if (iconView2 != null) {
                    iconView2.setTextSize(1, 10.0f);
                    layoutParams3.rightMargin = ScreenUtil.dip2px(8.0f);
                }
            } else {
                this.c.getLayoutParams().height = ScreenUtil.dip2px(28.0f);
                layoutParams.leftMargin = ScreenUtil.dip2px(2.0f);
                layoutParams.rightMargin = ScreenUtil.dip2px(5.0f);
                this.c.setCornerRadius(ScreenUtil.dip2px(3.0f));
                this.e.setVisibility(8);
                layoutParams2.rightMargin = ScreenUtil.dip2px(5.0f);
                IconView iconView3 = this.f;
                if (iconView3 != null) {
                    iconView3.setTextSize(1, 11.0f);
                    layoutParams3.rightMargin = ScreenUtil.dip2px(10.0f);
                }
            }
            this.k = z;
        }
    }

    public void j(boolean z) {
        int i;
        if (this.k != z && this.e != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.c.getLayoutParams();
            TextView textView = this.e;
            int i2 = 0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            IconView iconView = this.f;
            if (iconView != null) {
                if (!z) {
                    i2 = 8;
                }
                iconView.setVisibility(i2);
            }
            this.k = z;
        }
    }

    private BubbleViewHolder(View view, int i) {
        this.b = view;
        this.f7047a = i;
        this.c = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0903ba);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0903bb);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0903bc);
        this.f = (IconView) view.findViewById(R.id.pdd_res_0x7f0903b9);
    }

    public static BubbleViewHolder g(int i, Context context, ViewGroup viewGroup) {
        return new BubbleViewHolder(LayoutInflater.from(context).inflate(l(i), viewGroup, false), i);
    }
}
