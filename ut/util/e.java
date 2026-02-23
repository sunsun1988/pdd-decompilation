package com.xunmeng.pinduoduo.ut.util;

import android.app.PddActivityThread;
import android.net.Uri;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private static AtomicBoolean d;
    private Uri c;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final e f25185a = new e();
    }

    private boolean e() {
        if (DateUtil.differentDaysByMillisecond(System.currentTimeMillis(), MMKVCompat.m(MMKVModuleSource.CS, "ut", true).getLong("ut_oppo_record_cool_down", 0L)) > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
        if (android.os.Build.VERSION.SDK_INT >= 24) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012a, code lost:
        if (android.os.Build.VERSION.SDK_INT >= 24) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012c, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0130, code lost:
        r2.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ut.util.e.b():void");
    }

    private e() {
        this.c = r.a("content://com.oplus.sceneservice.thirdpartyprovider");
        d = new AtomicBoolean(false);
    }

    private void f(int i) {
        ITracker.error().e(30303).d(620001).f(String.valueOf(i)).c(PddActivityThread.getApplication()).l();
    }

    public static e a() {
        return a.f25185a;
    }

    private void g() {
    }
}
