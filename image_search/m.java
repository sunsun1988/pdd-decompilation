package com.xunmeng.pinduoduo.image_search;

import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.glide.GlideUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class m implements com.bumptech.glide.request.e, GlideUtils.Listener {
    @Override // com.bumptech.glide.request.e
    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
        String str;
        if (exc != null) {
            str = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
        } else {
            str = "e==null";
        }
        PLog.logE("OnMainSnapshotLoadListener", str, "0");
        return false;
    }
}
