package com.xunmeng.pinduoduo.appstartup.components.startupcomplete;

import android.os.Looper;
import android.os.SystemClock;
import com.xunmeng.pinduoduo.threadpool.PddHandler;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    public static final long[] c = {1024, 1024, 1024, 512, 512, 256, 256, 128, 128, 64, 64, 32, 32, 16, 16, 16, 16};

    /* renamed from: a  reason: collision with root package name */
    public final PddHandler f8121a;
    private boolean f = false;
    public boolean b = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void a(boolean z);
    }

    public void e(final int i, final a aVar) {
        if (this.b) {
            com.xunmeng.pinduoduo.appstartup.components.a.b("StartupComponent.User.Idle", "already callback by timeout, stop looping.", new Object[0]);
        } else if (i >= c.length) {
            com.xunmeng.pinduoduo.appstartup.components.a.b("StartupComponent.User.Idle", "stop observing UserIdle, callback for UserIdle.", new Object[0]);
            aVar.a(false);
            this.b = true;
        } else {
            com.xunmeng.pinduoduo.appstartup.components.a.b("StartupComponent.User.Idle", "checking main thread message delay... ", new Object[0]);
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f8121a.post("UserIdleInternal#observeUserIdleLoop", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.j.2
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    final long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    Object[] objArr = new Object[5];
                    objArr[0] = Long.valueOf(elapsedRealtime2 - elapsedRealtime);
                    if (elapsedRealtime2 - elapsedRealtime > 16) {
                        str = "Restart";
                    } else {
                        str = "OK";
                    }
                    objArr[1] = str;
                    objArr[2] = Long.valueOf(j.c[i]);
                    objArr[3] = Integer.valueOf(i);
                    objArr[4] = Integer.valueOf(j.c.length - 1);
                    com.xunmeng.pinduoduo.appstartup.components.a.b("StartupComponent.User.Idle", "current main thread message delay: %sms(%s), continue checking after %sms(%s/%s)...", objArr);
                    j.this.f8121a.postDelayed("UserIdleInternal#observeUserIdleLoop", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.j.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int i2;
                            j jVar = j.this;
                            if (elapsedRealtime2 - elapsedRealtime > 16) {
                                i2 = 0;
                            } else {
                                i2 = i + 1;
                            }
                            jVar.e(i2, aVar);
                        }
                    }, j.c[i]);
                }
            });
        }
    }

    public j(PddHandler pddHandler) {
        this.f8121a = pddHandler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(long j, final a aVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f) {
                return false;
            }
            this.f = true;
            com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.User.Idle", "start observing UserIdle, timeout(%s)...", Long.valueOf(j));
            this.f8121a.postDelayed("UserIdleInternal#observeUserIdle", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.j.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!j.this.b) {
                        com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.User.Idle", "stop observing UserIdle, callback for timeout.", new Object[0]);
                        aVar.a(true);
                        j.this.b = true;
                        return;
                    }
                    com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.User.Idle", "already callback by UserIdle, ignore.", new Object[0]);
                }
            }, j);
            e(0, aVar);
            return true;
        }
        throw new IllegalStateException("UserIdleInternal observeUserIdle must run in main thread.");
    }
}
