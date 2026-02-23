package com.xunmeng.pinduoduo.sku_browse.sku;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuIndicator;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuTitle;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuNavigatorView extends FrameLayout implements SkuIndicator.a {
    private HorizontalScrollView e;
    private LinearLayout f;
    private LinearLayout g;
    private SkuIndicator h;
    private TextView i;
    private a j;
    private boolean k;
    private int l;
    private int m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;
    private boolean s;
    private int t;
    private List<SkuTitle.b> u;
    private SparseBooleanArray v;
    private int w;
    private int x;
    private List<CharSequence> y;

    public SkuNavigatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A() {
        for (int i = 0; i < this.r; i++) {
            SkuTitle d = this.j.d(getContext(), i);
            if (d != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(5.0f), ScreenUtil.dip2px(20.0f), 0);
                this.f.addView(d, layoutParams);
            }
            if (!l.R("empty_price", this.j.e(i))) {
                this.y.add(this.j.e(i));
            }
        }
        SkuIndicator f = this.j.f(getContext());
        this.h = f;
        if (f != null) {
            this.g.addView(this.h, new FrameLayout.LayoutParams(-1, ScreenUtil.dip2px(70.0f)));
            this.h.setOnBottomChangeListener(this);
        }
        B();
        SkuIndicator skuIndicator = this.h;
        if (skuIndicator != null) {
            skuIndicator.b(this.u);
        }
        c(this.q);
        b(this.q, 0.0f, 0);
    }

    private void C(boolean z) {
        for (int i = 0; i < this.r; i++) {
            View childAt = this.f.getChildAt(i);
            if ((childAt instanceof SkuTitle) && i != 0 && i != this.r - 1) {
                int i2 = 4;
                if (i == 1) {
                    if (z) {
                        i2 = 0;
                    }
                    l.T(childAt, i2);
                } else {
                    if (!z) {
                        i2 = 0;
                    }
                    l.T(childAt, i2);
                }
            }
        }
    }

    private void B() {
        this.u.clear();
        for (int i = 0; i < this.r; i++) {
            SkuTitle.b bVar = new SkuTitle.b();
            View childAt = this.f.getChildAt(i);
            if (childAt != null) {
                bVar.f21026a = childAt.getLeft();
                bVar.b = childAt.getTop();
                bVar.c = childAt.getRight();
                bVar.d = childAt.getBottom();
            }
            this.u.add(bVar);
        }
    }

    private void D(int i, boolean z) {
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            return;
        }
        View childAt = linearLayout.getChildAt(i);
        if (childAt instanceof SkuTitle) {
            if (z) {
                ((SkuTitle) childAt).a(i);
            } else {
                ((SkuTitle) childAt).b();
            }
        }
        this.v.put(i, !z);
    }

    @Override // com.xunmeng.pinduoduo.sku_browse.sku.SkuIndicator.a
    public void a(int i) {
        TextView textView = this.i;
        if (textView != null && this.t != i) {
            this.t = i;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            marginLayoutParams.setMargins(0, i + this.w, this.x, 0);
            this.i.setLayoutParams(marginLayoutParams);
        }
    }

    public void b(int i, float f, int i2) {
        int i3 = this.m;
        if (i3 > i2) {
            this.n = false;
        } else if (i3 < i2) {
            this.n = true;
        }
        this.m = i2;
        if (this.j != null) {
            if (i == 0) {
                if (this.l == 0 && this.n) {
                    i = 0;
                } else {
                    i = l.u(this.u) - 2;
                }
                this.l = 0;
            } else {
                this.l = -1;
            }
            if (this.s) {
                boolean z = this.n;
                if (z && i == 0) {
                    float f2 = 1.0f - f;
                    this.h.setAlpha(f2);
                    this.i.setAlpha(f2);
                } else if (i == 1) {
                    this.h.setAlpha(f);
                    this.i.setAlpha(f);
                } else if (!z && i == l.u(this.u) - 2) {
                    float f3 = 1.0f - f;
                    this.h.setAlpha(f3);
                    this.i.setAlpha(f3);
                } else {
                    this.h.setAlpha(1.0f);
                    this.i.setAlpha(1.0f);
                }
            }
            SkuIndicator skuIndicator = this.h;
            if (skuIndicator != null) {
                skuIndicator.a(i, f, i2);
            }
            if (this.e != null && l.u(this.u) > 0 && i >= 0 && i < l.u(this.u)) {
                SkuTitle.b a2 = b.a(this.u, i);
                SkuTitle.b a3 = b.a(this.u, i + 1);
                float f4 = a2.f() - (this.e.getWidth() * 0.5f);
                this.e.scrollTo((int) (f4 + (((a3.f() - (this.e.getWidth() * 0.5f)) - f4) * f)), 0);
            }
        }
    }

    public void c(int i) {
        boolean z;
        int i2;
        if (this.j != null) {
            if (this.s) {
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                C(z);
                SkuIndicator skuIndicator = this.h;
                int i3 = 4;
                if (i == 1) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                skuIndicator.setVisibility(i2);
                TextView textView = this.i;
                if (i != 1) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
            }
            if (i == 0) {
                i = l.u(this.u) - 2;
            } else if (i == l.u(this.u) - 1) {
                i = 1;
            }
            this.q = i;
            D(i, true);
            for (int i4 = 0; i4 < this.r; i4++) {
                if (i4 != this.q && !this.v.get(i4)) {
                    D(i4, false);
                }
            }
            List<CharSequence> list = this.y;
            if (list != null && !list.isEmpty() && i >= 0 && i < l.u(this.y)) {
                CharSequence charSequence = (CharSequence) l.y(this.y, i);
                if (TextUtils.isEmpty(charSequence)) {
                    this.i.setVisibility(8);
                    return;
                }
                this.i.setVisibility(0);
                l.O(this.i, charSequence);
            }
        }
    }

    public void d(int i) {
        if (this.j != null) {
            this.p = i;
        }
        if (this.p == 0 && !this.k) {
            this.k = true;
            requestLayout();
        }
    }

    public void setAdapter(a aVar) {
        if (aVar != null && this.j != aVar) {
            this.j = aVar;
            this.r = aVar.c();
            this.v.clear();
            z();
            A();
        }
    }

    public SkuNavigatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = true;
        this.l = -1;
        this.m = -1;
        this.s = false;
        this.u = new ArrayList();
        this.v = new SparseBooleanArray();
        this.y = new ArrayList();
    }

    private void z() {
        removeAllViews();
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c03fd, this);
        this.e = (HorizontalScrollView) inflate.findViewById(R.id.pdd_res_0x7f0914bc);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f09165c);
        this.f = linearLayout;
        int i = this.o;
        linearLayout.setPadding(i, 0, i, 0);
        this.g = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090957);
        this.i = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a6f);
        this.w = ScreenUtil.dip2px(8.0f);
        this.x = ScreenUtil.dip2px(18.0f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.j != null) {
            B();
            SkuIndicator skuIndicator = this.h;
            if (skuIndicator != null) {
                skuIndicator.b(this.u);
            }
            if (this.k && this.p == 0) {
                c(this.q);
                b(this.q, 0.0f, 0);
                this.k = false;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setCurrentIndex(int i) {
        this.q = i;
    }

    public void setDefaultMode(boolean z) {
        this.s = z;
    }

    public void setPadding(int i) {
        this.o = i;
    }
}
