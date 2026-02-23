package com.xunmeng.pinduoduo.router.i;

import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final String f20026a;
    private final int b;
    private final boolean c;
    private final boolean d;

    private void e() {
        IllegalStateException illegalStateException;
        StringBuilder sb = new StringBuilder("PddSensitive.privacyPassed() is false (total: ");
        sb.append(this.b);
        sb.append(" act:");
        sb.append(this.f20026a);
        String a2 = com.xunmeng.pinduoduo.app_storage_base.d.a(NewBaseApplication.getContext(), PddActivityThread.currentPackageName());
        sb.append(" storagePermissionStatus:");
        sb.append(a2);
        sb.append(")");
        String sb2 = sb.toString();
        if (this.c) {
            illegalStateException = new IllegalStateException(sb2, new RuntimeException("HasUid MarkPrivacyPassed ok"));
        } else if (this.d) {
            illegalStateException = new IllegalStateException(sb2, new RuntimeException("HasPddId MarkPrivacyPassed ok"));
        } else {
            illegalStateException = new IllegalStateException(sb2, new RuntimeException("MarkPrivacyPassed ok"));
        }
        Logger.e("Router.TrackPrivacy", illegalStateException);
        com.xunmeng.pinduoduo.apm.crash.core.a.l().B(illegalStateException);
    }

    public d(String str, int i, boolean z, boolean z2) {
        this.f20026a = str;
        this.b = i;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        e();
    }
}
