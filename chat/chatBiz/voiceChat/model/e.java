package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model;

import android.app.Activity;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.j;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends a {
    public static boolean c;
    public com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.i d = new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.i();

    private void g(final CallInfo callInfo, final Activity activity) {
        if (!c && !b()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wq", "0");
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "VoiceCallHttp#createRoomRequest2", new Runnable(this, activity) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.f

                /* renamed from: a  reason: collision with root package name */
                private final e f10651a;
                private final Activity b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10651a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10651a = this;
                    this.b = activity;
                }
            }, 300L);
            JsonObject i = i(callInfo);
            PLog.logI("chat_voice_android_MallVoiceCallHttpModel", i.toString(), "0");
            c = true;
            HttpCall.get().method("POST").params(i.toString()).url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + h()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JsonObject>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.e.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i2, JsonObject jsonObject) {
                    String str;
                    e.c = false;
                    e.this.d.b();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072WS\u0005\u0007%s", "0", jsonObject);
                    VoiceCallResponse voiceCallResponse = (VoiceCallResponse) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jsonObject.toString(), VoiceCallResponse.class);
                    if (voiceCallResponse == null) {
                        p.b().onLeaveRoom(1);
                        ActivityToastUtil.showActivityToast(activity, "呼叫失败");
                    } else if (voiceCallResponse.isSuccess()) {
                        i c2 = p.b().c();
                        if (voiceCallResponse.result.userMapping != null && l.u(voiceCallResponse.result.userMapping) > 0) {
                            p.b().s(voiceCallResponse.result.userMapping);
                            Iterator V = l.V(voiceCallResponse.result.userMapping);
                            while (true) {
                                if (V.hasNext()) {
                                    h hVar = (h) V.next();
                                    if (TextUtils.equals(hVar.b, callInfo.bizSelfUid)) {
                                        str = hVar.f10653a;
                                        break;
                                    }
                                } else {
                                    str = com.pushsdk.a.d;
                                    break;
                                }
                            }
                            if (TextUtils.isEmpty(str)) {
                                PLog.logW(com.pushsdk.a.d, "\u0005\u00072WU", "0");
                                ActivityToastUtil.showActivityToast(activity, "呼叫失败");
                                return;
                            } else if (p.b().d(callInfo, e.this.e()) < 0) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Xo", "0");
                                ActivityToastUtil.showActivityToast(activity, "呼叫失败");
                                p.b().onLeaveRoom(1);
                                return;
                            } else {
                                callInfo.selfRoomUserId = str;
                                c2.d = callInfo.target_avatar;
                                c2.o = callInfo.chatTypeId;
                                c2.g = callInfo.bizSelfUid;
                                c2.f = callInfo.target_conv_id;
                                c2.c = callInfo.target_name;
                                c2.i = voiceCallResponse.result.room_pin;
                                c2.h = voiceCallResponse.result.room_name;
                                c2.r = callInfo.rtcCallType;
                                c2.q = 1;
                                c2.p = true;
                                c2.f10654a = -1;
                                c2.m = false;
                                c2.k = false;
                                com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.b(activity);
                                if (callInfo.rtcCallType == 2) {
                                    p.b().B(true);
                                    p.b().h(true);
                                    return;
                                }
                                return;
                            }
                        }
                        p.b().onLeaveRoom(1);
                        ActivityToastUtil.showActivityToast(activity, "呼叫失败");
                    } else {
                        p.b().onLeaveRoom(1);
                        ActivityToastUtil.showActivityToast(activity, (String) m.b.a(voiceCallResponse).g(g.f10652a).b());
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    e.c = false;
                    e.this.d.b();
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00072Xq", "0");
                    boolean l = j.l(NewBaseApplication.getContext());
                    p.b().onLeaveRoom(1);
                    if (!l) {
                        ActivityToastUtil.showActivityToast(activity, ImString.get(R.string.im_err_no_network));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i2, HttpError httpError) {
                    String httpError2;
                    e.c = false;
                    e.this.d.b();
                    if (httpError == null) {
                        httpError2 = "onResponseError null";
                    } else {
                        httpError2 = httpError.toString();
                    }
                    PLog.logE("chat_voice_android_MallVoiceCallHttpModel", httpError2, "0");
                    p.b().onLeaveRoom(1);
                }
            }).build().execute();
        }
    }

    private JsonObject i(CallInfo callInfo) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chat_type_id", Integer.valueOf(callInfo.chatTypeId));
        jsonObject.addProperty("target_uid", callInfo.target_conv_id);
        jsonObject.addProperty("call_type", Integer.valueOf(callInfo.rtcCallType));
        return jsonObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Activity activity) {
        if (c) {
            this.d.a(activity);
        }
    }

    public com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b e() {
        return com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.a.a().b(1);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.a
    public void a(CallInfo callInfo, Activity activity) {
        g(callInfo, activity);
    }

    private String h() {
        return "/api/rainbow/voice/send_voice_call";
    }
}
