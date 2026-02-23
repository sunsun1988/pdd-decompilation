package com.xunmeng.pinduoduo.share.web.jsapi;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.pinduoduo.share.web.r;
import org.json.JSONObject;

/* loaded from: classes5.dex */
final /* synthetic */ class h implements r {
    private final ICommonCallBack c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r b(ICommonCallBack iCommonCallBack) {
        return new h(iCommonCallBack);
    }

    @Override // com.xunmeng.pinduoduo.share.web.r
    public void a(int i, Object obj) {
        this.c.invoke(i, (JSONObject) obj);
    }

    private h(ICommonCallBack iCommonCallBack) {
        this.c = iCommonCallBack;
    }
}
