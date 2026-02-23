package com.xunmeng.pinduoduo.market_ad_common.util;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Calendar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.market_ad_common.util.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static final class C0734a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f18076a = new a();
    }

    public boolean c() {
        return b(0);
    }

    public boolean d() {
        return e(0);
    }

    public boolean b(int i) {
        if (i == 0 && AppUtils.a(NewBaseApplication.getContext())) {
            return true;
        }
        return DateUtil.isSameDay(p.c(TimeStamp.getRealLocalTime()) - (i * 86400000), new MMKVCompat.a(MMKVModuleSource.CS, "ut").a(MMKVCompat.ProcessMode.multiProcess).f().getLong("app_last_open_time", 0L));
    }

    public boolean e(int i) {
        return DateUtil.isSameDay(p.c(TimeStamp.getRealLocalTime()) - (i * 86400000), new MMKVCompat.a(MMKVModuleSource.CS, "ut").a(MMKVCompat.ProcessMode.multiProcess).f().getLong("app_last_open_time", 0L));
    }

    public boolean f(int i) {
        long c = p.c(TimeStamp.getRealLocalTime());
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(c);
        if (calendar.get(11) >= i) {
            return true;
        }
        return false;
    }

    private a() {
    }

    public static a a() {
        return C0734a.f18076a;
    }
}
