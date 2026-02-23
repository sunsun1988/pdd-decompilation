package com.xunmeng.pinduoduo.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Message;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TextTabBar extends HorizontalScrollView implements com.xunmeng.android_ui.tablayout.e {
    private int D;
    private b E;
    private c F;
    private com.xunmeng.pinduoduo.widget.nested.a.c G;
    private com.xunmeng.pinduoduo.app_base_ui.b.a H;
    private int I;
    private g J;
    private ViewPager K;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private boolean S;
    private int T;
    private boolean U;
    private int V;
    private int W;
    private boolean aa;
    private boolean ab;
    private int ac;
    private int ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private int ah;
    private int ai;
    private boolean aj;
    private boolean ak;
    private int al;
    private int am;
    private boolean an;
    private int ao;
    private boolean ap;
    private boolean aq;
    private View.OnClickListener ar;
    private PddHandler as;
    FrameLayout b;
    LinearLayout c;
    ImageView d;
    View e;
    TextView[] f;
    List<String> g;
    Paint h;
    Rect i;
    private static final int z = com.xunmeng.pinduoduo.aop_defensor.h.a("#58595b");
    private static final int A = com.xunmeng.pinduoduo.aop_defensor.h.a("#ff0000");
    private static final int B = com.xunmeng.pinduoduo.aop_defensor.h.a("#ff2742");
    private static final int C = com.xunmeng.pinduoduo.aop_defensor.h.a("#e0e0e0");

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    class a implements PddHandler.b {
        private final WeakReference<TextTabBar> b;

        public a(TextTabBar textTabBar) {
            this.b = new WeakReference<>(textTabBar);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            TextTabBar textTabBar = this.b.get();
            if (textTabBar != null && message.what == 1000) {
                textTabBar.aA(textTabBar.I, true);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void h(int i, TextView textView);

        void i(int i, TextView textView);

        void j(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface c {
        void a(int i);
    }

    private void aD(int i, int i2) {
        ObjectAnimator.ofInt(this, "scrollX", i).setDuration(i2).start();
    }

    private void av() {
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        setOverScrollMode(2);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b = frameLayout;
        addView(frameLayout, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(1, this.R);
        layoutParams2.gravity = 80;
        this.d = new ImageView(getContext());
        g gVar = new g(this.Q, this.S);
        this.J = gVar;
        this.d.setImageDrawable(gVar);
        this.b.addView(this.d, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        layoutParams3.gravity = 16;
        this.b.addView(this.c, layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(1, this.ad);
        layoutParams4.gravity = 80;
        View view = new View(getContext());
        this.e = view;
        view.setBackgroundColor(this.ac);
        this.b.addView(this.e, layoutParams4);
        if (!this.ab) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 8);
        }
        this.b.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.widget.TextTabBar.2
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i3 - i;
                if (i9 != i7 - i5) {
                    TextTabBar.this.d.getLayoutParams().width = i9;
                    TextTabBar.this.e.getLayoutParams().width = i9;
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.PddUI).post("TextTabBar#initViews", new Runnable() { // from class: com.xunmeng.pinduoduo.widget.TextTabBar.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TextTabBar.this.d.requestLayout();
                            TextTabBar.this.e.requestLayout();
                        }
                    });
                }
            }
        });
    }

    private void ay() {
        this.ah = -1;
        this.I = 0;
        this.as.removeMessages(1000);
        ViewPager viewPager = this.K;
        if (viewPager != null) {
            viewPager.setCurrentItem(0);
        }
    }

    public void j(List<String> list, b bVar) {
        a(list, bVar, false);
    }

    public void k(int i, boolean z2) {
        l(i, z2, true);
    }

    public void setSelected(int i) {
        k(i, false);
    }

    private void aB(int i, boolean z2) {
        int i2 = i + 2;
        int i3 = this.D;
        if (i2 <= i3 - 1 || (i2 = i + 1) <= i3 - 1) {
            i = i2;
        }
        TextView r = r(i);
        if (r == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r.getLayoutParams();
        int right = (r.getRight() - getWidth()) + getPaddingRight() + getPaddingLeft() + marginLayoutParams.rightMargin;
        if (this.ae) {
            double d = marginLayoutParams.rightMargin;
            Double.isNaN(d);
            right += (int) ((d * 5.0d) / 3.0d);
        }
        if (right >= 0) {
            if (z2) {
                aD(right, 500);
            } else {
                setScrollX(right);
            }
        }
    }

    private void aC(int i, boolean z2) {
        int left;
        int i2 = i - 2;
        if (i2 >= 0 || i - 1 >= 0) {
            i = i2;
        }
        TextView r = r(i);
        if (r != null && (left = r.getLeft() - ((ViewGroup.MarginLayoutParams) r.getLayoutParams()).leftMargin) >= 0) {
            if (z2) {
                aD(left, 500);
            } else {
                setScrollX(left);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int aF(View view) {
        TextView[] textViewArr = this.f;
        if (textViewArr != null && textViewArr.length != 0) {
            int i = 0;
            while (true) {
                TextView[] textViewArr2 = this.f;
                if (i >= textViewArr2.length) {
                    break;
                } else if (textViewArr2[i] == view) {
                    return i;
                } else {
                    i++;
                }
            }
        }
        return -1;
    }

    private void at() {
        this.L = z;
        this.M = A;
        this.N = ScreenUtil.dip2px(15.0f);
        this.Q = B;
        this.R = ScreenUtil.dip2px(1.5f);
        this.T = ScreenUtil.dip2px(10.0f);
        this.U = false;
        this.aa = false;
        this.ab = true;
        this.ac = C;
        this.ad = 1;
        this.ae = false;
    }

    private void au(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes;
        if (attributeSet != null && (obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dm)) != null) {
            this.L = obtainStyledAttributes.getColor(9, this.L);
            this.M = obtainStyledAttributes.getColor(11, this.M);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(19, this.N);
            this.N = dimensionPixelSize;
            this.O = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
            this.P = obtainStyledAttributes.getDimensionPixelSize(12, this.N);
            this.Q = obtainStyledAttributes.getColor(6, this.Q);
            this.R = obtainStyledAttributes.getDimensionPixelSize(7, this.R);
            this.T = obtainStyledAttributes.getDimensionPixelSize(18, this.T);
            this.U = obtainStyledAttributes.getBoolean(2, this.U);
            this.V = obtainStyledAttributes.getDimensionPixelSize(5, this.V);
            this.aa = obtainStyledAttributes.getBoolean(3, this.aa);
            this.W = obtainStyledAttributes.getDimensionPixelSize(17, this.W);
            this.ab = obtainStyledAttributes.getBoolean(13, this.ab);
            this.ac = obtainStyledAttributes.getColor(0, this.ac);
            this.ad = obtainStyledAttributes.getDimensionPixelSize(1, this.ad);
            this.ae = obtainStyledAttributes.getBoolean(16, this.ae);
            this.af = obtainStyledAttributes.getBoolean(14, false);
            this.ag = obtainStyledAttributes.getBoolean(15, false);
            this.ai = obtainStyledAttributes.getColor(4, this.ai);
            this.S = obtainStyledAttributes.getBoolean(8, false);
            obtainStyledAttributes.recycle();
        }
    }

    private void aw(Canvas canvas) {
        int i;
        if (this.aa) {
            i = this.W;
        } else {
            i = this.T;
        }
        int scrollX = (getScrollX() + getWidth()) - i;
        int i2 = this.ai;
        int i3 = i + scrollX;
        this.h.setShader(new LinearGradient(scrollX, 0.0f, i3, 0.0f, new int[]{Color.argb(55, Color.red(this.ai), Color.green(this.ai), Color.blue(this.ai)), i2, i2}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
        this.i.set(scrollX, 0, i3, getHeight() - 1);
        canvas.drawRect(this.i, this.h);
    }

    private void ax(Canvas canvas) {
        int i;
        if (this.U) {
            i = this.V;
        } else {
            i = this.T;
        }
        int scrollX = getScrollX();
        int argb = Color.argb(55, Color.red(this.ai), Color.green(this.ai), Color.blue(this.ai));
        int i2 = this.ai;
        int i3 = i + scrollX;
        this.h.setShader(new LinearGradient(scrollX, 0.0f, i3, 0.0f, new int[]{i2, i2, argb}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP));
        this.i.set(scrollX, 0, i3, getHeight() - 1);
        canvas.drawRect(this.i, this.h);
    }

    private void az() {
        TextView r = r(this.I);
        if (r == null) {
            return;
        }
        if (this.aj) {
            r.setTypeface(Typeface.DEFAULT, 1);
        }
        r.setTextColor(this.M);
        r.setTextSize(0, this.P);
    }

    public void a(List<String> list, b bVar, boolean z2) {
        int i;
        if (list == null) {
            return;
        }
        if (z2) {
            ay();
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null && linearLayout.getChildCount() > 0) {
            this.c.removeAllViews();
            this.c.getLayoutParams().width = -2;
            this.b.getLayoutParams().width = -2;
            this.d.getLayoutParams().width = -1;
            this.e.getLayoutParams().width = -1;
            this.c.requestLayout();
            this.b.requestLayout();
            this.d.requestLayout();
        }
        this.g.clear();
        this.g.addAll(list);
        com.xunmeng.pinduoduo.app_base_ui.b.a aVar = this.H;
        if (aVar != null) {
            aVar.a();
        }
        this.E = bVar;
        this.D = com.xunmeng.pinduoduo.aop_defensor.l.u(this.g);
        if (this.c.getChildCount() != 0) {
            this.c.removeAllViews();
        }
        this.f = new TextView[com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)];
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g); i2++) {
            TextView textView = new TextView(getContext());
            textView.setTextColor(this.L);
            textView.setTextSize(0, this.O);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i2));
            textView.setSingleLine(true);
            textView.setGravity(17);
            textView.setOnClickListener(this.ar);
            this.f[i2] = textView;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            layoutParams.weight = 1.0f;
            layoutParams.gravity = 16;
            int i3 = this.T;
            if (i2 == 0 && this.U) {
                i = this.V;
            } else {
                i = i3;
            }
            if (i2 == com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) - 1 && this.aa) {
                i3 = this.W;
            }
            layoutParams.leftMargin = i;
            layoutParams.rightMargin = i3;
            layoutParams.bottomMargin = this.am;
            this.c.addView(textView, layoutParams);
        }
        az();
        requestLayout();
    }

    public String getClickType() {
        if (this.ap) {
            return "click";
        }
        if (this.aq) {
            return "left_slide";
        }
        return "right_slide";
    }

    public void l(int i, boolean z2, boolean z3) {
        TextView r;
        int i2;
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
            o(i, z3);
            if (i != this.I && (r = r(i)) != null) {
                r.setTextColor(this.M);
                r.setTextSize(0, this.P);
                if (this.aj) {
                    r.setTypeface(Typeface.DEFAULT, 1);
                }
                TextView r2 = r(this.I);
                if (r2 == null) {
                    return;
                }
                r2.setTextColor(this.L);
                r2.setTextSize(0, this.O);
                if (this.aj) {
                    r2.setTypeface(Typeface.DEFAULT, 0);
                }
                this.I = i;
                b bVar = this.E;
                if (bVar != null) {
                    this.ap = z2;
                    bVar.h(i, r);
                }
                this.as.removeMessages(1000);
                if (z2 && (i2 = this.ao) > 0) {
                    this.as.sendEmptyMessageDelayed("TextTabBar#setSelected", 1000, i2);
                } else {
                    aA(i, z3);
                }
            }
        }
    }

    public void p(int i, boolean z2) {
        this.J.j(i, z2);
    }

    public void q(int i, boolean z2) {
        this.J.k(i, z2);
    }

    public TextView r(int i) {
        TextView[] textViewArr = this.f;
        if (textViewArr == null || textViewArr.length == 0 || i < 0 || i >= textViewArr.length) {
            return null;
        }
        return textViewArr[i];
    }

    public void setGradientLayerColor(int i) {
        this.ai = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.J.f(i);
    }

    public void setIndicatorEnd(int i) {
        this.J.i(i);
    }

    public void setIndicatorRounded(boolean z2) {
        this.S = z2;
        g gVar = this.J;
        if (gVar != null) {
            gVar.g(z2);
        }
    }

    public void setIndicatorStart(int i) {
        this.J.h(i);
    }

    public void setNormaTextColor(int i) {
        if (this.L == i) {
            return;
        }
        this.L = i;
        TextView[] textViewArr = this.f;
        if (textViewArr != null && textViewArr.length > 0) {
            int length = textViewArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != this.I) {
                    this.f[i2].setTextColor(i);
                }
            }
        }
    }

    public void setNormalTextSize(float f) {
        if (this.O == f) {
            return;
        }
        this.O = ScreenUtil.dip2px(f);
        TextView[] textViewArr = this.f;
        if (textViewArr != null && textViewArr.length > 0) {
            int length = textViewArr.length;
            for (int i = 0; i < length; i++) {
                if (i != this.I) {
                    this.f[i].setTextSize(f);
                }
            }
        }
    }

    public void setSelectedTextColor(int i) {
        if (this.M == i) {
            return;
        }
        this.M = i;
        TextView[] textViewArr = this.f;
        if (textViewArr != null && textViewArr.length > 0) {
            int length = textViewArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 == this.I) {
                    this.f[i2].setTextColor(i);
                }
            }
        }
    }

    public void setSelectedTextSize(float f) {
        if (this.P == f) {
            return;
        }
        this.P = ScreenUtil.dip2px(f);
        TextView[] textViewArr = this.f;
        if (textViewArr != null && textViewArr.length > 0) {
            int length = textViewArr.length;
            for (int i = 0; i < length; i++) {
                if (i == this.I) {
                    this.f[i].setTextSize(f);
                }
            }
        }
    }

    public void setShowBottomLine(boolean z2) {
        if (this.ab == z2) {
            return;
        }
        this.ab = z2;
        if (z2) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 8);
        }
    }

    public void setShowLeftTranslucentLayer(boolean z2) {
        if (this.af == z2) {
            return;
        }
        this.af = z2;
        invalidate();
    }

    public void setShowRightTranslucentLayer(boolean z2) {
        if (this.ag == z2) {
            return;
        }
        this.ag = z2;
        invalidate();
    }

    public void setShowTranslucentLayer(boolean z2) {
        if (this.ae == z2) {
            return;
        }
        this.ae = z2;
        invalidate();
    }

    public void setTextSize(float f) {
        if (this.N == f) {
            return;
        }
        this.N = ScreenUtil.dip2px(f);
        TextView[] textViewArr = this.f;
        if (textViewArr != null && textViewArr.length > 0) {
            for (TextView textView : textViewArr) {
                textView.setTextSize(f);
            }
        }
    }

    public void setTitleContainerGravity(int i) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = i;
            this.c.setLayoutParams(layoutParams);
        }
    }

    public void setViewPager(final ViewPager viewPager) {
        if (viewPager == null) {
            return;
        }
        this.K = viewPager;
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.xunmeng.pinduoduo.widget.TextTabBar.3
            private int c;
            private float d;

            @Override // android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
                this.c = i;
                if (i == 2) {
                    TextTabBar.this.setSelected(viewPager.getCurrentItem());
                    if (TextTabBar.this.E != null) {
                        TextTabBar.this.E.j(viewPager.getCurrentItem());
                    }
                }
            }

            @Override // android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                if (this.c == 2) {
                    return;
                }
                PagerAdapter adapter = viewPager.getAdapter();
                boolean z2 = true;
                if (adapter != null && i >= adapter.getCount() - 1) {
                    return;
                }
                int m = TextTabBar.this.m(i);
                int n = TextTabBar.this.n(i);
                int i3 = i + 1;
                int m2 = TextTabBar.this.m(i3);
                int i4 = (int) (m + ((m2 - m) * f));
                int n2 = (int) (n + ((TextTabBar.this.n(i3) - n) * f));
                if (TextTabBar.this.an) {
                    TextTabBar.this.setIndicatorStart(i4);
                    TextTabBar.this.setIndicatorEnd(n2);
                }
                TextTabBar textTabBar = TextTabBar.this;
                if (n2 > textTabBar.n(textTabBar.getCurrentPosition())) {
                    TextTabBar.this.setIndicatorEnd(n2);
                } else {
                    TextTabBar.this.setIndicatorStart(i4);
                }
                TextTabBar textTabBar2 = TextTabBar.this;
                float f2 = i + f;
                if (f2 >= this.d) {
                    z2 = false;
                }
                textTabBar2.aq = z2;
                this.d = f2;
            }

            @Override // android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
            }
        });
    }

    public TextTabBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new ArrayList();
        this.h = new Paint(1);
        this.i = new Rect(0, 0, 0, 0);
        this.I = 0;
        this.ah = -1;
        this.ai = -1;
        this.aj = false;
        this.ak = false;
        this.al = ScreenUtil.dip2px(1.0f);
        this.am = 0;
        this.an = false;
        this.ao = 100;
        this.ap = false;
        this.aq = false;
        this.ar = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.widget.TextTabBar.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!(view instanceof TextView)) {
                    return;
                }
                TextView textView = (TextView) view;
                int aF = TextTabBar.this.aF(textView);
                if (aF == -1) {
                    return;
                }
                if (TextTabBar.this.E != null) {
                    if (aF == TextTabBar.this.I) {
                        if (TextTabBar.this.F != null) {
                            TextTabBar.this.F.a(aF);
                            return;
                        }
                        return;
                    }
                    TextTabBar.this.E.i(aF, textView);
                }
                TextTabBar.this.k(aF, true);
            }
        };
        this.as = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, new a(this));
        at();
        au(context, attributeSet);
        av();
    }

    public TextTabBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = new ArrayList();
        this.h = new Paint(1);
        this.i = new Rect(0, 0, 0, 0);
        this.I = 0;
        this.ah = -1;
        this.ai = -1;
        this.aj = false;
        this.ak = false;
        this.al = ScreenUtil.dip2px(1.0f);
        this.am = 0;
        this.an = false;
        this.ao = 100;
        this.ap = false;
        this.aq = false;
        this.ar = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.widget.TextTabBar.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!(view instanceof TextView)) {
                    return;
                }
                TextView textView = (TextView) view;
                int aF = TextTabBar.this.aF(textView);
                if (aF == -1) {
                    return;
                }
                if (TextTabBar.this.E != null) {
                    if (aF == TextTabBar.this.I) {
                        if (TextTabBar.this.F != null) {
                            TextTabBar.this.F.a(aF);
                            return;
                        }
                        return;
                    }
                    TextTabBar.this.E.i(aF, textView);
                }
                TextTabBar.this.k(aF, true);
            }
        };
        this.as = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, new a(this));
        at();
        au(context, attributeSet);
        av();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aA(int i, boolean z2) {
        TextView r = r(i);
        if (r == null) {
            return;
        }
        int i2 = getContext().getResources().getDisplayMetrics().widthPixels / 2;
        int x = (int) (r.getX() - getScrollX());
        int x2 = (int) ((r.getX() + r.getWidth()) - getScrollX());
        if (x > i2 && x2 > i2) {
            aB(i, z2);
        } else if (x < i2 && x2 < i2) {
            aC(i, z2);
        }
    }

    private int aE(TextView textView) {
        String charSequence = textView.getText().toString();
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        return (int) ((textView.getWidth() - textView.getPaint().measureText(charSequence)) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.ae || this.af) {
            ax(canvas);
        }
        if (this.ae || this.ag) {
            aw(canvas);
        }
        if (this.O != this.P) {
            o(this.I, false);
        }
    }

    public int m(int i) {
        TextView r = r(i);
        if (r == null) {
            return -1;
        }
        int left = r.getLeft() + aE(r);
        if (this.ak) {
            return left - this.al;
        }
        return left;
    }

    public int n(int i) {
        TextView r = r(i);
        if (r == null) {
            return -1;
        }
        int right = r.getRight() - aE(r);
        if (this.ak) {
            return right + this.al;
        }
        return right;
    }

    public void o(int i, boolean z2) {
        int m = m(i);
        int n = n(i);
        if (m >= 0 && n >= 0) {
            p(m, z2);
            q(n, z2);
            this.ah = i;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.as.removeMessages(1000);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) > 0) {
            int i5 = this.ah;
            int i6 = this.I;
            if (i5 != i6) {
                o(i6, false);
            }
            aA(this.I, false);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (isFillViewport() && this.c != null) {
            int measuredWidth = this.b.getMeasuredWidth();
            int measuredHeight = this.b.getMeasuredHeight();
            if (measuredWidth == getMeasuredWidth()) {
                this.c.setMinimumWidth(measuredWidth);
                this.c.measure(0, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        com.xunmeng.pinduoduo.widget.nested.a.c cVar = this.G;
        if (cVar != null) {
            cVar.onScrollChanged(i, i2, i3, i4);
        }
    }

    public void setHeadMargin(float f) {
        this.V = ScreenUtil.dip2px(f);
    }

    public void setTailMargin(float f) {
        this.W = ScreenUtil.dip2px(f);
    }

    public void setTextHorizontalMargin(float f) {
        this.T = ScreenUtil.dip2px(f);
    }

    public void setBoldSeleted(boolean z2) {
        this.aj = z2;
    }

    public void setBottomAdjust(int i) {
        this.am = i;
    }

    public void setCustomHeadMargin(boolean z2) {
        this.U = z2;
    }

    public void setCustomTailMargin(boolean z2) {
        this.aa = z2;
    }

    public void setDefaultIndexBeforeInitTab(int i) {
        this.I = i;
    }

    public void setDelayScrollTimeMills(int i) {
        this.ao = i;
    }

    public void setDisableIndicatorExtension(boolean z2) {
        this.an = z2;
    }

    public void setExtendIndicator(boolean z2) {
        this.ak = z2;
    }

    @Override // com.xunmeng.android_ui.tablayout.e
    public void setOnScrollChangeListener(com.xunmeng.pinduoduo.widget.nested.a.c cVar) {
        this.G = cVar;
    }

    @Override // com.xunmeng.android_ui.tablayout.e
    public void setOnTabBarDataChangeListener(com.xunmeng.pinduoduo.app_base_ui.b.a aVar) {
        this.H = aVar;
    }

    public int getCurrentPosition() {
        return this.I;
    }

    public int getDelayScrollTimeMills() {
        return this.ao;
    }

    public View getIndicatorView() {
        return this.d;
    }

    @Override // com.xunmeng.android_ui.tablayout.e
    public LinearLayout getTitleContainer() {
        return this.c;
    }
}
