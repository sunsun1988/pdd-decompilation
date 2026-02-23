package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.entity.FileEntity;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.io.File;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.chat.mallsdk.a.b {
    static final /* synthetic */ boolean e = true;
    public String d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.common.upload.b.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Message f13127a;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g e;
        final /* synthetic */ int f;

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void d(int i, String str, com.xunmeng.pinduoduo.common.upload.entity.d dVar, String str2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734l\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str, str2);
            if (TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.e, e.f13131a);
                if (this.f == 2 && !a.this.f()) {
                    com.xunmeng.pinduoduo.chat.api.foundation.t.d(33);
                    return;
                }
                return;
            }
            FileEntity fileEntity = (FileEntity) this.f13127a.getInfo(FileEntity.class);
            fileEntity.downloadUrl = str2;
            this.f13127a.getLstMessage().setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(fileEntity), JsonObject.class));
            com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.e;
            final Message message = this.f13127a;
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(gVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(message) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.f

                /* renamed from: a  reason: collision with root package name */
                private final Message f13132a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.g) obj).a(this.f13132a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13132a = message;
                }
            });
        }

        AnonymousClass1(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g gVar, int i) {
            this.f13127a = message;
            this.e = gVar;
            this.f = i;
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void c(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
            j.a().b(com.xunmeng.pinduoduo.aop_defensor.p.c(this.f13127a.getId()), (int) ((((float) j) * 100.0f) / ((float) j2)));
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void b(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        }
    }

    private boolean j(String str, FileEntity fileEntity) {
        long j;
        if (TextUtils.equals(fileEntity.fileType, "1")) {
            j = 26214400;
        } else {
            j = 15728640;
        }
        if (new File(str).length() > j) {
            return e;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.a.b
    public void a(Message message, int i, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        String str;
        if (message != null) {
            String str2 = ((MMessage) message).getMessageExt().localFilePath;
            if (TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(gVar, b.f13128a);
                if (i == 2 && !f()) {
                    com.xunmeng.pinduoduo.chat.api.foundation.t.d(31);
                }
            } else if (!e && str2 == null) {
                throw new AssertionError();
            } else {
                if (!com.xunmeng.pinduoduo.aop_defensor.l.G(new File(str2))) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000734p\u0005\u0007%s", "0", str2);
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(gVar, c.f13129a);
                    if (i == 2 && !f()) {
                        com.xunmeng.pinduoduo.chat.api.foundation.t.d(31);
                        return;
                    }
                    return;
                }
                FileEntity fileEntity = (FileEntity) message.getInfo(FileEntity.class);
                if (j(str2, fileEntity)) {
                    Message0 message0 = new Message0("message_chat_toast_on_ui");
                    message0.put("toast_text", "大小超过限制，无法发送");
                    MessageCenter.getInstance().send(message0);
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(gVar, d.f13130a);
                    if (i == 2 && !f()) {
                        com.xunmeng.pinduoduo.chat.api.foundation.t.d(32);
                        return;
                    }
                    return;
                }
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "original_local_path", str2);
                if (TextUtils.equals(fileEntity.fileType, "1")) {
                    str = "chat-pic-big-image";
                } else {
                    str = "pdd_chat_file";
                }
                GalerieService.getInstance().asyncUpload(d.a.M().V(str2).W(str).as("app_chat").aa(0).af(hashMap).T(e).ag(new AnonymousClass1(message, gVar, i)).N());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.a.b
    public boolean c(Message message) {
        FileEntity fileEntity = (FileEntity) message.getInfo(FileEntity.class);
        if (fileEntity != null && !TextUtils.isEmpty(fileEntity.downloadUrl) && fileEntity.downloadUrl.startsWith("http")) {
            return e;
        }
        return false;
    }

    public boolean f() {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.d));
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.a.b
    public void b() {
    }
}
