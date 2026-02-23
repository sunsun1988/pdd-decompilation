package com.xunmeng.pinduoduo.app_mall_video.web;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_mall_video.videoview.f;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements f {
    private ICommonCallBack c;
    private String d;

    public void b(ICommonCallBack iCommonCallBack) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726R\u0005\u0007%s", "0", iCommonCallBack);
        this.c = iCommonCallBack;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.videoview.f
    public void a(int i, int i2, int i3) {
        ICommonCallBack iCommonCallBack = this.c;
        if (iCommonCallBack != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007273\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", iCommonCallBack, this.d, Integer.valueOf(i), Integer.valueOf(i2));
            com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
            aVar.c("fullScreenState", i);
            aVar.c("loadingState", i2);
            aVar.c("muteState", i3);
            aVar.a("mid", this.d);
            this.c.invoke(0, aVar.f());
        }
    }

    public e(String str, ICommonCallBack iCommonCallBack) {
        this.d = str;
        this.c = iCommonCallBack;
    }
}
