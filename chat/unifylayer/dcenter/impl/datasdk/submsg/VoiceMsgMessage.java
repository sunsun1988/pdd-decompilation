package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VoiceMsgMessage extends DefaultMessage {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.VoiceMsgMessage$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.api.foundation.g<com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.a> {
        final /* synthetic */ Message c;
        final /* synthetic */ String d;

        AnonymousClass2(Message message, String str) {
            this.c = message;
            this.d = str;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.a aVar) {
            String str = (String) m.b.a(aVar).g(v.f13120a).c(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.c.getExt(), "voice_msg_file_path", str);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.d).t(this.c);
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
        }
    }

    public static void downloadAudio(String str, Message message) {
        JsonObject info;
        JsonElement jsonElement;
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "voice_msg_file_path");
        if ((h == null || TextUtils.isEmpty((String) h)) && (info = message.getLstMessage().getInfo()) != null && (jsonElement = info.get("download_url")) != null) {
            String asString = jsonElement.getAsString();
            if (!TextUtils.isEmpty(asString)) {
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.b.a(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()), asString, new AnonymousClass2(message, str));
            }
        }
    }

    public static String getVoiceFilePath(Message message) {
        return (String) m.b.a(message).g(s.f13117a).g(t.f13118a).g(u.f13119a).c(com.pushsdk.a.d);
    }

    public static void sendVoiceMsgMessage(String str, int i, int i2, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", (Number) 65);
        jsonObject.addProperty("from_me", (Boolean) true);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty(Consts.DURATION, Integer.valueOf(i));
        jsonObject2.addProperty("size", Integer.valueOf(i2));
        jsonObject.add("info", jsonObject2);
        Message generateMessage = DefaultMessage.generateMessage(65, str3, str4, jsonObject);
        com.xunmeng.pinduoduo.aop_defensor.l.I(generateMessage.getExt(), "voice_msg_file_path", str);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str2).x(generateMessage);
    }

    private void uploadAudio(final Message message, final com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.b.a("chat-audio-circle-user-v1", getVoiceFilePath(message), null).b(new com.xunmeng.pinduoduo.chat.api.foundation.g<String>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.VoiceMsgMessage.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str, Object obj) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000733t", "0");
                gVar.b(str, obj);
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: f */
            public void a(String str) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007332", "0");
                LstMessage lstMessage = message.getLstMessage();
                if (lstMessage.getInfo() != null) {
                    lstMessage.getInfo().addProperty("download_url", str);
                }
                message.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage));
                gVar.a(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$messageArrived$0$VoiceMsgMessage(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(getExt(), "voice_msg_unread", true);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).t(this);
        downloadAudio(str, this);
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public void messageArrived(final String str) {
        if (!getLstMessage().isFrom_me()) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "VoiceMsgMessage#messageArrived", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.r

                /* renamed from: a  reason: collision with root package name */
                private final VoiceMsgMessage f13110a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13110a.lambda$messageArrived$0$VoiceMsgMessage(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13110a = this;
                    this.b = str;
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String lambda$getVoiceFilePath$2$VoiceMsgMessage(Object obj) {
        return (String) obj;
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public void prepare(String str, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        uploadAudio(this, gVar);
    }
}
