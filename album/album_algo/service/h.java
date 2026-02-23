package com.xunmeng.pinduoduo.album.album_algo.service;

import com.xunmeng.pinduoduo.common.upload.entity.e;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    private static h d;
    private GalerieService c = null;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f6189a;
        String b;
        b c;
        byte[] d;
        String e;
        String f;
        String g;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.album.album_algo.service.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C0336a {

            /* renamed from: a  reason: collision with root package name */
            boolean f6190a;
            String b;
            b c;
            byte[] d;
            String e;
            String f;
            String g;

            public static C0336a h() {
                return new C0336a();
            }

            public a o() {
                a aVar = new a();
                aVar.f6189a = this.f6190a;
                aVar.b = this.b;
                aVar.c = this.c;
                aVar.d = this.d;
                aVar.e = this.e;
                aVar.f = this.f;
                aVar.g = this.g;
                return aVar;
            }

            public C0336a i(boolean z) {
                this.f6190a = z;
                return this;
            }

            public C0336a j(String str) {
                this.b = str;
                return this;
            }

            public C0336a k(b bVar) {
                this.c = bVar;
                return this;
            }

            public C0336a l(byte[] bArr) {
                this.d = bArr;
                return this;
            }

            public C0336a m(String str) {
                this.e = str;
                return this;
            }

            public C0336a n(String str) {
                this.g = str;
                return this;
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes3.dex */
        public interface b {
            void a(int i, String str, String str2);
        }
    }

    public static synchronized h a() {
        h hVar;
        synchronized (h.class) {
            if (d == null) {
                h hVar2 = new h();
                d = hVar2;
                hVar2.c = GalerieService.getInstance();
            }
            hVar = d;
        }
        return hVar;
    }

    public void b(final a aVar) {
        e.a I = e.a.I();
        I.N(aVar.b);
        I.R(aVar.d);
        I.O(aVar.e);
        I.M(aVar.f);
        I.P(aVar.g);
        I.L(aVar.f6189a);
        I.T(new com.xunmeng.pinduoduo.common.upload.b.f() { // from class: com.xunmeng.pinduoduo.album.album_algo.service.h.1
            @Override // com.xunmeng.pinduoduo.common.upload.b.f
            public void onFinish(int i, String str, com.xunmeng.pinduoduo.common.upload.entity.e eVar, com.xunmeng.pinduoduo.common.upload.entity.c cVar) {
                String str2;
                if (cVar != null) {
                    str2 = cVar.j();
                } else {
                    str2 = null;
                }
                aVar.c.a(i, str, str2);
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.f
            public void onProgressChange(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.f
            public void onStart(com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
            }
        });
        this.c.asyncUpload(I.J());
    }
}
