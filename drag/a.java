package com.xunmeng.pinduoduo.drag;

import android.content.Context;
import com.aimi.android.common.interfaces.f;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static boolean a(Context context) {
        if (context instanceof f) {
            return ((f) context).isSplitScreenActivity();
        }
        return false;
    }
}
