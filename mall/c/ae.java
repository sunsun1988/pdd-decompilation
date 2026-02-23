package com.xunmeng.pinduoduo.mall.c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.airbnb.lottie.LottieAnimationView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ae {
    public static void h(TextView textView, int i, int i2) {
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{16842919}, new int[0]}, new int[]{i2, i}));
    }

    public static void a(List<MallGoods> list) {
        MallGoods mallGoods;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)) != null; i++) {
                int i2 = i % 2 == 0 ? i + 1 : i - 1;
                boolean z = true;
                if (i2 > com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
                    mallGoods.nextHasPromotion = false;
                } else {
                    MallGoods mallGoods2 = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                    if (mallGoods2 != null) {
                        if (mallGoods2.isUsePromotion != 1) {
                            z = false;
                        }
                        mallGoods.nextHasPromotion = z;
                    }
                }
            }
        }
    }

    public static SpannableStringBuilder c(String str, float f, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f)), 0, 1, 17);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f2)), 1, 2, 17);
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f3)), 2, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder d(String str, float f, float f2, float f3, float f4) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "券后");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f)), 0, 2, 17);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f3)), 2, 3, 17);
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f2)), 3, 4, 17);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f3)), 4, 5, 17);
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(f4)), 5, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static int e(Context context, int i) {
        if (context != null) {
            return context.getResources().getDimensionPixelSize(i);
        }
        return 0;
    }

    public static GradientDrawable i(GradientDrawable gradientDrawable, String str) {
        if (gradientDrawable == null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(com.xunmeng.pinduoduo.x.a.c(str, -7829368));
            return gradientDrawable2;
        }
        return gradientDrawable;
    }

    public static Drawable j(Context context, GradientDrawable gradientDrawable, GradientDrawable gradientDrawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (context == null) {
            return stateListDrawable;
        }
        stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
        stateListDrawable.addState(new int[]{16842919}, gradientDrawable2);
        return stateListDrawable;
    }

    public static void k(final LottieAnimationView lottieAnimationView, final IconSVGView iconSVGView) {
        iconSVGView.setVisibility(8);
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.mall.c.ae.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                IconSVGView.this.setVisibility(0);
                lottieAnimationView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                IconSVGView.this.setVisibility(0);
                lottieAnimationView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }
        });
        lottieAnimationView.playAnimation();
    }

    public static SpannableStringBuilder o(List<ai.a> list) {
        String str;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i = 0;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ai.a aVar = (ai.a) V.next();
                String j = aVar.j();
                if (200 == aVar.n()) {
                    i++;
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                if (!TextUtils.isEmpty(j)) {
                    spannableStringBuilder.append((CharSequence) j);
                    if (aVar.l() != null) {
                        str = aVar.l();
                    } else {
                        str = "#58595b";
                    }
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ac.b(str)), i, com.xunmeng.pinduoduo.aop_defensor.l.m(j) + i, 17);
                    i += com.xunmeng.pinduoduo.aop_defensor.l.m(j);
                }
            }
            return spannableStringBuilder;
        }
        return null;
    }

    public static BaseFragment p(Context context) {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        int u;
        if ((context instanceof com.xunmeng.pinduoduo.interfaces.k) && (context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && (u = com.xunmeng.pinduoduo.aop_defensor.l.u((fragments = supportFragmentManager.getFragments()))) > 0) {
            int i = u - 1;
            if (((Fragment) com.xunmeng.pinduoduo.aop_defensor.l.y(fragments, i)) instanceof BaseFragment) {
                return (BaseFragment) com.xunmeng.pinduoduo.aop_defensor.l.y(fragments, i);
            }
            return null;
        }
        return null;
    }

    public static String b(MallGoods mallGoods) {
        long customerPrice;
        if (mallGoods.getPriceType() == 1 && !TextUtils.isEmpty(mallGoods.getPriceInfo())) {
            return mallGoods.getPriceInfo();
        }
        if (mallGoods.getPriceType() == 2 && !TextUtils.isEmpty(mallGoods.getPriceInfo())) {
            return mallGoods.getPriceInfo();
        }
        if (mallGoods.isUsePromotion == 1) {
            customerPrice = mallGoods.promotionPrice;
        } else {
            customerPrice = mallGoods.getGroup().getCustomerPrice();
        }
        return SourceReFormat.regularFormatPrice(customerPrice);
    }

    public static String f(int i) {
        if (i == 0) {
            return ImString.get(R.string.app_mall_comment_like_tip);
        }
        if (i > 0 && i < 10000) {
            return String.valueOf(i);
        }
        if (i >= 10000 && i <= 100000) {
            if (i % 10000 == 0) {
                return ImString.format(R.string.app_mall_ten_thousand, String.valueOf(i / 10000));
            }
            double d = i;
            Double.isNaN(d);
            DecimalFormat decimalFormat = new DecimalFormat(ImString.format(R.string.app_mall_ten_thousand, "0.0"));
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
            return decimalFormat.format(d / 10000.0d);
        } else if (i > 100000) {
            return ImString.get(R.string.app_mall_comment_like_max_tip);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073U2\u0005\u0007%d", "0", Integer.valueOf(i));
            return ImString.get(R.string.app_mall_comment_like_tip);
        }
    }

    public static String g(int i) {
        if (i == 0) {
            return ImString.get(R.string.app_mall_comment_review);
        }
        if (i > 0 && i < 10000) {
            return String.valueOf(i);
        }
        if (i >= 10000 && i <= 100000) {
            if (i % 10000 == 0) {
                return ImString.format(R.string.app_mall_ten_thousand, String.valueOf(i / 10000));
            }
            double d = i;
            Double.isNaN(d);
            DecimalFormat decimalFormat = new DecimalFormat(ImString.format(R.string.app_mall_ten_thousand, "0.0"));
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
            return decimalFormat.format(d / 10000.0d);
        } else if (i > 100000) {
            return ImString.get(R.string.app_mall_comment_like_max_tip);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073U2\u0005\u0007%d", "0", Integer.valueOf(i));
            return ImString.get(R.string.app_mall_comment_review);
        }
    }

    public static void l(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (i > 0) {
            layoutParams.width = i;
        }
        if (i2 > 0) {
            layoutParams.height = i2;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void m(TextView textView, String str) {
        com.xunmeng.pinduoduo.rich.g.a(str).c().q(textView);
    }

    public static String n(TextView textView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ux", "0");
            return com.pushsdk.a.d;
        }
        if (((int) textView.getPaint().measureText(str)) >= i) {
            str = s(textView, str, i);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        return str;
    }

    public static EventTrackSafetyUtils.Builder q(Context context) {
        if (s.ao()) {
            BaseFragment p = p(context);
            if (p != null) {
                return NewEventTrackerUtils.with(p);
            }
            return NewEventTrackerUtils.with(context);
        }
        return NewEventTrackerUtils.with(context);
    }

    public static String r() {
        String uuid = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(uuid)) {
            String replace = uuid.replace("-", com.pushsdk.a.d);
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(replace) > 10) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(replace, 0, 10);
            }
            return replace;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
    }

    private static String s(TextView textView, String str, int i) {
        while (true) {
            TextPaint paint = textView.getPaint();
            if (((int) paint.measureText(str + "...")) >= i) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1);
            } else {
                return str + "...";
            }
        }
    }
}
