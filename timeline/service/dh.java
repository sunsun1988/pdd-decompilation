package com.xunmeng.pinduoduo.timeline.service;

import android.content.Context;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.timeline.entity.MomentsProfileMessage;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class dh {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final dh f24832a = new dh();
    }

    public void b(Context context, String str, boolean z, String str2, CMTCallback<MomentsProfileMessage> cMTCallback) {
        Object obj;
        String Z = com.xunmeng.pinduoduo.timeline.constant.b.Z();
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "messages_required", String.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.PAGE_SOURCE, str2);
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(Z).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public void c(Context context, boolean z, String str, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        String aj = com.xunmeng.pinduoduo.timeline.constant.b.aj();
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "block", String.valueOf(z));
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(aj).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public static dh a() {
        return a.f24832a;
    }
}
