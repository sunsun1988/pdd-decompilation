package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static int d(Context context) {
        Activity g;
        if (context instanceof Activity) {
            g = (Activity) context;
        } else {
            g = com.xunmeng.pinduoduo.util.a.f().g();
        }
        if (Build.VERSION.SDK_INT >= 17) {
            return ScreenUtil.px2dip(ScreenUtil.getFullScreenWidth(g));
        }
        return ScreenUtil.px2dip(ScreenUtil.getDisplayWidth(g));
    }

    public static void a(ViewGroup viewGroup) {
        int b = b(viewGroup.getContext());
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.width = b;
        viewGroup.setLayoutParams(layoutParams);
    }

    public static int b(Context context) {
        int px2dip;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_new_get_screen_width_6170", true)) {
            px2dip = d(context);
        } else {
            px2dip = ScreenUtil.px2dip(ScreenUtil.getDisplayWidth(context));
            if (Build.VERSION.SDK_INT >= 17) {
                px2dip = ScreenUtil.px2dip(ScreenUtil.getFullScreenWidth(null));
            }
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_enable_super_big_screen_msg_card_bubble_6430", true) && px2dip > 642.0d) {
            px2dip = (px2dip * 3) / 4;
        } else if (px2dip > 428) {
            px2dip = 428;
        }
        return ScreenUtil.dip2px(px2dip - 128);
    }

    public static void c(View view) {
        int e = e(view.getContext());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = e;
        view.setLayoutParams(layoutParams);
    }

    public static int e(Context context) {
        int px2dip;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_new_get_screen_width_6170", true)) {
            px2dip = d(context);
        } else {
            px2dip = ScreenUtil.px2dip(ScreenUtil.getDisplayWidth(context));
            if (Build.VERSION.SDK_INT >= 17) {
                px2dip = ScreenUtil.px2dip(ScreenUtil.getFullScreenWidth(null));
            }
        }
        return ScreenUtil.dip2px(px2dip - 32);
    }
}
