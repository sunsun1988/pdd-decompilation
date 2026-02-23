package com.xunmeng.pinduoduo.wallet.common.accountbiz.c;

import com.xunmeng.core.log.Logger;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class a {
    public static int a(int i) {
        Logger.logI("DDPay.ConstantsHelper", "[transformShowBizType] source: " + i, "0");
        if (i == 0) {
            return 3;
        }
        if (i == 2 || i == 3) {
            return 2;
        }
        int i2 = 4;
        if (i != 4) {
            i2 = 5;
            if (i != 5) {
                return -1;
            }
        }
        return i2;
    }
}
