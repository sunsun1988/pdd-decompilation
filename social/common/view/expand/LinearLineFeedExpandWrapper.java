package com.xunmeng.pinduoduo.social.common.view.expand;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.util.bn;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LinearLineFeedExpandWrapper extends LinearLayout implements View.OnClickListener, e {

    /* renamed from: a  reason: collision with root package name */
    protected FlexibleTextView f22184a;
    protected View b;
    private final boolean j;
    private g.a k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean t;
    private int u;
    private int v;
    private com.xunmeng.pinduoduo.social.common.view.expand.a.b w;
    private f x;

    private void z() {
        int i;
        this.f22184a = (FlexibleTextView) findViewById(this.u);
        View findViewById = findViewById(this.v);
        this.b = findViewById;
        com.xunmeng.pinduoduo.social.common.view.expand.a.b bVar = this.w;
        if (bVar != null) {
            bVar.b(findViewById);
            this.w.a(this.m);
        }
        View view = this.b;
        if (this.j) {
            i = 8;
        } else {
            i = 0;
        }
        l.T(view, i);
        this.b.setOnClickListener(this);
    }

    public CharSequence getText() {
        FlexibleTextView flexibleTextView = this.f22184a;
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
        boolean z = !this.m;
        this.m = z;
        com.xunmeng.pinduoduo.social.common.view.expand.a.b bVar = this.w;
        if (bVar != null) {
            bVar.a(z);
        }
        final String a2 = bn.a(getContext());
        final Object tag = getTag();
        if (tag instanceof String) {
            com.xunmeng.pinduoduo.social.common.m.c.a().b(a2, (String) tag, this.m);
        }
        this.t = true;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, AnimationItem.TYPE_ALPHA, 1.0f, 1.0f);
        ofFloat.setDuration(this.s);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, tag, a2) { // from class: com.xunmeng.pinduoduo.social.common.view.expand.c

            /* renamed from: a  reason: collision with root package name */
            private final LinearLineFeedExpandWrapper f22188a;
            private final Object b;
            private final String c;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f22188a.f(this.b, this.c, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22188a = this;
                this.b = tag;
                this.c = a2;
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.view.expand.LinearLineFeedExpandWrapper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LinearLineFeedExpandWrapper.this.clearAnimation();
                LinearLineFeedExpandWrapper.this.t = false;
                if (LinearLineFeedExpandWrapper.this.x != null) {
                    LinearLineFeedExpandWrapper.this.x.a(LinearLineFeedExpandWrapper.this.f22184a, !LinearLineFeedExpandWrapper.this.m);
                }
            }
        });
        ofFloat.start();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        g.a aVar;
        FlexibleTextView flexibleTextView;
        if (this.l) {
            int i3 = 8;
            if (getVisibility() != 8) {
                this.l = false;
                l.T(this.b, 8);
                super.onMeasure(i, i2);
                if (this.f22184a.getLineCount() > this.p && -1 == this.q) {
                    this.o = A(this.f22184a);
                    final Object tag = getTag();
                    final String a2 = bn.a(getContext());
                    if (this.m) {
                        this.f22184a.setMaxLines(this.p);
                    }
                    View view = this.b;
                    if (this.m) {
                        i3 = 0;
                    }
                    l.T(view, i3);
                    f fVar = this.x;
                    if (fVar != null) {
                        fVar.b(this.f22184a, this.m);
                    }
                    super.onMeasure(i, i2);
                    if (tag instanceof String) {
                        com.xunmeng.pinduoduo.social.common.m.c.a().h(a2, (String) tag, this.o);
                    }
                    if (this.m) {
                        ThreadPool.getInstance().postTaskWithView(this.f22184a, ThreadBiz.PXQ, "LinearLineFeedExpandWrapper#onMeasure", new Runnable(this, tag, a2) { // from class: com.xunmeng.pinduoduo.social.common.view.expand.d

                            /* renamed from: a  reason: collision with root package name */
                            private final LinearLineFeedExpandWrapper f22189a;
                            private final Object b;
                            private final String c;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f22189a.e(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f22189a = this;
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
        if (!this.l && (aVar = this.k) != null && (flexibleTextView = this.f22184a) != null) {
            aVar.q(flexibleTextView);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setExpand(boolean z) {
        this.m = !z;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setForceCollapsedLines(int i) {
        int i2;
        TextUtils.TruncateAt truncateAt;
        this.q = i;
        if (this.f22184a != null) {
            if (!RomOsUtil.b()) {
                FlexibleTextView flexibleTextView = this.f22184a;
                boolean z = true;
                if (1 != i) {
                    z = false;
                }
                flexibleTextView.setSingleLine(z);
            }
            FlexibleTextView flexibleTextView2 = this.f22184a;
            if (-1 != i) {
                i2 = i;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            flexibleTextView2.setMaxLines(i2);
            FlexibleTextView flexibleTextView3 = this.f22184a;
            if (-1 != i) {
                truncateAt = TextUtils.TruncateAt.END;
            } else {
                truncateAt = null;
            }
            flexibleTextView3.setEllipsize(truncateAt);
        }
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 0) {
            super.setOrientation(i);
            return;
        }
        throw new IllegalArgumentException("ExpandableTextView only supports Vertical Orientation.");
    }

    public LinearLineFeedExpandWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = ci.aY();
        this.m = true;
        this.q = -1;
        this.u = R.id.pdd_res_0x7f0902a0;
        this.v = R.id.pdd_res_0x7f09029f;
        y(attributeSet);
    }

    public LinearLineFeedExpandWrapper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = ci.aY();
        this.m = true;
        this.q = -1;
        this.u = R.id.pdd_res_0x7f0902a0;
        this.v = R.id.pdd_res_0x7f09029f;
        y(attributeSet);
    }

    private static int A(FlexibleTextView flexibleTextView) {
        return flexibleTextView.getLayout().getLineTop(flexibleTextView.getLineCount()) + flexibleTextView.getCompoundPaddingTop() + flexibleTextView.getCompoundPaddingBottom();
    }

    private void y(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.w);
        this.p = obtainStyledAttributes.getInt(6, 6);
        int i = 0;
        this.s = obtainStyledAttributes.getInt(0, 0);
        this.u = obtainStyledAttributes.getResourceId(5, R.id.pdd_res_0x7f0902a0);
        this.v = obtainStyledAttributes.getResourceId(2, R.id.pdd_res_0x7f09029f);
        this.w = com.xunmeng.pinduoduo.social.common.view.expand.a.a.a(getContext(), obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        setOrientation(1);
        if (!this.j) {
            i = 8;
        }
        setVisibility(i);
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
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751B\u0005\u0007%s\u0005\u0007%s", "0", a2, str);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.social.common.m.c.a().d(a2, str, 0);
        }
        l.T(this.b, 8);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = Math.max(layoutParams.height - this.r, 0);
        setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void d(g.a aVar, CharSequence charSequence, boolean z) {
        int i;
        clearAnimation();
        this.m = z;
        com.xunmeng.pinduoduo.social.common.view.expand.a.b bVar = this.w;
        if (bVar != null) {
            bVar.a(z);
        }
        this.l = true;
        this.k = aVar;
        aVar.q(this.f22184a);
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
        this.r = getHeight() - this.f22184a.getHeight();
        this.n = getMeasuredHeight();
        if (obj instanceof String) {
            String str2 = (String) obj;
            com.xunmeng.pinduoduo.social.common.m.c.a().d(str, str2, this.r);
            com.xunmeng.pinduoduo.social.common.m.c.a().f(str, str2, this.n);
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
            i3 = this.o;
        }
        if (i2 == 0) {
            i2 = this.n;
        }
        if (i == 0) {
            i = this.r;
        }
        if (!this.m) {
            i2 = (getHeight() + i3) - this.f22184a.getHeight();
        }
        int animatedFraction = (int) (((i2 - height) * valueAnimator.getAnimatedFraction()) + height);
        this.f22184a.setMaxHeight(animatedFraction - i);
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
        z();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.t;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setMaxCollapsedLines(int i) {
        this.p = i;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.e
    public void setOnExpandStateChangeListener(f fVar) {
        this.x = fVar;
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
        return this.q;
    }
}
