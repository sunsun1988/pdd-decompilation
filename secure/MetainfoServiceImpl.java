package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MetainfoServiceImpl implements IMetaInfoInterface {
    private long sLastRequestSuccessTime = 0;

    @Override // com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface
    public void requestMetaInfo(Context context, boolean z, int i) {
        u.c(z, i, null);
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface
    public void requestsExtraInfo(int i) {
        requestsExtraInfo(i, 0);
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface
    public void requestsExtraInfo(int i, int i2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Mq\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        if (i == 1) {
            u.a().e(NewBaseApplication.getContext(), i2);
        } else if (i == 5) {
            ThreadPool.getInstance().ioTask(ThreadBiz.SECURE, "MtSvIl#d5", b.f20531a);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Mr", "0");
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface
    public void requestsExtraInfo(final int i, final Map<String, String> map) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ms\u0005\u0007%s", "0", Integer.valueOf(i));
        ThreadPool.getInstance().ioTask(ThreadBiz.SECURE, "MtSvIl#rqEx", new Runnable(i, map) { // from class: com.xunmeng.pinduoduo.secure.c

            /* renamed from: a  reason: collision with root package name */
            private final int f20542a;
            private final Map b;

            @Override // java.lang.Runnable
            public void run() {
                ak.d(com.pushsdk.a.d + this.f20542a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20542a = i;
                this.b = map;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface
    public void forcePddid() {
        int b = u.a().b();
        boolean z = true;
        if (b != 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Mb\u0005\u0007%s", "0", Integer.valueOf(b));
            return;
        }
        long b2 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(com.xunmeng.pinduoduo.apollo.a.l().y("base.meta_force_interval", "60000"));
        if (b2 < 1) {
            b2 = 60000;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.sLastRequestSuccessTime;
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(elapsedRealtime);
        objArr[1] = Long.valueOf(b2);
        if (elapsedRealtime <= b2) {
            z = false;
        }
        objArr[2] = Boolean.valueOf(z);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Mp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        if (elapsedRealtime > b2) {
            this.sLastRequestSuccessTime = SystemClock.elapsedRealtime();
            u.c(false, 6, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface
    public void requestMetaInfoNonSkip(int i) {
        u.d(i);
    }

    @Override // com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface
    public boolean isPrivacySkipPddidOpen() {
        return true;
    }
}
