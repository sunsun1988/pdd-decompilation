package com.xunmeng.pinduoduo.social.topic.e;

import android.arch.lifecycle.LiveData;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.topic.entity.TopicRankResponse;
import com.xunmeng.pinduoduo.social.topic.service.p;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j extends com.xunmeng.pinduoduo.social.topic.base.j {
    public LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicRankResponse>> a(final Object obj, final String str) {
        return new com.xunmeng.pinduoduo.social.topic.base.l<TopicRankResponse, TopicRankResponse>() { // from class: com.xunmeng.pinduoduo.social.topic.e.j.1
            @Override // com.xunmeng.pinduoduo.social.topic.base.l
            protected JSONObject h() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("limit", p.a().b());
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("last_cursor", str);
                }
                return jSONObject;
            }

            @Override // com.xunmeng.pinduoduo.social.topic.base.l
            protected String g() {
                return com.xunmeng.pinduoduo.social.topic.constant.a.d();
            }

            @Override // com.xunmeng.pinduoduo.social.topic.base.l
            protected Object i() {
                return obj;
            }
        }.e();
    }
}
