package com.xunmeng.pinduoduo.mall.b.c;

import android.content.Context;
import android.graphics.drawable.PaintDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.aj;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.entity.ax;
import com.xunmeng.pinduoduo.mall.holder.f;
import com.xunmeng.pinduoduo.mall.view.MallHeadTagView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static final int f = ScreenUtil.dip2px(2.0f);
    private static final int g = ScreenUtil.dip2px(4.0f);
    private static final int h = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(165.0f);
    private final Context i;
    private final f j;
    private LinearLayout m;
    private List<ax> k = new ArrayList();
    private List<ax> l = new ArrayList();
    private final boolean n = s.aB();

    /*  JADX ERROR: NullPointerException in pass: MarkMethodsForInline
        java.lang.NullPointerException
        	at jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(RegisterArg.java:173)
        	at jadx.core.dex.instructions.args.InsnArg.isSameVar(InsnArg.java:269)
        	at jadx.core.dex.visitors.MarkMethodsForInline.isSyntheticAccessPattern(MarkMethodsForInline.java:118)
        	at jadx.core.dex.visitors.MarkMethodsForInline.inlineMth(MarkMethodsForInline.java:86)
        	at jadx.core.dex.visitors.MarkMethodsForInline.process(MarkMethodsForInline.java:53)
        	at jadx.core.dex.visitors.MarkMethodsForInline.visit(MarkMethodsForInline.java:37)
        */
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.mall.entity.ax e(com.xunmeng.pinduoduo.mall.entity.ax r1) {
        /*
            java.lang.String r0 = "#FFFFFF"
            r1.d(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.b.c.b.e(com.xunmeng.pinduoduo.mall.entity.ax):com.xunmeng.pinduoduo.mall.entity.ax");
    }

    private void o(List<ax> list, boolean z) {
        int i;
        this.k.clear();
        this.k.addAll(list);
        this.m.removeAllViews();
        boolean z2 = !this.k.isEmpty();
        LinearLayout linearLayout = this.m;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        float f2 = 0.0f;
        for (int i2 = 0; i2 < l.u(this.k); i2++) {
            ax axVar = (ax) l.y(this.k, i2);
            if (axVar != null) {
                MallHeadTagView mallHeadTagView = new MallHeadTagView(this.i);
                f2 += mallHeadTagView.b(axVar, z);
                if (!q(i2, g + f2)) {
                    if (i2 == 0) {
                        p(mallHeadTagView, axVar);
                        mallHeadTagView.a(h, axVar);
                        return;
                    }
                    return;
                }
                p(mallHeadTagView, axVar);
            }
        }
    }

    private void p(MallHeadTagView mallHeadTagView, ax axVar) {
        this.m.addView(mallHeadTagView);
        if (axVar != null) {
            NewEventTrackerUtils.with(this.i).pageElSn(2631549).append("tag_type", (Object) axVar.e()).impr().track();
        }
    }

    private boolean q(int i, float f2) {
        return r(i, f2, h);
    }

    private boolean r(int i, float f2, int i2) {
        if (i != 0) {
            f2 += g;
        }
        if (f2 < i2) {
            return true;
        }
        return false;
    }

    private void s(List<ax> list) {
        int i;
        this.m.removeAllViews();
        boolean z = !list.isEmpty();
        LinearLayout linearLayout = this.m;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        float f2 = 0.0f;
        for (int i2 = 0; i2 < l.u(list); i2++) {
            ax axVar = (ax) l.y(list, i2);
            if (axVar != null) {
                MallHeadTagView mallHeadTagView = new MallHeadTagView(this.i);
                f2 += mallHeadTagView.b(axVar, false);
                if (!r(i2, g + f2, this.m.getMeasuredWidth())) {
                    if (i2 == 0) {
                        p(mallHeadTagView, axVar);
                        mallHeadTagView.a(h, axVar);
                        return;
                    }
                    return;
                }
                p(mallHeadTagView, axVar);
            }
        }
    }

    private void t(boolean z, TextView textView, ax axVar) {
        if (z) {
            PaintDrawable paintDrawable = new PaintDrawable(ac.b("#33FFFFFF"));
            paintDrawable.setCornerRadius(f);
            textView.setBackgroundDrawable(paintDrawable);
            textView.setTextColor(ac.b("#B3FFFFFF"));
            return;
        }
        PaintDrawable paintDrawable2 = new PaintDrawable(ac.a(axVar.b(), "#15E02E24"));
        paintDrawable2.setCornerRadius(f);
        textView.setBackgroundDrawable(paintDrawable2);
        textView.setTextColor(ac.a(axVar.c(), "#FFE02E24"));
    }

    public void a(List<ax> list, List<ax> list2, boolean z) {
        this.k.clear();
        this.k.addAll(list);
        this.l.clear();
        this.l.addAll(list2);
        o(list, z);
    }

    public void b(final boolean z) {
        if (this.n) {
            aj.a(this.m, new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.mall.b.c.c

                /* renamed from: a  reason: collision with root package name */
                private final b f17412a;
                private final boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17412a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17412a = this;
                    this.b = z;
                }
            });
        } else {
            c(z);
        }
    }

    public void c(boolean z) {
        ax axVar;
        ax axVar2;
        int childCount = this.m.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.m.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (i < l.u(this.k) && (axVar2 = (ax) l.y(this.k, i)) != null) {
                    t(z, textView, axVar2);
                }
            } else if (childAt instanceof MallHeadTagView) {
                MallHeadTagView mallHeadTagView = (MallHeadTagView) childAt;
                if (i < l.u(this.k) && (axVar = (ax) l.y(this.k, i)) != null) {
                    mallHeadTagView.c(z, axVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(boolean z) {
        if (z) {
            s(com.xunmeng.pinduoduo.mall.p.a.a(this.l).b(d.f17413a).f());
        } else {
            s(this.k);
        }
    }

    public b(f fVar, View view, Context context) {
        this.m = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09087d);
        this.i = context;
        this.j = fVar;
    }
}
