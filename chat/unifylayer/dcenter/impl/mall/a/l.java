package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoInfoEntity;
import com.xunmeng.pinduoduo.upload_base.entity.VideoUploadEntity;
import com.xunmeng.pinduoduo.util.al;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l implements com.xunmeng.pinduoduo.chat.mallsdk.a.b {
    private com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b j;

    public void d(String str, String str2, JsonObject jsonObject, long j, String str3, com.xunmeng.pinduoduo.chat.api.foundation.g<VideoInfoEntity> gVar) {
        m(j, jsonObject, str3, str, str2, gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(long j, float f) {
        int i;
        float f2 = f * 100.0f;
        if (f2 > 96.0f) {
            i = 96;
        } else {
            i = (int) f2;
        }
        j.a().b(j, i);
    }

    private void l(final Message message, String str, final long j, final com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        if (message != null && message.getLstMessage() != null) {
            final LstMessage lstMessage = message.getLstMessage();
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage), JsonObject.class);
            MMessage mMessage = (MMessage) message;
            String str2 = (String) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(mMessage.getMessageExt().identifier)).g(n.f13139a).b();
            if (k(message)) {
                str2 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(3).d();
            }
            String str3 = str2;
            String str4 = (String) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(mMessage.getMessageExt().identifier)).g(o.f13140a).b();
            if (k(message)) {
                str4 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(3).c();
            }
            d(str3, str4, jsonObject, j, str, new com.xunmeng.pinduoduo.chat.api.foundation.g<VideoInfoEntity>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.l.1
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str5, Object obj) {
                    message.setStatus(2);
                    gVar.b(str5, obj);
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: i */
                public void a(VideoInfoEntity videoInfoEntity) {
                    lstMessage.setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(videoInfoEntity), JsonObject.class));
                    lstMessage.setContent(videoInfoEntity.getVideoDownloadUrl());
                    message.setLstMessage(lstMessage);
                    message.setLstMessage(lstMessage);
                    message.setId(Long.valueOf(j));
                    gVar.a(message);
                }
            });
            return;
        }
        PLog.logE("VideoSendPrepare", "do not find record with id:" + j, "0");
        gVar.b("-1", null);
        com.xunmeng.pinduoduo.chat.api.foundation.t.d(21);
    }

    private void m(final long j, final JsonObject jsonObject, final String str, String str2, String str3, final com.xunmeng.pinduoduo.chat.api.foundation.g<VideoInfoEntity> gVar) {
        final com.xunmeng.pinduoduo.chat.datasdk.a.a.a c = com.xunmeng.pinduoduo.chat.datasdk.a.a.b.a().c(j);
        if (c != null) {
            c.k = 1;
        }
        final int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.a.a(com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "info")).g(p.f13141a).c(0));
        a.InterfaceC0564a interfaceC0564a = new a.InterfaceC0564a(j) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.q
            private final long b;

            @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a.InterfaceC0564a
            public void a(float f) {
                l.h(this.b, f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = j;
            }
        };
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_recreate_cover_6030", true)) {
            this.j = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b(j, str, (String) m.a.a(com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "info")).g(r.f13142a).g(s.f13143a).g(t.f13144a).b(), str2, str3, interfaceC0564a);
        } else {
            this.j = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b(j, str, str2, str3, interfaceC0564a);
        }
        this.j.d(new com.xunmeng.pinduoduo.chat.api.foundation.g<VideoUploadEntity>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.l.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str4, Object obj) {
                com.xunmeng.pinduoduo.chat.datasdk.a.a.a aVar = c;
                if (aVar != null && (obj instanceof VideoUploadEntity)) {
                    VideoUploadEntity videoUploadEntity = (VideoUploadEntity) obj;
                    aVar.l(2);
                    c.e = videoUploadEntity.getErrorCode();
                    c.h = videoUploadEntity.getErrorMSg();
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u000734D\u0005\u0007%d", "0", Long.valueOf(j));
                gVar.b("-1", null);
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: j */
            public void a(VideoUploadEntity videoUploadEntity) {
                VideoInfoEntity videoInfoEntity = (VideoInfoEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject.get("info"), VideoInfoEntity.class);
                float videoSize = ((float) videoUploadEntity.getVideoSize()) / 1048576.0f;
                if (videoSize < 0.01d) {
                    videoSize = 0.01f;
                }
                videoInfoEntity.setSize(Math.round(videoSize * 100.0f) / 100.0f);
                videoInfoEntity.setVideoDownloadUrl(videoUploadEntity.getDownloadUrl());
                VideoInfoEntity.Preview preview = videoInfoEntity.getPreview();
                if (!TextUtils.isEmpty(videoUploadEntity.getCoverUrl())) {
                    preview.setUrl(videoUploadEntity.getCoverUrl());
                }
                String localPath = videoUploadEntity.getLocalPath();
                videoInfoEntity.setLocalPath(localPath);
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007347\u0005\u0007%s", "0", localPath);
                if (!TextUtils.equals(localPath, str)) {
                    com.xunmeng.pinduoduo.chat.unifylayer.a.a.a().b(str);
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000734C\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Float.valueOf(videoSize), videoUploadEntity.getDownloadUrl(), videoUploadEntity.getCoverUrl());
                com.xunmeng.pinduoduo.chat.datasdk.a.a.a aVar = c;
                if (aVar != null) {
                    aVar.d = b;
                    c.g = videoUploadEntity.getVideoSize() / 1024;
                    c.j = videoUploadEntity.getDownloadUrl();
                }
                gVar.a(videoInfoEntity);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.a.b
    public void a(Message message, int i, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        String str;
        if (message == null) {
            gVar.b("lstMessage empty", null);
            com.xunmeng.pinduoduo.chat.api.foundation.t.d(21);
        } else if (message.getLstMessage() == null) {
            gVar.b("messageListItem empty", null);
            com.xunmeng.pinduoduo.chat.api.foundation.t.d(21);
        } else {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_convert_image_6370", true)) {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "msgVideoLocalPath");
            } else {
                str = ((MMessage) message).getMessageExt().videoPath;
            }
            String str2 = str;
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId());
            if (!TextUtils.isEmpty(str2) && al.h(str2)) {
                message.setStatus(0);
                com.xunmeng.pinduoduo.chat.datasdk.a.a.a aVar = new com.xunmeng.pinduoduo.chat.datasdk.a.a.a();
                aVar.f10808a = 1;
                VideoInfoEntity videoInfoEntity = (VideoInfoEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), VideoInfoEntity.class);
                if (videoInfoEntity != null) {
                    aVar.b = videoInfoEntity.getPreview().getSize().getWidth();
                    aVar.c = videoInfoEntity.getPreview().getSize().getHeight();
                }
                com.xunmeng.pinduoduo.chat.datasdk.a.a.b.a().b(c, aVar);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000734b\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, Long.valueOf(c), ((MMessage) message).getMessageExt().identifier);
                l(message, str2, c, gVar);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734z\u0005\u0007%s\u0005\u0007%s", "0", str2, Long.valueOf(c));
            message.setStatus(2);
            gVar.b("videoPath empty", null);
            com.xunmeng.pinduoduo.chat.api.foundation.t.d(22);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.a.b
    public void b() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.j, m.f13138a);
    }

    private boolean k(Message message) {
        return com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.chat.base.c.r.a(), message.getLstMessage().getMallId());
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.a.b
    public boolean c(Message message) {
        String content = message.getLstMessage().getContent();
        if (!TextUtils.isEmpty(content) && (content.startsWith("http") || content.startsWith("https"))) {
            return true;
        }
        return false;
    }
}
