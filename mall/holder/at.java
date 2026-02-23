package com.xunmeng.pinduoduo.mall.holder;

import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.t.d;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class at implements View.OnClickListener {
    private static final int E = ScreenUtil.dip2px(180.0f);
    private static final int F = ScreenUtil.dip2px(2.0f);
    private static final int G = ScreenUtil.dip2px(-14.0f);
    private static final int H = ScreenUtil.dip2px(15.0f);
    private static final int I = ScreenUtil.dip2px(16.0f);
    private static final int J = ScreenUtil.dip2px(20.0f);
    private static final int K = ScreenUtil.dip2px(30.0f);
    private static final int L = ScreenUtil.dip2px(40.0f);
    private static final int M = ScreenUtil.dip2px(60.0f);
    private final MallFragment C;
    private View N;
    private View O;
    private View P;
    private View Q;
    private View R;
    private TextView S;
    private View T;
    private TextView U;
    private IconView V;
    private RoundedImageView W;
    private IconView X;
    private IconView Y;
    private IconSVGView Z;

    /* renamed from: a  reason: collision with root package name */
    public boolean f17660a;
    private TextView aa;
    private Drawable ab;
    private com.xunmeng.pinduoduo.mall.a.p ac;
    private View ai;
    private final com.xunmeng.pinduoduo.mall.t.d<Integer> ak;
    private final com.xunmeng.pinduoduo.mall.t.d<Integer> al;
    private CustomMallInfo am;
    public boolean b;
    boolean f;
    private String D = "MallTitleViewHolder";
    private boolean ad = false;
    private int ae = -1;
    public boolean c = false;
    public boolean d = false;
    private boolean af = false;
    private boolean ag = false;
    public boolean e = false;
    private boolean ah = false;
    private View.OnTouchListener aj = new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.mall.holder.at.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            boolean z;
            int i;
            int i2;
            if (view instanceof IconView) {
                IconView iconView = (IconView) view;
                if (Build.VERSION.SDK_INT >= 19) {
                    PLog.logD("Title Icon OnTouchEvent", MotionEvent.actionToString(motionEvent.getAction()), "0");
                }
                if (!at.this.b && (at.this.e || at.this.d || (at.this.c && at.this.f17660a))) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        i2 = com.xunmeng.pinduoduo.mall.c.af.e;
                    } else {
                        i2 = com.xunmeng.pinduoduo.mall.c.af.f;
                    }
                    iconView.setTextColor(i2);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (z) {
                        i = -1;
                    } else {
                        i = com.xunmeng.pinduoduo.mall.c.af.g;
                    }
                    iconView.setTextColor(i);
                }
            }
            return false;
        }
    };

    public void k() {
        this.ah = true;
        w(-1);
        this.aa.setTextColor(-1);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.Q, 8);
        this.U.setBackgroundColor(0);
        this.U.setTextColor(-1);
        this.N.setBackgroundColor(0);
    }

    public void l(boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        if (z2) {
            i = -1;
        } else {
            i = com.xunmeng.pinduoduo.mall.c.af.g;
        }
        w(i);
        View view = this.N;
        if (z) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        view.setBackgroundColor(i2);
        IconView iconView = this.V;
        if (z) {
            i3 = com.xunmeng.pinduoduo.mall.c.af.d;
        } else {
            i3 = -1;
        }
        iconView.setTextColor(i3);
        TextView textView = this.U;
        if (z) {
            i4 = com.xunmeng.pinduoduo.mall.c.af.d;
        } else {
            i4 = -1;
        }
        textView.setTextColor(i4);
        this.aa.setTextColor(z ? com.xunmeng.pinduoduo.mall.c.af.d : -1);
    }

    private void an(List<GoodsCategoryEntity> list, boolean z) {
        if (!this.af && !this.ag && z) {
            if (this.T.getVisibility() != 0 && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
                PLog.logD(this.D, "\u0005\u00073Uk", "0");
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.T, 0);
                this.aa.setVisibility(8);
                com.xunmeng.pinduoduo.mall.a.p pVar = this.ac;
                if (pVar != null) {
                    pVar.g();
                }
            }
        } else if (this.T.getVisibility() == 0) {
            PLog.logD(this.D, "\u0005\u00073UJ", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.T, 8);
            this.aa.setVisibility(0);
        }
    }

    private void ao(int i) {
        com.xunmeng.pinduoduo.mall.a.p pVar;
        com.xunmeng.pinduoduo.mall.a.p pVar2;
        if (this.b) {
            if (this.R.getVisibility() == 8) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.R, 0);
                if (this.R.getAlpha() < 1.0f) {
                    this.R.setAlpha(1.0f);
                }
                if (this.ag && (pVar2 = this.ac) != null) {
                    pVar2.i(false);
                }
            }
            if (this.O.getAlpha() > 0.0f) {
                this.O.setAlpha(0.0f);
            }
        } else if (this.R.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.R, 8);
            if (this.R.getAlpha() > 0.0f) {
                this.R.setAlpha(0.0f);
            }
            if (this.ag && (pVar = this.ac) != null) {
                pVar.i(true);
            }
        }
        if (!this.ad) {
            ap(!this.b);
        }
        if (this.b) {
            i = com.xunmeng.pinduoduo.mall.c.af.g;
        }
        aq(i);
        com.xunmeng.pinduoduo.mall.a.p pVar3 = this.ac;
        if (pVar3 != null) {
            pVar3.h(this.b);
        }
        this.N.setClickable(this.b);
    }

    private void ap(boolean z) {
        int i;
        IconView iconView = this.X;
        if (iconView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            iconView.setVisibility(i);
        }
    }

    public void g(CustomMallInfo customMallInfo) {
        this.am = customMallInfo;
        if (customMallInfo.is_open == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aa, customMallInfo.mall_name);
            if (this.W != null) {
                GlideUtils.with(this.N.getContext()).load(customMallInfo.logo).into(this.W);
            }
            v(true);
            if (customMallInfo.isHasGoods()) {
                ap(true);
                return;
            } else {
                this.ai = null;
                return;
            }
        }
        this.ai = null;
        com.xunmeng.pinduoduo.mall.c.o.a(this.W, 0);
    }

    public void h(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.mall.c.o.a(this.aa, 0);
            com.xunmeng.pinduoduo.mall.c.o.a(this.W, 0);
            return;
        }
        com.xunmeng.pinduoduo.mall.c.o.a(this.aa, 8);
        com.xunmeng.pinduoduo.mall.c.o.a(this.W, 8);
    }

    public void i(int i) {
        boolean z;
        int i2;
        ObjectAnimator ofFloat;
        if (this.X == null) {
            return;
        }
        if ((this.Z.getVisibility() == 0 && i == 8) || (this.Z.getVisibility() == 8 && i == 0)) {
            z = true;
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.mall.t.d<Integer> c = this.al.c(new d.b(this) { // from class: com.xunmeng.pinduoduo.mall.holder.aw

            /* renamed from: a  reason: collision with root package name */
            private final at f17664a;

            @Override // com.xunmeng.pinduoduo.mall.t.d.b
            public void d(Object obj, Object obj2) {
                this.f17664a.z((Integer) obj, (Integer) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17664a = this;
            }

            @Override // com.xunmeng.pinduoduo.mall.t.d.b
            public void e() {
                com.xunmeng.pinduoduo.mall.t.f.a(this);
            }
        });
        if (this.X.getVisibility() != 0 && this.ae != 1) {
            i2 = 8;
        } else {
            i2 = i;
        }
        c.b(Integer.valueOf(i2)).c(null);
        if ((this.Z.getVisibility() != 8 || this.X.getVisibility() != 8) && z) {
            if (i == 0) {
                ofFloat = ObjectAnimator.ofFloat(this.X, "translationX", 0.0f, -H);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.X.getLayoutParams();
                layoutParams.rightMargin = G;
                this.X.setLayoutParams(layoutParams);
            } else {
                ofFloat = ObjectAnimator.ofFloat(this.X, "translationX", 0.0f, I);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.X.getLayoutParams();
                layoutParams2.rightMargin = F;
                this.X.setLayoutParams(layoutParams2);
            }
            if (ofFloat != null) {
                ofFloat.setDuration(200L);
                ofFloat.start();
            }
        }
    }

    public void j(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.U, str);
    }

    public void m(CustomMallInfo customMallInfo, int i, int i2, int i3, int i4, int i5, int i6, List<GoodsCategoryEntity> list, Integer num) {
        int i7;
        int i8;
        int i9;
        boolean z;
        float f;
        if (customMallInfo == null) {
            Drawable drawable = this.ab;
            if (drawable != null) {
                drawable.setAlpha(0);
            }
            this.Q.setAlpha(0.0f);
            if (this.O.getAlpha() > 0.0f) {
                this.O.setAlpha(0.0f);
                return;
            }
            return;
        }
        boolean z2 = this.ad;
        if (z2) {
            i7 = J;
        } else {
            i7 = L;
        }
        if (z2) {
            i8 = H;
        } else {
            i8 = K;
        }
        if (z2) {
            i9 = K;
        } else {
            i9 = M;
        }
        int i10 = com.xunmeng.pinduoduo.mall.c.af.g;
        this.f17660a = false;
        this.b = false;
        if (i <= 1) {
            Drawable drawable2 = this.ab;
            if (drawable2 != null) {
                drawable2.setAlpha(0);
            }
            this.Q.setAlpha(0.0f);
            this.O.setAlpha(0.0f);
            com.xunmeng.pinduoduo.mall.a.p pVar = this.ac;
            if (pVar != null) {
                pVar.f();
            }
        } else {
            float f2 = 1.0f;
            if (i < i2) {
                if (i <= i7) {
                    f2 = (i * 1.0f) / i7;
                    this.O.setAlpha(0.0f);
                } else {
                    if (i <= i8) {
                        this.O.setAlpha(0.0f);
                    } else {
                        this.f17660a = true;
                        if (i > i9) {
                            f = 1.0f;
                        } else {
                            f = ((i - i8) * 1.0f) / (i9 - i8);
                        }
                        this.O.setAlpha(f);
                    }
                    i3 = i4;
                }
                Drawable drawable3 = this.ab;
                if (drawable3 != null) {
                    drawable3.setAlpha((int) (255.0f * f2));
                }
                this.Q.setAlpha(f2);
            } else {
                this.f17660a = true;
                this.O.setAlpha(1.0f);
                Drawable drawable4 = this.ab;
                if (drawable4 != null) {
                    drawable4.setAlpha(255);
                }
                this.Q.setAlpha(1.0f);
                if (i5 >= 0 && i6 > i5) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.b = true;
                    if (com.xunmeng.pinduoduo.mall.c.s.k()) {
                        com.xunmeng.pinduoduo.mall.c.o.a(this.Q, 0);
                    }
                    i3 = i10;
                } else {
                    an(list, i == i2);
                    if (this.ah && com.xunmeng.pinduoduo.mall.c.s.k()) {
                        com.xunmeng.pinduoduo.mall.c.o.a(this.Q, 8);
                    }
                    i3 = i4;
                }
            }
        }
        ao(i3);
    }

    public void o(boolean z, int i) {
        this.ad = z;
        this.ae = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.ac == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f09101b) {
            this.ac.c(view);
        } else if (id == R.id.pdd_res_0x7f090dd7) {
            this.ac.d(view);
        } else if (id == R.id.pdd_res_0x7f090c02) {
            this.ac.e(null);
        }
    }

    public void u(int i, int i2) {
        if (i != 0) {
            ((ViewGroup.MarginLayoutParams) this.P.getLayoutParams()).topMargin = i2;
        }
    }

    public void v(boolean z) {
        int i;
        IconSVGView iconSVGView = this.Z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
    }

    public void w(int i) {
        int i2 = -1;
        if (this.e && this.X.getVisibility() != 8) {
            i = -1;
        }
        if (!this.e || !this.ad || this.b) {
            i2 = i;
        }
        this.ak.c(new d.b(this) { // from class: com.xunmeng.pinduoduo.mall.holder.ax

            /* renamed from: a  reason: collision with root package name */
            private final at f17665a;

            @Override // com.xunmeng.pinduoduo.mall.t.d.b
            public void d(Object obj, Object obj2) {
                this.f17665a.y((Integer) obj, (Integer) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17665a = this;
            }

            @Override // com.xunmeng.pinduoduo.mall.t.d.b
            public void e() {
                com.xunmeng.pinduoduo.mall.t.f.a(this);
            }
        }).b(Integer.valueOf(i2)).c(null);
    }

    public void x(String str) {
        TextView textView = this.S;
        if (textView != null) {
            CharSequence text = textView.getText();
            if (!TextUtils.isEmpty(str) && !j$$ExternalSynthetic0.m0(text, str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.S, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(Integer num, Integer num2) {
        this.Y.setTextColor(com.xunmeng.pinduoduo.aop_defensor.p.b(num2));
        IconSVGView iconSVGView = this.Z;
        if (iconSVGView != null) {
            iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.p.b(num2));
        }
        IconView iconView = this.X;
        if (iconView != null) {
            iconView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.p.b(num2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(Integer num, Integer num2) {
        com.xunmeng.pinduoduo.mall.c.o.a(this.Z, com.xunmeng.pinduoduo.aop_defensor.p.b(num2));
    }

    public at(View view, View view2, final com.xunmeng.pinduoduo.mall.a.p pVar, MallFragment mallFragment) {
        Integer valueOf = Integer.valueOf((int) Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS);
        this.ak = new com.xunmeng.pinduoduo.mall.t.d<>(valueOf);
        this.al = new com.xunmeng.pinduoduo.mall.t.d<>(valueOf);
        this.f = true;
        this.N = view2;
        this.ac = pVar;
        this.C = mallFragment;
        View findViewById = view2.findViewById(R.id.pdd_res_0x7f090555);
        this.P = findViewById;
        com.xunmeng.pinduoduo.app_base_ui.helper.c.a(findViewById, new com.xunmeng.pinduoduo.widget.i(pVar) { // from class: com.xunmeng.pinduoduo.mall.holder.au

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.mall.a.p f17662a;

            @Override // com.xunmeng.pinduoduo.widget.i
            public boolean b(View view3) {
                return at.B(this.f17662a, view3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17662a = pVar;
            }
        });
        this.O = view2.findViewById(R.id.pdd_res_0x7f09105a);
        this.Q = view2.findViewById(R.id.pdd_res_0x7f091059);
        this.R = view2.findViewById(R.id.pdd_res_0x7f09103b);
        this.S = (TextView) view2.findViewById(R.id.pdd_res_0x7f09197d);
        com.xunmeng.pinduoduo.app_base_ui.helper.c.a(this.R, new com.xunmeng.pinduoduo.widget.i(pVar) { // from class: com.xunmeng.pinduoduo.mall.holder.av

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.mall.a.p f17663a;

            @Override // com.xunmeng.pinduoduo.widget.i
            public boolean b(View view3) {
                return at.A(this.f17663a, view3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17663a = pVar;
            }
        });
        this.T = view2.findViewById(R.id.pdd_res_0x7f090df5);
        TextView textView = (TextView) view2.findViewById(R.id.pdd_res_0x7f091792);
        this.U = textView;
        if (textView != null) {
            textView.setMaxWidth(ScreenUtil.getDialogWidth() - E);
        }
        IconView iconView = (IconView) view2.findViewById(R.id.pdd_res_0x7f0903fe);
        this.V = iconView;
        if (iconView != null) {
            iconView.setVisibility(8);
        }
        this.W = (RoundedImageView) view2.findViewById(R.id.pdd_res_0x7f091058);
        Drawable mutate = view2.getBackground().mutate();
        this.ab = mutate;
        if (mutate != null) {
            mutate.setAlpha(0);
        }
        this.Q.setAlpha(0.0f);
        this.O.setAlpha(0.0f);
        IconView iconView2 = (IconView) view2.findViewById(R.id.pdd_res_0x7f09101b);
        this.X = iconView2;
        iconView2.setOnTouchListener(this.aj);
        this.X.setOnClickListener(this);
        this.X.setVisibility(8);
        IconView iconView3 = (IconView) view2.findViewById(R.id.pdd_res_0x7f090afc);
        this.Y = iconView3;
        iconView3.setOnTouchListener(this.aj);
        view2.findViewById(R.id.pdd_res_0x7f090dd7).setOnClickListener(this);
        IconSVGView iconSVGView = (IconSVGView) view2.findViewById(R.id.pdd_res_0x7f090c02);
        this.Z = iconSVGView;
        iconSVGView.setOnTouchListener(this.aj);
        this.Z.setOnClickListener(this);
        this.Z.setVisibility(8);
        this.aa = (TextView) view2.findViewById(R.id.tv_title);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean A(com.xunmeng.pinduoduo.mall.a.p pVar, View view) {
        pVar.j();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean B(com.xunmeng.pinduoduo.mall.a.p pVar, View view) {
        pVar.j();
        return false;
    }

    private void aq(int i) {
        w(i);
        this.Y.setAlpha(1.0f);
        this.Z.setAlpha(1.0f);
        this.X.setAlpha(1.0f);
    }

    public void n(CustomMallInfo customMallInfo, int i, int i2, int i3, int i4, int i5, int i6, List<GoodsCategoryEntity> list, Integer num) {
        m(customMallInfo, i, i2, i3, i4, i5, i6, list, num);
    }

    public void p(boolean z) {
        this.c = z;
    }

    public void q(boolean z) {
        this.d = z;
    }

    public void r(boolean z) {
        this.af = z;
    }

    public void s(boolean z) {
        this.ag = z;
    }

    public void t(boolean z) {
        this.e = z;
    }
}
