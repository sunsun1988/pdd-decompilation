package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.UploadImageResponse;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a;
import com.xunmeng.pinduoduo.chat.unifylayer.util.ChatStorageType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageMessage extends DefaultMessage {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ImgUploadCallBack implements com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c<com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a>, Serializable {
        private transient com.xunmeng.pinduoduo.chat.api.foundation.g<Message> callBack;
        private transient JsonObject lstMessage;
        private transient Message message;

        private com.xunmeng.pinduoduo.chat.datasdk.a.a.a generaReportEntity(com.xunmeng.pinduoduo.chat.datasdk.a.a.a aVar, JsonObject jsonObject) {
            Size size;
            if (jsonObject != null && aVar != null && (size = (Size) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject.getAsJsonObject("info"), Size.class)) != null) {
                aVar.b = size.getWidth();
                aVar.c = size.getHeight();
            }
            return aVar;
        }

        public ImgUploadCallBack(Message message, JsonObject jsonObject, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
            this.message = message;
            this.lstMessage = jsonObject;
            this.callBack = gVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c
        public void onFailed(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a aVar, String str, String str2) {
            long c = aVar.c();
            PLog.logI("ImageMessage", "mMallImageCallBack onFailed " + str + ", id: " + c, "0");
            com.xunmeng.pinduoduo.chat.datasdk.a.a.a b = aVar.b();
            b.l(2);
            com.xunmeng.pinduoduo.chat.datasdk.a.a.b.a().b(aVar.c(), generaReportEntity(b, this.lstMessage));
            this.callBack.b("2", null);
        }

        @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c
        public void onSuccess(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a aVar, String str) {
            long c = aVar.c();
            PLog.logI("ImageMessage", "processOnUploadMallImageSuccess response: " + str + ", id: " + c, "0");
            UploadImageResponse uploadImageResponse = (UploadImageResponse) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, UploadImageResponse.class);
            com.xunmeng.pinduoduo.chat.datasdk.a.a.a b = aVar.b();
            com.xunmeng.pinduoduo.chat.datasdk.a.a.b.a().b(aVar.c(), generaReportEntity(b, this.lstMessage));
            if (uploadImageResponse != null && !TextUtils.isEmpty(uploadImageResponse.getUrl())) {
                this.lstMessage.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, uploadImageResponse.getUrl());
                Size size = new Size(uploadImageResponse.getWidth(), uploadImageResponse.getHeight());
                size.setImage_size(aVar.a());
                size.setLocalPath(aVar.d());
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("width", Integer.valueOf(size.getWidth()));
                jsonObject.addProperty("height", Integer.valueOf(size.getHeight()));
                jsonObject.addProperty("image_size", Long.valueOf(size.getImage_size()));
                jsonObject.addProperty("localPath", aVar.d());
                jsonObject.addProperty("image_url", uploadImageResponse.getUrl());
                this.lstMessage.add("info", jsonObject);
                l.I(this.message.getExt(), "msgImgLocalPath", aVar.d());
                this.message.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(this.lstMessage));
                b.j = uploadImageResponse.getUrl();
                this.callBack.a(this.message);
                return;
            }
            b.l(2);
            this.callBack.b("2", null);
        }
    }

    public static void saveLocalImage(String str, long j, String str2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733Q\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Long.valueOf(j), str2);
        if (!TextUtils.isEmpty(str) && j > 0 && !TextUtils.isEmpty(str2)) {
            Message k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).k(j, null);
            if (k == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000734n", "0");
                return;
            }
            LstMessage lstMessage = k.getLstMessage();
            lstMessage.getSize().setLocalPath(str2);
            JsonObject info = lstMessage.getInfo();
            if (info != null) {
                info.addProperty("localPath", str2);
            }
            k.setLstMessage(lstMessage);
            l.I(k.getExt(), "msgImgLocalPath", str2);
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).t(k);
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000734m", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Size lambda$getImageUrl$2$ImageMessage(Message message) {
        return (Size) message.getInfo(Size.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Size lambda$getImageUrlLocal$3$ImageMessage(Message message) {
        return (Size) message.getInfo(Size.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$sendImageMessage$0$ImageMessage(String str, boolean z, String str2, String str3, String str4) {
        String f = com.xunmeng.pinduoduo.chat.unifylayer.util.a.f(str, ChatStorageType.IMAGE, true);
        if (!TextUtils.isEmpty(f)) {
            sendImageMessageWithOriginLocalPath(f, z, str2, str3, str4);
            return;
        }
        PLog.logE("ImageMessage", "send media internalPath is null! " + str, "0");
    }

    public static void sendHttpImageMessage(String str, int i, int i2, String str2, String str3, String str4) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str);
        jsonObject.addProperty("raw", (Boolean) false);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("width", Integer.valueOf(i));
        jsonObject2.addProperty("height", Integer.valueOf(i2));
        jsonObject.add("info", jsonObject2);
        jsonObject.addProperty("type", (Number) 1);
        DefaultMessage.sendMessage(str2, 1, str3, str4, jsonObject);
    }

    private static void sendImageMessageWithOriginLocalPath(String str, boolean z, String str2, String str3, String str4) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str);
        jsonObject.addProperty("raw", Boolean.valueOf(z));
        Size size = new Size(str);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("width", Integer.valueOf(size.getWidth()));
        jsonObject2.addProperty("height", Integer.valueOf(size.getHeight()));
        jsonObject2.addProperty("image_size", Long.valueOf(size.getImage_size()));
        jsonObject.add("info", jsonObject2);
        jsonObject.addProperty("type", (Number) 1);
        Message generateMessage = DefaultMessage.generateMessage(1, str3, str4, jsonObject);
        l.I(generateMessage.getExt(), "msgOriginLocalPath", str);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str2).x(generateMessage);
    }

    public void prepareMall(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.g gVar2 = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.g();
        if (gVar2.c(message)) {
            gVar.a(message);
        } else {
            gVar2.a(message, 0, gVar);
        }
    }

    public static boolean clearCache(LstMessage lstMessage) {
        Size size = getSize(lstMessage);
        if (size != null) {
            return com.xunmeng.pinduoduo.chat.unifylayer.util.a.i(size.getLocalPath());
        }
        return false;
    }

    public static String getImageUrl(Message message) {
        String str = (String) m.b.a(message).g(e.f13095a).g(f.f13096a).c(com.pushsdk.a.d);
        if (TextUtils.isEmpty(str)) {
            return (String) m.b.a(message).g(g.f13097a).g(h.f13098a).c(com.pushsdk.a.d);
        }
        return str;
    }

    public static String getImageUrlLocal(Message message) {
        Object h = l.h(message.getExt(), "msgImgLocalPath");
        if (h instanceof String) {
            String str = (String) h;
            if (com.xunmeng.pinduoduo.chat.unifylayer.util.a.k(str)) {
                return str;
            }
        }
        String str2 = (String) m.b.a(message).g(i.f13099a).g(j.f13100a).c(com.pushsdk.a.d);
        if (TextUtils.isEmpty(str2)) {
            return (String) m.b.a(message).g(k.f13101a).g(c.f13094a).c(com.pushsdk.a.d);
        }
        return str2;
    }

    public static Size getSize(LstMessage lstMessage) {
        Size size = (Size) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), Size.class);
        if (size == null) {
            return lstMessage.getSize();
        }
        return size;
    }

    public static void sendImageMessage(final String str, final boolean z, final String str2, final String str3, final String str4) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ImageMessage#sendImageMessage", new Runnable(str, z, str2, str3, str4) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.a

            /* renamed from: a  reason: collision with root package name */
            private final String f13092a;
            private final boolean b;
            private final String c;
            private final String d;
            private final String e;

            @Override // java.lang.Runnable
            public void run() {
                ImageMessage.lambda$sendImageMessage$0$ImageMessage(this.f13092a, this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13092a = str;
                this.b = z;
                this.c = str2;
                this.d = str3;
                this.e = str4;
            }
        });
    }

    public static void uploadMallImage(String str, Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        String str2;
        a.InterfaceC0564a interfaceC0564a;
        JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message.getMessageBody(), JsonObject.class);
        String content = message.getLstMessage().getContent();
        boolean isRaw = message.getLstMessage().isRaw();
        final long c = p.c(message.getId());
        if (!TextUtils.isEmpty(content) && content.startsWith("http")) {
            gVar.a(message);
            return;
        }
        Object h = l.h(message.getExt(), "msgOriginLocalPath");
        if (h instanceof String) {
            str2 = (String) h;
        } else {
            str2 = content;
        }
        if (!TextUtils.isEmpty(content) && c > 0) {
            String str3 = (String) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(str)).g(b.f13093a).b();
            if (com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().g()) {
                interfaceC0564a = new a.InterfaceC0564a(c) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.d
                    private final long b;

                    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a.InterfaceC0564a
                    public void a(float f) {
                        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.j.a().b(this.b, Math.min((int) (f * 100.0f), 96));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = c;
                    }
                };
            } else {
                interfaceC0564a = null;
            }
            new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.d(content, str2, str3, c, isRaw, interfaceC0564a).m(new ImgUploadCallBack(message, jsonObject, gVar));
        } else {
            gVar.b("path is empty or id <=0", null);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733M\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", jsonObject.get(LiveChatRichSpan.CONTENT_TYPE_CONTENT), Long.valueOf(c), message.getId());
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public void clearCache() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_not_clean_cache_6340", false)) {
            return;
        }
        Size size = getSize(getLstMessage());
        if (size != null) {
            com.xunmeng.pinduoduo.chat.unifylayer.util.a.i(size.getLocalPath());
        }
        Object h = l.h(getExt(), "msgImgLocalPath");
        if (h instanceof String) {
            com.xunmeng.pinduoduo.chat.unifylayer.util.a.i((String) h);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public void prepare(String str, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().d(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str))) {
            prepareMall(this, gVar);
        } else {
            uploadMallImage(str, this, gVar);
        }
    }
}
