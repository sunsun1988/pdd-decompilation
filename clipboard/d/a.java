package com.xunmeng.pinduoduo.clipboard.d;

import android.app.PddActivityThread;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import android.os.Looper;
import com.aimi.android.common.g.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.clipboard.e;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.sensitive_api.f;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements b {
    private ClipboardManager f;

    @Override // com.xunmeng.pinduoduo.clipboard.d.b
    public boolean e(ClipData clipData) {
        ClipboardManager g;
        if (clipData != null && (g = g()) != null) {
            try {
                f.f(g, clipData, "com.xunmeng.pinduoduo.clipboard.service.DefaultPddClipboardService");
                return true;
            } catch (Exception e) {
                Logger.e("DefaultPddCMService", "failed to call setPrimaryCM", e);
            }
        }
        return false;
    }

    private void i() {
        if (Build.VERSION.SDK_INT > 27 || Looper.myLooper() != null) {
            return;
        }
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            boolean isAccessible = declaredField.isAccessible();
            if (!isAccessible) {
                declaredField.setAccessible(true);
            }
            Logger.logI("DefaultPddCMService", "set sThreadLocal " + Thread.currentThread().getName(), "0");
            ThreadLocal threadLocal = (ThreadLocal) declaredField.get(null);
            if (threadLocal != null) {
                threadLocal.set(ThreadPool.getInstance().getWorkerHandler(ThreadBiz.SA).getLooper());
            }
            declaredField.setAccessible(isAccessible);
        } catch (Exception e) {
            Logger.e("DefaultPddCMService", "failed to set looper", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.clipboard.d.b
    public void c(ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener) {
        ClipboardManager g;
        if (onPrimaryClipChangedListener != null && (g = g()) != null) {
            try {
                f.i(g, onPrimaryClipChangedListener, "com.xunmeng.pinduoduo.clipboard.service.DefaultPddClipboardService");
            } catch (Exception e) {
                Logger.logE("DefaultPddCMService", "failed to call addPrimaryCMChangedListener" + e, "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.clipboard.d.b
    public void d() {
        if (Build.VERSION.SDK_INT < 28) {
            e(ClipData.newPlainText(com.pushsdk.a.d, com.pushsdk.a.d));
        } else {
            e(ClipData.newPlainText(com.pushsdk.a.d, com.pushsdk.a.d));
        }
    }

    public a() {
        h();
    }

    private void h() {
        i();
        this.f = (ClipboardManager) PddActivityThread.getApplication().getSystemService("clipboard");
    }

    @Override // com.xunmeng.pinduoduo.clipboard.d.b
    public boolean a() {
        if (c.f().g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735W", "0");
            return false;
        }
        ClipboardManager g = g();
        if (g != null) {
            try {
                return f.h(g, "com.xunmeng.pinduoduo.clipboard.service.DefaultPddClipboardService");
            } catch (Exception e) {
                Logger.logE("DefaultPddCMService", "failed to call hasPrimaryCM" + e, "0");
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.d.b
    public ClipData b() {
        if (!e.a().a("read_clipboard", "sdk") && h.g(i.b("ab_read_clpbd_intercept_by_user_6620", "true"))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735X", "0");
            return null;
        } else if (c.f().g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735Y", "0");
            return null;
        } else if (h.g(i.b("ab_disable_clpbd_6740", "false"))) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000736y", "0");
            return null;
        } else {
            ClipboardManager g = g();
            if (g != null) {
                try {
                    return f.a(g, "com.xunmeng.pinduoduo.clipboard.service.DefaultPddClipboardService");
                } catch (Exception e) {
                    Logger.logE("DefaultPddCMService", "failed to call getPrimaryCM" + e, "0");
                }
            }
            return null;
        }
    }

    private ClipboardManager g() {
        return this.f;
    }
}
