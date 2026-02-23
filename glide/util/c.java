package com.xunmeng.pinduoduo.glide.util;

import com.xunmeng.pinduoduo.glide.config.model.GlideOptimizeParams;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static final int b = GlideOptimizeParams.getInstance().getDefaultImageQuality();

    public static int a(int i, boolean z) {
        if (i >= 1 && i <= 100) {
            if (z && i >= 80) {
                return 70;
            }
            if (i < 80 && i >= 70) {
                return 70;
            }
            if (i < 70 && i >= 60) {
                return 60;
            }
            if (i < 60) {
                return 50;
            }
            if (i < 90) {
                return 80;
            }
            if (i >= 100) {
                return 100;
            }
            return 90;
        }
        return b;
    }
}
