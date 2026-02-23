package com.xunmeng.pinduoduo.chat.biz.multiMedia.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.basiccomponent.irisinterface.downloader.f;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.a.a;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.util.ChatStorageType;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static volatile a e;
    private final String d = "FileDownloader";
    private Map<String, com.xunmeng.basiccomponent.irisinterface.downloader.a<?>> f = new HashMap();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.multiMedia.a.a$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InterfaceC0519a f9603a;
        final /* synthetic */ String b;

        AnonymousClass1(InterfaceC0519a interfaceC0519a, String str) {
            this.f9603a = interfaceC0519a;
            this.b = str;
        }

        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        /* renamed from: d */
        public void onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
            if (dVar != null) {
                File file = new File(dVar.c);
                final String absolutePath = file.getAbsolutePath();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Sw\u0005\u0007%s", "0", absolutePath);
                if (l.G(file)) {
                    InterfaceC0519a interfaceC0519a = this.f9603a;
                    final String str = this.b;
                    m.a(interfaceC0519a, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, absolutePath) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.a.c

                        /* renamed from: a  reason: collision with root package name */
                        private final String f9605a;
                        private final String b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((a.InterfaceC0519a) obj).a(this.f9605a, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9605a = str;
                            this.b = absolutePath;
                        }
                    });
                    com.xunmeng.pinduoduo.chat.sync.a.a b = com.xunmeng.pinduoduo.chat.sync.a.a.b();
                    final String str2 = this.b;
                    b.c(new Runnable(str2, absolutePath) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.a.d

                        /* renamed from: a  reason: collision with root package name */
                        private final String f9606a;
                        private final String b;

                        @Override // java.lang.Runnable
                        public void run() {
                            a.AnonymousClass1.f(this.f9606a, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9606a = str2;
                            this.b = absolutePath;
                        }
                    });
                }
            }
        }

        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        public void onProgress(final long j, final long j2) {
            InterfaceC0519a interfaceC0519a = this.f9603a;
            final String str = this.b;
            m.a(interfaceC0519a, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, j, j2) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.a.e

                /* renamed from: a  reason: collision with root package name */
                private final String f9607a;
                private final long b;
                private final long c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((a.InterfaceC0519a) obj).b(this.f9607a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9607a = str;
                    this.b = j;
                    this.c = j2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(String str, String str2) {
            String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i();
            MMessage.MMessageExt mMessageExt = null;
            Message m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(i).m(str, null);
            if (m != null) {
                boolean z = m instanceof MMessage;
                if (z) {
                    mMessageExt = ((MMessage) m).getMessageExt();
                }
                mMessageExt.localFilePath = str2;
                if (z) {
                    ((MMessage) m).setMessageExt(mMessageExt);
                }
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(i).t(m);
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.multiMedia.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0519a {
        void a(String str, String str2);

        void b(String str, long j, long j2);
    }

    public static a a() {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a();
                }
            }
        }
        return e;
    }

    private a() {
    }

    private String g(String str) {
        int o;
        if (!TextUtils.isEmpty(str) && (o = l.o(str, ".")) != -1) {
            return i.a(str, o);
        }
        return ".0";
    }

    public void b(String str, String str2, InterfaceC0519a interfaceC0519a) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> c = f.a().c(new c.a().w(str).A("chat").y(TimeStamp.getRealLocalTimeV2() + g(str)).x(com.xunmeng.pinduoduo.chat.unifylayer.util.a.e(ChatStorageType.FILE)).K(true).H(60L, TimeUnit.SECONDS).B(4).T());
            if (c == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00072Sz", "0");
                return;
            }
            c.a(new AnonymousClass1(interfaceC0519a, str2));
            l.I(this.f, str2, c);
        }
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            m.a((com.xunmeng.basiccomponent.irisinterface.downloader.a) l.h(this.f, str), b.f9604a);
            this.f.remove(str);
        }
    }
}
