package com.xunmeng.pinduoduo.social.topic.service;

import android.app.Activity;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.comment.ab;
import com.xunmeng.pinduoduo.social.common.comment.v;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.ac;
import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.interfaces.TopicService;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicInternalServiceImpl implements TopicService {
    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void addLike(String str, long j, String str2, int i, int i2, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("post_sn", str2);
            jSONObject.put("clock_ms", j);
            jSONObject.put(Consts.PAGE_SOURCE, i);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, i2);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").tag(str).url(com.xunmeng.pinduoduo.social.topic.constant.a.j()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.social.topic.service.TopicInternalServiceImpl.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i3, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
                if (jSONObject2 != null && jSONObject2.optBoolean("executed")) {
                    com.xunmeng.pinduoduo.social.topic.b.c.a(com.xunmeng.pinduoduo.social.topic.constant.a.j(), jSONObject);
                } else {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.j(), jSONObject, -1, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i3, HttpError httpError, String str3) {
                super.onErrorWithOriginResponse(i3, httpError, str3);
                if (httpError != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.j(), jSONObject, httpError.getError_code(), httpError.getError_msg());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (exc != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.j(), jSONObject, -1, com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void deleteComment(String str, String str2, CMTCallback<JSONObject> cMTCallback) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("post_comment_sn", str2);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").tag(str).url(com.xunmeng.pinduoduo.social.topic.constant.a.l()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void deleteLike(String str, long j, String str2, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("post_sn", str2);
            jSONObject.put("clock_ms", j);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").tag(str).url(com.xunmeng.pinduoduo.social.topic.constant.a.i()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.social.topic.service.TopicInternalServiceImpl.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
                if (jSONObject2 != null && jSONObject2.optBoolean("executed")) {
                    com.xunmeng.pinduoduo.social.topic.b.c.a(com.xunmeng.pinduoduo.social.topic.constant.a.i(), jSONObject);
                } else {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.i(), jSONObject, -1, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str3) {
                super.onErrorWithOriginResponse(i, httpError, str3);
                if (httpError != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.i(), jSONObject, httpError.getError_code(), httpError.getError_msg());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (exc != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.i(), jSONObject, -1, com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void getCommentsByPostSn(Context context, String str, String str2, final ModuleServiceCallback<Moment> moduleServiceCallback) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("post_sn", str);
            jSONObject.put("topic_id", str2);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).params(jSONObject.toString()).url(com.xunmeng.pinduoduo.social.topic.constant.a.r()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<Moment>() { // from class: com.xunmeng.pinduoduo.social.topic.service.TopicInternalServiceImpl.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, Moment moment) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(moment);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void postComment(Activity activity, CommentReadyResource commentReadyResource, String str, boolean z, String str2, v<ab> vVar) {
        if (commentReadyResource == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", 1);
            jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            jSONObject2.put("at_content", jSONArray);
            jSONObject2.put("choice", z);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.social.topic.b.e.s(jSONObject2, commentReadyResource, activity, str2, false, true, vVar);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void postComment(LifecycleOwner lifecycleOwner, CommentReadyResource commentReadyResource, String str, boolean z, int i, int i2, k kVar) {
        if (commentReadyResource == null) {
            return;
        }
        String str2 = StringUtil.get32UUID();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", (Number) 1);
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str);
        com.google.gson.g gVar = new com.google.gson.g();
        gVar.d(jsonObject);
        com.xunmeng.pinduoduo.social.topic.b.e.b(lifecycleOwner).f(commentReadyResource.getTopicMoment()).b((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentReadyResource.getTopicMoment()).h(a.f22671a).j(com.pushsdk.a.d)).c(gVar.toString()).g(commentReadyResource.getPostComment()).h(commentReadyResource.getRelayComment()).d((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentReadyResource.getPostComment()).h(b.f22672a).j(com.pushsdk.a.d)).k(z).a(commentReadyResource.getCommentLevel()).e((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentReadyResource.getRelayComment()).h(c.f22673a).j(com.pushsdk.a.d)).j(commentReadyResource.getParentComment()).l(str2).m(i).n(i2).i(kVar).p();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void quoteToTimeLine(Context context, final JSONObject jSONObject, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.social.topic.constant.a.k()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.social.topic.service.TopicInternalServiceImpl.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
                if (jSONObject2 != null && jSONObject2.optBoolean("executed")) {
                    com.xunmeng.pinduoduo.social.topic.b.c.a(com.xunmeng.pinduoduo.social.topic.constant.a.k(), jSONObject);
                } else {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.k(), jSONObject, -1, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
                if (exc != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.k(), jSONObject, -1, com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
                if (httpError != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.k(), jSONObject, httpError.getError_code(), httpError.getError_msg());
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void reportAdditionModuleImport(Context context, int i, int i2, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("module_type", i);
            jSONObject.put("op_type", i2);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).params(jSONObject.toString()).url(com.xunmeng.pinduoduo.social.topic.constant.a.q()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void reportRemindAllRead(Context context, List<String> list, int i, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!list.isEmpty()) {
                jSONObject.put("biz_id_list", new JSONArray((Collection) list));
            }
            jSONObject.put("biz_type", i);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).params(jSONObject.toString()).url(com.xunmeng.pinduoduo.social.topic.constant.a.t()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void reportTopicMoment(Context context, TopicMoment topicMoment, CMTCallback<JSONObject> cMTCallback) {
        JSONObject jSONObject = new JSONObject();
        Object obj = null;
        if (topicMoment != null) {
            try {
                jSONObject.put("reported_sn", topicMoment.getPostSn());
                jSONObject.put("post_type", topicMoment.getType());
                jSONObject.put("op", "report_post");
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment.getUser()).h(d.f22674a).j(null);
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("reported_scid", str);
                }
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        jSONObject.put("social_request_id", ac.a());
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        }
        method.tag(obj).params(jSONObject.toString()).url(com.xunmeng.pinduoduo.social.topic.constant.a.s()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void toTopicPostBatchLikeOrCancel(Context context, List<String> list, int i, int i2, boolean z, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        String x;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!list.isEmpty()) {
                jSONObject.put("post_sn_list", new JSONArray((Collection) list));
            }
            if (z) {
                jSONObject.put("clock_ms", TimeStamp.getRealLocalTime());
            }
            jSONObject.put(Consts.PAGE_SOURCE, i);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, i2);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        HttpCall.Builder params = method.tag(obj).params(jSONObject.toString());
        if (z) {
            x = com.xunmeng.pinduoduo.social.topic.constant.a.w();
        } else {
            x = com.xunmeng.pinduoduo.social.topic.constant.a.x();
        }
        params.url(x).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void topicModuleReport(Context context, int i, int i2, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("module_type", i);
            jSONObject.put("op_type", i2);
            jSONObject.put("social_request_id", ac.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).params(jSONObject.toString()).url(com.xunmeng.pinduoduo.social.topic.constant.a.p()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.social.topic.service.TopicInternalServiceImpl.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i3, HttpError httpError, String str) {
                super.onErrorWithOriginResponse(i3, httpError, str);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.TopicService
    public void reportFriendTabAllRead(Context context, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.social.topic.constant.a.u()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }
}
