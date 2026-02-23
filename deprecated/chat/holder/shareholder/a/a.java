package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a;

import android.os.Build;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static int a(TViewHolder.Direction direction) {
        if (direction == TViewHolder.Direction.RIGHT) {
            return 1;
        }
        if (direction == TViewHolder.Direction.MIDDLE) {
            return 2;
        }
        return 0;
    }

    public static boolean b() {
        boolean z;
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_open_off_screen_buffer_6000", true);
        m.b i = m.b.i(f.g(com.xunmeng.pinduoduo.apollo.a.l().y("chat.close_accelerate_config", f.e(Arrays.asList("MI 6", "PCHM30", "V1945A"))), String.class));
        String str = Build.MODEL;
        str.getClass();
        if (l.u(i.o(b.a(str)).k()) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (s && (z || c())) {
            return true;
        }
        return false;
    }

    private static boolean c() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_screen_buffer_android9_6060", true) && Build.VERSION.SDK_INT == 28) {
            return true;
        }
        return false;
    }
}
