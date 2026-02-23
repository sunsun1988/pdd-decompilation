package com.xunmeng.pinduoduo.share;

import com.tencent.mm.opensdk.utils.ILog;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class az implements ILog {

    /* renamed from: a  reason: collision with root package name */
    private final String f20722a;

    @Override // com.tencent.mm.opensdk.utils.ILog
    public void d(String str, String str2) {
        String str3 = this.f20722a;
        Logger.logI(str3, "[" + str + "]" + str2, "0");
    }

    @Override // com.tencent.mm.opensdk.utils.ILog
    public void e(String str, String str2) {
        String str3 = this.f20722a;
        Logger.logE(str3, "[" + str + "]" + str2, "0");
    }

    @Override // com.tencent.mm.opensdk.utils.ILog
    public void i(String str, String str2) {
        String str3 = this.f20722a;
        Logger.logI(str3, "[" + str + "]" + str2, "0");
    }

    @Override // com.tencent.mm.opensdk.utils.ILog
    public void v(String str, String str2) {
        String str3 = this.f20722a;
        Logger.logI(str3, "[" + str + "]" + str2, "0");
    }

    @Override // com.tencent.mm.opensdk.utils.ILog
    public void w(String str, String str2) {
        String str3 = this.f20722a;
        Logger.logW(str3, "[" + str + "]" + str2, "0");
    }

    public az(String str) {
        this.f20722a = str;
    }
}
