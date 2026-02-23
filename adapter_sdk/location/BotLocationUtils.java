package com.xunmeng.pinduoduo.adapter_sdk.location;

import android.content.Context;
import com.xunmeng.pinduoduo.address.lbs.d;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotLocationUtils {
    public static final int NORMAL_PERMISSION = 0;
    public static final int NO_PERMISSION = -1;
    public static final int PERMISSION_UNKNOWN = -3;
    public static final int SERVICE_UNAVAILABLE = -2;

    public static IBotLocationService getLocationService() {
        return new a();
    }

    public static int canGetLocation(Context context, String str) {
        return d.c(context, str);
    }
}
