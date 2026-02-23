package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.bean.AlmightyCallback;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements AlmightyCallback {

    /* renamed from: a  reason: collision with root package name */
    static final AlmightyCallback f16564a = new h();

    @Override // com.xunmeng.almighty.bean.AlmightyCallback
    public void callback(Object obj) {
        com.xunmeng.almighty.bean.b bVar = (com.xunmeng.almighty.bean.b) obj;
        PLog.logE("PDD.ImageSearchAlmightConfig", "preloadThinComp error  status=" + a.j(bVar), "0");
    }

    private h() {
    }
}
