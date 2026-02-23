package com.xunmeng.pinduoduo.wallet.patternlock;

import android.support.v4.app.Fragment;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    public static void a(Fragment fragment, int i, boolean z, Boolean bool) {
        EventStat.Op op;
        String str;
        if (fragment == null) {
            return;
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(i);
        if (bool != null) {
            if (p.g(bool)) {
                str = "1";
            } else {
                str = "0";
            }
            l.I(pageMap, "result", str);
        }
        if (z) {
            op = EventStat.Op.CLICK;
        } else {
            op = EventStat.Op.IMPR;
        }
        EventTrackSafetyUtils.trackEvent(fragment, EventWrapper.wrap(op), pageMap);
    }

    public static int b(int i, boolean z) {
        boolean z2;
        if ((65536 & i) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = i & 65535;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 4) {
                    return 0;
                }
                if (!z2) {
                    return 4402482;
                }
                return 4402483;
            } else if (!z2) {
                return 4402485;
            } else {
                if (z) {
                    return 4402488;
                }
                return 4402490;
            }
        } else if (!z2) {
            return 4402481;
        } else {
            if (z) {
                return 4402487;
            }
            return 4402484;
        }
    }
}
