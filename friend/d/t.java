package com.xunmeng.pinduoduo.friend.d;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.friend.entity.SuccessResponse;
import com.xunmeng.pinduoduo.social.common.util.ci;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final t f15445a = new t();
    }

    public void b(Object obj, String str, boolean z, CMTCallback<SuccessResponse> cMTCallback) {
        String str2;
        String str3 = com.xunmeng.pinduoduo.friend.constant.a.a() + "/api/social/friend/v2/behavior/request/record/delete";
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", str);
        if (z) {
            str2 = "20003";
        } else {
            str2 = "20004";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "assoc_type", str2);
        HttpCall.get().tag(obj).url(str3).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public void c(Object obj, String str, CMTCallback<String> cMTCallback) {
        String f;
        if (ci.l()) {
            f = com.xunmeng.pinduoduo.friend.constant.a.t();
        } else {
            f = com.xunmeng.pinduoduo.social.common.constant.a.f();
        }
        HttpCall.get().tag(obj).url(f).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(str).callbackOnMain(false).callback(cMTCallback).build().execute();
    }

    private t() {
    }

    public static t a() {
        return a.f15445a;
    }
}
