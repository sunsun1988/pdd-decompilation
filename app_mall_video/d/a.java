package com.xunmeng.pinduoduo.app_mall_video.d;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static Activity a(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }
}
