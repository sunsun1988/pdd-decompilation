package com.xunmeng.pinduoduo.social.topic.e;

import android.arch.lifecycle.LiveData;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;
import com.xunmeng.pinduoduo.social.topic.service.p;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k extends com.xunmeng.pinduoduo.social.topic.base.j {
    public LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> a(final Object obj, final String str, final String str2) {
        return new com.xunmeng.pinduoduo.social.topic.base.l<TopicResponse, TopicResponse>() { // from class: com.xunmeng.pinduoduo.social.topic.e.k.1
            @Override // com.xunmeng.pinduoduo.social.topic.base.l
            protected JSONObject h() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("limit", p.a().b());
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("last_cursor", str2);
                }
                jSONObject.put("other_scid", str);
                return jSONObject;
            }

            @Override // com.xunmeng.pinduoduo.social.topic.base.l
            protected String g() {
                return com.xunmeng.pinduoduo.social.topic.constant.a.v();
            }

            @Override // com.xunmeng.pinduoduo.social.topic.base.l
            protected Object i() {
                return obj;
            }
        }.e();
    }
}
