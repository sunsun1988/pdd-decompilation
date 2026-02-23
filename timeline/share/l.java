package com.xunmeng.pinduoduo.timeline.share;

import com.tencent.mars.xlog.PLog;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class l implements com.xunmeng.pinduoduo.social.common.interfaces.c {
    static final com.xunmeng.pinduoduo.social.common.interfaces.c c = new l();

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
    public void a(Object obj) {
        PLog.logI("Pdd.TimelineShareModel", "action is " + ((JSONObject) obj), "0");
    }

    private l() {
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
    public void b() {
        com.xunmeng.pinduoduo.social.common.interfaces.d.a(this);
    }
}
