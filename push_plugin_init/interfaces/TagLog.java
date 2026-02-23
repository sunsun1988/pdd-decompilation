package com.xunmeng.pinduoduo.push_plugin_init.interfaces;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.bridge.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TagLog {
    private final String mTag;

    public static TagLog getPushCommonLog(String str) {
        return new TagLog(CommonConst.getTag(str));
    }

    public void d(String str) {
        Logger.logD(this.mTag, str, "0");
    }

    public void d(String str, Throwable th) {
        Logger.d(this.mTag, str, th);
    }

    public void d(String str, Object... objArr) {
        Logger.logD(this.mTag, str, "0", objArr);
    }

    public void d(Throwable th) {
        Logger.d(this.mTag, th);
    }

    public void e(String str) {
        Logger.logE(this.mTag, str, "0");
    }

    public void e(String str, Throwable th) {
        Logger.e(this.mTag, str, th);
    }

    public void e(String str, Object... objArr) {
        Logger.logE(this.mTag, str, "0", objArr);
    }

    public void e(Throwable th) {
        Logger.e(this.mTag, th);
    }

    public void i(String str, Throwable th) {
        Logger.i(this.mTag, str, th);
    }

    public void i(String str, Object... objArr) {
        Logger.logI(this.mTag, str, "0", objArr);
    }

    public void i(Throwable th) {
        Logger.i(this.mTag, th);
    }

    public void v(String str) {
        Logger.logV(this.mTag, str, "0");
    }

    public void v(String str, Throwable th) {
        Logger.v(this.mTag, str, th);
    }

    public void v(String str, Object... objArr) {
        Logger.logV(this.mTag, str, "0", objArr);
    }

    public void v(Throwable th) {
        Logger.v(this.mTag, th);
    }

    public void w(String str) {
        Logger.logW(this.mTag, str, "0");
    }

    public void w(String str, Throwable th) {
        Logger.w(this.mTag, str, th);
    }

    public void w(String str, Object... objArr) {
        Logger.logW(this.mTag, str, "0", objArr);
    }

    public void w(Throwable th) {
        Logger.w(this.mTag, th);
    }

    public TagLog(String str) {
        this.mTag = str;
    }

    private void longLog(String str) {
        if (!TextUtils.isEmpty(str) && l.m(str) >= 2048) {
            int m = 2001 - l.m(this.mTag);
            while (l.m(str) > m) {
                Logger.logI(this.mTag, i.b(str, 0, m), "0");
                str = i.a(str, m);
            }
            Logger.logI(this.mTag, str, "0");
            return;
        }
        Logger.logI(this.mTag, str, "0");
    }

    public void i(String str) {
        if (a.e()) {
            longLog(str);
        } else {
            Logger.logI(this.mTag, str, "0");
        }
    }
}
