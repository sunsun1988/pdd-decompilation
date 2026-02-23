package com.xunmeng.pinduoduo.xlog_wrapper;

import com.xunmeng.pinduoduo.xlog_upload.XlogUpload;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final /* synthetic */ class XlogUploadMgr$$Lambda$0 implements Runnable {
    private final String[] arg$1;
    private final String arg$2;

    @Override // java.lang.Runnable
    public void run() {
        h.m(this.arg$1, this.arg$2, XlogUpload.Scenes.AFTER_CRASH, new HashMap(), false);
    }

    XlogUploadMgr$$Lambda$0(String[] strArr, String str) {
        this.arg$1 = strArr;
        this.arg$2 = str;
    }
}
