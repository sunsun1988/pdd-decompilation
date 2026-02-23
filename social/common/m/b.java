package com.xunmeng.pinduoduo.social.common.m;

import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static volatile b c;
    private final long d = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.rec_list_id_expire", String.valueOf((long) Consts.UPLOAD_TIME_OUT)), Consts.UPLOAD_TIME_OUT);
    private String e;
    private long f;

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    public String b(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        this.f = f.e("moment_rec_friend_time_key" + com.aimi.android.common.auth.b.g());
        this.e = f.b("moment_rec_friend_key" + com.aimi.android.common.auth.b.g());
        long c2 = p.c(TimeStamp.getRealLocalTime());
        if (c2 - this.f > this.d || z || TextUtils.isEmpty(this.e)) {
            this.f = c2;
            this.e = g();
            f.putLong("moment_rec_friend_time_key" + com.aimi.android.common.auth.b.g(), c2);
            f.putString("moment_rec_friend_key" + com.aimi.android.common.auth.b.g(), this.e);
        }
        return this.e;
    }

    private b() {
    }

    private String g() {
        String uuid = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(uuid)) {
            String replace = uuid.replace("-", com.pushsdk.a.d);
            if (l.m(replace) > 10) {
                return i.b(replace, 0, 10);
            }
            return replace;
        }
        return h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
    }
}
