package com.xunmeng.pinduoduo.adapter_sdk.utils;

import android.content.Context;
import com.aimi.android.common.util.n;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotProcessUtils {
    public static int getPid(Context context, String str) {
        return n.h(context, str);
    }

    public static boolean is64Process() {
        return n.j();
    }

    public static boolean isProcessAlive(Context context, String str) {
        return n.d(context, str);
    }
}
