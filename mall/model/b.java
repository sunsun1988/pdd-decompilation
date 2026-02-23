package com.xunmeng.pinduoduo.mall.model;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mall.c.ah;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static void a(HashMap<String, String> hashMap, String str, String str2, Object obj, CMTCallback<String> cMTCallback) {
        String i = ah.i();
        l.K(hashMap, "batch_sn", str);
        l.K(hashMap, "merchant_tag", str2);
        HttpCall.get().method("post").tag(obj).url(i).header(com.xunmeng.pinduoduo.t.a.c()).params(hashMap).callback(cMTCallback).build().execute();
    }
}
