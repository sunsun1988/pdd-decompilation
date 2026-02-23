package com.xunmeng.pinduoduo.review.video.b;

import android.content.Context;
import android.os.Bundle;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a implements IPlayErrorListener, IPlayEventListener {
    public b(Context context) {
        super(context, PlayConstant.BUSINESS_ID.BUSINESS_INFO_COMMENT_BROWSER.value);
    }

    @Override // com.xunmeng.pinduoduo.review.video.b.a
    protected void m() {
        this.f19900a.q(0);
        this.f19900a.B(1007, new com.xunmeng.pdd_av_foundation.playcontrol.data.c());
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar.c("int32_fill_mode", 0);
        this.f19900a.B(1001, cVar);
        this.f19900a.a(this);
        this.f19900a.b(this);
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
    public void onError(int i, Bundle bundle) {
        D(i, bundle);
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
    public void onPlayerEvent(int i, Bundle bundle) {
        E(i, bundle);
    }
}
