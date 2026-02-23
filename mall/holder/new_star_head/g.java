package com.xunmeng.pinduoduo.mall.holder.new_star_head;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.StarRatingDsrView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.aw;
import com.xunmeng.pinduoduo.util.ak;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    public static com.android.efix.a h;
    protected final LinearLayout j;
    protected final LinearLayout k;
    protected final Context l;
    protected boolean m = false;
    protected MallCombinationInfo.c n;
    protected static final int i = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(177.0f);

    /* renamed from: a  reason: collision with root package name */
    private static final int f17748a = ScreenUtil.dip2px(2.0f);

    private static void c(ViewGroup viewGroup, boolean z) {
        if (com.android.efix.d.c(new Object[]{viewGroup, new Byte(z ? (byte) 1 : (byte) 0)}, null, h, true, 9605).f1422a) {
            return;
        }
        View view = new View(viewGroup.getContext());
        if (z) {
            view.setBackgroundColor(-1);
        } else {
            view.setBackgroundColor(-10987173);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(12.0f));
        marginLayoutParams.leftMargin = ScreenUtil.dip2px(5.5f);
        marginLayoutParams.rightMargin = ScreenUtil.dip2px(5.5f);
        viewGroup.addView(view, marginLayoutParams);
    }

    public void o(MallCombinationInfo.c cVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{cVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, h, false, 9602).f1422a) {
            return;
        }
        int b = b();
        if (cVar != null && cVar.f17543a != null && cVar.f17543a.b != null) {
            List<aw.d> list = cVar.f17543a.b;
            LinearLayout linearLayout = this.j;
            if (linearLayout == null) {
                return;
            }
            linearLayout.removeAllViews();
            linearLayout.setGravity(16);
            if (!TextUtils.isEmpty(cVar.f17543a.f17576a)) {
                FlexibleTextView flexibleTextView = new FlexibleTextView(linearLayout.getContext());
                flexibleTextView.setText(cVar.f17543a.f17576a);
                flexibleTextView.setGravity(16);
                com.xunmeng.pinduoduo.amui.flexibleview.a.b render = flexibleTextView.getRender();
                int i2 = f17748a;
                render.ai(i2);
                flexibleTextView.setPadding(i2, 0, i2, 0);
                flexibleTextView.setIncludeFontPadding(false);
                flexibleTextView.setTextSize(1, 12.0f);
                TextPaint paint = flexibleTextView.getPaint();
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
                if (z) {
                    flexibleTextView.setTextColor(-5419);
                    flexibleTextView.getRender().T(0);
                    flexibleTextView.getRender().ab(-5419);
                } else {
                    flexibleTextView.setTextColor(-5739722);
                    flexibleTextView.getRender().T(-3353);
                    flexibleTextView.getRender().ab(-10583);
                }
                flexibleTextView.getRender().aa(1);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams.rightMargin = ScreenUtil.dip2px(6.0f);
                marginLayoutParams.topMargin = ScreenUtil.dip2px(0.5f);
                b -= (int) (ak.b(flexibleTextView, cVar.f17543a.f17576a) + marginLayoutParams.rightMargin);
                linearLayout.addView(flexibleTextView, marginLayoutParams);
            }
            boolean z2 = true;
            for (int i3 = 0; i3 < l.u(list); i3++) {
                aw.d dVar = (aw.d) l.y(list, i3);
                if (dVar.f17580a == 5) {
                    float c = com.xunmeng.pinduoduo.basekit.commonutil.b.c(dVar.b);
                    if (b <= ScreenUtil.dip2px(76.0f)) {
                        break;
                    }
                    if (0.0f < c && c <= 5.0f) {
                        if (z2) {
                            z2 = false;
                        } else {
                            c(linearLayout, z);
                        }
                        StarRatingDsrView starRatingDsrView = new StarRatingDsrView(this.l, null);
                        starRatingDsrView.a(c);
                        linearLayout.addView(starRatingDsrView);
                        b -= ScreenUtil.dip2px(82.0f);
                    }
                } else {
                    if (!TextUtils.isEmpty(dVar.b)) {
                        TextView textView = new TextView(linearLayout.getContext());
                        textView.setMaxLines(1);
                        textView.setTextSize(1, 13.0f);
                        l.O(textView, dVar.b);
                        if (z) {
                            textView.setTextColor(-3355444);
                        } else {
                            textView.setTextColor(-10987173);
                        }
                        float b2 = ak.b(textView, dVar.b);
                        if (b <= b2) {
                            break;
                        }
                        if (z2) {
                            b -= (int) (b2 + ScreenUtil.dip2px(1.0f));
                            z2 = false;
                        } else {
                            b -= (int) (b2 + ScreenUtil.dip2px(9.0f));
                            c(linearLayout, z);
                        }
                        linearLayout.addView(textView);
                    } else {
                        continue;
                    }
                }
            }
            if (this.j.getChildCount() == 0) {
                this.j.setVisibility(8);
            }
        }
    }

    public void p(MallCombinationInfo mallCombinationInfo, boolean z) {
        if (!com.android.efix.d.c(new Object[]{mallCombinationInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, h, false, 9606).f1422a && mallCombinationInfo != null) {
            MallCombinationInfo.c mallBasicInfo = mallCombinationInfo.getMallBasicInfo();
            this.n = mallBasicInfo;
            if (mallBasicInfo != null && mallBasicInfo.f17543a != null) {
                this.m = true;
                LinearLayout linearLayout = this.j;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                LinearLayout linearLayout2 = this.k;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                o(this.n, z);
            }
        }
    }

    public g(View view) {
        this.j = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ec8);
        this.k = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ec9);
        this.l = view.getContext();
    }

    public int b() {
        return i;
    }
}
