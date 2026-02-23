package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.r;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7142a;
    public static final int b = ScreenUtil.dip2px(12.0f);
    public static final int c = ScreenUtil.dip2px(3.0f);
    private static final int i = ScreenUtil.dip2px(4.0f);
    private static final int j = ScreenUtil.dip2px(1.0f);
    protected ViewGroup d;
    protected int e;
    private final StringBuilder k = new StringBuilder();
    private Goods l;

    private void m(final TextView textView, final String str, final int i2, final int i3) {
        if (com.android.efix.d.c(new Object[]{textView, str, new Integer(i2), new Integer(i3)}, this, f7142a, false, 20494).f1422a) {
            return;
        }
        textView.setTag(R.id.pdd_res_0x7f09018b, str);
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(textView.getContext()).load(str).into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(textView) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.e.1
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.glide.target.b
                /* renamed from: l */
                public void k(Drawable drawable) {
                    if (com.android.efix.d.c(new Object[]{drawable}, this, b, false, 20485).f1422a) {
                        return;
                    }
                    Object tag = textView.getTag(R.id.pdd_res_0x7f09018b);
                    if (drawable != null && (tag instanceof CharSequence) && TextUtils.equals((CharSequence) tag, str) && i3 != 0) {
                        double d = e.b;
                        double d2 = i2;
                        Double.isNaN(d2);
                        Double.isNaN(d);
                        double d3 = d * d2 * 1.0d;
                        double d4 = i3;
                        Double.isNaN(d4);
                        drawable.setBounds(0, 0, (int) (d3 / d4), e.b);
                        textView.setCompoundDrawables(drawable, null, null, null);
                        textView.setCompoundDrawablePadding(e.c);
                        return;
                    }
                    textView.setCompoundDrawables(null, null, null, null);
                    textView.setCompoundDrawablePadding(0);
                }
            });
            return;
        }
        textView.setCompoundDrawables(null, null, null, null);
        textView.setCompoundDrawablePadding(0);
    }

    private static void n(Goods.TagEntity tagEntity, StringBuilder sb) {
        if (com.android.efix.d.c(new Object[]{tagEntity, sb}, null, f7142a, true, 20514).f1422a) {
            return;
        }
        String tagTrackInfo = tagEntity.getTagTrackInfo();
        if (TextUtils.isEmpty(tagTrackInfo)) {
            return;
        }
        if (!TextUtils.isEmpty(sb)) {
            sb.append(",");
            sb.append(tagTrackInfo);
            return;
        }
        sb.append(tagTrackInfo);
    }

    private void o(TextView textView, String str) {
        if (!com.android.efix.d.c(new Object[]{textView, str}, this, f7142a, false, 20515).f1422a && textView != null) {
            textView.setTextColor(-1);
            textView.setVisibility(0);
            l.O(textView, str);
        }
    }

    private void p(List<Goods.TagEntity> list, boolean z) {
        Goods.TagEntity tagEntity;
        String text;
        String str;
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7142a, false, 20533).f1422a && (tagEntity = (Goods.TagEntity) l.y(list, 0)) != null && this.d != null) {
            if (tagEntity.getText() == null) {
                text = com.pushsdk.a.d;
            } else {
                text = tagEntity.getText();
            }
            TextView textView = (TextView) this.d.getChildAt(0);
            textView.setGravity(16);
            if (((int) textView.getPaint().measureText(text)) > this.e) {
                this.d.setVisibility(4);
                return;
            }
            if (z) {
                str = tagEntity.whiteIconUrl;
            } else {
                str = null;
            }
            m(textView, str, tagEntity.getTagImageWidth(), tagEntity.getTagImageHeight());
            o(textView, text);
            n(tagEntity, this.k);
            for (int i2 = 1; i2 < this.d.getChildCount(); i2++) {
                l.T(this.d.getChildAt(i2), 8);
            }
        }
    }

    private void q(boolean z, List<Goods.TagEntity> list, boolean z2) {
        int i2;
        Goods goods;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f7142a, false, 20534).f1422a) {
            return;
        }
        if (this.k.length() > 0) {
            StringBuilder sb = this.k;
            sb.delete(0, sb.length());
        }
        if (this.d == null) {
            return;
        }
        if (list != null && l.u(list) != 0) {
            this.d.setVisibility(0);
            if (l.u(list) == 1 && (goods = this.l) != null && !goods.isSwapShowingTagEntityOneTime()) {
                p(list, z);
                return;
            } else {
                r(z, list);
                return;
            }
        }
        ViewGroup viewGroup = this.d;
        if (z2) {
            i2 = 4;
        } else {
            i2 = 8;
        }
        viewGroup.setVisibility(i2);
    }

    private void r(boolean z, List<Goods.TagEntity> list) {
        boolean z2;
        Goods goods;
        boolean z3 = false;
        boolean z4 = true;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list}, this, f7142a, false, 20537).f1422a || this.d == null) {
            return;
        }
        if (com.xunmeng.android_ui.util.a.ay() && (goods = this.l) != null) {
            z2 = !goods.getShowingTagEntityMap().isEmpty();
            z4 = (this.l.isSwapShowingTagEntityOneTime() && z2 && l.M(this.l.getShowingTagEntityMap()) < l.u(this.l.getTagList())) ? false : false;
            this.l.setSwapShowingTagEntityOneTime(false);
            if (z4) {
                this.l.getShowingTagEntityMap().clear();
                if (l.M(this.l.getShownTagEntityMap()) >= l.u(this.l.getTagList())) {
                    this.l.getShownTagEntityMap().clear();
                }
            }
            z3 = z4;
        } else {
            z2 = false;
        }
        v(list);
        Runnable s = s(list, z3, z2, z);
        if (z3) {
            y(this.d, s, 400L);
        } else {
            s.run();
        }
    }

    private Runnable s(final List<Goods.TagEntity> list, final boolean z, final boolean z2, final boolean z3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f7142a, false, 20542);
        if (c2.f1422a) {
            return (Runnable) c2.b;
        }
        return new Runnable(this, list, z, z2, z3) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.f

            /* renamed from: a  reason: collision with root package name */
            private final e f7144a;
            private final List b;
            private final boolean c;
            private final boolean d;
            private final boolean e;

            @Override // java.lang.Runnable
            public void run() {
                this.f7144a.h(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7144a = this;
                this.b = list;
                this.c = z;
                this.d = z2;
                this.e = z3;
            }
        };
    }

    private void t(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f7142a, false, 20546).f1422a || this.d == null) {
            return;
        }
        for (int i3 = i2 + 1; i3 < this.d.getChildCount(); i3++) {
            l.T(this.d.getChildAt(i3), 8);
        }
    }

    private boolean u(Goods.TagEntity tagEntity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{tagEntity}, this, f7142a, false, 20547);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!com.xunmeng.android_ui.util.a.az()) {
            return false;
        }
        return l.R("1", tagEntity.getTagShowExclusive());
    }

    private void v(List<Goods.TagEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f7142a, false, 3608).f1422a || !com.xunmeng.android_ui.util.a.az()) {
            return;
        }
        Goods.TagEntity tagEntity = null;
        Iterator V = l.V(list);
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            Goods.TagEntity tagEntity2 = (Goods.TagEntity) V.next();
            if (l.R("1", tagEntity2.getTagShowExclusive())) {
                list.remove(tagEntity2);
                tagEntity = tagEntity2;
                break;
            }
        }
        if (tagEntity != null) {
            l.C(list, 0, tagEntity);
        }
    }

    private int w(int i2, Goods.TagEntity tagEntity, TextView textView, boolean z, int i3, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), tagEntity, textView, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i3), str}, this, f7142a, false, 20559);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i4 = i;
        int measureText = ((int) textView.getPaint().measureText(str)) + i4;
        if (z && !TextUtils.isEmpty(tagEntity.whiteIconUrl) && tagEntity.getTagImageHeight() != 0) {
            double d = b;
            double tagImageWidth = tagEntity.getTagImageWidth();
            Double.isNaN(tagImageWidth);
            Double.isNaN(d);
            double d2 = d * tagImageWidth * 1.0d;
            double tagImageHeight = tagEntity.getTagImageHeight();
            Double.isNaN(tagImageHeight);
            measureText = measureText + c + ((int) (d2 / tagImageHeight));
        }
        int i5 = i3 + measureText;
        if (i2 > 0) {
            return i5 + j + i4;
        }
        return i5;
    }

    private boolean x(boolean z, boolean z2, Goods.TagEntity tagEntity, Goods goods) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), tagEntity, goods}, this, f7142a, false, 20572);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.android_ui.util.a.ay() && goods != null) {
            if (z) {
                return !goods.getShownTagEntityMap().containsKey(Integer.valueOf(tagEntity.hashCode()));
            }
            if (z2) {
                return goods.getShowingTagEntityMap().containsKey(Integer.valueOf(tagEntity.hashCode()));
            }
        }
        return true;
    }

    private void y(final View view, final Runnable runnable, final long j2) {
        if (com.android.efix.d.c(new Object[]{view, runnable, new Long(j2)}, this, f7142a, false, 20573).f1422a || view == null) {
            return;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.pdd_res_0x7f01006c);
        loadAnimation.setDuration(j2);
        loadAnimation.setFillAfter(true);
        loadAnimation.setAnimationListener(new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.e.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7143a;

            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (com.android.efix.d.c(new Object[]{animation}, this, f7143a, false, 20483).f1422a) {
                    return;
                }
                super.onAnimationEnd(animation);
                runnable.run();
                Animation loadAnimation2 = AnimationUtils.loadAnimation(view.getContext(), R.anim.pdd_res_0x7f01006b);
                loadAnimation2.setDuration(j2);
                loadAnimation2.setFillAfter(true);
                view.startAnimation(loadAnimation2);
            }

            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (com.android.efix.d.c(new Object[]{animation}, this, f7143a, false, 20486).f1422a) {
                    return;
                }
                super.onAnimationStart(animation);
            }
        });
        view.startAnimation(loadAnimation);
    }

    public void f(Goods goods, boolean z) {
        if (com.android.efix.d.c(new Object[]{goods, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7142a, false, 20492).f1422a) {
            return;
        }
        this.l = goods;
        q(true, goods.getTagList(), z);
    }

    public String g() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f7142a, false, 20526);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return this.k.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
        if ((r1 instanceof android.widget.TextView) == false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void h(java.util.List r19, boolean r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.e.h(java.util.List, boolean, boolean, boolean):void");
    }

    public e(ViewGroup viewGroup, int i2) {
        this.d = viewGroup;
        this.e = i2;
        if (viewGroup != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(r.b("#B3000000", -16777216));
            float dip2px = ScreenUtil.dip2px(4.0f);
            gradientDrawable.setCornerRadii(new float[]{dip2px, dip2px, dip2px, dip2px, 0.0f, 0.0f, 0.0f, 0.0f});
            viewGroup.setBackgroundDrawable(gradientDrawable);
            viewGroup.getLayoutParams().height = ScreenUtil.dip2px(20.0f);
            viewGroup.getLayoutParams().width = -2;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.leftMargin = 0;
            viewGroup.setPadding(ScreenUtil.dip2px(4.0f), 0, 0, 0);
        }
    }
}
