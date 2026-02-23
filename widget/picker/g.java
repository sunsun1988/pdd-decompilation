package com.xunmeng.pinduoduo.widget.picker;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.BezInterpolator;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.pinduoduo.widget.picker.extension.DatePickerView;
import com.xunmeng.pinduoduo.widget.picker.g;
import java.util.Calendar;
import java.util.Date;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends o {

    /* renamed from: a  reason: collision with root package name */
    public View f26233a;
    public DatePickerView b;
    public boolean c;
    public boolean d;
    public int e;
    public com.xunmeng.pinduoduo.widget.picker.a.b f;
    public String g;
    public Date h;
    public Date i;
    private TextView q;
    private TextView r;
    private IconSVGView s;
    private Date t;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.widget.picker.g$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ValueAnimator f26235a;
        final /* synthetic */ int b;

        AnonymousClass2(ValueAnimator valueAnimator, int i) {
            this.f26235a = valueAnimator;
            this.b = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(int i) {
            String str;
            try {
                g.super.dismiss();
                if (g.this.f != null) {
                    com.xunmeng.pinduoduo.widget.picker.a.b bVar = g.this.f;
                    if (i == 1) {
                        str = g.this.b.getSelectedDateForJs();
                    } else {
                        str = null;
                    }
                    bVar.f(i, str);
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            g.this.d = false;
            View view = g.this.f26233a;
            final int i = this.b;
            view.post(new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.widget.picker.l

                /* renamed from: a  reason: collision with root package name */
                private final g.AnonymousClass2 f26240a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26240a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26240a = this;
                    this.b = i;
                }
            });
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f26235a.start();
            g.this.d = true;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view) {
        w(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        w(2);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        w(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(Window window, ValueAnimator valueAnimator) {
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = p.d((Float) valueAnimator.getAnimatedValue());
        window.setAttributes(attributes);
        window.addFlags(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(Window window, ValueAnimator valueAnimator) {
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = p.d((Float) valueAnimator.getAnimatedValue());
        window.setAttributes(attributes);
        window.addFlags(2);
    }

    private void v() {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    this.b.q();
                    this.b.p();
                    this.b.n();
                    this.b.k();
                } else {
                    this.b.q();
                    this.b.p();
                    this.b.n();
                    this.b.l();
                }
            } else {
                this.b.q();
                this.b.p();
                this.b.m();
                this.b.k();
            }
        } else {
            this.b.q();
            this.b.o();
            this.b.m();
            this.b.k();
        }
        this.b.v(Typeface.DEFAULT, true);
        this.b.setSelectedDate(this.t);
        this.b.setMaxDate(this.h);
        this.b.setMinDate(this.i);
        this.b.r(this.i, this.h);
    }

    private void w(int i) {
        if (this.d) {
            return;
        }
        y(i);
    }

    private void x() {
        if (this.f26233a == null) {
            return;
        }
        final Window window = getWindow();
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setInterpolator(BezInterpolator.getInstance().getDefaultInterpolator());
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        final ValueAnimator ofFloat = ObjectAnimator.ofFloat(new float[0]);
        ofFloat.setFloatValues(0.0f, 0.7f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(BezInterpolator.getInstance().getDefaultInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(window) { // from class: com.xunmeng.pinduoduo.widget.picker.j

            /* renamed from: a  reason: collision with root package name */
            private final Window f26238a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.m(this.f26238a, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26238a = window;
            }
        });
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.widget.picker.g.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                ofFloat.start();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        this.f26233a.startAnimation(translateAnimation);
    }

    private void y(int i) {
        if (this.f26233a == null) {
            return;
        }
        final Window window = getWindow();
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setInterpolator(BezInterpolator.getInstance().getDefaultInterpolator());
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        ValueAnimator ofFloat = ObjectAnimator.ofFloat(new float[0]);
        ofFloat.setFloatValues(0.7f, 0.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(BezInterpolator.getInstance().getDefaultInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(window) { // from class: com.xunmeng.pinduoduo.widget.picker.k

            /* renamed from: a  reason: collision with root package name */
            private final Window f26239a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.l(this.f26239a, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26239a = window;
            }
        });
        translateAnimation.setAnimationListener(new AnonymousClass2(ofFloat, i));
        this.f26233a.startAnimation(translateAnimation);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.d) {
            return;
        }
        y(3);
    }

    public void k(Date date) {
        if (date == null) {
            this.t = Calendar.getInstance().getTime();
        } else {
            this.t = date;
        }
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        this.f26233a = view;
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.f26233a = view;
        super.setContentView(view, layoutParams);
    }

    public g(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.c = true;
        this.e = 2;
    }

    private void u(View view) {
        this.q = (TextView) view.findViewById(R.id.tv_title);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f0917df);
        this.s = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908af);
        this.b = (DatePickerView) view.findViewById(R.id.pdd_res_0x7f09059d);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, this.g);
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.widget.picker.h

            /* renamed from: a  reason: collision with root package name */
            private final g f26236a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f26236a.o(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26236a = this;
            }
        });
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.widget.picker.i

            /* renamed from: a  reason: collision with root package name */
            private final g f26237a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f26237a.n(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26237a = this;
            }
        });
        v();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.height = ScreenUtil.dip2px(400.0f);
            attributes.gravity = 81;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(this.c);
        setContentView(j());
        u(this.f26233a);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        View inflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        this.f26233a = inflate;
        super.setContentView(inflate);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        v();
        x();
    }

    protected int j() {
        return R.layout.pdd_res_0x7f0c00a7;
    }
}
