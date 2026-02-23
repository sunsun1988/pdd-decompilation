package com.xunmeng.pinduoduo.faceantispoofing.almighty;

import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.core.log.Logger;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements AlmightyCallback {

    /* renamed from: a  reason: collision with root package name */
    static final AlmightyCallback f14875a = new c();

    @Override // com.xunmeng.almighty.bean.AlmightyCallback
    public void callback(Object obj) {
        Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingImpl", "almighty ai status: " + ((com.xunmeng.almighty.bean.b) obj), "0");
    }

    private c() {
    }
}
