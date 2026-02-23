package com.xunmeng.pinduoduo.timeline.service;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService;
import com.xunmeng.pinduoduo.chat.api.service.message.UserInfoEntity;
import com.xunmeng.pinduoduo.social.common.badge.NoticeEntity;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.CommentResp;
import com.xunmeng.pinduoduo.timeline.entity.InviteFriendsResponse;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecData;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionModuleResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentBirthdayResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentListData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentsGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentsMallListResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.entity.RpAssistantModuleData;
import com.xunmeng.pinduoduo.timeline.entity.UserNameResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.RequestScene;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindResp;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindUpdateResp;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineInternalServiceImpl implements TimelineInternalService {
    public static com.android.efix.a efixTag;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends CMTCallback<MomentResp> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24698a;

        AnonymousClass2(ModuleServiceCallback moduleServiceCallback) {
            this.f24698a = moduleServiceCallback;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            ModuleServiceCallback moduleServiceCallback = this.f24698a;
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(new MomentResp());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (this.f24698a != null) {
                MomentResp momentResp = new MomentResp();
                momentResp.setError(httpError);
                this.f24698a.onAction(momentResp);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, MomentResp momentResp) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentResp).h(f.f24844a).f(g.b);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentResp).h(h.f24845a).f(i.b);
            ModuleServiceCallback moduleServiceCallback = this.f24698a;
            if (moduleServiceCallback != null) {
                if (momentResp != null) {
                    moduleServiceCallback.onAction(momentResp);
                } else {
                    moduleServiceCallback.onAction(new MomentResp());
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$23  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass23 extends CMTCallback<MomentResp> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f24702a;
        final /* synthetic */ ModuleServiceCallback b;

        AnonymousClass23(Context context, ModuleServiceCallback moduleServiceCallback) {
            this.f24702a = context;
            this.b = moduleServiceCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void e(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(ModuleServiceCallback moduleServiceCallback, MomentResp momentResp) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(momentResp);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, final MomentResp momentResp) {
            if (momentResp != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentResp.getList())) {
                com.xunmeng.pinduoduo.timeline.b.av.c(momentResp.getList());
                momentResp.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(this.f24702a, momentResp.getList()));
            }
            final ModuleServiceCallback moduleServiceCallback = this.b;
            com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(moduleServiceCallback, momentResp) { // from class: com.xunmeng.pinduoduo.timeline.service.s

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24853a;
                private final MomentResp b;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass23.g(this.f24853a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24853a = moduleServiceCallback;
                    this.b = momentResp;
                }
            }, "TimelineService#requestOtherMomentListOnSuccess");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            final ModuleServiceCallback moduleServiceCallback = this.b;
            com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.t

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24854a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass23.f(this.f24854a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24854a = moduleServiceCallback;
                }
            }, "TimelineService#requestOtherMomentListonFailure");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            final ModuleServiceCallback moduleServiceCallback = this.b;
            com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.u

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24855a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass23.e(this.f24855a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24855a = moduleServiceCallback;
                }
            }, "TimelineService#requestOtherMomentListonResponseError");
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$24  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass24 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24703a;

        AnonymousClass24(ModuleServiceCallback moduleServiceCallback) {
            this.f24703a = moduleServiceCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void d(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void e(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ModuleServiceCallback moduleServiceCallback, JSONObject jSONObject) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(jSONObject);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            JSONObject jSONObject2;
            final JSONObject jSONObject3 = new JSONObject();
            NoticeEntity noticeEntity = (NoticeEntity) JSONFormatUtils.fromJson(jSONObject, NoticeEntity.class);
            if (noticeEntity != null) {
                try {
                    String json = JSONFormatUtils.toJson(noticeEntity.getEntrance());
                    noticeEntity.setEntranceJSON(com.xunmeng.pinduoduo.aop_defensor.k.a(json));
                    PLog.logI("Timeline.TimelineInternalServiceImpl", "getTimelineNotice entrance = " + json, "0");
                    String json2 = JSONFormatUtils.toJson(noticeEntity.getEntranceTab());
                    noticeEntity.setEntranceTabJSON(com.xunmeng.pinduoduo.aop_defensor.k.a(json2));
                    PLog.logI("Timeline.TimelineInternalServiceImpl", "getTimelineNotice entranceTab = " + json2, "0");
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            if (jSONObject != null) {
                jSONObject2 = jSONObject.optJSONObject("track_map");
            } else {
                jSONObject2 = null;
            }
            try {
                jSONObject3.put("entry_response", noticeEntity);
                jSONObject3.put("entry_track_map", jSONObject2);
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.f24703a;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#getTimelineNotice#onResponseSuccess", new Runnable(moduleServiceCallback, jSONObject3) { // from class: com.xunmeng.pinduoduo.timeline.service.v

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24856a;
                private final JSONObject b;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass24.f(this.f24856a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24856a = moduleServiceCallback;
                    this.b = jSONObject3;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.f24703a;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#getTimelineNotice#onFailure", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.x

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24858a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass24.d(this.f24858a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24858a = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.f24703a;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#getTimelineNotice#onResponseError", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.w

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24857a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass24.e(this.f24857a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24857a = moduleServiceCallback;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$26  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass26 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24705a;
        final /* synthetic */ JsonObject b;
        final /* synthetic */ String c;

        AnonymousClass26(ModuleServiceCallback moduleServiceCallback, JsonObject jsonObject, String str) {
            this.f24705a = moduleServiceCallback;
            this.b = jsonObject;
            this.c = str;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            if (this.f24705a != null) {
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(y.f24859a).j(com.pushsdk.a.d);
                if (!TextUtils.isEmpty(str)) {
                    this.b.addProperty("sync_status", (Number) 1);
                    com.google.gson.k kVar = new com.google.gson.k();
                    JsonObject asJsonObject = kVar.a(this.c).getAsJsonObject();
                    JSONArray jSONArray = (JSONArray) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(z.f24860a).j(null);
                    if (jSONArray != null) {
                        this.b.add("emojis", kVar.a(jSONArray.toString()).getAsJsonArray());
                    }
                    this.b.add("sync_request", asJsonObject);
                    this.b.addProperty("sync_id", str);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075nV\u0005\u0007%s", "0", this.b);
                    this.f24705a.onAction(this.b.toString());
                    return;
                }
                this.b.addProperty("sync_status", (Number) 0);
                this.b.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075o1\u0005\u0007%s", "0", this.b);
                this.f24705a.onAction(this.b.toString());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (this.f24705a != null) {
                this.b.addProperty("sync_status", (Number) 0);
                this.b.addProperty("error_toast", ImString.get(R.string.app_social_common_base_request_fail));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oB\u0005\u0007%s", "0", this.b);
                this.f24705a.onAction(this.b.toString());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (httpError != null && this.f24705a != null) {
                this.b.addProperty("sync_status", (Number) 0);
                this.b.addProperty("error_toast", httpError.getError_msg());
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075o2\u0005\u0007%s", "0", this.b);
                this.f24705a.onAction(this.b.toString());
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$28  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass28 extends CMTCallback<MomentsUserProfileInfo> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f24707a;
        final /* synthetic */ ModuleServiceCallback b;

        AnonymousClass28(Context context, ModuleServiceCallback moduleServiceCallback) {
            this.f24707a = context;
            this.b = moduleServiceCallback;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, MomentsUserProfileInfo momentsUserProfileInfo) {
            if (momentsUserProfileInfo != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsUserProfileInfo.getList())) {
                com.xunmeng.pinduoduo.timeline.b.av.c(momentsUserProfileInfo.getList());
                momentsUserProfileInfo.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(this.f24707a, momentsUserProfileInfo.getList()));
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentsUserProfileInfo).h(aa.f24761a).f(ab.b);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentsUserProfileInfo).h(ac.f24762a).f(ad.b);
            ModuleServiceCallback moduleServiceCallback = this.b;
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(momentsUserProfileInfo);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            ModuleServiceCallback moduleServiceCallback = this.b;
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            ModuleServiceCallback moduleServiceCallback = this.b;
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 extends com.xunmeng.pinduoduo.router.preload.c<MomentResp> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24709a;

        AnonymousClass3(ModuleServiceCallback moduleServiceCallback) {
            this.f24709a = moduleServiceCallback;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            ModuleServiceCallback moduleServiceCallback = this.f24709a;
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(new MomentResp());
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (this.f24709a != null) {
                MomentResp momentResp = new MomentResp();
                momentResp.setError(httpError);
                this.f24709a.onAction(momentResp);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, MomentResp momentResp) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentResp).h(j.f24846a).f(k.b);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentResp).h(l.f24847a).f(m.b);
            ModuleServiceCallback moduleServiceCallback = this.f24709a;
            if (moduleServiceCallback != null) {
                if (momentResp != null) {
                    moduleServiceCallback.onAction(momentResp);
                } else {
                    moduleServiceCallback.onAction(new MomentResp());
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$33  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass33 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24713a;

        AnonymousClass33(ModuleServiceCallback moduleServiceCallback) {
            this.f24713a = moduleServiceCallback;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, final JSONObject jSONObject) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nQ", "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24713a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(jSONObject) { // from class: com.xunmeng.pinduoduo.timeline.service.ae
                private final JSONObject b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((ModuleServiceCallback) obj).onAction(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = jSONObject;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nR", "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24713a).f(af.b);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            super.onResponseError(i, httpError);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nS", "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24713a).f(ag.b);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$36  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass36 extends CMTCallback<UserNameResponse> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ModuleServiceCallback f24716a;
        final /* synthetic */ String b;

        AnonymousClass36(ModuleServiceCallback moduleServiceCallback, String str) {
            this.f24716a = moduleServiceCallback;
            this.b = str;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, final UserNameResponse userNameResponse) {
            String jsonElement;
            if (userNameResponse != null && userNameResponse.isSuccess()) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24716a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(userNameResponse) { // from class: com.xunmeng.pinduoduo.timeline.service.ah
                    private final UserNameResponse b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((ModuleServiceCallback) obj).onAction(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = userNameResponse;
                    }
                });
                UserInfoEntity userInfoEntity = new UserInfoEntity();
                userInfoEntity.setUid(this.b);
                userInfoEntity.setNickName(userNameResponse.getNickname());
                String str = null;
                if (userNameResponse.getNicknamePinyin() == null) {
                    jsonElement = null;
                } else {
                    jsonElement = userNameResponse.getNicknamePinyin().toString();
                }
                userInfoEntity.setNickNamePinyin(jsonElement);
                userInfoEntity.setRemarkName(userNameResponse.getDisplayName());
                if (userNameResponse.getDisplayNamePinyin() != null) {
                    str = userNameResponse.getDisplayNamePinyin().toString();
                }
                userInfoEntity.setRemarkNamePinyin(str);
                ((IMsgExternalService) Router.build("route_app_chat_message_service").getGlobalService(IMsgExternalService.class)).refreshUserInfo(Collections.singletonList(userInfoEntity));
                return;
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24716a).f(ai.b);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24716a).f(ak.b);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24716a).f(aj.b);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$40  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass40 extends CMTCallback<MomentsListResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f24721a;
        final /* synthetic */ Context b;
        final /* synthetic */ ModuleServiceCallback c;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, final MomentsListResponse momentsListResponse) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), momentsListResponse}, this, f24721a, false, 17548).f1422a) {
                return;
            }
            if (momentsListResponse != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList())) {
                com.xunmeng.pinduoduo.timeline.b.av.b(momentsListResponse.getMomentList());
                momentsListResponse.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(this.b, momentsListResponse.getMomentList()));
            }
            if (momentsListResponse != null) {
                momentsListResponse.setTimelineType(1);
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestMomentListonResponseSuccess", new Runnable(momentsListResponse, moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.am

                /* renamed from: a  reason: collision with root package name */
                private final MomentsListResponse f24764a;
                private final ModuleServiceCallback b;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass40.h(this.f24764a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24764a = momentsListResponse;
                    this.b = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f24721a, false, 17550).f1422a) {
                return;
            }
            PLog.e("Timeline.TimelineInternalServiceImpl", "requestMomentList onFailure:", exc);
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestMomentList#onFailure", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.an

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24765a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass40.g(this.f24765a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24765a = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f24721a, false, 17551).f1422a) {
                return;
            }
            PLog.logI("Timeline.TimelineInternalServiceImpl", "requestMomentList onResponseError: code = " + i + ", httpError = " + httpError, "0");
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestMomentList#onResponseError", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.ao

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24766a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass40.f(this.f24766a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24766a = moduleServiceCallback;
                }
            });
        }

        AnonymousClass40(Context context, ModuleServiceCallback moduleServiceCallback) {
            this.b = context;
            this.c = moduleServiceCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(MomentsListResponse momentsListResponse, ModuleServiceCallback moduleServiceCallback) {
            String selfScid;
            if (momentsListResponse != null && (selfScid = momentsListResponse.getSelfScid()) != null) {
                com.xunmeng.pinduoduo.timeline.manager.q.n().b = selfScid;
                com.xunmeng.pinduoduo.timeline.extension.b.b.c(selfScid);
            }
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(momentsListResponse);
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$52  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass52 extends CMTCallback<MomentsListResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f24734a;
        final /* synthetic */ Context b;
        final /* synthetic */ ModuleServiceCallback c;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, final MomentsListResponse momentsListResponse) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), momentsListResponse}, this, f24734a, false, 17593).f1422a) {
                return;
            }
            if (momentsListResponse != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList())) {
                com.xunmeng.pinduoduo.timeline.b.av.b(momentsListResponse.getMomentList());
                momentsListResponse.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(this.b, momentsListResponse.getMomentList()));
            }
            if (momentsListResponse != null) {
                momentsListResponse.setTimelineType(2);
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMomentList#onResponseSuccess", new Runnable(momentsListResponse, moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.ap

                /* renamed from: a  reason: collision with root package name */
                private final MomentsListResponse f24767a;
                private final ModuleServiceCallback b;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass52.h(this.f24767a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24767a = momentsListResponse;
                    this.b = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f24734a, false, 17596).f1422a) {
                return;
            }
            PLog.e("Timeline.TimelineInternalServiceImpl", "requestRecMomentList onFailure:", exc);
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMomentList#onFailure", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.aq

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24768a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass52.g(this.f24768a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24768a = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f24734a, false, 17598).f1422a) {
                return;
            }
            PLog.logI("Timeline.TimelineInternalServiceImpl", "requestRecMomentList onResponseError: code = " + i + ", httpError = " + httpError, "0");
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMomentList#onResponseError", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.ar

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24769a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass52.f(this.f24769a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24769a = moduleServiceCallback;
                }
            });
        }

        AnonymousClass52(Context context, ModuleServiceCallback moduleServiceCallback) {
            this.b = context;
            this.c = moduleServiceCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(MomentsListResponse momentsListResponse, ModuleServiceCallback moduleServiceCallback) {
            String selfScid;
            if (momentsListResponse != null && (selfScid = momentsListResponse.getSelfScid()) != null) {
                com.xunmeng.pinduoduo.timeline.manager.q.n().b = selfScid;
                com.xunmeng.pinduoduo.timeline.extension.b.b.c(selfScid);
            }
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(momentsListResponse);
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$57  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass57 extends CMTCallback<MomentsListResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f24739a;
        final /* synthetic */ Context b;
        final /* synthetic */ ModuleServiceCallback c;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, final MomentsListResponse momentsListResponse) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), momentsListResponse}, this, f24739a, false, 17619).f1422a) {
                return;
            }
            if (momentsListResponse != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList())) {
                com.xunmeng.pinduoduo.timeline.b.av.b(momentsListResponse.getMomentList());
                com.xunmeng.pinduoduo.timeline.k.b.b(momentsListResponse.getMomentList());
                momentsListResponse.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(this.b, momentsListResponse.getMomentList()));
            }
            if (momentsListResponse != null) {
                momentsListResponse.setTimelineType(3);
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMomentListV2#onResponseSuccess", new Runnable(momentsListResponse, moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.as

                /* renamed from: a  reason: collision with root package name */
                private final MomentsListResponse f24770a;
                private final ModuleServiceCallback b;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass57.h(this.f24770a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24770a = momentsListResponse;
                    this.b = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f24739a, false, 17621).f1422a) {
                return;
            }
            PLog.e("Timeline.TimelineInternalServiceImpl", "requestRecMomentListV2 onFailure:", exc);
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMomentListV2#onFailure", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.at

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24771a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass57.g(this.f24771a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24771a = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f24739a, false, 17623).f1422a) {
                return;
            }
            PLog.logI("Timeline.TimelineInternalServiceImpl", "requestRecMomentListV2 onResponseError: code = " + i + ", httpError = " + httpError, "0");
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.c;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMomentListV2#onResponseError", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.au

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24772a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass57.f(this.f24772a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24772a = moduleServiceCallback;
                }
            });
        }

        AnonymousClass57(Context context, ModuleServiceCallback moduleServiceCallback) {
            this.b = context;
            this.c = moduleServiceCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(MomentsListResponse momentsListResponse, ModuleServiceCallback moduleServiceCallback) {
            String selfScid;
            if (momentsListResponse != null && (selfScid = momentsListResponse.getSelfScid()) != null) {
                com.xunmeng.pinduoduo.timeline.manager.q.n().b = selfScid;
                com.xunmeng.pinduoduo.timeline.extension.b.b.c(selfScid);
            }
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(momentsListResponse);
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$58  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass58 extends CMTCallback<MomentsListResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f24740a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ Context d;
        final /* synthetic */ ModuleServiceCallback e;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: g */
        public void onResponseSuccess(int i, final MomentsListResponse momentsListResponse) {
            Moment moment;
            if (com.android.efix.d.c(new Object[]{new Integer(i), momentsListResponse}, this, f24740a, false, 17625).f1422a) {
                return;
            }
            if (momentsListResponse != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList())) {
                com.xunmeng.pinduoduo.timeline.b.av.b(momentsListResponse.getMomentList());
                com.xunmeng.pinduoduo.timeline.k.b.b(momentsListResponse.getMomentList());
                if (!com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList())) {
                    com.xunmeng.pinduoduo.social.common.util.ai.a(momentsListResponse.getMomentList(), 35);
                }
                if (this.b && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList()) && (moment = (Moment) com.xunmeng.pinduoduo.aop_defensor.l.y(momentsListResponse.getMomentList(), 0)) != null) {
                    moment.setRecHistoryType(this.c);
                    moment.setShowHotTitle(true);
                }
                momentsListResponse.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(this.d, momentsListResponse.getMomentList()));
            }
            if (momentsListResponse != null) {
                momentsListResponse.setTimelineType(3);
                momentsListResponse.setRequestHot(true);
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.e;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMallMomentList#onResponseSuccess", new Runnable(momentsListResponse, moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.av

                /* renamed from: a  reason: collision with root package name */
                private final MomentsListResponse f24773a;
                private final ModuleServiceCallback b;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass58.j(this.f24773a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24773a = momentsListResponse;
                    this.b = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f24740a, false, 17628).f1422a) {
                return;
            }
            PLog.e("Timeline.TimelineInternalServiceImpl", "requestRecMallMomentList onFailure:", exc);
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.e;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMallMomentList#onFailure", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.aw

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24774a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass58.i(this.f24774a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24774a = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f24740a, false, 17631).f1422a) {
                return;
            }
            PLog.logI("Timeline.TimelineInternalServiceImpl", "requestRecMallMomentList onResponseError: code = " + i + ", httpError = " + httpError, "0");
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.e;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#requestRecMallMomentList#onResponseError", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.ax

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24775a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass58.h(this.f24775a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24775a = moduleServiceCallback;
                }
            });
        }

        AnonymousClass58(boolean z, int i, Context context, ModuleServiceCallback moduleServiceCallback) {
            this.b = z;
            this.c = i;
            this.d = context;
            this.e = moduleServiceCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void i(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void j(MomentsListResponse momentsListResponse, ModuleServiceCallback moduleServiceCallback) {
            String selfScid;
            if (momentsListResponse != null && (selfScid = momentsListResponse.getSelfScid()) != null) {
                com.xunmeng.pinduoduo.timeline.manager.q.n().b = selfScid;
                com.xunmeng.pinduoduo.timeline.extension.b.b.c(selfScid);
            }
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(momentsListResponse);
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl$59  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass59 extends CMTCallback<String> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f24741a;
        final /* synthetic */ ModuleServiceCallback b;
        final /* synthetic */ Context c;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public void h(MomentListData momentListData) {
            MomentsListResponse timelineData;
            String selfScid;
            if (com.android.efix.d.c(new Object[]{momentListData}, this, f24741a, false, 17645).f1422a) {
                return;
            }
            if (momentListData != null && (timelineData = momentListData.getTimelineData()) != null && (selfScid = timelineData.getSelfScid()) != null) {
                com.xunmeng.pinduoduo.timeline.manager.q.n().b = selfScid;
                com.xunmeng.pinduoduo.timeline.extension.b.b.c(selfScid);
            }
            ModuleServiceCallback moduleServiceCallback = this.b;
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(momentListData);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, String str) {
            String str2;
            if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f24741a, false, 17649).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.social.common.apm.f b = com.xunmeng.pinduoduo.social.common.apm.f.b();
            if (!TextUtils.isEmpty(str)) {
                str2 = "success";
            } else {
                str2 = "failure";
            }
            b.u(str2);
            final MomentListData momentListData = (MomentListData) JSONFormatUtils.fromJson(str, MomentListData.class);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nI", "0");
            if (momentListData != null) {
                CollectionUtils.removeDuplicate(momentListData.getTimelineAdditionList());
                com.xunmeng.pinduoduo.timeline.b.av.a(momentListData.getTimelineAdditionList());
                Collections.sort(momentListData.getTimelineAdditionList());
                com.xunmeng.pinduoduo.timeline.b.ao.b(this.c, momentListData, true);
                List<MomentModuleData> timelineAdditionList = momentListData.getTimelineAdditionList();
                if (!com.xunmeng.pinduoduo.social.common.util.a.c(timelineAdditionList)) {
                    com.xunmeng.pinduoduo.timeline.b.bj.u(momentListData);
                    momentListData.setModuleSectionModels(com.xunmeng.pinduoduo.timeline.b.be.c(this.c, timelineAdditionList, true));
                }
                MomentsListResponse timelineData = momentListData.getTimelineData();
                if (timelineData != null && !com.xunmeng.pinduoduo.social.common.util.a.c(timelineData.getMomentList())) {
                    com.xunmeng.pinduoduo.social.common.apm.f.b().j(timelineData.getTimelineType());
                    com.xunmeng.pinduoduo.timeline.b.av.b(timelineData.getMomentList());
                    timelineData.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(this.c, timelineData.getMomentList()));
                }
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "TimelineInternalServiceImpl#additionModule#onRealResponseSuccess", new Runnable(this, momentListData) { // from class: com.xunmeng.pinduoduo.timeline.service.ay

                /* renamed from: a  reason: collision with root package name */
                private final TimelineInternalServiceImpl.AnonymousClass59 f24776a;
                private final MomentListData b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f24776a.h(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24776a = this;
                    this.b = momentListData;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f24741a, false, 17653).f1422a) {
                return;
            }
            PLog.e("Timeline.TimelineInternalServiceImpl", "requestMomentListWidthAdditionModules onFailure:", exc);
            com.xunmeng.pinduoduo.social.common.apm.f.b().u("failure");
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.b;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#additionModule#onFailure", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.az

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24777a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass59.g(this.f24777a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24777a = moduleServiceCallback;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f24741a, false, 17655).f1422a) {
                return;
            }
            PLog.logI("Timeline.TimelineInternalServiceImpl", "requestMomentListWidthAdditionModules onResponseError: code = " + i + ", httpError = " + httpError, "0");
            com.xunmeng.pinduoduo.social.common.apm.f.b().u("failure");
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final ModuleServiceCallback moduleServiceCallback = this.b;
            threadPool.uiTask(threadBiz, "TimelineInternalServiceImpl#additionModule#onResponseError", new Runnable(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.service.ba

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f24779a;

                @Override // java.lang.Runnable
                public void run() {
                    TimelineInternalServiceImpl.AnonymousClass59.f(this.f24779a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24779a = moduleServiceCallback;
                }
            });
        }

        AnonymousClass59(ModuleServiceCallback moduleServiceCallback, Context context) {
            this.b = moduleServiceCallback;
            this.c = context;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(ModuleServiceCallback moduleServiceCallback) {
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void batchOperateRecFriend(Context context, List<String> list, List<String> list2, com.xunmeng.pinduoduo.social.common.service.a<JSONObject> aVar) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, list, list2, aVar}, this, efixTag, false, 17656).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            if (list != null && !list.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    jSONArray.put((String) V.next());
                }
            }
            jSONObject.put("accept_scid_list", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            if (list2 != null && !list2.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                while (V2.hasNext()) {
                    jSONArray2.put((String) V2.next());
                }
            }
            jSONObject.put("add_scid_list", jSONArray2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aB()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(aVar).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void batchQueryRecFriend(Context context, String str, String str2, int i, final ModuleServiceCallback<LittleFriendRecData> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, str2, new Integer(i), moduleServiceCallback}, this, efixTag, false, 17657).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rec_frnd_scene", RequestScene.TlFriendRecOptimize.scene);
            jSONObject.put("rec_frnd_limit", i);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("last_scid", str2);
            }
            jSONObject.put("rec_frnd_list_id", str);
            jSONObject.put("neighbor_rec_list_id", str);
            jSONObject.put("location_scene", "pinxiaoquan");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.social.common.constant.a.o()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<LittleFriendRecData>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.32
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, LittleFriendRecData littleFriendRecData) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(littleFriendRecData);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void blessBirthday(Context context, String str, ConversationInfo conversationInfo, long j, final ModuleServiceCallback<MomentBirthdayResponse> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, conversationInfo, new Long(j), moduleServiceCallback}, this, efixTag, false, 17672).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("to_scid", str);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", conversationInfo.getType());
            jSONObject2.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, conversationInfo.getContent());
            jSONObject2.put("sub_type", conversationInfo.getSubType());
            jSONArray.put(jSONObject2);
            jSONObject.put("conversation_info", jSONArray);
            jSONObject.put(Consts.PAGE_SOURCE, 1);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, 73);
            jSONObject.put("birthday_zero_seconds", j);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aR()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<MomentBirthdayResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.47
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MomentBirthdayResponse momentBirthdayResponse) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(momentBirthdayResponse);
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

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void changeRemarkName(Context context, String str, String str2, String str3, ModuleServiceCallback<UserNameResponse> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, str2, str3, moduleServiceCallback}, this, efixTag, false, 17662).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "remark_name", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str3);
        HttpCall.Builder header = HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.timeline.constant.b.V()).params(hashMap).header(com.xunmeng.pinduoduo.aj.c.b());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        header.tag(obj).callback(new AnonymousClass36(moduleServiceCallback, str)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void deleteInteraction(Object obj, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17651).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).params(str).url(com.xunmeng.pinduoduo.timeline.constant.b.au()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.30
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null && httpError != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void deleteMoment(Context context, long j, final String str, final ModuleServiceCallback<Boolean> moduleServiceCallback) {
        String str2;
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, moduleServiceCallback}, this, efixTag, false, 17612).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timestamp", Long.valueOf(j));
        if (!TextUtils.isEmpty(str)) {
            str2 = str;
        } else {
            str2 = com.pushsdk.a.d;
        }
        jsonObject.addProperty("broadcast_sn", str2);
        final String a2 = com.xunmeng.pinduoduo.social.common.util.bn.a(context);
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.N()).params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.6
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                boolean optBoolean = jSONObject.optBoolean("executed");
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(Boolean.valueOf(optBoolean));
                }
                com.xunmeng.pinduoduo.timeline.k.a.a.a(a2, str, CommandConfig.VIDEO_DUMP, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onError(-1, com.pushsdk.a.d);
                }
                com.xunmeng.pinduoduo.timeline.k.a.a.a(a2, str, -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(n.f24848a).j(-1));
                String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(o.f24849a).j(com.pushsdk.a.d);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onError(b, str3);
                }
                com.xunmeng.pinduoduo.timeline.k.a.a.a(a2, str, b, str3);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void followMall(long j, Context context, final ModuleServiceCallback<Boolean> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{new Long(j), context, moduleServiceCallback}, this, efixTag, false, 17674).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", j);
            jSONObject.put("like_from", 106001);
        } catch (JSONException e) {
            PLog.e("Timeline.TimelineInternalServiceImpl", "followMall", e);
        }
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aV()).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.49
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str) {
                PLog.logI("Timeline.TimelineInternalServiceImpl", "followMall: onResponseSuccess code = " + i + ", response = " + str, "0");
                if (str != null) {
                    moduleServiceCallback.onAction(true);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                PLog.logI("Timeline.TimelineInternalServiceImpl", "followMall: onErrorWithOriginResponse code = " + i + ", httpError = " + httpError, "0");
                moduleServiceCallback.onAction(false);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.e("Timeline.TimelineInternalServiceImpl", "followMall: onFailure", exc);
                moduleServiceCallback.onAction(false);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void getCardInfo(Object obj, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17639).f1422a) {
            return;
        }
        HttpCall.get().method("POST").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.U()).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.21
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject != null) {
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(jSONObject);
                        return;
                    }
                    return;
                }
                ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                if (moduleServiceCallback3 != null) {
                    moduleServiceCallback3.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void getMoments(Object obj, String str, final ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17638).f1422a) {
            return;
        }
        HttpCall.get().method("POST").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.C()).params(str).requestTimeout(VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.20
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MomentResp momentResp) {
                if (momentResp != null) {
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(momentResp);
                        return;
                    }
                    return;
                }
                ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                if (moduleServiceCallback3 != null) {
                    moduleServiceCallback3.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void getSyncContentStatus(Context context, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, moduleServiceCallback}, this, efixTag, false, 17643).f1422a) {
            return;
        }
        HttpCall.Builder params = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.ac()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str);
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.25
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void getTimelineNotice(Context context, String str, ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, moduleServiceCallback}, this, efixTag, false, 17641).f1422a) {
            return;
        }
        HttpCall.Builder callbackOnMain = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.D()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callbackOnMain(false);
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        callbackOnMain.tag(obj).callback(new AnonymousClass24(moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void getTimelinePublish(Context context, boolean z, boolean z2, final ModuleServiceCallback<Pair<JSONObject, Integer>> moduleServiceCallback) {
        int z3;
        if (com.android.efix.d.c(new Object[]{context, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), moduleServiceCallback}, this, efixTag, false, 17539).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.timeline.badge.a.m().A())) {
            z3 = com.xunmeng.pinduoduo.timeline.badge.a.m().x();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nX\u0005\u0007%s", "0", Integer.valueOf(z3));
        } else {
            z3 = com.xunmeng.pinduoduo.timeline.badge.a.m().z();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nZ\u0005\u0007%s", "0", Integer.valueOf(z3));
        }
        Object obj = null;
        if (z3 != -1 && z3 != 0 && !z2) {
            Pair<JSONObject, Integer> pair = new Pair<>(null, Integer.valueOf(z3));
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
        url.tag(obj).callbackOnMain(z).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new dv<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.4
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void ignoreAllMall(Object obj, boolean z, int i, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), moduleServiceCallback}, this, efixTag, false, 17676).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", false);
            jSONObject.put("type", 10010);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aU()).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.51
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2;
                if (jSONObject2 != null && jSONObject2.optBoolean("executed") && (moduleServiceCallback2 = moduleServiceCallback) != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str) {
                super.onErrorWithOriginResponse(i2, httpError, str);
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void ignoreSingleMall(Object obj, String str, int i, int i2, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, new Integer(i), new Integer(i2), moduleServiceCallback}, this, efixTag, false, 17675).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", str);
            jSONObject.put("status", i);
            jSONObject.put("type", i2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aT()).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.50
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2;
                if (jSONObject2 != null && jSONObject2.optBoolean("executed") && (moduleServiceCallback2 = moduleServiceCallback) != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i3, HttpError httpError, String str2) {
                super.onErrorWithOriginResponse(i3, httpError, str2);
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void markMomentsUnread(Object obj, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, moduleServiceCallback}, this, efixTag, false, 17594).f1422a) {
            return;
        }
        HttpCall.get().method("get").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.F()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.60
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void markRemindsRead(Object obj, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, moduleServiceCallback}, this, efixTag, false, 17599).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.J()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.62
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onError(0, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    if (httpError != null) {
                        moduleServiceCallback2.onError(httpError.getError_code(), httpError.getError_msg());
                    } else {
                        moduleServiceCallback2.onError(0, com.pushsdk.a.d);
                    }
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void markTimelineInteractionRead(Object obj, String str, String str2, long j, Integer num, final ModuleServiceCallback<Boolean> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, str2, new Long(j), num, moduleServiceCallback}, this, efixTag, false, 17636).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("broadcast_sn", str);
            jSONObject.put("scid", str2);
            jSONObject.put("timestamp", j);
            if (num != null) {
                jSONObject.put(Consts.PAGE_SOURCE, num);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("POST").tag(obj).params(jSONObject.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.B()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.19
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (jSONObject2 != null) {
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(Boolean.valueOf(jSONObject2.optBoolean("executed")));
                        return;
                    }
                    return;
                }
                ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                if (moduleServiceCallback3 != null) {
                    moduleServiceCallback3.onAction(false);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(false);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(false);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void postComment(final Fragment fragment, final String str, final ModuleServiceCallback<Pair<JSONObject, HttpError>> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{fragment, str, moduleServiceCallback}, this, efixTag, false, 17582).f1422a) {
            return;
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (fragment instanceof BaseFragment) {
            obj = ((BaseFragment) fragment).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.social.common.constant.a.b()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.56
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject != null) {
                    if (jSONObject.optBoolean("executed")) {
                        ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                        if (moduleServiceCallback2 != null) {
                            moduleServiceCallback2.onAction(new Pair(jSONObject, null));
                        }
                        HttpError httpError = new HttpError();
                        httpError.setError_code(CommandConfig.VIDEO_DUMP);
                        TimelineInternalServiceImpl.this.report(fragment, str, httpError);
                        return;
                    }
                    ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                    if (moduleServiceCallback3 != null) {
                        moduleServiceCallback3.onAction(new Pair(null, null));
                    }
                    HttpError httpError2 = new HttpError();
                    httpError2.setError_code(-1);
                    TimelineInternalServiceImpl.this.report(fragment, str, httpError2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                HttpError httpError = new HttpError();
                httpError.setError_code(-1);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, httpError));
                }
                TimelineInternalServiceImpl.this.report(fragment, str, httpError);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, httpError));
                }
                TimelineInternalServiceImpl.this.report(fragment, str, httpError);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void publishQuestion(final Context context, String str, String str2, List<User> list, final com.xunmeng.pinduoduo.timeline.extension.interfaces.f<String> fVar) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, str2, list, fVar}, this, efixTag, false, 17664).f1422a) {
            return;
        }
        try {
            if (str != null && str2 != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (User user : list) {
                        if (user != null && !TextUtils.isEmpty(user.getScid())) {
                            jSONArray.put(user.getScid());
                        }
                    }
                    jSONObject.put("content_type", 11);
                    jSONObject.put("content_id", str);
                    jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str2);
                    jSONObject.put("remind_scid_list", jSONArray);
                    jSONObject.put(Consts.PAGE_SOURCE, 29);
                    jSONObject.put("social_request_id", com.xunmeng.pinduoduo.social.common.util.ac.a());
                } catch (JSONException unused) {
                }
                HttpCall.Builder header = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.m()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b());
                if (context instanceof BaseActivity) {
                    obj = ((BaseActivity) context).requestTag();
                } else {
                    obj = null;
                }
                header.tag(obj).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.38
                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: d */
                    public void onResponseSuccess(int i, JSONObject jSONObject2) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nK", "0");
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
                            fVar3.f((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject2).h(al.f24763a).j(com.pushsdk.a.d));
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        if (exc != null) {
                            PLog.logE(com.pushsdk.a.d, "\u0005\u00075of\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                            if (fVar2 != null) {
                                fVar2.c(exc);
                            }
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onResponseError(int i, HttpError httpError) {
                        if (httpError != null) {
                            PLog.logE(com.pushsdk.a.d, "\u0005\u00075oe\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(httpError.getError_code()), httpError.getError_msg());
                            com.xunmeng.pinduoduo.timeline.extension.interfaces.f fVar2 = fVar;
                            if (fVar2 != null) {
                                fVar2.c(new RuntimeException(Consts.ERRPR_CODE + httpError.getError_code()));
                            }
                        }
                    }
                }).build().execute();
            } else if (fVar != null) {
                fVar.c(new RuntimeException("goodsId or question is null"));
            }
        } catch (Exception e) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075p7\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            if (fVar != null) {
                fVar.c(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void queryBrowseHistoryList(Object obj, final ModuleServiceCallback<Pair<MomentsGoodsListResponse, Integer>> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, moduleServiceCallback}, this, efixTag, false, 17629).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.u()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsGoodsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.15
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MomentsGoodsListResponse momentsGoodsListResponse) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(momentsGoodsListResponse, 0));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, -1));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null && httpError != null) {
                    moduleServiceCallback2.onAction(new Pair(null, Integer.valueOf(httpError.getError_code())));
                }
            }
        }).build().execute();
    }

    public void queryCommentsGoodsList(String str, int i, Object obj, final ModuleServiceCallback<Pair<MomentsGoodsListResponse, Integer>> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), obj, moduleServiceCallback}, this, efixTag, false, 17632).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key_words", str);
        jsonObject.addProperty("offset", Integer.valueOf(i));
        jsonObject.addProperty("size", (Number) 20);
        HttpCall.get().method("post").tag(obj).params(jsonObject.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.r()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsGoodsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.17
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, MomentsGoodsListResponse momentsGoodsListResponse) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(momentsGoodsListResponse, 0));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, -1));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    Pair pair = null;
                    if (httpError != null) {
                        pair = new Pair(null, Integer.valueOf(httpError.getError_code()));
                    }
                    moduleServiceCallback2.onAction(pair);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void queryFavoriteMallList(Object obj, int i, int i2, final ModuleServiceCallback<Pair<MomentsMallListResponse, Integer>> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, new Integer(i), new Integer(i2), moduleServiceCallback}, this, efixTag, false, 17648).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("offset", Integer.valueOf(i));
        jsonObject.addProperty("size", Integer.valueOf(i2));
        HttpCall.get().method("post").tag(obj).params(jsonObject.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.at()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsMallListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.29
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, MomentsMallListResponse momentsMallListResponse) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(momentsMallListResponse, 0));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, -1));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null && httpError != null) {
                    moduleServiceCallback2.onAction(new Pair(null, Integer.valueOf(httpError.getError_code())));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void queryGoodsCollectionList(Object obj, int i, final ModuleServiceCallback<Pair<MomentsGoodsListResponse, Integer>> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, new Integer(i), moduleServiceCallback}, this, efixTag, false, 17627).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("offset", Integer.valueOf(i));
        jsonObject.addProperty("size", (Number) 20);
        HttpCall.get().method("post").tag(obj).params(jsonObject.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.p()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsGoodsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.14
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, MomentsGoodsListResponse momentsGoodsListResponse) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(momentsGoodsListResponse, 0));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, -1));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null && httpError != null) {
                    moduleServiceCallback2.onAction(new Pair(null, Integer.valueOf(httpError.getError_code())));
                }
            }
        }).build().execute();
    }

    public void queryNewCommentsGoodsList(String str, String str2, boolean z, String str3, Object obj, final ModuleServiceCallback<Pair<MomentsGoodsListResponse, Integer>> moduleServiceCallback) {
        String s;
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0), str3, obj, moduleServiceCallback}, this, efixTag, false, 17634).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key_words", str);
        jsonObject.addProperty("cursor", str2);
        if (z && !TextUtils.isEmpty(str3)) {
            jsonObject.addProperty("group_id", str3);
        }
        HttpCall.Builder params = HttpCall.get().method("post").tag(obj).params(jsonObject.toString());
        if (z) {
            s = com.xunmeng.pinduoduo.timeline.constant.b.t();
        } else {
            s = com.xunmeng.pinduoduo.timeline.constant.b.s();
        }
        params.url(s).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsGoodsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.18
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MomentsGoodsListResponse momentsGoodsListResponse) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(momentsGoodsListResponse, 0));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, -1));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    Pair pair = null;
                    if (httpError != null) {
                        pair = new Pair(null, Integer.valueOf(httpError.getError_code()));
                    }
                    moduleServiceCallback2.onAction(pair);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void queryPurchasedGoodsList(Object obj, boolean z, int i, final ModuleServiceCallback<Pair<MomentsGoodsListResponse, Integer>> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), moduleServiceCallback}, this, efixTag, false, 17626).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("filter_vegetables", Boolean.valueOf(z));
        jsonObject.addProperty("offset", Integer.valueOf(i));
        jsonObject.addProperty("size", (Number) 20);
        HttpCall.get().method("post").tag(obj).params(jsonObject.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.o()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsGoodsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.13
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, MomentsGoodsListResponse momentsGoodsListResponse) {
                ModuleServiceCallback moduleServiceCallback2;
                if (momentsGoodsListResponse != null && (moduleServiceCallback2 = moduleServiceCallback) != null) {
                    moduleServiceCallback2.onAction(new Pair(momentsGoodsListResponse, 0));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, -1));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null && httpError != null) {
                    moduleServiceCallback2.onAction(new Pair(null, Integer.valueOf(httpError.getError_code())));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void queryRpAssistantModule(Context context, int i, final ModuleServiceCallback<RpAssistantModuleData> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Integer(i), moduleServiceCallback}, this, efixTag, false, 17679).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("module_type", i);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        String aZ = com.xunmeng.pinduoduo.timeline.constant.b.aZ();
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(aZ).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<RpAssistantModuleData>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.55
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, RpAssistantModuleData rpAssistantModuleData) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(rpAssistantModuleData);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str) {
                super.onErrorWithOriginResponse(i2, httpError, str);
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void querySetting(Context context, JSONArray jSONArray, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jSONArray, moduleServiceCallback}, this, efixTag, false, 17677).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("biz_type_list", jSONArray);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        String aW = com.xunmeng.pinduoduo.timeline.constant.b.aW();
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(aW).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.53
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                super.onErrorWithOriginResponse(i, httpError, str);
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void remindOpenTimeline(Object obj, String str, final ModuleServiceCallback<MomentsUserProfileInfo> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17640).f1422a) {
            return;
        }
        HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.W()).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(new CMTCallback<MomentsUserProfileInfo>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.22
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MomentsUserProfileInfo momentsUserProfileInfo) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(momentsUserProfileInfo);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                PLog.logI("Timeline.TimelineInternalServiceImpl", "requestTimelineRemind onResponseError, code = " + i, "0");
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    public void report(final Fragment fragment, final String str, final HttpError httpError) {
        if (!com.android.efix.d.c(new Object[]{fragment, str, httpError}, this, efixTag, false, 17592).f1422a && httpError != null && fragment != null) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(fragment, str, httpError) { // from class: com.xunmeng.pinduoduo.timeline.service.c
                private final Fragment b;
                private final String c;
                private final HttpError d;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    TimelineInternalServiceImpl.lambda$report$0$TimelineInternalServiceImpl(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = fragment;
                    this.c = str;
                    this.d = httpError;
                }
            }).c("Timeline.TimelineInternalServiceImpl");
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void reportTipMarkExpose(Context context, String str, JSONObject jSONObject, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, jSONObject, cMTCallback}, this, efixTag, false, 17658).f1422a) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tip_type", str);
            jSONObject2.put("extra_param", jSONObject);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aD()).header(com.xunmeng.pinduoduo.aj.c.b()).params(String.valueOf(jSONObject2)).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestAdditionModuleExtraData(Context context, JSONObject jSONObject, CMTCallback<MomentAdditionModuleResponse> cMTCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jSONObject, cMTCallback}, this, efixTag, false, 17659).f1422a) {
            return;
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aE()).header(com.xunmeng.pinduoduo.aj.c.b()).params(String.valueOf(jSONObject)).callbackOnMain(false).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestFriendApplicationBatchOperate(Object obj, String str, CMTCallback<JSONObject> cMTCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, cMTCallback}, this, efixTag, false, 17669).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.social.common.constant.a.n()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestHideReminds(Object obj, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17670).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aO()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.44
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (moduleServiceCallback != null) {
                    if (jSONObject != null && jSONObject.optBoolean("executed")) {
                        moduleServiceCallback.onAction(jSONObject);
                    } else {
                        moduleServiceCallback.onAction(null);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str2) {
                super.onErrorWithOriginResponse(i, httpError, str2);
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMarkMedalsUpgrade(Object obj, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17667).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aM()).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new com.xunmeng.pinduoduo.router.preload.c<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.42
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (moduleServiceCallback != null) {
                    if (jSONObject.optBoolean("success")) {
                        moduleServiceCallback.onAction(jSONObject);
                        return;
                    }
                    moduleServiceCallback.onAction(null);
                    moduleServiceCallback.onError(0, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                    moduleServiceCallback.onError(0, com.pushsdk.a.d);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMedalsUpgradeAtFriends(Object obj, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17666).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aL()).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new com.xunmeng.pinduoduo.router.preload.c<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.41
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (moduleServiceCallback != null) {
                    if (jSONObject.optBoolean("success")) {
                        moduleServiceCallback.onAction(jSONObject);
                        return;
                    }
                    moduleServiceCallback.onAction(null);
                    moduleServiceCallback.onError(0, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                    moduleServiceCallback.onError(0, com.pushsdk.a.d);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMomentList(Context context, long j, String str, String str2, int i, ModuleServiceCallback<MomentsListResponse> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, new Integer(i), moduleServiceCallback}, this, efixTag, false, 17549).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        if (!com.xunmeng.pinduoduo.timeline.b.ap.aY()) {
            if (j != -1) {
                jsonObject.addProperty("timestamp", Long.valueOf(j));
            }
            if (!TextUtils.isEmpty(str2)) {
                jsonObject.addProperty("scid", str2);
            }
        }
        jsonObject.addProperty("direction", (Number) 0);
        jsonObject.addProperty("limit", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            jsonObject.addProperty("timeline_cursor", str);
        }
        jsonObject.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
        jsonObject.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        jsonObject.addProperty("md5", com.xunmeng.pinduoduo.i.a.a());
        jsonObject.addProperty("contact_permission", Boolean.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(context)));
        HttpCall.get().method("POST").tag(context instanceof BaseActivity ? ((BaseActivity) context).requestTag() : null).url(com.xunmeng.pinduoduo.timeline.constant.b.w()).params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callbackOnMain(false).callback(new AnonymousClass40(context, moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMomentsDetail(Context context, String str, ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, moduleServiceCallback}, this, efixTag, false, 17606).f1422a) {
            return;
        }
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        requestMomentsDetail(obj, str, moduleServiceCallback);
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMomentsDetail(Object obj, String str, ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17601).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.K()).params(str).requestTimeout(3000L).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass2(moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMomentsDetailPage(Object obj, String str, ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17604).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.av()).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass3(moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMoreComment(Context context, String str, final ModuleServiceCallback<CommentResp> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, moduleServiceCallback}, this, efixTag, false, 17610).f1422a) {
            return;
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.M()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(new CMTCallback<CommentResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, CommentResp commentResp) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(commentResp);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMyMomentList(final Context context, long j, String str, String str2, boolean z, int i, final ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), moduleServiceCallback}, this, efixTag, false, 17565).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timestamp", Long.valueOf(j));
        jsonObject.addProperty("cursor", str);
        jsonObject.addProperty("scid", str2);
        jsonObject.addProperty("need_filter", Boolean.valueOf(z));
        jsonObject.addProperty("limit", Integer.valueOf(i));
        jsonObject.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
        jsonObject.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        jsonObject.addProperty("contact_permission", Boolean.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(context)));
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.j()).params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.12
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, MomentResp momentResp) {
                if (momentResp != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentResp.getList())) {
                    com.xunmeng.pinduoduo.timeline.b.av.c(momentResp.getList());
                    momentResp.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(context, momentResp.getList()));
                }
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(momentResp);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestOtherMomentList(Context context, long j, String str, String str2, boolean z, int i, ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), moduleServiceCallback}, this, efixTag, false, 17570).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timestamp", Long.valueOf(j));
        jsonObject.addProperty("cursor", str);
        jsonObject.addProperty("need_filter", Boolean.valueOf(z));
        jsonObject.addProperty("other_scid", str2);
        jsonObject.addProperty("limit", Integer.valueOf(i));
        jsonObject.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
        jsonObject.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        jsonObject.addProperty("contact_permission", Boolean.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(context)));
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.k()).params(jsonObject.toString()).callbackOnMain(false).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass23(context, moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestPullWindowData(Object obj, JSONObject jSONObject, ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        String jSONObject2;
        if (com.android.efix.d.c(new Object[]{obj, jSONObject, moduleServiceCallback}, this, efixTag, false, 17660).f1422a) {
            return;
        }
        PLog.logI("Timeline.TimelineInternalServiceImpl", "requestPullWindowData param is " + jSONObject, "0");
        HttpCall.Builder header = HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.az()).header(com.xunmeng.pinduoduo.aj.c.b());
        if (jSONObject == null) {
            jSONObject2 = com.pushsdk.a.d;
        } else {
            jSONObject2 = jSONObject.toString();
        }
        header.params(jSONObject2).callback(new AnonymousClass33(moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestRecMallMomentList(Context context, JsonObject jsonObject, int i, ModuleServiceCallback<MomentsListResponse> moduleServiceCallback) {
        boolean z;
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jsonObject, new Integer(i), moduleServiceCallback}, this, efixTag, false, 17554).f1422a) {
            return;
        }
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonObject2.addProperty("first_page", (Boolean) true);
        } else {
            jsonObject2.add("cursor", jsonObject);
        }
        jsonObject2.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
        jsonObject2.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.z()).params(jsonObject2.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callbackOnMain(false).callback(new AnonymousClass58(z, i, context, moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestRecMomentList(Context context, JsonObject jsonObject, ModuleServiceCallback<MomentsListResponse> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jsonObject, moduleServiceCallback}, this, efixTag, false, 17552).f1422a) {
            return;
        }
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject != null) {
            jsonObject2.add("cursor", jsonObject);
            jsonObject2.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
            jsonObject2.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.x()).params(jsonObject2.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callbackOnMain(false).callback(new AnonymousClass52(context, moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestRecMomentListV2(Context context, JsonObject jsonObject, ModuleServiceCallback<MomentsListResponse> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jsonObject, moduleServiceCallback}, this, efixTag, false, 17553).f1422a) {
            return;
        }
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject != null) {
            jsonObject2.add("cursor", jsonObject);
            jsonObject2.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
            jsonObject2.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.y()).params(jsonObject2.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callbackOnMain(false).callback(new AnonymousClass57(context, moduleServiceCallback)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestRecommendationAllOperateGuide(Object obj, String str, final ModuleServiceCallback<Boolean> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17624).f1422a) {
            return;
        }
        HttpCall.get().method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).url(com.xunmeng.pinduoduo.timeline.constant.b.g()).params(str).tag(obj).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.11
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    boolean z = true;
                    moduleServiceCallback2.onAction(Boolean.valueOf((jSONObject == null || jSONObject.optInt("is_success") != 1) ? false : false));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(false);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(false);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestRemindList(Bundle bundle, Object obj, String str, final ModuleServiceCallback<RemindResp> moduleServiceCallback) {
        String G;
        if (com.android.efix.d.c(new Object[]{bundle, obj, str, moduleServiceCallback}, this, efixTag, false, 17595).f1422a) {
            return;
        }
        HttpCall.Builder tag = HttpCall.get().method("post").tag(obj);
        if (com.xunmeng.pinduoduo.timeline.b.ap.T()) {
            G = com.xunmeng.pinduoduo.timeline.constant.b.H();
        } else {
            G = com.xunmeng.pinduoduo.timeline.constant.b.G();
        }
        com.xunmeng.pinduoduo.router.preload.d.b((Bundle) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bundle).j(new Bundle()), tag.url(G).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new com.xunmeng.pinduoduo.router.preload.c<RemindResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.61
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, RemindResp remindResp) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(remindResp);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                    moduleServiceCallback.onError(0, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                    if (httpError != null) {
                        moduleServiceCallback.onError(httpError.getError_code(), httpError.getError_msg());
                    } else {
                        moduleServiceCallback.onError(0, com.pushsdk.a.d);
                    }
                }
            }
        }));
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestReplyPraiseAddition(Object obj, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17668).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aN()).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.43
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (moduleServiceCallback != null) {
                    if (jSONObject != null && jSONObject.optBoolean("executed")) {
                        moduleServiceCallback.onAction(jSONObject);
                    } else {
                        moduleServiceCallback.onAction(null);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str2) {
                super.onErrorWithOriginResponse(i, httpError, str2);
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestReviewTrendsPublishByPull(Context context, JSONObject jSONObject, CMTCallback<JSONObject> cMTCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jSONObject, cMTCallback}, this, efixTag, false, 17654).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        if (jSONObject != null) {
            String optString = jSONObject.optString("review_id");
            jSONObject.remove("review_id");
            int optInt = jSONObject.optInt("review_type", -10086);
            jSONObject.remove("review_type");
            String optString2 = jSONObject.optString("order_sn");
            jSONObject.remove("order_sn");
            String optString3 = jSONObject.optString("goods_id");
            jSONObject.remove("goods_id");
            String optString4 = jSONObject.optString("append_id");
            jSONObject.remove("append_id");
            jsonObject.addProperty("review_id", optString);
            jsonObject.addProperty("review_type", Integer.valueOf(optInt));
            jsonObject.addProperty("order_sn", optString2);
            jsonObject.addProperty("goods_id", optString3);
            jsonObject.addProperty("pub_type", (Number) 1);
            if (!TextUtils.isEmpty(optString4)) {
                jsonObject.addProperty("append_id", optString4);
            }
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.ay()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jsonObject.toString()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTimelineUnreadAdditionModules(Object obj, String str, final ModuleServiceCallback<RemindResp> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17665).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.I()).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new com.xunmeng.pinduoduo.router.preload.c<RemindResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.39
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, RemindResp remindResp) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(remindResp);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                    moduleServiceCallback.onError(0, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                    if (httpError != null) {
                        moduleServiceCallback.onError(httpError.getError_code(), httpError.getError_msg());
                    } else {
                        moduleServiceCallback.onError(0, com.pushsdk.a.d);
                    }
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTlAggregateInfo(Context context, int i, int i2, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Integer(i), new Integer(i2), moduleServiceCallback}, this, efixTag, false, 17652).f1422a) {
            return;
        }
        HttpCall.Builder url = HttpCall.get().method("get").url(com.xunmeng.pinduoduo.timeline.constant.b.aw(i, i2, com.xunmeng.pinduoduo.social.common.util.b.c(context)));
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        url.tag(obj).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.31
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, String str) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null && httpError != null) {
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTriggerAddQuote(Context context, long j, String str, String str2, int i, int i2, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, new Integer(i), new Integer(i2), moduleServiceCallback}, this, efixTag, false, 17620).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timestamp", Long.valueOf(j));
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        jsonObject.addProperty("broadcast_sn", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = com.pushsdk.a.d;
        }
        jsonObject.addProperty("scid", str2);
        jsonObject.addProperty(Consts.PAGE_SOURCE, Integer.valueOf(i));
        jsonObject.addProperty(BaseFragment.EXTRA_KEY_SCENE, Integer.valueOf(i2));
        jsonObject.addProperty("clock_ms", TimeStamp.getRealLocalTime());
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.Q()).params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.9
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, String str3) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str3);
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

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                super.onResponseError(i3, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(q.f24851a).j(null));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTriggerAddQuote(Context context, long j, String str, String str2, ModuleServiceCallback<String> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, moduleServiceCallback}, this, efixTag, false, 17618).f1422a) {
            return;
        }
        requestTriggerAddQuote(context, j, str, str2, 10, 10, moduleServiceCallback);
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTriggerAddQuotes(Context context, JSONArray jSONArray, int i, int i2, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jSONArray, new Integer(i), new Integer(i2), moduleServiceCallback}, this, efixTag, false, 17622).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("broadcast_keys", jSONArray);
            jSONObject.put(Consts.PAGE_SOURCE, i);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, i2);
            jSONObject.put("clock_ms", TimeStamp.getRealLocalTime());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.S()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.10
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, String str) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str);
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

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                super.onResponseError(i3, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(r.f24852a).j(null));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTriggerDeleteQuote(Context context, long j, String str, String str2, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, moduleServiceCallback}, this, efixTag, false, 17616).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timestamp", Long.valueOf(j));
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        jsonObject.addProperty("broadcast_sn", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = com.pushsdk.a.d;
        }
        jsonObject.addProperty("scid", str2);
        jsonObject.addProperty("clock_ms", TimeStamp.getRealLocalTime());
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.O()).params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.7
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str3) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str3);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTriggerDeleteQuotes(Context context, JSONArray jSONArray, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, jSONArray, moduleServiceCallback}, this, efixTag, false, 17617).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("broadcast_keys", jSONArray);
            jSONObject.put("clock_ms", TimeStamp.getRealLocalTime());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.P()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.8
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str);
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

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(p.f24850a).j(null));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestUpdateRemindList(Object obj, String str, final ModuleServiceCallback<RemindUpdateResp> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, moduleServiceCallback}, this, efixTag, false, 17671).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.social.common.constant.a.q()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(new CMTCallback<RemindUpdateResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.46
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, RemindUpdateResp remindUpdateResp) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(remindUpdateResp);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str2) {
                super.onErrorWithOriginResponse(i, httpError, str2);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                    if (httpError != null) {
                        moduleServiceCallback.onError(httpError.getError_code(), httpError.getError_msg());
                    } else {
                        moduleServiceCallback.onError(0, com.pushsdk.a.d);
                    }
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void sendInviteFriends(Object obj, String str, final int i, final ModuleServiceCallback<Pair<InviteFriendsResponse, Integer>> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, new Integer(i), moduleServiceCallback}, this, efixTag, false, 17647).f1422a) {
            return;
        }
        HttpCall.get().method("post").tag(obj).params(str).url(com.xunmeng.pinduoduo.timeline.constant.b.am()).header(com.xunmeng.pinduoduo.aj.c.b()).requestTimeout(VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT).callback(new CMTCallback<InviteFriendsResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.27
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, InviteFriendsResponse inviteFriendsResponse) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(inviteFriendsResponse, Integer.valueOf(i)));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, Integer.valueOf(i)));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(null, Integer.valueOf(i)));
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void setSetting(Context context, String str, boolean z, int i, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), moduleServiceCallback}, this, efixTag, false, 17678).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("biz_type", str);
            jSONObject.put("open", z);
            jSONObject.put("operate_source", i);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        String aX = com.xunmeng.pinduoduo.timeline.constant.b.aX();
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(aX).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.54
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str2) {
                super.onErrorWithOriginResponse(i2, httpError, str2);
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

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void setTimeLineSettingStatus(Object obj, final String str, int i, int i2, final CMTCallback<JSONObject> cMTCallback) {
        if (com.android.efix.d.c(new Object[]{obj, str, new Integer(i), new Integer(i2), cMTCallback}, this, efixTag, false, 17535).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", str);
            jSONObject.put("status", i);
            jSONObject.put("type", i2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.d()).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i3, JSONObject jSONObject2) {
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseSuccess(i3, jSONObject2);
                }
                if (!TextUtils.isEmpty(str) && jSONObject2 != null) {
                    int optInt = jSONObject2.optInt("type");
                    int optInt2 = jSONObject2.optInt("status");
                    if (optInt == 2 && optInt2 == 1) {
                        PLog.logI("Timeline.TimelineInternalServiceImpl", "shield one friend:operatedScid=" + str, "0");
                        StarFriendEntity starFriendEntity = new StarFriendEntity();
                        starFriendEntity.setScid(str);
                        com.xunmeng.pinduoduo.social.common.star_friend.f.b(false, 0, starFriendEntity);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onFailure(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseError(i3, httpError);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void syncMomentReal(Context context, String str, ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, moduleServiceCallback}, this, efixTag, false, 17644).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("emoji_tip", ImString.get(R.string.app_timeline_goods_mark_emoji_tip));
        HttpCall.Builder params = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.ad()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str);
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).callback(new AnonymousClass26(moduleServiceCallback, jsonObject, str)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void transformUserPublish(Context context, int i, int i2, final ModuleServiceCallback<Boolean> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Integer(i), new Integer(i2), moduleServiceCallback}, this, efixTag, false, 17543).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("publish", Integer.valueOf(i));
        jsonObject.addProperty("operate_source", Integer.valueOf(i2));
        HttpCall.Builder params = HttpCall.get().method("post").params(jsonObject.toString());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.E()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.16
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, JSONObject jSONObject) {
                boolean z;
                if (moduleServiceCallback != null) {
                    if (jSONObject != null && jSONObject.optBoolean("executed")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        com.xunmeng.pinduoduo.timeline.g.a.a.f23236a = true;
                        com.xunmeng.pinduoduo.timeline.badge.a.m().B();
                    }
                    moduleServiceCallback.onAction(Boolean.valueOf(z));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(false);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(false);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void updateBirthday(Context context, long j, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Long(j), moduleServiceCallback}, this, efixTag, false, 17673).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("birthday", j);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aS()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.48
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject2);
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

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$report$0$TimelineInternalServiceImpl(Fragment fragment, String str, HttpError httpError) {
        String str2;
        if (fragment instanceof BaseFragment) {
            str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((BaseFragment) fragment).getPageContext(), "page_sn");
        } else {
            str2 = com.pushsdk.a.d;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            int optInt = a2.optInt(Consts.PAGE_SOURCE);
            int optInt2 = a2.optInt(BaseFragment.EXTRA_KEY_SCENE);
            String optString = a2.optString("broadcast_sn");
            com.xunmeng.pinduoduo.timeline.extension.cmt.a.a("timeline", "timeline").h("page", str2).h(Consts.PAGE_SOURCE, String.valueOf(optInt)).h(BaseFragment.EXTRA_KEY_SCENE, String.valueOf(optInt2)).h(Consts.ERRPR_CODE, String.valueOf(com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(d.f24825a).j(-1))).n(Consts.ERROR_MSG, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(e.f24843a).j(com.pushsdk.a.d)).j("broadcast_sn", optString).j("comment_txt", a2.optString("conversation_info")).o();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMomentListWidthAdditionModules(Context context, String str, int i, int i2, List<UgcOutBean> list, JSONObject jSONObject, ModuleServiceCallback<MomentListData> moduleServiceCallback) {
        Object obj;
        int i3;
        JSONObject a2;
        if (com.android.efix.d.c(new Object[]{context, str, new Integer(i), new Integer(i2), list, jSONObject, moduleServiceCallback}, this, efixTag, false, 17556).f1422a) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("timeline_limit", com.xunmeng.pinduoduo.social.common.e.a.b.d());
            jSONObject2.put("rec_frnd_limit", com.xunmeng.pinduoduo.timeline.constant.Consts.f23092a);
            jSONObject2.put("low_friend_rec_module_rec_limit", 4);
            jSONObject2.put("neighbor_rec_limit", 20);
            jSONObject2.put("init_comment_num", com.xunmeng.pinduoduo.social.common.e.a.b.g());
            jSONObject2.put("init_quote_num", com.xunmeng.pinduoduo.social.common.e.a.b.c());
            jSONObject2.put("md5", com.xunmeng.pinduoduo.i.a.a());
            jSONObject2.put("contact_permission", com.xunmeng.pinduoduo.social.common.util.b.c(context));
            jSONObject2.put("rec_frnd_scene", RequestScene.AplyFrdBanner.scene);
            if (jSONObject != null) {
                JSONObject a3 = com.xunmeng.pinduoduo.aop_defensor.k.a(jSONObject.toString());
                a3.remove(BaseFragment.EXTRA_KEY_PUSH_URL);
                String optString = a3.optString("top_broadcast_scid");
                String optString2 = a3.optString("top_broadcast_sn");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("broadcast_scid", optString);
                    jSONObject3.put("broadcast_sn", optString2);
                    jSONObject2.put("top_broadcast_key", jSONObject3);
                }
                jSONObject.remove("top_broadcast_scid");
                a3.remove("top_broadcast_scid");
                jSONObject.remove("top_broadcast_sn");
                a3.remove("top_broadcast_sn");
                String optString3 = a3.optString("reopen_broadcast_scid");
                String optString4 = a3.optString("reopen_broadcast_sn");
                if (!TextUtils.isEmpty(optString3) && !TextUtils.isEmpty(optString4)) {
                    jSONObject2.put("reopen_broadcast_scid", optString3);
                    jSONObject2.put("reopen_broadcast_sn", optString4);
                }
                jSONObject.remove("reopen_broadcast_scid");
                a3.remove("reopen_broadcast_scid");
                jSONObject.remove("reopen_broadcast_sn");
                a3.remove("reopen_broadcast_sn");
                jSONObject2.put("vendor_url_params", a3);
                i3 = com.xunmeng.pinduoduo.timeline.badge.a.m().g;
                if (-1 != i3) {
                    jSONObject2.put("entrance_source", i3);
                }
                if (jSONObject.has("pxq_entry_param_map")) {
                    String optString5 = jSONObject.optString("pxq_entry_param_map");
                    if (!TextUtils.isEmpty(optString5) && (a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(optString5)) != null) {
                        com.xunmeng.pinduoduo.social.common.util.c.n(a2, jSONObject2);
                    }
                    jSONObject.remove("pxq_entry_param_map");
                    a3.remove("pxq_entry_param_map");
                }
                jSONObject.remove("entrance_source");
                a3.remove("entrance_source");
            } else {
                i3 = -1;
            }
            jSONObject2.put(BaseFragment.EXTRA_KEY_SCENE, i2);
            if (-1 != i) {
                jSONObject2.put(Consts.PAGE_SOURCE, i);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075oE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i2));
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    UgcOutBean ugcOutBean = (UgcOutBean) V.next();
                    if (ugcOutBean != null && !TextUtils.isEmpty(ugcOutBean.getOutId())) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("timeline_type", ugcOutBean.getTimelineType());
                        jSONObject4.put("out_id", ugcOutBean.getOutId());
                        jSONArray.put(jSONObject4);
                    }
                }
            }
            jSONObject2.put("query_timeline_audit_list", jSONArray);
            jSONObject2.put("rec_frnd_list_id", str);
            jSONObject2.put("neighbor_rec_list_id", str);
            com.xunmeng.pinduoduo.timeline.manager.p.b().d(jSONObject2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("POST");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.A()).params(jSONObject2.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callbackOnMain(false).callback(new AnonymousClass59(moduleServiceCallback, context)).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestTemplateInfoList(Context context, final String str, final Set<String> set, final ModuleServiceCallback<List<MomentTemplateInfo>> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, set, moduleServiceCallback}, this, efixTag, false, 17661).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            for (String str2 : set) {
                if (com.xunmeng.pinduoduo.timeline.manager.n.b(str2)) {
                    PLog.logI("Timeline.TimelineInternalServiceImpl", "requestTemplateInfoList templateName = " + str2 + " isBlackListed.", "0");
                } else {
                    jSONArray.put(str2);
                }
            }
            jSONObject.put("template_name_list", jSONArray);
        } catch (JSONException e) {
            PLog.e("Timeline.TimelineInternalServiceImpl", "requestTemplateInfoList", e);
        }
        if (jSONArray.length() == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075oG", "0");
            if (moduleServiceCallback != null) {
                moduleServiceCallback.onAction(new ArrayList());
                return;
            }
            return;
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.aF()).header(com.xunmeng.pinduoduo.aj.c.b()).params(String.valueOf(jSONObject)).callbackOnMain(false).callback(new CMTCallback<MomentTemplateResponse>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.35
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, MomentTemplateResponse momentTemplateResponse) {
                if (momentTemplateResponse != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(momentTemplateResponse.getTemplateInfoList());
                    while (V.hasNext()) {
                        MomentTemplateInfo momentTemplateInfo = (MomentTemplateInfo) V.next();
                        if (momentTemplateInfo != null) {
                            String templateName = momentTemplateInfo.getTemplateName();
                            String template = momentTemplateInfo.getTemplate();
                            String bundleHash = momentTemplateInfo.getBundleHash();
                            if (!TextUtils.isEmpty(templateName) && !TextUtils.isEmpty(template)) {
                                com.xunmeng.pinduoduo.timeline.manager.n.e(templateName, template, bundleHash);
                                com.xunmeng.pinduoduo.social.common.q.a.a.b(str, templateName, com.xunmeng.pinduoduo.timeline.manager.n.m(bundleHash));
                            } else {
                                com.xunmeng.pinduoduo.social.common.q.a.a.a(str, templateName);
                            }
                        }
                    }
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(momentTemplateResponse.getTemplateInfoList());
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str3) {
                super.onErrorWithOriginResponse(i, httpError, str3);
                for (String str4 : set) {
                    com.xunmeng.pinduoduo.social.common.q.a.a.a(str, str4);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                for (String str3 : set) {
                    com.xunmeng.pinduoduo.social.common.q.a.a.a(str, str3);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void momentQuestionPublish(Context context, String str, String str2, String str3, String str4, String str5, String str6, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{context, str, str2, str3, str4, str5, str6, moduleServiceCallback}, this, efixTag, false, 17663).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("receive_scid", str);
            jSONObject.put("goods_id", str2);
            jSONObject.put("question_id", str3);
            jSONObject2.put(Consts.PAGE_SOURCE, str4);
            jSONObject2.put(BaseFragment.EXTRA_KEY_SCENE, str5);
            jSONObject2.put("click_trace_id", str6);
            jSONObject.put("publish_data_track_info_map", jSONObject2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        PLog.logI("Timeline.TimelineInternalServiceImpl", "momentQuestionPublish params is " + jSONObject, "0");
        HttpCall.get().method("post").tag(context instanceof BaseActivity ? ((BaseActivity) context).requestTag() : null).url(com.xunmeng.pinduoduo.timeline.constant.b.aI()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.37
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject3) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject3);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.service.TimelineInternalService
    public void requestMomentUserProfileFirstPage(Context context, String str, boolean z, String str2, int i, boolean z2, String str3, int i2, boolean z3, ModuleServiceCallback<MomentsUserProfileInfo> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{context, str, new Byte(z ? (byte) 1 : (byte) 0), str2, new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0), str3, new Integer(i2), new Byte(z3 ? (byte) 1 : (byte) 0), moduleServiceCallback}, this, efixTag, false, 17546).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", str);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_uin", str2);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "secret_key", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "need_filter", String.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "limit", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "init_quote_num", String.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "init_comment_num", String.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "list_broadcast", String.valueOf(z2));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "soc_from", String.valueOf(i2));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "contact_permission", String.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(context)));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "need_unread_broadcast_num", String.valueOf(z3));
        HttpCall.get().method("post").tag(context instanceof BaseActivity ? ((BaseActivity) context).requestTag() : null).params(hashMap).url(com.xunmeng.pinduoduo.timeline.constant.b.v()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass28(context, moduleServiceCallback)).build().execute();
    }

    public void requestOtherMomentList(Context context, long j, String str, String str2, boolean z, int i, boolean z2, final ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0), moduleServiceCallback}, this, efixTag, false, 17571).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        if (!z2) {
            jsonObject.addProperty("timestamp", Long.valueOf(j));
            jsonObject.addProperty("cursor", str);
            jsonObject.addProperty("need_filter", Boolean.valueOf(z));
        }
        jsonObject.addProperty("other_scid", str2);
        jsonObject.addProperty("limit", Integer.valueOf(i));
        jsonObject.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
        jsonObject.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        jsonObject.addProperty("contact_permission", Boolean.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(context)));
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.k()).params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.34
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, MomentResp momentResp) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(momentResp);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    public void requestOtherMomentListWidthTop(Context context, long j, String str, String str2, boolean z, boolean z2, List<String> list, List<String> list2, int i, final ModuleServiceCallback<MomentResp> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), list, list2, new Integer(i), moduleServiceCallback}, this, efixTag, false, 17574).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (z2) {
                if (list != null && !list.isEmpty()) {
                    jSONObject.put("top_sn_list", new JSONArray((Collection) list));
                }
            } else {
                jSONObject.put("timestamp", j);
                jSONObject.put("cursor", str);
                jSONObject.put("need_filter", z);
                if (list2 != null && !list2.isEmpty()) {
                    jSONObject.put("filter_sn_list", list2);
                }
            }
            jSONObject.put("other_scid", str2);
            jSONObject.put("limit", 30);
            jSONObject.put("init_comment_num", com.xunmeng.pinduoduo.social.common.e.a.b.g());
            jSONObject.put("init_quote_num", com.xunmeng.pinduoduo.social.common.e.a.b.c());
            jSONObject.put("contact_permission", com.xunmeng.pinduoduo.social.common.util.b.c(context));
            jSONObject.put("scene_code", i);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").tag(context instanceof BaseActivity ? ((BaseActivity) context).requestTag() : null).url(com.xunmeng.pinduoduo.timeline.constant.b.l()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentResp>() { // from class: com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl.45
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, MomentResp momentResp) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(momentResp);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }
}
