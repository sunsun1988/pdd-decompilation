package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.a;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public a.InterfaceC0564a f13044a;
    private String f;
    private String g;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.b.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.common.upload.b.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f13045a;

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void d(int i, final String str, com.xunmeng.pinduoduo.common.upload.entity.d dVar, final String str2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000733N\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str, str2);
            if (!TextUtils.isEmpty(str2)) {
                m.a(this.f13045a, new com.xunmeng.pinduoduo.chat.api.foundation.c(str2) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.b.e

                    /* renamed from: a  reason: collision with root package name */
                    private final String f13049a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((g) obj).a(this.f13049a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13049a = str2;
                    }
                });
            } else {
                m.a(this.f13045a, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.b.f

                    /* renamed from: a  reason: collision with root package name */
                    private final String f13050a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((g) obj).b(this.f13050a, com.pushsdk.a.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13050a = str;
                    }
                });
            }
        }

        AnonymousClass1(g gVar) {
            this.f13045a = gVar;
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void c(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
            if (a.this.f13044a != null) {
                a.this.f13044a.a(((float) j) / ((float) j2));
            }
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void b(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(g gVar) {
        gVar.b(h.h("file %s not exists", this.g), com.pushsdk.a.d);
    }

    public void b(g<String> gVar) {
        if (!com.aimi.android.common.util.g.c(this.g)) {
            m.a(gVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.b.b

                /* renamed from: a  reason: collision with root package name */
                private final a f13046a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f13046a.e((g) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13046a = this;
                }
            });
        } else if (TextUtils.isEmpty(this.f)) {
            m.a(gVar, c.f13047a);
        } else if (new File(this.g).length() <= 0) {
            m.a(gVar, d.f13048a);
        } else {
            GalerieService.getInstance().asyncUpload(d.a.M().V(this.g).W(this.f).X("audio/aac").as("chat").T(true).ag(new AnonymousClass1(gVar)).N());
        }
    }

    public a(String str, String str2, a.InterfaceC0564a interfaceC0564a) {
        this.f = str;
        this.g = str2;
        this.f13044a = interfaceC0564a;
    }
}
