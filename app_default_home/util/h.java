package com.xunmeng.pinduoduo.app_default_home.util;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    public static void a(PDDFragment pDDFragment, String str, String str2, String str3, long j) {
        if (pDDFragment != null && pDDFragment.getActivity() != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            new com.xunmeng.pinduoduo.sku_service.helper.a(pDDFragment.getActivity(), str, str2).J(str3).Y(true).U(j).ac().exec(true);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723Q", "0");
        }
    }
}
