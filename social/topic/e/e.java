package com.xunmeng.pinduoduo.social.topic.e;

import android.arch.lifecycle.LiveData;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.social.common.util.ac;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;
import com.xunmeng.pinduoduo.social.topic.service.p;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    public LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> a(Object obj, String str, String str2, String str3, String str4, String str5, String str6, String str7, List<String> list, String str8, Bundle bundle, String str9, String str10) {
        final android.arch.lifecycle.j jVar = new android.arch.lifecycle.j();
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tab_id", str6);
            jSONObject.put("limit", p.a().b());
            jSONObject.put("list_id", str8);
            jSONObject.put("last_cursor", str);
            if (!TextUtils.isEmpty(str7)) {
                jSONObject.put("topic_rec_trace_id", str7);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("source_post_sn", str2);
            }
            if (!TextUtils.isEmpty(str5)) {
                jSONObject.put("topic_entrance_scene", str5);
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("source_comment_sn", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("source_main_comment_sn", str4);
            }
            if (str == null && ci.c()) {
                JSONArray g = com.xunmeng.pinduoduo.social.common.h.d.g();
                if (g.length() > 0) {
                    jSONObject.put("query_topic_audit_list", g);
                }
            }
            jSONObject.put("need_topic_tab_list", true);
            if (list != null && !list.isEmpty()) {
                jSONObject.put("last_impr_post_list", new JSONArray((Collection) list));
            }
            if (!TextUtils.isEmpty(str10)) {
                jSONObject.put("top_posts", com.xunmeng.pinduoduo.aop_defensor.k.c(str10));
            }
            if (!TextUtils.isEmpty(str9)) {
                jSONObject.put("soc_from", str9);
            }
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.router.preload.d.b((Bundle) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bundle).j(new Bundle()), HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.social.topic.constant.a.e()).params(jSONObject.toString()).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<TopicResponse>() { // from class: com.xunmeng.pinduoduo.social.topic.e.e.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, TopicResponse topicResponse) {
                jVar.setValue(com.xunmeng.pinduoduo.social.common.vo.b.f(topicResponse));
                com.xunmeng.pinduoduo.social.topic.b.c.e(jSONObject);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                jVar.setValue(com.xunmeng.pinduoduo.social.common.vo.b.g(com.xunmeng.pinduoduo.aop_defensor.l.s(exc), null));
                if (exc != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.f(jSONObject, -1, com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                if (httpError != null) {
                    jVar.setValue(com.xunmeng.pinduoduo.social.common.vo.b.h(httpError, null));
                    com.xunmeng.pinduoduo.social.topic.b.c.f(jSONObject, httpError.getError_code(), httpError.getError_msg());
                }
            }
        }));
        return jVar;
    }
}
