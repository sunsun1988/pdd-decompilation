package com.xunmeng.pinduoduo.arch.config.internal.ab;

import android.app.Application;
import android.os.Looper;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apt.ab.BackupAbMap;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.util.d;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.arch.foundation.a.c<String, e<Boolean>> {

    /* renamed from: a  reason: collision with root package name */
    public static e<Boolean> f8175a;
    public static Set<String> b = new HashSet();
    public static Set<String> c = new HashSet();
    private final AtomicInteger j = new AtomicInteger(0);
    private e<Map<String, Boolean>> h = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<Map<String, Boolean>>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.ab.c.1
        @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
        /* renamed from: b */
        public Map<String, Boolean> get() {
            Map<String, Boolean> abMap;
            c.f8175a = new e<Boolean>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.ab.c.1.1
                @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                /* renamed from: b */
                public Boolean get() {
                    return true;
                }
            };
            long currentTimeMillis = System.currentTimeMillis();
            try {
                boolean c2 = com.xunmeng.pinduoduo.arch.foundation.c.c().h().c();
                if (!c2) {
                    abMap = BackupAbMap.getTestAbMap();
                } else {
                    abMap = BackupAbMap.getAbMap();
                }
                if (!abMap.isEmpty()) {
                    if (!c2) {
                        c.b = BackupAbMap.getTestUidAbKeys();
                        c.c = BackupAbMap.getMallIdAbKeys();
                    } else {
                        c.b = BackupAbMap.getUidAbKeys();
                        c.c = BackupAbMap.getTestMallIdAbKeys();
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    Logger.logI("PinRC.BackupABFunction", "backup ab get from map: " + currentTimeMillis2 + " size: " + abMap.size() + " uidTypeSet size: " + c.b.size(), "0");
                    d.c("ab-buildin-new", currentTimeMillis2);
                    return abMap;
                }
            } catch (Throwable th) {
                Logger.e("PinRC.BackupABFunction", "BackupABFunction supplier exception ", th);
                int i = ErrorCode.BackupParseError.code;
                i.c(i, "BackupABFunction parse failed " + l.r(th));
            }
            return Collections.emptyMap();
        }
    });
    private e<Long> i = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<Long>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.ab.c.2
        @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
        /* renamed from: b */
        public Long get() {
            long onlineVersion;
            long currentTimeMillis = System.currentTimeMillis();
            if (!com.xunmeng.pinduoduo.arch.foundation.c.c().h().c()) {
                onlineVersion = BackupAbMap.getTestVersion();
            } else {
                onlineVersion = BackupAbMap.getOnlineVersion();
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            Logger.logI("PinRC.BackupABFunction", "BackupABVer cost time: " + currentTimeMillis2, "0");
            d.c("ab-ver-parse", currentTimeMillis2);
            return Long.valueOf(onlineVersion);
        }
    });

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    /* renamed from: e */
    public e<Boolean> apply(String str) {
        if (this.j.getAndIncrement() <= 10) {
            Object[] objArr = new Object[2];
            boolean z = false;
            objArr[0] = str;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                z = true;
            }
            objArr[1] = Boolean.valueOf(z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mT\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        }
        Boolean bool = (Boolean) l.h(this.h.get(), str);
        if ((b.contains(str) && TextUtils.isEmpty(m.d().h())) || bool == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.a.c(bool);
    }

    public Map<String, Boolean> f() {
        return this.h.get();
    }

    public c(Application application) {
    }

    public e<Long> d() {
        return this.i;
    }

    public Set<String> g() {
        return b;
    }
}
