package com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt;

import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.i;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f25404a;
    private final BaseFragment<?> g;
    private View h;
    private ViewGroup i;
    private final b j;

    public static void c(BaseActivity baseActivity) {
        if (f25404a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075BF", "0");
        BarUtils.b(baseActivity, -1556942, 0);
        if (baseActivity.isSuitForDarkMode() && baseActivity.getIsInDarkMode()) {
            baseActivity.setStatusBarDarkMode(false);
        }
        f25404a = true;
    }

    public static void e(BaseActivity baseActivity) {
        if (!f25404a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075BM", "0");
        baseActivity.changeStatusBarColor(-1, true);
        f25404a = false;
    }

    private void l(View view, ViewGroup viewGroup) {
        if (view != null && view.getParent() != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Co", "0");
            d(this.g);
            viewGroup.removeView(this.h);
            b bVar = this.j;
            if (bVar != null) {
                bVar.k();
            }
        }
    }

    private void n(TextView textView, RichTextData richTextData) {
        if (textView != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (richTextData != null) {
                i.a(spannableStringBuilder, textView, richTextData);
            }
            l.O(textView, spannableStringBuilder);
        }
    }

    private void o(TextView textView, float f, float f2, boolean z, boolean z2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (textView != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams()) != null) {
            if (z) {
                f = f2;
            }
            int dip2px = ScreenUtil.dip2px(f);
            if (z2) {
                marginLayoutParams.bottomMargin = dip2px;
            } else {
                marginLayoutParams.topMargin = dip2px;
            }
            textView.setLayoutParams(marginLayoutParams);
        }
    }

    public void f(com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.a aVar) {
        if (this.i != null && this.g.isAdded()) {
            if (aVar != null) {
                if (this.h == null) {
                    View inflate = LayoutInflater.from(this.i.getContext()).inflate(R.layout.pdd_res_0x7f0c0929, this.i, false);
                    this.h = inflate;
                    if (inflate == null) {
                        return;
                    }
                    ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090be5);
                    if (imageView != null) {
                        DynamicImageRegistry.buildGlide(imageView.getContext(), DynamicImageRegistry.DynamicImage.BIND_HEADER_PROMPT_SAFETY_WATERMARK).into(imageView);
                    }
                }
                k(this.h, this.i);
                m(this.h, aVar);
                return;
            }
            l(this.h, this.i);
        }
    }

    public a(BaseFragment<?> baseFragment, View view, b bVar) {
        this.g = baseFragment;
        if (view instanceof ViewGroup) {
            this.i = (ViewGroup) view;
        }
        this.j = bVar;
    }

    public static void b(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof BaseActivity) {
            c((BaseActivity) activity);
        }
    }

    public static void d(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof BaseActivity) {
            e((BaseActivity) activity);
        }
    }

    private void k(View view, ViewGroup viewGroup) {
        if (view.getParent() != null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075BN", "0");
        b(this.g);
        viewGroup.addView(view, 0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).topToTop = 0;
        }
        b bVar = this.j;
        if (bVar != null) {
            bVar.j(R.id.pdd_res_0x7f090457);
        }
    }

    private void m(View view, com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.a aVar) {
        int i;
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091bfa);
        n(textView, aVar.f25405a);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091793);
        n(textView2, aVar.b);
        TextView textView3 = (TextView) view.findViewById(R.id.pdd_res_0x7f091aff);
        n(textView3, aVar.c);
        TextView textView4 = (TextView) view.findViewById(R.id.pdd_res_0x7f091764);
        n(textView4, aVar.d);
        if (textView4 != null) {
            boolean z = !TextUtils.isEmpty(textView4.getText());
            View findViewById = view.findViewById(R.id.pdd_res_0x7f091cb6);
            int i2 = 0;
            if (findViewById != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                l.T(findViewById, i);
            }
            if (!z) {
                i2 = 8;
            }
            textView4.setVisibility(i2);
            o(textView, 35.0f, 14.0f, z, false);
            o(textView2, 1.0f, 0.0f, z, false);
            o(textView3, 14.0f, 11.0f, z, true);
        }
    }
}
