package com.xunmeng.pinduoduo.social.topic.media_browser;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.common.util.ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {
    public LiveData<com.xunmeng.pinduoduo.social.common.vo.b<List<Comment>>> a(String str, String str2) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        HttpCall.Builder builder = HttpCall.get();
        builder.url(com.xunmeng.pinduoduo.social.topic.constant.a.g());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("post_sn", str2);
            jSONObject.put("limit", com.xunmeng.pinduoduo.social.topic.b.b.a());
            jSONObject.put("social_request_id", ac.a());
            builder.params(jSONObject.toString());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        builder.tag(str);
        builder.callbackOnMain(false);
        builder.header(com.xunmeng.pinduoduo.aj.c.b()).method("post").callback(new CMTCallback<CommentInfo>() { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.p.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, CommentInfo commentInfo) {
                if (commentInfo != null) {
                    List list = (List) com.xunmeng.pinduoduo.social.topic.b.e.f(commentInfo.getCommentInfoList(), false).first;
                    if (list == null) {
                        list = new ArrayList(0);
                    } else {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                        while (V.hasNext()) {
                            Comment comment = (Comment) V.next();
                            if (comment != null && (comment.isDeleted() || comment.getConversationInfo().isEmpty())) {
                                V.remove();
                            }
                        }
                    }
                    mutableLiveData.postValue(com.xunmeng.pinduoduo.social.common.vo.b.f(list));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000755a\u0005\u0007%s", "0", Thread.currentThread().getName());
                mutableLiveData.postValue(com.xunmeng.pinduoduo.social.common.vo.b.g("Error", null));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000755a\u0005\u0007%s", "0", Thread.currentThread().getName());
                mutableLiveData.postValue(com.xunmeng.pinduoduo.social.common.vo.b.h(httpError, null));
            }
        }).build().execute();
        return mutableLiveData;
    }
}
