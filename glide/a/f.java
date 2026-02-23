package com.xunmeng.pinduoduo.glide.a;

import android.content.Context;
import com.bumptech.glide.load.b.i;
import com.bumptech.glide.load.b.j;
import com.xunmeng.basiccomponent.cdn.b;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f implements com.bumptech.glide.load.b.b.c<com.bumptech.glide.load.b.e> {
    private final com.xunmeng.basiccomponent.cdn.b c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements j<com.bumptech.glide.load.b.e, InputStream> {
        private final com.xunmeng.basiccomponent.cdn.b c;

        @Override // com.bumptech.glide.load.b.j
        public i<com.bumptech.glide.load.b.e, InputStream> a(Context context, com.bumptech.glide.load.b.d dVar) {
            return new f(this.c);
        }

        public a(Context context) {
            this.c = new b.a().g(context).h("image").k(new d()).i(com.xunmeng.pinduoduo.glide.e.a.e()).j(new c()).l(com.xunmeng.pinduoduo.glide.config.d.c().a()).m();
        }

        @Override // com.bumptech.glide.load.b.j
        public void b() {
        }
    }

    @Override // com.bumptech.glide.load.b.i
    /* renamed from: a */
    public com.bumptech.glide.load.a.c<InputStream> b(com.bumptech.glide.load.b.e eVar, int i, int i2) {
        return new e(this.c, eVar.a());
    }

    public f(com.xunmeng.basiccomponent.cdn.b bVar) {
        this.c = bVar;
    }
}
