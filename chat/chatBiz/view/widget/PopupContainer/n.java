package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n {
    private View G;
    private LinearLayout H;
    private View I;
    private View J;
    private TextView K;
    private FrameLayout L;
    private TextView M;
    private View N;
    private View O;
    private View P;
    private LoadingViewHolder Q = new LoadingViewHolder();

    /* renamed from: a  reason: collision with root package name */
    public RelativeLayout f10531a;
    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.e b;
    public a c;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(String str);
    }

    public View d(Context context, View view, BaseProps baseProps, boolean z) {
        return g(context, view, baseProps, 0, z, 0);
    }

    public View e(Context context, View view, BaseProps baseProps, int i) {
        return g(context, view, baseProps, 0, false, i);
    }

    public View f(Context context, View view, BaseProps baseProps) {
        return g(context, view, baseProps, 0, false, 0);
    }

    public View g(Context context, View view, BaseProps baseProps, int i, boolean z, final int i2) {
        if (i != 0) {
            this.G = com.xunmeng.pinduoduo.aop_defensor.l.N(context, i, null);
        } else if (!z && i2 <= 0) {
            this.G = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0144, null);
        } else {
            View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0145, null);
            this.G = N;
            this.P = N.findViewById(R.id.pdd_res_0x7f0913e2);
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.G.findViewById(R.id.pdd_res_0x7f0901db);
        this.f10531a = relativeLayout;
        if (i == 0 && !z) {
            R(this.G, relativeLayout);
        }
        this.H = (LinearLayout) this.G.findViewById(R.id.pdd_res_0x7f0901e7);
        this.I = this.G.findViewById(R.id.pdd_res_0x7f0901e0);
        this.J = this.G.findViewById(R.id.pdd_res_0x7f0901de);
        this.M = (TextView) this.G.findViewById(R.id.pdd_res_0x7f0901df);
        this.N = this.G.findViewById(R.id.pdd_res_0x7f0901dd);
        this.O = this.G.findViewById(R.id.pdd_res_0x7f0901dc);
        if (i2 > 0) {
            m.b.a(this.P).g(o.f10533a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(i2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.p

                /* renamed from: a  reason: collision with root package name */
                private final int f10534a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((ViewGroup.LayoutParams) obj).height = ScreenUtil.dip2px(this.f10534a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10534a = i2;
                }
            });
            m.b.a(this.H).g(y.f10543a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(i2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.z

                /* renamed from: a  reason: collision with root package name */
                private final int f10544a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((ViewGroup.LayoutParams) obj).height = ScreenUtil.dip2px(this.f10544a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10544a = i2;
                }
            });
            m.b.a(this.I).g(aa.f10505a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(i2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ab

                /* renamed from: a  reason: collision with root package name */
                private final int f10506a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((ViewGroup.LayoutParams) obj).height = ScreenUtil.dip2px(this.f10506a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10506a = i2;
                }
            });
            m.b.a(this.J).g(ac.f10507a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(i2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ad

                /* renamed from: a  reason: collision with root package name */
                private final int f10508a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((ViewGroup.LayoutParams) obj).height = ScreenUtil.dip2px(this.f10508a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10508a = i2;
                }
            });
        }
        T(this.G);
        S(this.G);
        return this.G;
    }

    private void R(View view, final RelativeLayout relativeLayout) {
        view.post(new Runnable(relativeLayout) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ae

            /* renamed from: a  reason: collision with root package name */
            private final RelativeLayout f10509a;

            @Override // java.lang.Runnable
            public void run() {
                n.B(this.f10509a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10509a = relativeLayout;
            }
        });
    }

    private void S(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.n.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                if (view2.getId() == R.id.pdd_res_0x7f0901e6) {
                    int top = n.this.f10531a.getTop();
                    int y = (int) motionEvent.getY();
                    if (motionEvent.getAction() == 1 && y < top) {
                        if (n.this.b != null) {
                            n.this.b.handleEvent(Event.obtain("common_dialog_close_click", null));
                        }
                        if (n.this.c != null) {
                            n.this.c.a("touchOutClose");
                        }
                    }
                    return true;
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w(View view, FrameLayout frameLayout) {
        frameLayout.addView(view, new FrameLayout.LayoutParams(-2, -2));
        frameLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(View view) {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.b;
        if (eVar != null) {
            eVar.handleEvent(Event.obtain("common_dialog_close_click", null));
        }
        a aVar = this.c;
        if (aVar != null) {
            aVar.a("xClickClose");
        }
    }

    public void h(View view) {
        this.H.addView(view, new LinearLayout.LayoutParams(-1, -1));
    }

    public void i() {
        View findViewById = this.G.findViewById(R.id.pdd_res_0x7f0901e9);
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.q

            /* renamed from: a  reason: collision with root package name */
            private final n f10535a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10535a.z(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10535a = this;
            }
        });
    }

    public void j() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.I, 8);
        this.H.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 8);
    }

    public void k(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.I, 8);
        this.H.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.M, str);
    }

    public void l(String str, Object obj) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.I, 0);
        ((ImageView) this.I.findViewById(R.id.pdd_res_0x7f0901e1)).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.r

            /* renamed from: a  reason: collision with root package name */
            private final n f10536a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10536a.y(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10536a = this;
            }
        });
        this.H.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 8);
    }

    public void m() {
        View view = this.P;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        } else {
            this.Q.showLoading(this.f10531a);
        }
    }

    public void n() {
        View view = this.P;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        } else {
            this.Q.hideLoading();
        }
    }

    public void o(final String str) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.K, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.s

            /* renamed from: a  reason: collision with root package name */
            private final String f10537a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) obj, this.f10537a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10537a = str;
            }
        });
    }

    public void p(final View view) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.L, new com.xunmeng.pinduoduo.chat.api.foundation.c(view) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.t

            /* renamed from: a  reason: collision with root package name */
            private final View f10538a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                n.w(this.f10538a, (FrameLayout) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10538a = view;
            }
        });
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.K, u.f10539a);
    }

    public void q(final int i) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.N, new com.xunmeng.pinduoduo.chat.api.foundation.c(i) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.v

            /* renamed from: a  reason: collision with root package name */
            private final int f10540a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                com.xunmeng.pinduoduo.aop_defensor.l.T((View) obj, this.f10540a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10540a = i;
            }
        });
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.O, new com.xunmeng.pinduoduo.chat.api.foundation.c(i) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.w

            /* renamed from: a  reason: collision with root package name */
            private final int f10541a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                com.xunmeng.pinduoduo.aop_defensor.l.T((View) obj, this.f10541a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10541a = i;
            }
        });
        View findViewById = this.G.findViewById(R.id.pdd_res_0x7f0901e5);
        int i2 = 8;
        if (this.N.getVisibility() == 8) {
            i2 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i2);
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.x

            /* renamed from: a  reason: collision with root package name */
            private final n f10542a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10542a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10542a = this;
            }
        });
    }

    public void r(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.G.findViewById(R.id.pdd_res_0x7f0901e5), i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.b;
        if (eVar != null) {
            eVar.handleEvent(Event.obtain("common_dialog_close_click", null));
        }
        a aVar = this.c;
        if (aVar != null) {
            aVar.a("xClickClose");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(View view) {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.b;
        if (eVar != null) {
            eVar.handleEvent(Event.obtain("common_load_fail_retry", null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(View view) {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.b;
        if (eVar != null) {
            eVar.handleEvent(Event.obtain("popup_container_back_press", null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void B(RelativeLayout relativeLayout) {
        if (ScreenUtil.px2dip(ScreenUtil.getScreenHeight()) < 650) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.topMargin = ScreenUtil.dip2px(150.0f);
            relativeLayout.setLayoutParams(layoutParams);
        }
    }

    private void T(View view) {
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0901eb);
        this.K = textView;
        textView.setVisibility(0);
        this.L = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0901ec);
        view.findViewById(R.id.pdd_res_0x7f0901e8).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.af

            /* renamed from: a  reason: collision with root package name */
            private final n f10510a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f10510a.A(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10510a = this;
            }
        });
    }
}
