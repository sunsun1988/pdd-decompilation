package com.xunmeng.pinduoduo.app_base_ui.helper;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static int a(Context context, String str, int i) {
        int color = context.getResources().getColor(i);
        try {
            if (!TextUtils.isEmpty(str)) {
                return Color.parseColor(str);
            }
            return color;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return color;
        }
    }
}
