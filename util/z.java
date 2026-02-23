package com.xunmeng.pinduoduo.util;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class z {
    public static boolean a(Context context) {
        String str;
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            if (identifier > 0) {
                str = ImString.getStringForAop(resources, identifier);
            } else {
                str = null;
            }
            if (str != null) {
                return !TextUtils.isEmpty(str);
            }
            return false;
        } catch (Exception e) {
            Logger.e("CutOutUtil", e);
            return false;
        }
    }
}
