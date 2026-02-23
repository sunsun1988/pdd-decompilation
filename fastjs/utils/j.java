package com.xunmeng.pinduoduo.fastjs.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    public static boolean a() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("isOpenMeco: ");
        if (FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.MECO) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.logI("WebViewChooseUtil", sb.toString(), "0");
        if (FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.MECO) {
            return true;
        }
        return false;
    }
}
