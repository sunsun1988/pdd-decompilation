package com.xunmeng.pinduoduo.mall.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.a.q;
import com.xunmeng.pinduoduo.mall.b.x;
import com.xunmeng.pinduoduo.mall.c.ab;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.af;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.widget.TextTabBar;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    private static final int E = ScreenUtil.dip2px(4.0f);
    private static final int F = ScreenUtil.dip2px(44.0f);
    private static final int G = ScreenUtil.dip2px(66.0f);
    private static final int H = ScreenUtil.dip2px(57.0f);
    private MallFragment I;
    private int J;
    private q K;

    /* renamed from: a  reason: collision with root package name */
    public StickyTabLayout f17978a;
    public StickyTabLayout b;
    public ViewPager c;
    private ab L = new ab();
    public boolean d = false;

    public void A(boolean z) {
        int i;
        int b;
        int i2 = -1;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        this.b.setStickLayoutBgColor(i);
        this.f17978a.setStickLayoutBgColor(i);
        if (z) {
            b = -1;
        } else {
            b = ac.b("#E02E24");
        }
        if (!z) {
            i2 = -16777216;
        }
        this.b.f(i2, b, z, false);
        this.f17978a.f(i2, b, z, true);
        M(!z);
    }

    public void C(boolean z) {
        if (z) {
            O(0);
            this.b.post(new Runnable() { // from class: com.xunmeng.pinduoduo.mall.widget.i.3
                @Override // java.lang.Runnable
                public void run() {
                    i iVar = i.this;
                    iVar.D(iVar.b, i.this.f17978a);
                }
            });
            return;
        }
        Q(true);
        o(false);
    }

    public void D(StickyTabLayout stickyTabLayout, StickyTabLayout stickyTabLayout2) {
        TabLayout tabLayout;
        TabLayout tabLayout2;
        int scrollX;
        int i = 0;
        if (stickyTabLayout2 != null) {
            tabLayout = stickyTabLayout2.getTabLayout();
            if (tabLayout != null) {
                i = tabLayout.getScrollX();
            }
        } else {
            tabLayout = null;
        }
        if (stickyTabLayout != null && stickyTabLayout.getVisibility() == 0 && (tabLayout2 = stickyTabLayout.getTabLayout()) != null && i != (scrollX = tabLayout2.getScrollX()) && tabLayout != null) {
            tabLayout.setScrollX(scrollX + G);
        }
    }

    private void M(boolean z) {
        this.b.setDividerVisiable(z);
    }

    private void O(int i) {
        boolean z;
        boolean z2;
        this.b.setTabLayoutVisibility(i);
        StickyTabLayout stickyTabLayout = this.f17978a;
        if (stickyTabLayout != null) {
            boolean z3 = true;
            if (stickyTabLayout.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                if (i != 0) {
                    z3 = false;
                }
                P(z3);
            }
        }
        StickyTabLayout stickyTabLayout2 = this.f17978a;
        if (stickyTabLayout2 != null) {
            stickyTabLayout2.setTabLayoutVisibility(i);
            N(i);
        }
        q qVar = this.K;
        if (qVar != null) {
            if (i == 0) {
                qVar.c(8);
            } else {
                qVar.c(0);
            }
        }
    }

    private void P(boolean z) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            ofFloat = ObjectAnimator.ofFloat(this.f17978a, AnimationItem.TYPE_ALPHA, 0.1f, 1.0f);
            ofFloat.setDuration(200L);
            ofFloat2 = ObjectAnimator.ofFloat(this.f17978a, "translationY", E, 0.0f);
            ofFloat.setDuration(200L);
        } else {
            ofFloat = ObjectAnimator.ofFloat(this.f17978a, AnimationItem.TYPE_ALPHA, 1.0f, 1.0f);
            ofFloat2 = ObjectAnimator.ofFloat(this.f17978a, "translationY", 0.0f, E);
        }
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    private void Q(boolean z) {
        int i;
        StickyTabLayout stickyTabLayout = this.b;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        stickyTabLayout.setTabLayoutVisibility(i);
    }

    private void R(int i) {
        this.b.setSingleTabViewVisibility(i);
        this.f17978a.setSingleTabViewVisibility(i);
    }

    private void S(int i, int i2, boolean z) {
        this.f17978a.f(i, i2, z, true);
    }

    private void T(int i) {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (layoutParams.height != i) {
            layoutParams.height = i;
            this.b.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = this.f17978a.getLayoutParams();
        if (layoutParams2.height != i) {
            layoutParams2.height = i;
            this.f17978a.setLayoutParams(layoutParams2);
        }
    }

    public void B() {
        R(8);
        O(8);
    }

    public void f(boolean z) {
        this.b.f17967a = z;
        this.f17978a.f17967a = z;
    }

    public void g(int i) {
        this.J = i;
        T(i);
    }

    public void j(ViewPager viewPager) {
        this.c = viewPager;
        this.b.setViewPager(viewPager);
        this.f17978a.setViewPager(viewPager);
    }

    public void k(boolean z, boolean z2, int i, x xVar, TextTabBar.b bVar, boolean z3) {
        if (!z) {
            R(z2 ? 8 : 0);
            g(i);
        } else {
            R(8);
        }
        l(xVar.r(), xVar.s(), bVar, z3, xVar);
    }

    public void l(List<String> list, List<CharSequence> list2, TextTabBar.b bVar, boolean z, x xVar) {
        this.b.c(list, list2, bVar, z, xVar);
        boolean z2 = true;
        M((list == null || l.u(list) <= 1) ? false : false);
        this.f17978a.c(list, list2, bVar, z, xVar);
        this.f17978a.post(new Runnable() { // from class: com.xunmeng.pinduoduo.mall.widget.i.1
            @Override // java.lang.Runnable
            public void run() {
                i.this.f17978a.b();
            }
        });
    }

    public void n(boolean z) {
        if (z) {
            p(0);
            S(-1, -1, true);
        }
    }

    public void o(boolean z) {
        int i;
        boolean z2;
        StickyTabLayout stickyTabLayout = this.f17978a;
        int i2 = 0;
        if (stickyTabLayout != null) {
            if (stickyTabLayout.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != z) {
                P(z);
            }
        }
        StickyTabLayout stickyTabLayout2 = this.f17978a;
        if (stickyTabLayout2 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            stickyTabLayout2.setTabLayoutVisibility(i);
        }
        q qVar = this.K;
        if (qVar != null) {
            if (z) {
                i2 = 8;
            }
            qVar.c(i2);
        }
    }

    public void p(int i) {
        this.f17978a.setStickLayoutBgColor(i);
    }

    public void q(int i) {
        if (this.f17978a.getLayoutParams() != null && ((ViewGroup.MarginLayoutParams) this.f17978a.getLayoutParams()).topMargin != i) {
            ((ViewGroup.MarginLayoutParams) this.f17978a.getLayoutParams()).topMargin = i - F;
            this.f17978a.requestLayout();
        }
    }

    public void r(int i, boolean z) {
        if (!z) {
            i = af.f17440a - i;
        }
        if (i < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f17978a.getLayoutParams();
        layoutParams.height = i;
        this.f17978a.setLayoutParams(layoutParams);
        this.f17978a.requestLayout();
        ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
        layoutParams2.height = i;
        this.b.setLayoutParams(layoutParams2);
        this.b.requestLayout();
    }

    public void s(int i) {
        StickyTabLayout stickyTabLayout = this.b;
        if (stickyTabLayout != null) {
            stickyTabLayout.setSelectedAndCenter(i);
        }
        StickyTabLayout stickyTabLayout2 = this.f17978a;
        if (stickyTabLayout2 != null) {
            stickyTabLayout2.setSelectedAndCenter(i);
        }
    }

    public void t() {
        this.f17978a.setVisibility(8);
        this.b.setVisibility(8);
    }

    public void u(GoodsCategoryEntity goodsCategoryEntity) {
        this.f17978a.setCategoryEntity(goodsCategoryEntity);
        this.b.setCategoryEntity(goodsCategoryEntity);
    }

    public void v(List<GoodsCategoryEntity> list) {
        this.f17978a.setCategoryList(list);
        this.b.setCategoryList(list);
    }

    public int w() {
        return this.b.getLayoutParams().height;
    }

    public void x(List<MallTabInfo> list, boolean z, boolean z2, boolean z3, boolean z4) {
        int i;
        int i2;
        String focusLogo;
        if (!z) {
            return;
        }
        int i3 = -1;
        if (z2) {
            i = 0;
        } else {
            i = -1;
        }
        p(i);
        if (z2) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        if (!z2) {
            i3 = ac.b("#E02E24");
        }
        S(i2, i3, z2);
        for (int i4 = 0; i4 < l.u(list); i4++) {
            MallTabInfo mallTabInfo = (MallTabInfo) l.y(list, i4);
            if (mallTabInfo != null && !TextUtils.isEmpty(mallTabInfo.getBgImage())) {
                if (z3) {
                    if (z2) {
                        focusLogo = mallTabInfo.getTopLogo();
                    } else {
                        focusLogo = mallTabInfo.getFocusLogo();
                    }
                } else if (z4) {
                    focusLogo = mallTabInfo.getUnfocusLogo();
                } else {
                    focusLogo = mallTabInfo.getFocusLogo();
                }
                y(i4, focusLogo, mallTabInfo.getLogoWidth(), mallTabInfo.getLogoHeight());
            }
        }
    }

    public void y(int i, String str, int i2, int i3) {
        this.b.g(i, str, i2, i3);
        this.f17978a.g(i, str, i2, i3);
    }

    public void z(int i, float f) {
        this.f17978a.h(i, f);
    }

    public i(StickyTabLayout stickyTabLayout, StickyTabLayout stickyTabLayout2, MallFragment mallFragment) {
        this.b = stickyTabLayout;
        this.f17978a = stickyTabLayout2;
        this.I = mallFragment;
        if (stickyTabLayout2 != null) {
            stickyTabLayout2.setFullScreenSize(ScreenUtil.getDisplayWidth() - H);
        }
    }

    private void N(int i) {
        if (!s.al()) {
            return;
        }
        if (i == 0 && !this.d) {
            this.L.a(new Runnable() { // from class: com.xunmeng.pinduoduo.mall.widget.i.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!i.this.d && i.this.c != null && i.this.f17978a != null) {
                        i.this.d = true;
                        i.this.f17978a.e(i.this.c.getCurrentItem(), true, true);
                    }
                }
            }, 25L, 12L);
        } else if (!this.d) {
            this.L.b();
        }
    }

    public void h() {
        if (!i()) {
            T(this.J);
        }
    }

    public boolean i() {
        if (w() == this.J) {
            return true;
        }
        return false;
    }

    public void m(x xVar) {
        List<String> r = xVar.r();
        List<CharSequence> s = xVar.s();
        StickyTabLayout stickyTabLayout = this.b;
        if (stickyTabLayout != null) {
            stickyTabLayout.d(r, s, xVar.t());
        }
        StickyTabLayout stickyTabLayout2 = this.f17978a;
        if (stickyTabLayout2 != null) {
            stickyTabLayout2.d(r, s, xVar.t());
        }
    }

    public void e(q qVar) {
        this.K = qVar;
    }
}
