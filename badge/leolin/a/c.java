package com.xunmeng.pinduoduo.badge.leolin.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.badge.leolin.ShortcutBadgeException;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.xunmeng.pinduoduo.badge.leolin.a {
    public static com.android.efix.a c;
    public static volatile int d;
    public static volatile int e;
    public static PddHandler f;
    public static PddHandler g;
    public static Runnable h;
    public static Runnable i;

    private void l(Context context, int i2, Bundle bundle) throws ShortcutBadgeException {
        if (com.android.efix.d.c(new Object[]{context, new Integer(i2), bundle}, this, c, false, 4693).f1422a) {
            return;
        }
        try {
            com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.badge.leolin.impl.HuaweiHomeBadger").call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
        } catch (Throwable th) {
            throw new ShortcutBadgeException(3, "Write shortcut number[" + i2 + "] FAILED! Use change_badge method", th);
        }
    }

    private void m(final Context context, final int i2) throws ShortcutBadgeException {
        if (com.android.efix.d.c(new Object[]{context, new Integer(i2)}, this, c, false, 4695).f1422a) {
            return;
        }
        if (AbTest.instance().isFlowControl("ab_record_hw_badge_5450", true)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "HuaweiHomeBadger#applyBadgeNative", new Runnable(i2, context) { // from class: com.xunmeng.pinduoduo.badge.leolin.a.d

                /* renamed from: a  reason: collision with root package name */
                private final int f8661a;
                private final Context b;

                @Override // java.lang.Runnable
                public void run() {
                    c.k(this.f8661a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8661a = i2;
                    this.b = context;
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i2);
        bundle.putStringArrayList("app_shortcut_custom_id", null);
        bundle.putString("app_shortcut_class_name", l.F(context) + ".ui.activity.MainFrameActivity");
        try {
            com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.badge.leolin.impl.HuaweiHomeBadger").call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
        } catch (Throwable th) {
            throw new ShortcutBadgeException(4, "Write shortcut number[" + i2 + "] FAILED! Use setAppBadgeCount method", th);
        }
    }

    @Override // com.xunmeng.pinduoduo.badge.leolin.a
    public void a(final Context context, ComponentName componentName, final int i2) throws ShortcutBadgeException {
        if (com.android.efix.d.c(new Object[]{context, componentName, new Integer(i2)}, this, c, false, 4691).f1422a) {
            return;
        }
        n(i2);
        Bundle bundle = new Bundle();
        bundle.putString("package", l.F(context));
        bundle.putString("class", componentName.getClassName());
        bundle.putInt("badgenumber", i2);
        if (AbTest.instance().isFlowControl("ab_hw_badge_async_5110", true)) {
            m(context, i2);
        } else {
            l(context, i2, bundle);
        }
        if (AbTest.instance().isFlowControl("ab_hw_badge_update_6200", false)) {
            j(0);
            if (l.R("true", AbTest.instance().getExpValue("ab_hw_badge_fix_anr_6790", "false"))) {
                try {
                    if (g == null) {
                        g = HandlerBuilder.generateShare(ThreadBiz.CS).build();
                    }
                    Runnable runnable = i;
                    if (runnable != null) {
                        g.removeCallbacks(runnable);
                    }
                    Runnable runnable2 = new Runnable() { // from class: com.xunmeng.pinduoduo.badge.leolin.a.c.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!com.xunmeng.pinduoduo.badge.leolin.b.c.a(context, i2)) {
                                boolean b = com.xunmeng.pinduoduo.badge.leolin.b.c.b(context, i2, c.e + 1);
                                c.j(c.e + 1);
                                if (!b) {
                                    c.g.postDelayed("HuaweiHomeBadger#executeBadge", c.i, 1500L);
                                    return;
                                }
                            }
                            c.i = null;
                        }
                    };
                    i = runnable2;
                    g.postDelayed("HuaweiHomeBadger#executeBadge", runnable2, 1500L);
                    return;
                } catch (Throwable th) {
                    Logger.e("Pdd.HuaweiHomeBadger", "executeBadge error ", th);
                    return;
                }
            }
            if (f == null) {
                f = ThreadPool.getInstance().getMainHandler(ThreadBiz.CS);
            }
            Runnable runnable3 = h;
            if (runnable3 != null) {
                f.removeCallbacks(runnable3);
            }
            Runnable runnable4 = new Runnable() { // from class: com.xunmeng.pinduoduo.badge.leolin.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!com.xunmeng.pinduoduo.badge.leolin.b.c.a(context, i2)) {
                        boolean b = com.xunmeng.pinduoduo.badge.leolin.b.c.b(context, i2, c.e + 1);
                        c.j(c.e + 1);
                        if (!b) {
                            c.f.postDelayed("HuaweiHomeBadger#executeBadge", c.h, 1500L);
                            return;
                        }
                    }
                    c.h = null;
                }
            };
            h = runnable4;
            f.postDelayed("HuaweiHomeBadger#executeBadge", runnable4, 1500L);
        }
    }

    @Override // com.xunmeng.pinduoduo.badge.leolin.a
    public List<String> b() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 4698);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        return Arrays.asList("com.huawei.android.launcher");
    }

    public static synchronized void j(int i2) {
        synchronized (c.class) {
            e = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(int i2, Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072FT", "0");
        com.xunmeng.pinduoduo.ag.a.d("device_compat_hw_badge", true, "CS").putInt("badge", i2);
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FU", "0");
            Intent intent = new Intent("action_hw_badge_changed");
            intent.setPackage(context.getPackageName());
            com.xunmeng.pinduoduo.sa.aop.a.a(context, intent, "com.xunmeng.pinduoduo.badge.leolin.impl.HuaweiHomeBadger#lambda$applyBadgeNative$0$HuaweiHomeBadger");
        } catch (Exception unused) {
        }
    }

    private static synchronized void n(int i2) {
        synchronized (c.class) {
            d = i2;
        }
    }
}
