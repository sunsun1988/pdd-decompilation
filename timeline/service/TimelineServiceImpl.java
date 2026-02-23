package com.xunmeng.pinduoduo.timeline.service;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.pinduoduo.timeline.share.entity.TimelineShareConfiguration;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineServiceImpl implements TimelineService {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl$6  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass6 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24755a;
        final /* synthetic */ JsonObject b;

        AnonymousClass6(ModuleServiceCallback moduleServiceCallback, JsonObject jsonObject) {
            this.f24755a = moduleServiceCallback;
            this.b = jsonObject;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            if (this.f24755a != null) {
                this.b.addProperty("sensitive_status", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(bw.f24801a).j(-1))));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075o0\u0005\u0007%s", "0", this.b);
                this.f24755a.onAction(this.b.toString());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (this.f24755a != null) {
                this.b.addProperty("sensitive_status", (Number) (-1));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oC\u0005\u0007%s", "0", this.b);
                this.f24755a.onAction(this.b.toString());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (this.f24755a != null) {
                this.b.addProperty("sensitive_status", (Number) (-1));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oD\u0005\u0007%s", "0", this.b);
                this.f24755a.onAction(this.b.toString());
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl$7  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass7 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24756a;
        final /* synthetic */ JsonObject b;
        final /* synthetic */ String c;

        AnonymousClass7(ModuleServiceCallback moduleServiceCallback, JsonObject jsonObject, String str) {
            this.f24756a = moduleServiceCallback;
            this.b = jsonObject;
            this.c = str;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            if (this.f24756a != null) {
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(bx.f24802a).j(com.pushsdk.a.d);
                if (!TextUtils.isEmpty(str)) {
                    this.b.addProperty("sync_status", (Number) 1);
                    com.google.gson.k kVar = new com.google.gson.k();
                    JsonObject asJsonObject = kVar.a(this.c).getAsJsonObject();
                    JSONArray jSONArray = (JSONArray) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(by.f24803a).j(null);
                    if (jSONArray != null) {
                        this.b.add("emojis", kVar.a(jSONArray.toString()).getAsJsonArray());
                    }
                    this.b.add("sync_request", asJsonObject);
                    this.b.addProperty("sync_id", str);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075oy\u0005\u0007%s", "0", this.b);
                    this.f24756a.onAction(this.b.toString());
                    return;
                }
                this.b.addProperty("sync_status", (Number) 0);
                this.b.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oz\u0005\u0007%s", "0", this.b);
                this.f24756a.onAction(this.b.toString());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (this.f24756a != null) {
                this.b.addProperty("sync_status", (Number) 0);
                this.b.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oJ\u0005\u0007%s", "0", this.b);
                this.f24756a.onAction(this.b.toString());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (httpError != null && this.f24756a != null) {
                this.b.addProperty("sync_status", (Number) 0);
                this.b.addProperty("error_toast", httpError.getError_msg());
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oA\u0005\u0007%s", "0", this.b);
                this.f24756a.onAction(this.b.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$showTimeline$4$TimelineServiceImpl(Context context, ModuleServiceCallback moduleServiceCallback, Pair pair) {
        if (pair != null) {
            if (com.xunmeng.pinduoduo.util.a.c(context)) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075ul", "0");
                if (moduleServiceCallback != null) {
                    moduleServiceCallback.onAction(false);
                    return;
                }
                return;
            }
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            if (b == 0) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075um", "0");
                if (moduleServiceCallback != null) {
                    moduleServiceCallback.onAction(false);
                    return;
                }
                return;
            } else if (b == 2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075un", "0");
                if (moduleServiceCallback != null) {
                    moduleServiceCallback.onAction(true);
                    return;
                }
                return;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uo", "0");
                if (moduleServiceCallback != null) {
                    moduleServiceCallback.onAction(false);
                    return;
                }
                return;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075up", "0");
        if (moduleServiceCallback != null) {
            moduleServiceCallback.onAction(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void deleteMoment(Context context, String str, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075s8\u0005\u0007%s", "0", str);
        HttpCall.Builder params = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.ag()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str);
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl.9
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oo\u0005\u0007%s", "0", jSONObject);
                if (jSONObject != null) {
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(jSONObject.toString());
                    }
                    boolean optBoolean = jSONObject.optBoolean("executed");
                    String optString = jSONObject.optString("broadcast_sn");
                    if (optBoolean) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075op\u0005\u0007%s", "0", optString);
                        com.xunmeng.pinduoduo.timeline.b.aw.f(optString);
                    }
                } else if (moduleServiceCallback != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                    moduleServiceCallback.onAction(jsonObject.toString());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oQ\u0005\u0007%s", "0", httpError);
                if (moduleServiceCallback != null && httpError != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_toast", httpError.getError_msg());
                    moduleServiceCallback.onAction(jsonObject.toString());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.i("Timeline.TimelineServiceImpl", "deleteMoment#onFailure: Exception is %s", exc);
                if (moduleServiceCallback != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                    moduleServiceCallback.onAction(jsonObject.toString());
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void enableShowContactFriendChatShareDialog(Context context, String str, ModuleServiceCallback<Boolean> moduleServiceCallback) {
        moduleServiceCallback.onAction(false);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void syncMoment(final Context context, final String str, final ModuleServiceCallback<String> moduleServiceCallback) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075s5\u0005\u0007%s", "0", str);
        getTimelinePublish(context, new ModuleServiceCallback(this, moduleServiceCallback, str, context) { // from class: com.xunmeng.pinduoduo.timeline.service.bt

            /* renamed from: a  reason: collision with root package name */
            private final TimelineServiceImpl f24798a;
            private final ModuleServiceCallback b;
            private final String c;
            private final Context d;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f24798a.lambda$syncMoment$8$TimelineServiceImpl(this.b, this.c, this.d, (Pair) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24798a = this;
                this.b = moduleServiceCallback;
                this.c = str;
                this.d = context;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str2, String str3) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void syncMomentPreCheckSensitive(Context context, String str, ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075rv\u0005\u0007%s", "0", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        try {
            String optString = new JSONObject(str).optString("content_id");
            if (!TextUtils.isEmpty(optString)) {
                jsonObject2.addProperty("goods_id", optString);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).params(jsonObject2.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.ae()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass6(moduleServiceCallback, jsonObject)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void updateMoment(Context context, String str, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075s6\u0005\u0007%s", "0", str);
        HttpCall.Builder params = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.af()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str);
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl.8
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ox\u0005\u0007%s", "0", str2);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oK\u0005\u0007%s", "0", httpError);
                if (moduleServiceCallback != null && httpError != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_toast", httpError.getError_msg());
                    moduleServiceCallback.onAction(jsonObject.toString());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.i("Timeline.TimelineServiceImpl", "updateMoment#onFailure: Exception is %s", exc);
                if (moduleServiceCallback != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                    moduleServiceCallback.onAction(jsonObject.toString());
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$getTimelineChatPanel$12$TimelineServiceImpl(Context context, String str, JSONObject jSONObject, com.xunmeng.pinduoduo.timeline.extension.interfaces.a aVar, Boolean bool) {
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            com.xunmeng.pinduoduo.timeline.share.e.a.a(context, str, jSONObject, aVar);
        } else if (aVar != null) {
            aVar.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$shareTimeline$2$TimelineServiceImpl(com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar, DialogInterface dialogInterface) {
        if (fVar != null) {
            fVar.c(null);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075v4", "0");
        }
        com.xunmeng.pinduoduo.timeline.share.n.a().c("cancel", "timeline_share");
    }

    private void shareTimelineNow(final Context context, String str, JSONObject jSONObject, final com.xunmeng.pinduoduo.timeline.extension.interfaces.f<String> fVar) {
        boolean z;
        Object obj;
        String m;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            int optInt = jSONObject2.optInt("type");
            if (optInt == 14) {
                z = true;
            } else {
                z = false;
            }
            String optString = jSONObject2.optString("id");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("content_type", optInt);
            if (z) {
                jSONObject3.put(BaseFragment.EXTRA_KEY_SCENE, jSONObject2.optString(BaseFragment.EXTRA_KEY_SCENE));
                jSONObject3.put("template_id", jSONObject2.optString("template_id"));
                jSONObject3.put("template_params", jSONObject2.optJSONObject("template_params"));
                jSONObject3.put("social_request_id", com.xunmeng.pinduoduo.social.common.util.ac.a());
            } else {
                jSONObject3.put("content_id", optString);
                JSONObject optJSONObject = jSONObject2.optJSONObject("extra");
                if (optJSONObject != null) {
                    jSONObject3.put("extra", optJSONObject);
                }
            }
            if (jSONObject != null) {
                jSONObject3.put("risk_params", jSONObject);
            }
            HttpCall.Builder method = HttpCall.get().method("post");
            if (context instanceof BaseActivity) {
                obj = ((BaseActivity) context).requestTag();
            } else {
                obj = null;
            }
            HttpCall.Builder params = method.tag(obj).params(jSONObject3.toString());
            if (z) {
                m = com.xunmeng.pinduoduo.timeline.constant.b.n();
            } else {
                m = com.xunmeng.pinduoduo.timeline.constant.b.m();
            }
            params.url(m).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl.3
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075ot\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.c(exc);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, JSONObject jSONObject4) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ob", "0");
                    if (com.xunmeng.pinduoduo.util.a.c(context)) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                        if (fVar2 != null) {
                            fVar2.c(new RuntimeException("request success, but this Activity is destroy."));
                            return;
                        }
                        return;
                    }
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar3 = fVar;
                    if (fVar3 != null) {
                        fVar3.f((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject4).h(bv.f24800a).j(com.pushsdk.a.d));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (httpError != null) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00075oO\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(httpError.getError_code()), httpError.getError_msg());
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                        if (fVar2 != null) {
                            fVar2.c(new RuntimeException(Consts.ERRPR_CODE + httpError.getError_code()));
                        }
                    }
                }
            }).build().execute();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075oS\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            if (fVar != null) {
                fVar.c(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public long deleteSocialCacheFile() {
        long b = com.xunmeng.pinduoduo.social.common.cleaner.h.b(99);
        PLog.logI("Timeline.TimelineServiceImpl", "deleteSocialCacheFile size is " + b, "0");
        return b;
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void enableShowTimelineShareEntrance(Context context, String str, ModuleServiceCallback<Boolean> moduleServiceCallback) {
        if (AbTest.instance().isFlowControl("ab_timeline_share_hide_entrance_6360", false)) {
            try {
                if (str == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075pp", "0");
                    moduleServiceCallback.onAction(false);
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("type");
                String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject.optJSONObject("extra")).h(bq.f24795a).j(com.pushsdk.a.d);
                if (optInt == 0 && !TextUtils.isEmpty(str2)) {
                    optInt = 4;
                }
                String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject.optJSONObject("extra")).h(br.f24796a).j(com.pushsdk.a.d);
                TimelineShareConfiguration timelineShareConfiguration = (TimelineShareConfiguration) JSONFormatUtils.fromJson(Configuration.getInstance().getConfiguration("timeline.timeline_share_forbidden_config", com.pushsdk.a.d), TimelineShareConfiguration.class);
                if (timelineShareConfiguration != null) {
                    if (timelineShareConfiguration.forbiddenAll) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pq", "0");
                        moduleServiceCallback.onAction(false);
                        return;
                    } else if (timelineShareConfiguration.forbiddenTypeList != null && timelineShareConfiguration.forbiddenTypeList.contains(Integer.valueOf(optInt))) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ps", "0");
                        moduleServiceCallback.onAction(false);
                        return;
                    } else {
                        if (context instanceof com.aimi.android.common.interfaces.c) {
                            String str4 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) context).getPageContext(), "page_sn");
                            if (timelineShareConfiguration.forbiddenPageSnList != null && timelineShareConfiguration.forbiddenPageSnList.contains(str4)) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075pZ", "0");
                                moduleServiceCallback.onAction(false);
                                return;
                            }
                        }
                        if (optInt == 4) {
                            String path = Uri.parse(str3).getPath();
                            if (timelineShareConfiguration.forbiddenPathList != null && timelineShareConfiguration.forbiddenPathList.contains(path)) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075q0", "0");
                                moduleServiceCallback.onAction(false);
                                return;
                            }
                        }
                        if (optInt == 14) {
                            String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_SCENE);
                            if (timelineShareConfiguration.forbiddenSceneList != null && timelineShareConfiguration.forbiddenSceneList.contains(optString)) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075q2", "0");
                                moduleServiceCallback.onAction(false);
                                return;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075q3", "0");
                moduleServiceCallback.onAction(false);
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qI", "0");
        showTimeline(context, moduleServiceCallback);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public JSONObject getMomentsEntryInfo() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qJ", "0");
        boolean y = com.xunmeng.pinduoduo.social.common.util.y.y();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qL\u0005\u0007%s", "0", Boolean.valueOf(y));
        String I = di.I();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qM\u0005\u0007%s", "0", I);
        if (!TextUtils.isEmpty(I) && !y) {
            try {
                JSONObject jSONObject = new JSONObject(I);
                jSONObject.put("cache_render", true);
                return jSONObject;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return com.xunmeng.pinduoduo.timeline.badge.a.m().C();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$getMomentsEntryStatus$7$TimelineServiceImpl(final ModuleServiceCallback moduleServiceCallback, String str, Context context, Pair pair) {
        Object obj;
        if (pair != null) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ts\u0005\u0007%s", "0", Integer.valueOf(b));
            final JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("education_tip", ImString.get(R.string.app_timeline_goods_mark_edu_tip));
            if (b != 1 && b != 2) {
                jsonObject.addProperty("entry_status", (Number) 0);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075tt\u0005\u0007%s", "0", jsonObject);
                if (moduleServiceCallback != null) {
                    moduleServiceCallback.onAction(jsonObject.toString());
                    return;
                }
                return;
            }
            HttpCall.Builder params = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.ac()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str);
            if (context instanceof BaseActivity) {
                obj = ((BaseActivity) context).requestTag();
            } else {
                obj = null;
            }
            params.tag(obj).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl.5
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    if (jSONObject == null) {
                        jsonObject.addProperty("entry_status", (Number) 0);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075o9\u0005\u0007%s", "0", jsonObject);
                        ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                        if (moduleServiceCallback2 != null) {
                            moduleServiceCallback2.onAction(jsonObject.toString());
                            return;
                        }
                        return;
                    }
                    String optString = jSONObject.optString("sync_id");
                    if (!TextUtils.isEmpty(optString)) {
                        jsonObject.addProperty("entry_status", (Number) 2);
                        jsonObject.addProperty("sync_id", jSONObject.optString("sync_id"));
                    } else {
                        jsonObject.addProperty("entry_status", (Number) 1);
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ov\u0005\u0007%s\u0005\u0007%s", "0", optString, jsonObject);
                    ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                    if (moduleServiceCallback3 != null) {
                        moduleServiceCallback3.onAction(jsonObject.toString());
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(null);
                        jsonObject.addProperty("entry_status", (Number) 0);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075oL\u0005\u0007%s", "0", jsonObject);
                        ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                        if (moduleServiceCallback3 != null) {
                            moduleServiceCallback3.onAction(jsonObject.toString());
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (moduleServiceCallback != null) {
                        jsonObject.addProperty("entry_status", (Number) 0);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ow\u0005\u0007%s", "0", jsonObject);
                        ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                        if (moduleServiceCallback2 != null) {
                            moduleServiceCallback2.onAction(jsonObject.toString());
                        }
                    }
                }
            }).build().execute();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$shareTimeline$3$TimelineServiceImpl(final com.xunmeng.pinduoduo.timeline.a.bd bdVar, final Context context, int i, JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject2, final com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar, View view) {
        String m;
        if (bdVar.f22899a) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075uq", "0");
            return;
        }
        bdVar.f22899a = true;
        String g = bdVar.g();
        JSONArray h = bdVar.h();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ur\u0005\u0007%s", "0", g);
        com.xunmeng.pinduoduo.basekit.util.v.a(context, view);
        boolean z = i == 14;
        final JSONObject jSONObject3 = new JSONObject();
        try {
            if (h.length() > 0) {
                jSONObject3.put("remind_scid_list", h);
                jSONObject3.put("at_choose_friend_type", 0);
                int optInt = jSONObject.optInt("at_source", -1);
                if (optInt != -1) {
                    jSONObject3.put("at_source", optInt);
                }
            }
            jSONObject3.put("content_type", i);
            jSONObject3.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, g);
            jSONObject3.put("social_request_id", com.xunmeng.pinduoduo.social.common.util.ac.a());
            if (z) {
                jSONObject3.put(BaseFragment.EXTRA_KEY_SCENE, jSONObject.optString(BaseFragment.EXTRA_KEY_SCENE));
                jSONObject3.put("template_id", jSONObject.optString("template_id"));
                jSONObject3.put("template_params", jSONObject.optJSONObject("template_params"));
            } else {
                jSONObject3.put("content_id", str);
                jSONObject3.put("goods_oc_trace_mark", str2);
                jSONObject3.put("goods_oc_trace_mark_extra", str3);
                JSONObject optJSONObject = jSONObject.optJSONObject("extra");
                if (optJSONObject != null) {
                    optJSONObject.put("title", str4);
                    optJSONObject.put("thumb_url", str5);
                    jSONObject3.put("extra", optJSONObject);
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("content_list");
                if (optJSONArray != null) {
                    jSONObject3.put("content_list", optJSONArray);
                }
            }
            if (jSONObject2 != null) {
                jSONObject3.put("risk_params", jSONObject2);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            if (fVar != null) {
                fVar.c(e);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ut", "0");
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ol\u0005\u0007%s", "0", jSONObject3.toString());
        HttpCall.Builder params = HttpCall.get().method("post").tag(context instanceof BaseActivity ? ((BaseActivity) context).requestTag() : null).params(jSONObject3.toString());
        if (z) {
            m = com.xunmeng.pinduoduo.timeline.constant.b.n();
        } else {
            m = com.xunmeng.pinduoduo.timeline.constant.b.m();
        }
        params.url(m).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075ot\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_share_publish_fail));
                com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.c(exc);
                }
                com.xunmeng.pinduoduo.timeline.share.n.a().c("failed", "timeline_share");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i2, JSONObject jSONObject4) {
                boolean z2;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ob", "0");
                if (com.xunmeng.pinduoduo.util.a.c(context)) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.c(new RuntimeException("request success, but this Activity is destroy."));
                        return;
                    }
                    return;
                }
                if (jSONObject4 != null && jSONObject4.optBoolean("executed")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    bdVar.dismiss();
                    ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_share_publish_success));
                } else {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075on", "0");
                }
                com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar3 = fVar;
                if (fVar3 != null) {
                    fVar3.f(jSONObject3.toString());
                }
                com.xunmeng.pinduoduo.timeline.share.n.a().c("success", "timeline_share");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (httpError != null) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075oO\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(httpError.getError_code()), httpError.getError_msg());
                    int error_code = httpError.getError_code();
                    if (error_code == 70001) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_not_allowed_post_timeline));
                    } else if (error_code == 70002) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_contain_sensitive_words));
                    } else if (error_code == 70005) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_share_timeline_mall_not_allowed));
                    } else if (error_code == 70004) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_share_timeline_content_not_allowed));
                    } else {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_share_publish_fail));
                    }
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.c(new RuntimeException(Consts.ERRPR_CODE + httpError.getError_code()));
                    }
                }
                com.xunmeng.pinduoduo.timeline.share.n.a().c("failed", "timeline_share");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                if (!com.xunmeng.pinduoduo.util.a.c(context)) {
                    bdVar.f22899a = false;
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$syncMoment$8$TimelineServiceImpl(ModuleServiceCallback moduleServiceCallback, String str, Context context, Pair pair) {
        if (pair != null) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            Object obj = null;
            if (b == 1) {
                if (moduleServiceCallback != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("sync_status", (Number) 2);
                    moduleServiceCallback.onAction(jsonObject.toString());
                }
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_sync_content_go_timeline_toast));
                ForwardProps forwardProps = new ForwardProps("timeline.html");
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("sync_content_request", new com.google.gson.k().a(str).getAsJsonObject());
                jsonObject2.addProperty("soc_from", String.valueOf(18));
                forwardProps.setType("pdd_moments");
                forwardProps.setProps(jsonObject2.toString());
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075sP\u0005\u0007%s", "0", forwardProps);
                com.xunmeng.pinduoduo.router.e.a(context, forwardProps, null);
            } else if (b == 2) {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("emoji_tip", ImString.get(R.string.app_timeline_goods_mark_emoji_tip));
                HttpCall.Builder params = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.ad()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str);
                if (context instanceof BaseActivity) {
                    obj = ((BaseActivity) context).requestTag();
                }
                params.tag(obj).callback(new AnonymousClass7(moduleServiceCallback, jsonObject3, str)).build().execute();
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075tp", "0");
                if (moduleServiceCallback != null) {
                    JsonObject jsonObject4 = new JsonObject();
                    jsonObject4.addProperty("sync_status", (Number) 0);
                    jsonObject4.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075tq\u0005\u0007%s", "0", jsonObject4);
                    moduleServiceCallback.onAction(jsonObject4.toString());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void requestMomentsNoticeByScene(boolean z, int i) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075rs", "0");
        com.xunmeng.pinduoduo.timeline.badge.a.m().u(i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void shareTimeline(final Context context, String str, final JSONObject jSONObject, final com.xunmeng.pinduoduo.timeline.extension.interfaces.f<String> fVar) {
        String str2;
        char c;
        String str3;
        int i;
        final String str4;
        String str5;
        if (context == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ok", "0");
            if (fVar != null) {
                fVar.c(new NullPointerException("context is null"));
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ol\u0005\u0007%s", "0", str);
        if (fVar != null) {
            fVar.e();
        }
        try {
            final JSONObject jSONObject2 = new JSONObject(str);
            int optInt = jSONObject2.optInt("type");
            if (jSONObject2.optBoolean("is_silence", false)) {
                shareTimelineNow(context, str, jSONObject, fVar);
                com.xunmeng.pinduoduo.timeline.share.n.a().f(context, optInt);
                return;
            }
            String optString = jSONObject2.optString("thumb_url");
            final String optString2 = jSONObject2.optString("title");
            String optString3 = jSONObject2.optString("title_suffix");
            final String optString4 = jSONObject2.optString("id");
            String optString5 = jSONObject2.optString("default_input_text");
            String str6 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject2.optJSONObject("extra")).h(bi.f24787a).j(com.pushsdk.a.d);
            if (optInt == 0 && !TextUtils.isEmpty(str6)) {
                i = 4;
            } else {
                i = optInt;
            }
            String optString6 = jSONObject2.optString("pass_through");
            if (!TextUtils.isEmpty(optString6)) {
                JSONObject jSONObject3 = new JSONObject(optString6);
                str4 = jSONObject3.optString("_oc_trace_mark");
                str5 = jSONObject3.optString("_oc_trace_mark_extra");
            } else {
                str4 = com.pushsdk.a.d;
                str5 = str4;
            }
            if (!TextUtils.isEmpty(optString)) {
                if (optString.endsWith("!share_v2")) {
                    optString = optString.replace("!share_v2", com.pushsdk.a.d);
                } else if (optString.endsWith("!share_v3")) {
                    optString = optString.replace("!share_v3", com.pushsdk.a.d);
                }
            }
            final String str7 = optString;
            final com.xunmeng.pinduoduo.timeline.a.bd bdVar = new com.xunmeng.pinduoduo.timeline.a.bd(context);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.i_5");
            bdVar.e(i, str7, optString2, str6, optString5, optString3);
            bdVar.c(new View.OnClickListener(context, bdVar, fVar) { // from class: com.xunmeng.pinduoduo.timeline.service.bj

                /* renamed from: a  reason: collision with root package name */
                private final Context f24788a;
                private final com.xunmeng.pinduoduo.timeline.a.bd b;
                private final com.xunmeng.pinduoduo.timeline.extension.interfaces.f c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TimelineServiceImpl.lambda$shareTimeline$1$TimelineServiceImpl(this.f24788a, this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24788a = context;
                    this.b = bdVar;
                    this.c = fVar;
                }
            });
            bdVar.setOnCancelListener(new DialogInterface.OnCancelListener(fVar) { // from class: com.xunmeng.pinduoduo.timeline.service.bn

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.timeline.extension.interfaces.f f24792a;

                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    TimelineServiceImpl.lambda$shareTimeline$2$TimelineServiceImpl(this.f24792a, dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24792a = fVar;
                }
            });
            final int i2 = i;
            str2 = "0";
            int i3 = i;
            final String str8 = str5;
            c = 0;
            str3 = com.pushsdk.a.d;
            try {
                bdVar.d(new View.OnClickListener(this, bdVar, context, i2, jSONObject2, optString4, str4, str8, optString2, str7, jSONObject, fVar) { // from class: com.xunmeng.pinduoduo.timeline.service.bo

                    /* renamed from: a  reason: collision with root package name */
                    private final TimelineServiceImpl f24793a;
                    private final com.xunmeng.pinduoduo.timeline.a.bd b;
                    private final Context c;
                    private final int d;
                    private final JSONObject e;
                    private final String f;
                    private final String g;
                    private final String h;
                    private final String i;
                    private final String j;
                    private final JSONObject k;
                    private final com.xunmeng.pinduoduo.timeline.extension.interfaces.f l;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24793a.lambda$shareTimeline$3$TimelineServiceImpl(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24793a = this;
                        this.b = bdVar;
                        this.c = context;
                        this.d = i2;
                        this.e = jSONObject2;
                        this.f = optString4;
                        this.g = str4;
                        this.h = str8;
                        this.i = optString2;
                        this.j = str7;
                        this.k = jSONObject;
                        this.l = fVar;
                    }
                });
                bdVar.show();
                com.xunmeng.pinduoduo.timeline.share.n.a().b(i3, com.xunmeng.pinduoduo.social.common.util.bn.a(context), str3);
            } catch (Exception e) {
                e = e;
                ThrowableExtension.printStackTrace(e);
                Object[] objArr = new Object[1];
                objArr[c] = com.xunmeng.pinduoduo.aop_defensor.l.s(e);
                PLog.logE(str3, "\u0005\u00075oS\u0005\u0007%s", str2, objArr);
                if (fVar != null) {
                    fVar.c(e);
                }
            }
        } catch (Exception e2) {
            e = e2;
            str2 = "0";
            c = 0;
            str3 = com.pushsdk.a.d;
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void showContactFriendChatShareDialog(Context context, String str, JSONObject jSONObject, String str2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sN", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JSONObject lambda$getTimelineChatPanel$9$TimelineServiceImpl(String str) {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(str);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$shareTimeline$1$TimelineServiceImpl(Context context, com.xunmeng.pinduoduo.timeline.a.bd bdVar, com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar, View view) {
        com.xunmeng.pinduoduo.basekit.util.v.a(context, view);
        bdVar.dismiss();
        if (fVar != null) {
            fVar.c(null);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075v5", "0");
        }
        com.xunmeng.pinduoduo.timeline.share.n.a().c("cancel", "timeline_share");
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void getMomentsEntryStatus(final Context context, final String str, final ModuleServiceCallback<String> moduleServiceCallback) {
        if (!com.aimi.android.common.auth.b.K()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("education_tip", ImString.get(R.string.app_timeline_goods_mark_edu_tip));
            jsonObject.addProperty("entry_status", (Number) 0);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ru\u0005\u0007%s", "0", jsonObject);
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(jsonObject.toString());
                return;
            }
            return;
        }
        getTimelinePublish(context, new ModuleServiceCallback(this, moduleServiceCallback, str, context) { // from class: com.xunmeng.pinduoduo.timeline.service.bs

            /* renamed from: a  reason: collision with root package name */
            private final TimelineServiceImpl f24797a;
            private final ModuleServiceCallback b;
            private final String c;
            private final Context d;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f24797a.lambda$getMomentsEntryStatus$7$TimelineServiceImpl(this.b, this.c, this.d, (Pair) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24797a = this;
                this.b = moduleServiceCallback;
                this.c = str;
                this.d = context;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str2, String str3) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void getTimelineChatPanel(final Context context, final String str, final JSONObject jSONObject, final com.xunmeng.pinduoduo.timeline.extension.interfaces.a aVar) {
        if (com.xunmeng.pinduoduo.timeline.share.e.a.j(str) && aVar != null) {
            aVar.g();
            if (AbTest.instance().isFlowControl("ab_timeline_enable_forbidden_return_6440", true)) {
                return;
            }
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(str).h(bu.f24799a).h(bk.f24789a).h(bl.f24790a).j(0));
        if (com.xunmeng.pinduoduo.timeline.b.ap.am() && b == 14) {
            com.xunmeng.pinduoduo.timeline.share.e.a.a(context, str, jSONObject, aVar);
        } else {
            showTimeline(context, new ModuleServiceCallback(context, str, jSONObject, aVar) { // from class: com.xunmeng.pinduoduo.timeline.service.bm

                /* renamed from: a  reason: collision with root package name */
                private final Context f24791a;
                private final String b;
                private final JSONObject c;
                private final com.xunmeng.pinduoduo.timeline.extension.interfaces.a d;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    TimelineServiceImpl.lambda$getTimelineChatPanel$12$TimelineServiceImpl(this.f24791a, this.b, this.c, this.d, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24791a = context;
                    this.b = str;
                    this.c = jSONObject;
                    this.d = aVar;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void getTimelinePublish(Context context, final ModuleServiceCallback<Pair<JSONObject, Integer>> moduleServiceCallback) {
        int z;
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.timeline.badge.a.m().A())) {
            z = com.xunmeng.pinduoduo.timeline.badge.a.m().x();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075oh\u0005\u0007%s", "0", Integer.valueOf(z));
        } else {
            z = com.xunmeng.pinduoduo.timeline.badge.a.m().z();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075oi\u0005\u0007%s", "0", Integer.valueOf(z));
        }
        Object obj = null;
        if (z != -1 && z != 0) {
            Pair<JSONObject, Integer> pair = new Pair<>(null, Integer.valueOf(z));
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(pair);
                return;
            }
            return;
        }
        HttpCall.Builder url = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.X());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        }
        url.tag(obj).callbackOnMain(true).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new dv<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl.1
            @Override // com.xunmeng.pinduoduo.timeline.service.dv
            /* renamed from: c */
            public void d(int i, JSONObject jSONObject) {
                if (jSONObject != null) {
                    int optInt = jSONObject.optInt("timeline_publish", -2);
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(new Pair(jSONObject, Integer.valueOf(com.xunmeng.pinduoduo.timeline.extension.interfaces.g.a(optInt))));
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, 0));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, 0));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public int getTimelineState() {
        return com.xunmeng.pinduoduo.timeline.badge.a.m().z();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public boolean isDeductTypeExisted() {
        return di.al();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public boolean isDeductTypeWx() {
        if (di.aj() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public boolean isSensitivePeople() {
        return a.a().i();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void onHomePageRegister() {
        com.xunmeng.pinduoduo.timeline.badge.a.m().o();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void onHomePageUnRegister() {
        com.xunmeng.pinduoduo.timeline.badge.a.m().p();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void queryOrderExist(Context context, String str, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        HttpCall.Builder header = HttpCall.get().method("POST").params(str).header(com.xunmeng.pinduoduo.aj.c.b());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        header.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.Y()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineServiceImpl.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("exist", (Boolean) false);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jsonObject.toString());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("exist", (Boolean) false);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jsonObject.toString());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str2) {
                if (!TextUtils.isEmpty(str2)) {
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(str2);
                        return;
                    }
                    return;
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("exist", (Boolean) false);
                ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                if (moduleServiceCallback3 != null) {
                    moduleServiceCallback3.onAction(jsonObject.toString());
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void shareTimelineChat(Context context, String str, JSONObject jSONObject, com.xunmeng.pinduoduo.timeline.extension.interfaces.f<String> fVar) {
        boolean b = com.xunmeng.pinduoduo.timeline.share.c.a().b(context, str, jSONObject);
        if (fVar != null) {
            if (b) {
                fVar.f(com.pushsdk.a.d);
            } else {
                fVar.c(new Exception());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void showTimeline(final Context context, final ModuleServiceCallback<Boolean> moduleServiceCallback) {
        if (!com.aimi.android.common.auth.b.K()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075oU", "0");
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(false);
                return;
            }
            return;
        }
        getTimelinePublish(context, new ModuleServiceCallback(context, moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.bp

            /* renamed from: a  reason: collision with root package name */
            private final Context f24794a;
            private final ModuleServiceCallback b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                TimelineServiceImpl.lambda$showTimeline$4$TimelineServiceImpl(this.f24794a, this.b, (Pair) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24794a = context;
                this.b = moduleServiceCallback;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService
    public void momentsChatReport(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        com.xunmeng.pinduoduo.social.common.util.z.d(context, str, str2, str3, str4, str5, str6, str7);
    }
}
