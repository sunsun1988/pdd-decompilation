package com.xunmeng.pinduoduo.comment.impl;

import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.comment_base.extension.c;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public void a(c cVar, CommonCallback<CommentGoodsEntity> commonCallback) {
        String a2 = com.xunmeng.pinduoduo.comment.d.a.a(cVar);
        Logger.logI("CommentInfoLoader", "loadGoods.url:" + a2, "0");
        HttpCall.get().url(a2).method("GET").header(com.xunmeng.pinduoduo.aj.c.b()).callback(commonCallback).build().execute();
    }
}
