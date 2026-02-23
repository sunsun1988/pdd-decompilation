package com.xunmeng.pinduoduo.search.decoration;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.search.decoration.SearchDecoratedBoard;
import com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView;
import com.xunmeng.pinduoduo.search.search_bar.m;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static final int[] r = {255, 255, 255};
    private static final int[] s = {102, 102, 102};
    private SearchDecoratedBoard t;
    private m u;
    private IconSVGView v;
    private TextView w;
    private final ImageView x;
    private boolean y = false;
    private boolean z = false;

    private void B(int i) {
        int[] iArr = new int[3];
        for (int i2 = 0; i2 < 3; i2++) {
            C(iArr, i, i2);
        }
        this.v.setTextColor(Color.argb(255, l.b(iArr, 2), l.b(iArr, 1), l.b(iArr, 0)));
    }

    private void D(boolean z) {
        if (z) {
            this.v.setVisibility(4);
            ImageView imageView = this.x;
            if (imageView != null) {
                l.U(imageView, 0);
                return;
            } else {
                this.v.setVisibility(0);
                return;
            }
        }
        this.v.setVisibility(0);
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            l.U(imageView2, 4);
        }
    }

    public void m(Resources resources, boolean z) {
        D(false);
        ColorStateList colorStateList = resources.getColorStateList(R.color.pdd_res_0x7f0601cb);
        this.v.setTextColor("#9C9C9C", "#333333");
        TextView textView = this.w;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        this.u.q(z);
    }

    public void o(Resources resources) {
        m(resources, true);
    }

    private void A() {
        this.v.setTextColor(-1);
        this.u.r(true);
    }

    private void C(int[] iArr, int i, int i2) {
        int b = l.b(s, i2);
        int[] iArr2 = r;
        iArr[i2] = ((i * (b - l.b(iArr2, i2))) / 255) + l.b(iArr2, i2);
    }

    public void b(boolean z) {
        this.t.setImmersive(z);
    }

    public void c(SearchDecoratedBoard.a aVar) {
        this.t.setOnBgAlphaChangeListener(aVar);
    }

    public void d(int i) {
        m mVar = this.u;
        if (mVar instanceof SearchResultBarView) {
            ((SearchResultBarView) mVar).setBackgroundColorWithAlphaChange(i);
        }
    }

    public SearchResultBarView e() {
        m mVar = this.u;
        if (mVar instanceof SearchResultBarView) {
            return (SearchResultBarView) mVar;
        }
        return null;
    }

    public int f() {
        m mVar = this.u;
        if (mVar instanceof SearchResultBarView) {
            return ((SearchResultBarView) mVar).getWidth();
        }
        return 0;
    }

    public void g(CharSequence charSequence) {
        m mVar = this.u;
        if (mVar instanceof SearchResultBarView) {
            ((SearchResultBarView) mVar).setText(charSequence);
        }
    }

    public void h(CharSequence charSequence, int i) {
        m mVar = this.u;
        if (mVar instanceof SearchResultBarView) {
            ((SearchResultBarView) mVar).f(charSequence, i);
        }
    }

    public void i(int i) {
        m mVar = this.u;
        if (mVar instanceof SearchResultBarView) {
            ((SearchResultBarView) mVar).setCameraIconVisibility(i);
        }
    }

    public String j() {
        m mVar = this.u;
        if (mVar instanceof SearchResultBarView) {
            return ((SearchResultBarView) mVar).getShareQuery();
        }
        return com.pushsdk.a.d;
    }

    public void k(boolean z, boolean z2) {
        if (!z && z2) {
            this.t.b(0, true);
            if (this.z) {
                D(false);
                return;
            } else {
                D(true);
                return;
            }
        }
        this.t.setBackgroundAlpha(255);
    }

    public void n(Activity activity, boolean z) {
        if (this.y != z && activity != null) {
            this.y = z;
            b.b(activity, !z);
            if (z) {
                A();
            } else {
                o(activity.getResources());
            }
        }
    }

    public void p(int i) {
        boolean z = false;
        if (this.z) {
            B(255);
            D(false);
            return;
        }
        B(i);
        if (i < 20) {
            z = true;
        }
        D(z);
    }

    public c(SearchDecoratedBoard searchDecoratedBoard, m mVar, IconSVGView iconSVGView, TextView textView, ImageView imageView) {
        this.t = searchDecoratedBoard;
        this.u = mVar;
        this.v = iconSVGView;
        this.w = textView;
        this.x = imageView;
    }

    public void l(boolean z) {
        this.z = z;
    }

    public SearchDecoratedBoard a() {
        return this.t;
    }

    public boolean q() {
        return this.y;
    }
}
