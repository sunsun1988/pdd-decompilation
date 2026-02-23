package com.xunmeng.pinduoduo.social.topic.task;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.google.gson.g;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.h.d;
import com.xunmeng.pinduoduo.timeline.service.ci;
import com.xunmeng.pinduoduo.timeline.work.Worker;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicPostWorker extends Worker {
    private static final String TAG = "Timeline.TopicPostWorker";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.topic.task.TopicPostWorker$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f22681a;
        final /* synthetic */ MutableLiveData b;

        AnonymousClass1(String str, MutableLiveData mutableLiveData) {
            this.f22681a = str;
            this.b = mutableLiveData;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            try {
                boolean booleanValue = ((Boolean) f.c(jSONObject).h(b.f22683a).j(false)).booleanValue();
                PLog.logI(com.pushsdk.a.d, "\u0005\u000755q\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(booleanValue), (String) f.c(jSONObject).h(c.f22684a).j(com.pushsdk.a.d));
                if (booleanValue) {
                    if (d.d(jSONObject.optInt("audit_result"))) {
                        ci.d().f(4, jSONObject.toString(), TopicPostWorker.this.mWorkSpec.id);
                        TopicPostWorker.this.mWorkSpec.state = 4;
                        TopicPostWorker.this.mWorkSpec.output = jSONObject.toString();
                    } else {
                        ci.d().f(3, jSONObject.toString(), TopicPostWorker.this.mWorkSpec.id);
                        TopicPostWorker.this.mWorkSpec.state = 3;
                        TopicPostWorker.this.mWorkSpec.output = jSONObject.toString();
                    }
                    com.xunmeng.pinduoduo.social.topic.b.c.c(com.xunmeng.pinduoduo.social.topic.constant.a.f(), this.f22681a);
                } else {
                    HttpError httpError = new HttpError();
                    httpError.setError_code(-1);
                    String json = JSONFormatUtils.toJson(httpError);
                    ci.d().f(4, json, TopicPostWorker.this.mWorkSpec.id);
                    TopicPostWorker.this.mWorkSpec.state = 4;
                    TopicPostWorker.this.mWorkSpec.output = json;
                    com.xunmeng.pinduoduo.social.topic.b.c.d(com.xunmeng.pinduoduo.social.topic.constant.a.f(), this.f22681a, -1, json);
                }
                this.b.postValue(TopicPostWorker.this.mWorkSpec);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
            try {
                ci.d().f(4, JSONFormatUtils.toJson(httpError), TopicPostWorker.this.mWorkSpec.id);
                TopicPostWorker.this.mWorkSpec.state = 4;
                this.b.postValue(TopicPostWorker.this.mWorkSpec);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000755D", "0");
                if (httpError != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.d(com.xunmeng.pinduoduo.social.topic.constant.a.f(), this.f22681a, httpError.getError_code(), httpError.getError_msg());
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            try {
                ci.d().g(5, TopicPostWorker.this.mWorkSpec.id);
                TopicPostWorker.this.mWorkSpec.state = 5;
                this.b.postValue(TopicPostWorker.this.mWorkSpec);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000755E", "0");
                if (exc != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.d(com.xunmeng.pinduoduo.social.topic.constant.a.f(), this.f22681a, -1, exc.getMessage());
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    private String removeContentForAtFriend(String str) {
        g l;
        JsonObject jsonObject = (JsonObject) JSONFormatUtils.fromJson(str, JsonObject.class);
        if (jsonObject == null || (l = com.xunmeng.pinduoduo.social.common.util.c.l(jsonObject, "conversation_info")) == null) {
            return com.pushsdk.a.d;
        }
        for (int i = 0; i < l.f(); i++) {
            JsonObject asJsonObject = l.g(i).getAsJsonObject();
            if (com.xunmeng.pinduoduo.social.common.util.c.g(asJsonObject, "type") == 2) {
                asJsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, com.pushsdk.a.d);
            }
        }
        jsonObject.add("conversation_info", l);
        return JSONFormatUtils.toJson(jsonObject);
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.Worker
    public LiveData<WorkSpec> startWork() {
        JSONObject jSONObject;
        MutableLiveData mutableLiveData = new MutableLiveData();
        try {
            jSONObject = k.a(this.mWorkSpec.input);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            jSONObject = null;
        }
        String str = (String) f.c(jSONObject).h(a.f22682a).j(com.pushsdk.a.d);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755r\u0005\u0007%s", "0", jSONObject);
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.social.topic.constant.a.f()).header(com.xunmeng.pinduoduo.aj.c.b()).params(removeContentForAtFriend(str)).callback(new AnonymousClass1(str, mutableLiveData)).build().execute();
        return mutableLiveData;
    }

    public TopicPostWorker(WorkSpec workSpec) {
        super(workSpec);
    }
}
