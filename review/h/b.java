package com.xunmeng.pinduoduo.review.h;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.review.entity.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public void a(HashMap<String, String> hashMap, CMTCallback<l> cMTCallback, Object obj) {
        HttpCall.get().method("POST").params(hashMap).url(com.xunmeng.pinduoduo.review.constants.a.l()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).tag(obj).build().execute();
    }
}
