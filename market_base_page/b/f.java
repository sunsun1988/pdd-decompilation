package com.xunmeng.pinduoduo.market_base_page.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.helper.MonikaHelper;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    public static boolean a() {
        if (!TextUtils.equals(MonikaHelper.getExpValue("ab_lfs_enable_forbid_restore_red_packet_receive_page_6060", "false").get(), "true") && !com.aimi.android.common.build.a.f883a) {
            return false;
        }
        return true;
    }
}
