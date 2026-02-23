package com.xunmeng.pinduoduo.favbase.n;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.favbase.entity.BaseTextItemBean;
import com.xunmeng.pinduoduo.favbase.entity.f;
import com.xunmeng.pinduoduo.favbase.n.d;
import com.xunmeng.pinduoduo.goods.widget.ay;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15202a;

    public static String c(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, null, f15202a, true, 6722);
        if (c.f1422a) {
            return (String) c.b;
        }
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        long j4 = j3 / 60000;
        long j5 = j3 % 60000;
        long j6 = j5 / 1000;
        long j7 = j5 % 1000;
        return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.getDefault(), "%02d:%02d:%02d", Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j6));
    }

    public static long d(com.xunmeng.pinduoduo.favbase.entity.f fVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fVar}, null, f15202a, true, 6723);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        try {
            long j = fVar.g * 1000;
            if (j <= TimeStamp.getRealLocalTime().longValue()) {
                return -1L;
            }
            return j;
        } catch (Exception unused) {
            return -1L;
        }
    }

    @Deprecated
    public static void g(TextView textView, BaseTextItemBean baseTextItemBean, int i) {
        h(textView, null, baseTextItemBean, i);
    }

    public static SpannableString i(String str, int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), new Integer(i2)}, null, f15202a, true, 6725);
        if (c.f1422a) {
            return (SpannableString) c.b;
        }
        SpannableString spannableString = new SpannableString(str);
        if (str.contains(".")) {
            int indexOf = str.indexOf(".");
            spannableString.setSpan(new AbsoluteSizeSpan(i, true), 0, indexOf, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(i2, true), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 33);
        }
        return spannableString;
    }

    public static float j(TextView textView, String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, str, new Integer(i)}, null, f15202a, true, 6726);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        int px2dip = ScreenUtil.px2dip(textView.getTextSize());
        if (str.indexOf(".") > 0) {
            return Layout.getDesiredWidth(i(str, px2dip, i), textView.getPaint());
        }
        return textView.getPaint().measureText(str);
    }

    private static boolean l(List<com.xunmeng.pinduoduo.favbase.entity.f> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f15202a, true, 6720);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            if (((com.xunmeng.pinduoduo.favbase.entity.f) V.next()).f15062a == 4) {
                return true;
            }
        }
        return false;
    }

    private static void m(SpannableStringBuilder spannableStringBuilder, boolean z, int i, String str, int i2, int i3) {
        float f;
        if (com.android.efix.d.c(new Object[]{spannableStringBuilder, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), str, new Integer(i2), new Integer(i3)}, null, f15202a, true, 6721).f1422a) {
            return;
        }
        if (z) {
            if (i > 0) {
                f = i;
            } else {
                f = 13.0f;
            }
            spannableStringBuilder.setSpan(new ay(ScreenUtil.dip2px(f), com.xunmeng.pinduoduo.util.r.b(str, -12962243)), i2, i3, 33);
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(str, -12962243)), i2, i3, 33);
        if (i <= 0) {
            i = 13;
        }
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), i2, i3, 33);
    }

    private static boolean n(List<com.xunmeng.pinduoduo.favbase.entity.f> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f15202a, true, 6724);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.favbase.entity.f fVar = (com.xunmeng.pinduoduo.favbase.entity.f) V.next();
            if (fVar.f15062a == 3 && fVar.d > 0 && fVar.e > 0) {
                return true;
            }
        }
        return false;
    }

    public static SpannableStringBuilder b(List<com.xunmeng.pinduoduo.favbase.entity.f> list, TextView textView, boolean z, boolean z2) {
        com.xunmeng.pinduoduo.favbase.entity.f fVar;
        int i = 4;
        int i2 = 2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, textView, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f15202a, true, 6719);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Context context = textView.getContext();
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(list)) {
            return spannableStringBuilder;
        }
        if (z) {
            textView.setBackgroundDrawable(null);
        }
        boolean n = n(list);
        l(list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.favbase.entity.f fVar2 = (com.xunmeng.pinduoduo.favbase.entity.f) V.next();
            int i3 = fVar2.f15062a;
            if (i3 == 0) {
                GradientDrawable gradientDrawable = (GradientDrawable) context.getResources().getDrawable(R.drawable.pdd_res_0x7f0701f8);
                if (gradientDrawable != null) {
                    gradientDrawable.setStroke(com.xunmeng.pinduoduo.favbase.f.a.c, com.xunmeng.pinduoduo.util.r.b(fVar2.r(), 0));
                    gradientDrawable.setColor(com.xunmeng.pinduoduo.util.r.b(fVar2.b, 0));
                    gradientDrawable.setCornerRadius(ScreenUtil.dip2px(fVar2.m));
                    textView.setBackgroundDrawable(gradientDrawable);
                }
            } else if (i3 != 1) {
                if (i3 != i2) {
                    if (i3 != 3) {
                        if (i3 == i) {
                            if (!fVar2.q() || !z2) {
                                long d = d(fVar2);
                                if (d >= 0) {
                                    f.a aVar = fVar2.o;
                                    if (aVar != null && !TextUtils.isEmpty(aVar.f15063a)) {
                                        String str = aVar.f15063a;
                                        spannableStringBuilder.append((CharSequence) str);
                                        int indexOf = spannableStringBuilder.toString().indexOf(str);
                                        fVar = fVar2;
                                        m(spannableStringBuilder, n, aVar.c, aVar.b, indexOf, indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m(str));
                                    } else {
                                        fVar = fVar2;
                                    }
                                    String c2 = c(d - com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
                                    spannableStringBuilder.append((CharSequence) c2);
                                    int indexOf2 = spannableStringBuilder.toString().indexOf(c2);
                                    m(spannableStringBuilder, n, fVar.i, fVar.h, indexOf2, indexOf2 + com.xunmeng.pinduoduo.aop_defensor.l.m(c2));
                                    f.a aVar2 = fVar.p;
                                    if (aVar2 != null && !TextUtils.isEmpty(aVar2.f15063a)) {
                                        String str2 = aVar2.f15063a;
                                        spannableStringBuilder.append((CharSequence) str2);
                                        int indexOf3 = spannableStringBuilder.toString().indexOf(str2);
                                        m(spannableStringBuilder, n, aVar2.c, aVar2.b, indexOf3, indexOf3 + com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
                                    }
                                }
                            }
                        }
                    } else {
                        if ((!fVar2.q() || !z2) && fVar2.d > 0 && fVar2.e > 0) {
                            spannableStringBuilder.append((CharSequence) "a");
                            spannableStringBuilder.setSpan(new d.a().j(fVar2.n).k(fVar2.d).l(fVar2.e).m(fVar2.m).i(R.drawable.pdd_res_0x7f0701f8).n(textView), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        }
                        i = 4;
                    }
                } else {
                    if ((!fVar2.q() || !z2) && fVar2.d > 0) {
                        spannableStringBuilder.append((CharSequence) "a");
                        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.amui.flexibleview.squire.a(fVar2.d, fVar2.e), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    i = 4;
                }
            } else if (fVar2.q() && z2) {
                i = 4;
            } else {
                String str3 = fVar2.f;
                spannableStringBuilder.append((CharSequence) str3);
                int indexOf4 = spannableStringBuilder.toString().indexOf(str3);
                m(spannableStringBuilder, n, fVar2.i, fVar2.h, indexOf4, indexOf4 + com.xunmeng.pinduoduo.aop_defensor.l.m(str3));
                if (fVar2.j == 1) {
                    spannableStringBuilder.setSpan(new StyleSpan(1), indexOf4, indexOf4 + com.xunmeng.pinduoduo.aop_defensor.l.m(str3), 33);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(0), indexOf4, indexOf4 + com.xunmeng.pinduoduo.aop_defensor.l.m(str3), 33);
                }
            }
            i = 4;
            i2 = 2;
        }
        return spannableStringBuilder;
    }

    @Deprecated
    public static SpannableString f(List<BaseTextItemBean> list, int i) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                BaseTextItemBean baseTextItemBean = (BaseTextItemBean) V.next();
                if (baseTextItemBean != null) {
                    sb.append(baseTextItemBean.getText());
                }
            }
            SpannableString spannableString = new SpannableString(sb.toString());
            int i2 = 0;
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                BaseTextItemBean baseTextItemBean2 = (BaseTextItemBean) V2.next();
                if (baseTextItemBean2 != null && !TextUtils.isEmpty(baseTextItemBean2.getText())) {
                    int m = com.xunmeng.pinduoduo.aop_defensor.l.m(baseTextItemBean2.getText()) + i2;
                    spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(baseTextItemBean2.getFontColor(), i)), i2, m, 33);
                    spannableString.setSpan(new AbsoluteSizeSpan(baseTextItemBean2.getFontSize(), true), i2, m, 33);
                    i2 = m;
                }
            }
            return spannableString;
        }
        return new SpannableString(com.pushsdk.a.d);
    }

    @Deprecated
    public static void h(TextView textView, String str, BaseTextItemBean baseTextItemBean, int i) {
        if (baseTextItemBean == null) {
            return;
        }
        String text = baseTextItemBean.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            text = str + text;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, text);
        textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(baseTextItemBean.getFontColor(), 14691876));
        int fontSize = baseTextItemBean.getFontSize();
        if (fontSize != 0) {
            i = fontSize;
        }
        textView.setTextSize(1, i);
    }

    @Deprecated
    public static View e(final BaseTextItemBean baseTextItemBean, BaseTextItemBean baseTextItemBean2, final Context context, ViewGroup viewGroup, int i, int i2, int i3, boolean z, boolean z2, boolean z3, float f) {
        int i4 = 0;
        TextView textView = (TextView) LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0263, viewGroup, false);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, baseTextItemBean.getText());
        textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(baseTextItemBean.getFontColor(), i3));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        int displayType = baseTextItemBean.getDisplayType();
        if (displayType != 0) {
            if (displayType != 1) {
                if (displayType == 2) {
                    if (baseTextItemBean.getFontSize() > 0) {
                        i = baseTextItemBean.getFontSize();
                    }
                    textView.setTextSize(i);
                    if (baseTextItemBean2 != null && baseTextItemBean2.getDisplayType() == 1) {
                        i4 = com.xunmeng.pinduoduo.favbase.f.a.h;
                    }
                    layoutParams.rightMargin = i4;
                    textView.setBackgroundDrawable(null);
                    if (z) {
                        textView.setOnClickListener(new View.OnClickListener(context, baseTextItemBean) { // from class: com.xunmeng.pinduoduo.favbase.n.l

                            /* renamed from: a  reason: collision with root package name */
                            private final Context f15203a;
                            private final BaseTextItemBean b;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                RouterService.getInstance().go(this.f15203a, this.b.getLink(), null);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f15203a = context;
                                this.b = baseTextItemBean;
                            }
                        });
                    }
                }
            } else {
                textView.setTextSize(baseTextItemBean.getFontSize() > 0 ? baseTextItemBean.getFontSize() : i2);
                GradientDrawable gradientDrawable = (GradientDrawable) context.getResources().getDrawable(R.drawable.pdd_res_0x7f070200);
                if (baseTextItemBean2 != null && baseTextItemBean2.getDisplayType() != 0) {
                    if (baseTextItemBean2.getDisplayType() == 1) {
                        layoutParams.rightMargin = com.xunmeng.pinduoduo.favbase.f.a.h;
                    }
                } else {
                    layoutParams.rightMargin = com.xunmeng.pinduoduo.favbase.f.a.h;
                }
                if (gradientDrawable != null) {
                    gradientDrawable.setStroke(com.xunmeng.pinduoduo.favbase.f.a.c, com.xunmeng.pinduoduo.util.r.b(baseTextItemBean.getFontColor(), context.getResources().getColor(R.color.pdd_res_0x7f060086)));
                    gradientDrawable.setColor(context.getResources().getColor(R.color.pdd_res_0x7f060089));
                    textView.setBackgroundDrawable(gradientDrawable);
                    textView.setPadding(com.xunmeng.pinduoduo.favbase.f.a.g, com.xunmeng.pinduoduo.favbase.f.a.f, com.xunmeng.pinduoduo.favbase.f.a.g, com.xunmeng.pinduoduo.favbase.f.a.f);
                }
                if (a.k() && z3) {
                    o(textView, baseTextItemBean.getText(), f - layoutParams.rightMargin);
                }
            }
        } else {
            textView.setTextSize(baseTextItemBean.getFontSize() > 0 ? baseTextItemBean.getFontSize() : i);
            layoutParams.rightMargin = (baseTextItemBean2 == null || baseTextItemBean2.getDisplayType() != 1) ? 0 : com.xunmeng.pinduoduo.favbase.f.a.j;
            textView.setBackgroundDrawable(null);
            if (z2) {
                textView.setPadding(0, com.xunmeng.pinduoduo.favbase.f.a.f, 0, com.xunmeng.pinduoduo.favbase.f.a.f);
            }
        }
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    @Deprecated
    private static void o(TextView textView, String str, float f) {
        int m;
        TextPaint paint = textView.getPaint();
        float b = com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str);
        float b2 = f - ((com.xunmeng.pinduoduo.favbase.f.a.g * 2) + com.xunmeng.pinduoduo.aop_defensor.h.b(paint, "..."));
        if (b2 < 0.0f || b2 >= b || com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 0 || (m = (int) (b2 / (b / com.xunmeng.pinduoduo.aop_defensor.l.m(str)))) < 1 || m >= com.xunmeng.pinduoduo.aop_defensor.l.m(str) || com.xunmeng.pinduoduo.aop_defensor.h.b(paint, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, 1)) > b2) {
            return;
        }
        for (int i = m + 1; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && com.xunmeng.pinduoduo.aop_defensor.h.b(paint, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i)) <= b2; i++) {
            m++;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, m) + "...");
    }
}
