package com.xunmeng.pinduoduo.social.common.view.expand;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.util.bn;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class FrameLineFeedExpandWrapper extends FrameLayout implements View.OnClickListener, e {

    /* renamed from: a  reason: collision with root package name */
    protected FlexibleTextView f22182a;
    protected View b;
    private g.a j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private boolean s;
    private int t;
    private int u;
    private com.xunmeng.pinduoduo.social.common.view.expand.a.b v;
    private f w;

    private void y() {
        this.f22182a = (FlexibleTextView) findViewById(this.t);
        View findViewById = findViewById(this.u);
        this.b = findViewById;
        com.xunmeng.pinduoduo.social.common.view.expand.a.b bVar = this.v;
        if (bVar != null) {
            bVar.b(findViewById);
            this.v.a(this.l);
        }
        this.b.setOnClickListener(this);
    }

    public CharSequence getText() {
        FlexibleTextView flexibleTextView = this.f22182a;
        if (flexibleTextView == null) {
            return com.pushsdk.a.d;
        }
        return flexibleTextView.getText();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.b.getVisibility() != 0) {
            return;
        }
        boolean z = !this.l;
        this.l = z;
        com.xunmeng.pinduoduo.social.common.view.expand.a.b bVar = this.v;
        if (bVar != null) {
            bVar.a(z);
        }
        final String a2 = bn.a(getContext());
        final Object tag = getTag();
        if (tag instanceof String) {
            com.xunmeng.pinduoduo.social.common.m.c.a().b(a2, (String) tag, this.l);
        }
        this.s = true;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, AnimationItem.TYPE_ALPHA, 1.0f, 1.0f);
        ofFloat.setDuration(this.r);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, tag, a2) { // from class: com.xunmeng.pinduoduo.social.common.view.expand.a

            /* renamed from: a  reason: collision with root package name */
            private final FrameLineFeedExpandWrapper f22186a;
            private final Object b;
            private final String c;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f22186a.f(this.b, this.c, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22186a = this;
                this.b = tag;
                this.c = a2;
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.view.expand.FrameLineFeedExpandWrapper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                FrameLineFeedExpandWrapper.this.clearAnimation();
                FrameLineFeedExpandWrapper.this.s = false;
                if (FrameLineFeedExpandWrapper.this.w != null) {
                    FrameLineFeedExpandWrapper.this.w.a(FrameLineFeedExpandWrapper.this.f22182a, !FrameLineFeedExpandWrapper.this.l);
                }
            }
        });
        ofFloat.start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        g.a aVar;
        FlexibleTextView flexibleTextView;
        int i3;
        if (this.k) {
            int i4 = 8;
            if (getVisibility() != 8) {
                this.k = false;
                l.T(this.b, 8);
                super.onMeasure(i, i2);
                if (this.f22182a.getLineCount() > this.o && -1 == this.p) {
                    this.n = z(this.f22182a);
                    final Object tag = getTag();
                    final String a2 = bn.a(getContext());
                    if (this.l) {
                        this.f22182a.setMaxLines(this.o);
                        Layout layout = this.f22182a.getLayout();
                        if (Build.VERSION.SDK_INT >= 16) {
                            i3 = (int) this.f22182a.getLineSpacingExtra();
                        } else {
                            i3 = 0;
                        }
                        if (layout != null) {
                            int lineBottom = layout.getLineBottom(this.o - 1) - layout.getLineTop(this.o - 1);
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                            if (marginLayoutParams != null) {
                                marginLayoutParams.height = lineBottom;
                                marginLayoutParams.bottomMargin = this.f22182a.getPaddingBottom() + (i3 / 2);
                                this.b.setLayoutParams(marginLayoutParams);
                            }
                        }
                    }
                    View view = this.b;
                    if (this.l) {
                        i4 = 0;
                    }
                    l.T(view, i4);
                    f fVar = this.w;
                    if (fVar != null) {
                        fVar.b(this.f22182a, this.l);
                    }
                    super.onMeasure(i, i2);
                    if (tag instanceof String) {
                        com.xunmeng.pinduoduo.social.common.m.c.a().h(a2, (String) tag, this.n);
                    }
                    if (this.l) {
                        ThreadPool.getInstance().postTaskWithView(this.f22182a, ThreadBiz.PXQ, "FrameLineFeedExpandWrapper#onMeasure", new Runnable(this, tag, a2) { // from class: com.xunmeng.pinduoduo.social.common.view.expand.b

                            /* renamed from: a  reason: collision with root package name */
                            private final FrameLineFeedExpandWrapper f22187a;
                            private final Object b;
                            private final String c;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f22187a.e(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f22187a = this;
                                this.b = tag;
                                this.c = a2;
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
        }
        super.onMeasure(i, i2);
        if (!this.k && (aVar = this.j) != null && (flexibleTextView = this.f22182a) != null) {
            aVar.q(flexibleTextView);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setExpand(boolean z) {
        this.l = !z;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setForceCollapsedLines(int i) {
        int i2;
        TextUtils.TruncateAt truncateAt;
        this.p = i;
        if (this.f22182a != null) {
            if (!RomOsUtil.b()) {
                FlexibleTextView flexibleTextView = this.f22182a;
                boolean z = true;
                if (1 != i) {
                    z = false;
                }
                flexibleTextView.setSingleLine(z);
            }
            FlexibleTextView flexibleTextView2 = this.f22182a;
            if (-1 != i) {
                i2 = i;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            flexibleTextView2.setMaxLines(i2);
            FlexibleTextView flexibleTextView3 = this.f22182a;
            if (-1 != i) {
                truncateAt = TextUtils.TruncateAt.END;
            } else {
                truncateAt = null;
            }
            flexibleTextView3.setEllipsize(truncateAt);
        }
    }

    public FrameLineFeedExpandWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = true;
        this.p = -1;
        this.t = R.id.pdd_res_0x7f0902a0;
        this.u = R.id.pdd_res_0x7f09029f;
        x(attributeSet);
    }

    public FrameLineFeedExpandWrapper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = true;
        this.p = -1;
        this.t = R.id.pdd_res_0x7f0902a0;
        this.u = R.id.pdd_res_0x7f09029f;
        x(attributeSet);
    }

    private void x(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.w);
        this.o = obtainStyledAttributes.getInt(6, 5);
        this.r = obtainStyledAttributes.getInt(0, 0);
        this.t = obtainStyledAttributes.getResourceId(5, R.id.pdd_res_0x7f0902a0);
        this.u = obtainStyledAttributes.getResourceId(2, R.id.pdd_res_0x7f09029f);
        this.v = new com.xunmeng.pinduoduo.social.common.view.expand.a.d();
        obtainStyledAttributes.recycle();
        setVisibility(8);
    }

    private static int z(FlexibleTextView flexibleTextView) {
        return flexibleTextView.getLayout().getLineTop(flexibleTextView.getLineCount()) + flexibleTextView.getCompoundPaddingTop() + flexibleTextView.getCompoundPaddingBottom();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void c() {
        String str;
        Object tag = getTag();
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        String a2 = bn.a(getContext());
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751M\u0005\u0007%s\u0005\u0007%s", "0", a2, str);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.social.common.m.c.a().d(a2, str, 0);
        }
        l.T(this.b, 8);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = Math.max(layoutParams.height - this.q, 0);
        setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void d(g.a aVar, CharSequence charSequence, boolean z) {
        int i;
        clearAnimation();
        com.xunmeng.pinduoduo.social.common.view.expand.a.b bVar = this.v;
        if (bVar != null) {
            bVar.a(this.l);
        }
        this.k = true;
        this.j = aVar;
        aVar.q(this.f22182a);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        setVisibility(i);
        getLayoutParams().height = -2;
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(Object obj, String str) {
        this.q = getHeight() - this.f22182a.getHeight();
        this.m = getMeasuredHeight();
        if (obj instanceof String) {
            String str2 = (String) obj;
            com.xunmeng.pinduoduo.social.common.m.c.a().d(str, str2, this.q);
            com.xunmeng.pinduoduo.social.common.m.c.a().f(str, str2, this.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Object obj, String str, ValueAnimator valueAnimator) {
        int i;
        int i2;
        int height = getHeight();
        int i3 = 0;
        if (obj instanceof String) {
            String str2 = (String) obj;
            i3 = com.xunmeng.pinduoduo.social.common.m.c.a().i(str, str2);
            i2 = com.xunmeng.pinduoduo.social.common.m.c.a().g(str, str2);
            i = com.xunmeng.pinduoduo.social.common.m.c.a().e(str, str2);
        } else {
            i = 0;
            i2 = 0;
        }
        if (i3 == 0) {
            i3 = this.n;
        }
        if (i2 == 0) {
            i2 = this.m;
        }
        if (i == 0) {
            i = this.q;
        }
        if (!this.l) {
            i2 = (getHeight() + i3) - this.f22182a.getHeight();
        }
        int animatedFraction = (int) (((i2 - height) * valueAnimator.getAnimatedFraction()) + height);
        this.f22182a.setMaxHeight(animatedFraction - i);
        getLayoutParams().height = animatedFraction;
        requestLayout();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public Object getWrapperTag() {
        return getTag();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        y();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setMaxCollapsedLines(int i) {
        this.o = i;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setOnExpandStateChangeListener(f fVar) {
        this.w = fVar;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setWrapperTag(Object obj) {
        setTag(obj);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setWrapperVisibility(int i) {
        setVisibility(i);
    }

    public int getForceCollapsedLines() {
        return this.p;
    }
}
