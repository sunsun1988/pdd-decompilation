package com.xunmeng.pinduoduo.app_base_photo_browser;

import android.os.Build;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static boolean a() {
        if (!AbTest.instance().isFlowControl("app_video_ab_allow_video_under_version_5_5210", false) && Build.VERSION.SDK_INT < 21) {
            return false;
        }
        return true;
    }
}
