package com.xunmeng.pinduoduo.pay_core.widget;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_core.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(Context context, View view, int i, boolean z, final ICommonCallBack iCommonCallBack) {
        int i2;
        float f;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hL\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Boolean.valueOf(z));
        if (!(view instanceof FrameLayout) && !(view instanceof RelativeLayout) && !(view instanceof ConstraintLayout)) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        if (context == null) {
            return;
        }
        if (c.a(i)) {
            i2 = R.string.pay_core_wechat_credit_pay_success;
        } else {
            i2 = R.string.pay_core_pay_success;
        }
        String str = ImString.get(i2);
        if (z) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 10) {
                        if (i == 12 || i == 17) {
                            str = ImString.getString((int) R.string.pay_core_pap_pay_wx_credit_pay) + "\n" + str;
                        }
                    } else {
                        str = ImString.getString((int) R.string.pay_core_pap_pay_ddp) + "\n" + str;
                    }
                } else {
                    str = ImString.getString((int) R.string.pay_core_pap_pay_alipay) + "\n" + str;
                }
            } else {
                str = ImString.getString((int) R.string.pay_core_pap_pay_wechat) + "\n" + str;
            }
        }
        final View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c084c, viewGroup, false);
        l.O((TextView) inflate.findViewById(R.id.tv_content), str);
        viewGroup.addView(inflate);
        l.T(inflate, 0);
        IconSVGView iconSVGView = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0908e5);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) iconSVGView.getLayoutParams();
        if (marginLayoutParams != null) {
            if (z) {
                f = 12.0f;
            } else {
                f = 21.0f;
            }
            marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
            iconSVGView.setLayoutParams(marginLayoutParams);
        }
        ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet).postDelayed("HUDHelper#show", new Runnable(inflate, viewGroup, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.pay_core.widget.b

            /* renamed from: a  reason: collision with root package name */
            private final View f18917a;
            private final ViewGroup b;
            private final ICommonCallBack c;

            @Override // java.lang.Runnable
            public void run() {
                a.b(this.f18917a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18917a = inflate;
                this.b = viewGroup;
                this.c = iCommonCallBack;
            }
        }, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(View view, ViewGroup viewGroup, ICommonCallBack iCommonCallBack) {
        l.T(view, 8);
        viewGroup.removeView(view);
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(0, null);
        }
    }
}
