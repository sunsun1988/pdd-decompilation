package com.xunmeng.pinduoduo.mall.combiner_order.c;

import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.o;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.entity.ai;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17481a;
    private static final int g = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(110.0f);
    public final b b;
    public final TextView c;
    private final MallCombinedOrderView h;
    private final ConstraintLayout i;
    private final TextView j;
    private int k = 0;
    public boolean d = false;
    private final boolean l = s.bC();

    private SpannableStringBuilder m(List<ai.a> list) {
        float f;
        int indexOf;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f17481a, false, 22283);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TextPaint paint = this.j.getPaint();
        if (list != null) {
            Iterator V = l.V(list);
            int i = 0;
            while (V.hasNext()) {
                ai.a aVar = (ai.a) V.next();
                if (aVar != null) {
                    String j = aVar.j();
                    String m = aVar.m();
                    String l = aVar.l();
                    if (!TextUtils.isEmpty(j) && !TextUtils.isEmpty(m) && !TextUtils.isEmpty(l)) {
                        if (h.b(paint, spannableStringBuilder.toString()) + h.b(paint, j) >= g) {
                            z = true;
                        }
                        spannableStringBuilder.append((CharSequence) j);
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(com.xunmeng.pinduoduo.basekit.commonutil.b.c(m))), i, l.m(j) + i, 17);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(ac.b(l)), i, l.m(j) + i, 33);
                        i += l.m(j);
                    }
                }
            }
        }
        if (this.h.V()) {
            if (z && !this.l && (indexOf = spannableStringBuilder.toString().indexOf("可减")) > 0) {
                spannableStringBuilder.insert(indexOf, (CharSequence) "，\n");
            }
            this.d = z;
            if (!this.l) {
                if (this.i.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i.getLayoutParams();
                    if (z) {
                        f = 53.0f;
                    } else {
                        f = 32.0f;
                    }
                    marginLayoutParams.height = ScreenUtil.dip2px(f);
                    if (z) {
                        this.j.setMaxLines(9);
                    } else {
                        this.j.setMaxLines(1);
                    }
                    this.i.setLayoutParams(marginLayoutParams);
                }
                this.b.d(z);
            }
        }
        return spannableStringBuilder;
    }

    public void e(boolean z, boolean z2) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17481a, false, 22274).f1422a) {
            return;
        }
        if (z) {
            ConstraintLayout constraintLayout = this.i;
            if (!z2) {
                i = 8;
            }
            o.a(constraintLayout, i);
            o.a(this.c, 8);
            return;
        }
        TextView textView = this.c;
        if (!z2) {
            i = 8;
        }
        o.a(textView, i);
        o.a(this.i, 8);
    }

    public void f(List<ai.a> list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17481a, false, 22276).f1422a) {
            return;
        }
        if (z) {
            int hashCode = Arrays.hashCode(com.xunmeng.pinduoduo.mall.p.a.a(list).b(f.f17482a).f().toArray());
            if (this.k != hashCode) {
                EventTrackSafetyUtils.with(this.h.getContext()).pageElSn(8392948).impr().track();
                this.k = hashCode;
            }
            o.h(this.j, m(list));
            return;
        }
        l.O(this.c, m(list));
    }

    public e(MallCombinedOrderView mallCombinedOrderView, View view) {
        this.h = mallCombinedOrderView;
        this.b = new b(view, mallCombinedOrderView);
        this.i = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090532);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f0904f5);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0904f4);
    }
}
