package com.xunmeng.pinduoduo.chat.timeline.video;

import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MomentsChatVideoInfoEntity;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.al;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends com.xunmeng.pinduoduo.av.a implements Comparable<e> {
    private static volatile int s;

    /* renamed from: a  reason: collision with root package name */
    public String f13017a;
    public long c;
    public String d;
    public int e;
    private Message o;
    private LstMessage p;
    private MomentsChatVideoInfoEntity q;
    private int r;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.c == ((e) obj).c;
    }

    public e(String str, Message message) {
        super("Pdd.MomentsChatVideoDownloadTask");
        this.r = -1;
        if (message != null) {
            this.d = str;
            this.o = message;
            this.c = p.c(message.getId());
            LstMessage lstMessage = (LstMessage) f.a(message.getMessageBody(), LstMessage.class);
            this.p = lstMessage;
            MomentsChatVideoInfoEntity momentsChatVideoInfoEntity = (MomentsChatVideoInfoEntity) f.d(lstMessage.getInfo(), MomentsChatVideoInfoEntity.class);
            this.q = momentsChatVideoInfoEntity;
            this.f13017a = momentsChatVideoInfoEntity.getVideoDownloadUrl();
        }
    }

    private void t(String str, String str2) {
        String str3;
        try {
            final File file = new File(str, str2);
            str3 = file.getAbsolutePath();
            try {
                com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> c = com.xunmeng.basiccomponent.irisinterface.downloader.f.a().c(new c.a().w(this.f13017a).A("MOMENTS_CHAT_SOUND_VIDEO").y(str2).x(str).K(false).T());
                if (c == null) {
                    i(str3, "create download caller failed");
                } else {
                    c.a(new DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d>() { // from class: com.xunmeng.pinduoduo.chat.timeline.video.e.1
                        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                        /* renamed from: c */
                        public void onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
                            PLog.logI("Pdd.MomentsChatVideoDownloadTask", "recordId: " + e.this.c + " onCompleted url: " + e.this.f13017a, "0");
                            String absolutePath = file.getAbsolutePath();
                            if (al.h(absolutePath) && dVar != null && dVar.f == 8) {
                                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().m(e.this.c, absolutePath);
                                e eVar = e.this;
                                eVar.m(eVar.d, absolutePath);
                                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().l(e.this.c, 0, 2);
                                e.this.k();
                            } else {
                                e.this.i(absolutePath, "local file invalid");
                            }
                            e.this.l();
                        }

                        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                        public void onProgress(long j, long j2) {
                            e.this.e = (int) ((j * 100) / j2);
                            e.this.f();
                        }
                    });
                }
            } catch (Exception e) {
                e = e;
                PLog.logI(com.pushsdk.a.d, "\u0005\u000732N", "0");
                i(str3, l.s(e));
            }
        } catch (Exception e2) {
            e = e2;
            str3 = com.pushsdk.a.d;
        }
    }

    public void f() {
        int i = this.e;
        if (i - this.r >= 10) {
            this.r = i;
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().l(this.c, this.e, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    /* renamed from: h */
    public Object[] b(Object[] objArr) {
        if (TextUtils.isEmpty(this.f13017a)) {
            D();
            return new Object[0];
        }
        String a2 = com.xunmeng.pinduoduo.chat.timeline.b.f.a();
        s++;
        String str = com.aimi.android.common.auth.b.g() + "_" + this.c + "_" + (System.currentTimeMillis() + s) + "_moments_chat_video_d";
        File file = new File(a2);
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.chat.timeline.video.MomentsChatVideoDownloadTask#execute");
        }
        t(a2, str);
        return new Object[0];
    }

    public int hashCode() {
        return (int) this.c;
    }

    public void k() {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.b.c(this.c, p.c(TimeStamp.getRealLocalTime()));
    }

    public void m(String str, String str2) {
        Message message = this.o;
        if (message != null) {
            l.I(message.getExt(), "msgVideoLocalPath", str2);
            com.xunmeng.pinduoduo.chat.timeline.b.b.f(str, this.o);
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: n */
    public int compareTo(e eVar) {
        return (eVar.c > this.c ? 1 : (eVar.c == this.c ? 0 : -1));
    }

    private void D() {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().l(this.c, 0, 4);
    }

    private void F(String str) {
        if (g.c(str)) {
            StorageApi.a.a(new File(str), "com.xunmeng.pinduoduo.chat.timeline.video.MomentsChatVideoDownloadTask");
        }
    }

    public void i(String str, String str2) {
        F(str);
        D();
        E(str, str2);
    }

    public void l() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("Pdd.MomentsChatVideoDownloadTask postCompleteTaskToMainThread", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.video.e.2
            @Override // java.lang.Runnable
            public void run() {
                d.a().d();
            }
        });
    }

    private void E(String str, String str2) {
    }
}
