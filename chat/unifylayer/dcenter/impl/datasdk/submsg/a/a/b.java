package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.b$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<String> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g c;
        final /* synthetic */ long d;
        final /* synthetic */ String e;

        AnonymousClass1(com.xunmeng.pinduoduo.chat.api.foundation.g gVar, long j, String str) {
            this.c = gVar;
            this.d = j;
            this.e = str;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(final String str, Object obj) {
            com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.c;
            final long j = this.d;
            final String str2 = this.e;
            m.a(gVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, j, str2) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.d

                /* renamed from: a  reason: collision with root package name */
                private final String f13040a;
                private final long b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.g) obj2).b(this.f13040a, new a(this.b, this.c, com.pushsdk.a.d));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13040a = str;
                    this.b = j;
                    this.c = str2;
                }
            });
            HashMap hashMap = new HashMap(2);
            l.I(hashMap, "error", "download audio failed");
            com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(29).g(hashMap).l();
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: f */
        public void a(final String str) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000733u", "0");
            com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.c;
            final long j = this.d;
            final String str2 = this.e;
            m.a(gVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(j, str2, str) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.c

                /* renamed from: a  reason: collision with root package name */
                private final long f13039a;
                private final String b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.g) obj).a(new a(this.f13039a, this.b, this.c));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13039a = j;
                    this.b = str2;
                    this.c = str;
                }
            });
        }
    }

    public static File b() {
        return e(true);
    }

    public static File c() {
        return e(false);
    }

    private static File f(File file, boolean z) {
        boolean z2;
        String str;
        if (file == null) {
            return null;
        }
        if (!l.G(file)) {
            z2 = com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.audio.downloadAudio.AudioUtil#getVoiceDir");
        } else {
            z2 = true;
        }
        if (z2) {
            if (z) {
                str = l.H(file) + File.separator + "voice" + File.separator + "disk_cache";
            } else {
                str = l.H(file) + File.separator + "voice";
            }
            File file2 = new File(str);
            if (!l.G(file2)) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2, "com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.audio.downloadAudio.AudioUtil#getVoiceDir");
            }
            return file2;
        }
        return null;
    }

    private static File e(boolean z) {
        return f(l.E(NewBaseApplication.b), z);
    }

    public static void a(long j, String str, com.xunmeng.pinduoduo.chat.api.foundation.g<a> gVar) {
        e.a().b(str, new AnonymousClass1(gVar, j, str));
    }

    public static boolean d() {
        return false;
    }
}
