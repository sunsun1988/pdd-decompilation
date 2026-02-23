package com.xunmeng.pinduoduo.wallet.common.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    public static void a(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        new ActivityToastUtil.a().a(activity).c(VideoResolutionLevel.DEFAULT_MAX_SOFT_ENCODE_KBPS).d(17).b(ImString.get(i)).e(l.b).f();
    }

    public static Toast b(Context context, int i) {
        if (context == null) {
            return null;
        }
        return c(context, ImString.get(i));
    }

    public static Toast e(View view) {
        Toast toast = new Toast(NewBaseApplication.getContext());
        toast.setView(view);
        if (Build.VERSION.SDK_INT == 25) {
            com.xunmeng.pinduoduo.app_toast.utils.d.a(toast);
        }
        toast.setDuration(0);
        toast.setGravity(17, 0, 0);
        toast.show();
        return toast;
    }

    private static View g(Context context, String str) {
        LayoutInflater layoutInflater = (LayoutInflater) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "layout_inflater");
        if (layoutInflater == null) {
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0915, (ViewGroup) null);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f09195e), str);
        return inflate;
    }

    private static View h(Context context, String str) {
        LayoutInflater layoutInflater = (LayoutInflater) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "layout_inflater");
        if (layoutInflater == null) {
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0938, (ViewGroup) null);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f09195e), str);
        return inflate;
    }

    public static Toast c(Context context, String str) {
        return e(g(context, str));
    }

    public static Toast d(Context context, String str) {
        return e(h(context, str));
    }
}
