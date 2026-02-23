package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ai {
    public static void a(List<Moment> list, int i) {
        b(list, i, false);
    }

    public static void b(List<Moment> list, int i, boolean z) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Moment moment = (Moment) V.next();
                if (moment != null && (z || moment.getTrendSourceType() == -1)) {
                    moment.setTrendSourceType(i);
                }
            }
        }
    }

    public static int c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.equals(str, "10104")) {
            return 4;
        }
        if (TextUtils.equals(str, "29446")) {
            return 6;
        }
        if (TextUtils.equals(str, "10190")) {
            return 1;
        }
        if (!TextUtils.equals(str, "112524")) {
            return -1;
        }
        return 12;
    }
}
