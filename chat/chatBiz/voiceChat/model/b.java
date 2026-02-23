package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model;

import android.app.Activity;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.common.util.j;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.l;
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
public class b extends a {
    public static boolean c;
    public com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.i d = new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.i();

    private void g(final CallInfo callInfo, final Activity activity) {
        if (!c && !b()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Ws", "0");
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VoiceCallHttp#createRoomRequest", new Runnable(this, activity) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.c

                /* renamed from: a  reason: collision with root package name */
                private final b f10648a;
                private final Activity b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10648a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10648a = this;
                    this.b = activity;
                }
            }, 300L);
            JsonObject i = i(callInfo);
            c = true;
            PLog.logI("chat_voice_android_LiaoliaoVoiceCallHttpModel", i.toString(), "0");
            HttpCall.get().method("POST").params(i.toString()).url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + h()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JsonObject>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.b.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i2, JsonObject jsonObject) {
                    JsonObject jsonObject2;
                    VoiceCallResponse voiceCallResponse;
                    String str;
                    b.c = false;
                    b.this.d.b();
                    Object[] objArr = new Object[1];
                    if (jsonObject == null) {
                        jsonObject2 = com.pushsdk.a.d;
                    } else {
                        jsonObject2 = jsonObject;
                    }
                    objArr[0] = jsonObject2;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wr\u0005\u0007%s", "0", objArr);
                    String j = l.j(jsonObject, Consts.ERROR_MSG);
                    if (jsonObject != null) {
                        voiceCallResponse = (VoiceCallResponse) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jsonObject.toString(), VoiceCallResponse.class);
                    } else {
                        voiceCallResponse = null;
                    }
                    if (voiceCallResponse != null && voiceCallResponse.result != null) {
                        if (voiceCallResponse.result.userMapping != null && com.xunmeng.pinduoduo.aop_defensor.l.u(voiceCallResponse.result.userMapping) > 0) {
                            if (voiceCallResponse.isSuccess()) {
                                p.b().s(voiceCallResponse.result.userMapping);
                                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(voiceCallResponse.result.userMapping);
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
                                    PLog.logW(com.pushsdk.a.d, "\u0005\u00072WR", "0");
                                    return;
                                }
                                callInfo.selfRoomUserId = str;
                                if (p.b().d(callInfo, b.this.e()) < 0) {
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072WV", "0");
                                    ToastUtil.showActivityToast(activity, "呼叫失败");
                                    p.b().onLeaveRoom(1);
                                    return;
                                }
                                i c2 = p.b().c();
                                c2.d = callInfo.target_avatar;
                                c2.o = callInfo.chatTypeId;
                                c2.p = true;
                                c2.g = callInfo.bizSelfUid;
                                c2.f = callInfo.target_conv_id;
                                c2.c = callInfo.target_name;
                                c2.i = voiceCallResponse.result.room_pin;
                                c2.h = voiceCallResponse.result.room_name;
                                c2.j = voiceCallResponse.result.room_id;
                                c2.f10654a = -1;
                                c2.q = 2;
                                c2.r = callInfo.rtcCallType;
                                com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.b(activity);
                                return;
                            }
                            p.b().onLeaveRoom(1);
                            ToastUtil.showActivityToast(activity, (String) m.b.a(voiceCallResponse).g(d.f10649a).b());
                            return;
                        }
                        p.b().onLeaveRoom(1);
                        ToastUtil.showActivityToast(activity, "呼叫失败");
                        return;
                    }
                    p.b().onLeaveRoom(1);
                    Activity activity2 = activity;
                    if (TextUtils.isEmpty(j)) {
                        j = "呼叫失败";
                    }
                    ToastUtil.showActivityToast(activity2, j);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    b.c = false;
                    b.this.d.b();
                    PLog.e("chat_voice_android_LiaoliaoVoiceCallHttpModel", "request fail", exc);
                    boolean l = j.l(NewBaseApplication.getContext());
                    p.b().onLeaveRoom(1);
                    if (!l) {
                        ToastUtil.showCustomToast(ImString.get(R.string.im_err_no_network));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i2, HttpError httpError) {
                    String httpError2;
                    b.c = false;
                    b.this.d.b();
                    if (httpError == null) {
                        httpError2 = "onResponseError null";
                    } else {
                        httpError2 = httpError.toString();
                    }
                    PLog.logE("chat_voice_android_LiaoliaoVoiceCallHttpModel", httpError2, "0");
                    p.b().onLeaveRoom(1);
                }
            }).build().execute();
        }
    }

    private JsonObject i(CallInfo callInfo) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chat_type_id", Integer.valueOf(callInfo.chatTypeId));
        jsonObject.addProperty("conv_uid", callInfo.target_conv_id);
        jsonObject.addProperty("rtc_chat_type", Integer.valueOf(callInfo.rtcCallType));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072WQ\u0005\u0007%s\u0005\u0007%s", "0", com.aimi.android.common.auth.b.g(), callInfo.target_conv_id);
        return jsonObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Activity activity) {
        if (c) {
            this.d.a(activity);
        }
    }

    public com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b e() {
        return com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.a.a().b(2);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.a
    public void a(CallInfo callInfo, Activity activity) {
        g(callInfo, activity);
    }

    private String h() {
        return "/api/zaire_biz/media/send_media_call";
    }
}
