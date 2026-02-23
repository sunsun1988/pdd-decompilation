package com.xunmeng.pinduoduo.lego.v8.component;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.a.b;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.x;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.ArrayList;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class x extends com.xunmeng.pinduoduo.lego.v8.component.a<ImageView> {
    static a.b g = new a.b("image", 1);
    public volatile boolean b;
    public volatile Boolean c;
    public volatile String d;
    Context e;
    public com.xunmeng.pinduoduo.lego.v8.core.ac f;
    private Target y;
    private boolean z;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public x b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new x(cVar, node);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public com.xunmeng.pinduoduo.lego.v8.parser.a f16828a;
        private String f;
        private boolean g;

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        private class a implements Runnable {
            private Drawable b;
            private boolean c;
            private com.xunmeng.pinduoduo.lego.v8.parser.a d;

            public a(boolean z, com.xunmeng.pinduoduo.lego.v8.parser.a aVar, Drawable drawable) {
                this.c = z;
                this.b = drawable;
                this.d = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c) {
                    x.this.n(b.this.f16828a, null);
                } else {
                    x.this.p(b.this.f16828a);
                }
            }
        }

        b(String str, com.xunmeng.pinduoduo.lego.v8.parser.a aVar, boolean z) {
            this.f = str;
            this.f16828a = aVar;
            this.g = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            x.this.p(this.f16828a);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(Bitmap bitmap) {
            if (x.this.b && this.g) {
                return;
            }
            com.makeramen.roundedimageview.a l = com.makeramen.roundedimageview.a.l(bitmap);
            x.this.r(l, this.f16828a);
            if (this.g) {
                return;
            }
            x.this.b = true;
            com.xunmeng.pinduoduo.lego.a.f(new a(true, this.f16828a, l));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(byte[] bArr) {
            if (x.this.b && this.g) {
                return;
            }
            ((ImageView) x.this.mView).setTag(R.id.pdd_res_0x7f09093d, this.f);
            GlideUtils.Builder build = GlideUtils.with(x.this.e).load(bArr).build();
            x xVar = x.this;
            build.into(new d((ImageView) xVar.mView, this.f16828a, this.f));
            if (this.g) {
                return;
            }
            x.this.b = true;
            com.xunmeng.pinduoduo.lego.a.f(new a(true, this.f16828a, null));
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = new a(false, this.f16828a, null);
            if (TextUtils.isEmpty(this.f)) {
                if (this.g) {
                    return;
                }
                com.xunmeng.pinduoduo.lego.a.f(aVar);
                return;
            }
            try {
                int indexOf = this.f.indexOf("base64,");
                if (indexOf == -1) {
                    if (this.g) {
                        return;
                    }
                    com.xunmeng.pinduoduo.lego.a.f(aVar);
                    return;
                }
                final byte[] V = com.xunmeng.pinduoduo.lego.dependency.a.g().V(this.f.substring(indexOf + 7));
                if (V == null) {
                    if (this.g) {
                        return;
                    }
                    com.xunmeng.pinduoduo.lego.a.f(aVar);
                } else if (this.f.substring(0, indexOf).contains("gif")) {
                    if (x.this.b && this.g) {
                        return;
                    }
                    com.xunmeng.pinduoduo.lego.a.f(new Runnable(this, V) { // from class: com.xunmeng.pinduoduo.lego.v8.component.y

                        /* renamed from: a  reason: collision with root package name */
                        private final x.b f16832a;
                        private final byte[] b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f16832a.e(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16832a = this;
                            this.b = V;
                        }
                    });
                } else {
                    final Bitmap decodeByteArray = BitmapFactory.decodeByteArray(V, 0, V.length, new BitmapFactory.Options());
                    if (decodeByteArray == null) {
                        if (this.g) {
                            return;
                        }
                        com.xunmeng.pinduoduo.lego.a.f(aVar);
                    } else if (x.this.b && this.g) {
                    } else {
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable(this, decodeByteArray) { // from class: com.xunmeng.pinduoduo.lego.v8.component.z

                            /* renamed from: a  reason: collision with root package name */
                            private final x.b f16833a;
                            private final Bitmap b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f16833a.d(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16833a = this;
                                this.b = decodeByteArray;
                            }
                        });
                    }
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                com.xunmeng.pinduoduo.lego.v8.core.a bz = x.this.legoContext.bz();
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = x.this.legoContext;
                Context bI = x.this.legoContext.bI();
                bz.f(cVar, bI, 1002, "ImageComponent decode base64 failed, data str : " + this.f);
                if (!this.g) {
                    com.xunmeng.pinduoduo.lego.a.f(new Runnable(this) { // from class: com.xunmeng.pinduoduo.lego.v8.component.aa

                        /* renamed from: a  reason: collision with root package name */
                        private final x.b f16783a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f16783a.c();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16783a = this;
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class c implements Runnable {
        private String d;
        private com.xunmeng.pinduoduo.lego.v8.parser.a e;

        c(String str, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
            this.d = str;
            this.e = aVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(Bitmap bitmap) {
            if (!x.this.b) {
                x.this.r(com.makeramen.roundedimageview.a.l(bitmap), this.e);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(byte[] bArr) {
            if (!x.this.b) {
                ((ImageView) x.this.mView).setTag(R.id.pdd_res_0x7f09093d, this.d);
                GlideUtils.Builder build = GlideUtils.with(x.this.e).load(bArr).build();
                x xVar = x.this;
                build.into(new d((ImageView) xVar.mView, this.e, this.d));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.d)) {
                return;
            }
            try {
                int indexOf = this.d.indexOf("base64,");
                if (indexOf != -1) {
                    final byte[] V = com.xunmeng.pinduoduo.lego.dependency.a.g().V(this.d.substring(indexOf + 7));
                    if (V != null) {
                        if (this.d.substring(0, indexOf).contains("gif")) {
                            if (!x.this.b) {
                                com.xunmeng.pinduoduo.lego.a.f(new Runnable(this, V) { // from class: com.xunmeng.pinduoduo.lego.v8.component.ab

                                    /* renamed from: a  reason: collision with root package name */
                                    private final x.c f16784a;
                                    private final byte[] b;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        this.f16784a.c(this.b);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.f16784a = this;
                                        this.b = V;
                                    }
                                });
                            }
                        } else {
                            final Bitmap decodeByteArray = BitmapFactory.decodeByteArray(V, 0, V.length, new BitmapFactory.Options());
                            if (!x.this.b) {
                                com.xunmeng.pinduoduo.lego.a.f(new Runnable(this, decodeByteArray) { // from class: com.xunmeng.pinduoduo.lego.v8.component.ac

                                    /* renamed from: a  reason: collision with root package name */
                                    private final x.c f16785a;
                                    private final Bitmap b;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        this.f16785a.b(this.b);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.f16785a = this;
                                        this.b = decodeByteArray;
                                    }
                                });
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                com.xunmeng.pinduoduo.lego.v8.core.a bz = x.this.legoContext.bz();
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = x.this.legoContext;
                Context bI = x.this.legoContext.bI();
                bz.f(cVar, bI, 1002, "ImageComponent DecodePlaceholder failed, placeHolder: " + this.d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class d extends com.bumptech.glide.request.target.h<com.bumptech.glide.load.resource.a.b> implements e {
        private ImageView f;
        private com.xunmeng.pinduoduo.lego.v8.parser.a g;
        private String h;
        private String j = com.pushsdk.a.d;
        private long i = System.currentTimeMillis();

        d(ImageView imageView, com.xunmeng.pinduoduo.lego.v8.parser.a aVar, String str) {
            this.f = imageView;
            this.g = aVar;
            this.h = str;
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.component.x.e
        public void b(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, String str) {
            this.g = aVar;
            this.h = str;
            this.i = System.currentTimeMillis();
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: d */
        public void onResourceReady(com.bumptech.glide.load.resource.a.b bVar, com.bumptech.glide.request.a.e<? super com.bumptech.glide.load.resource.a.b> eVar) {
            String str;
            Drawable b;
            int i;
            Object tag = this.f.getTag(R.id.pdd_res_0x7f09093d);
            if (tag instanceof String) {
                str = (String) tag;
            } else {
                str = null;
            }
            if (!TextUtils.equals(this.g.U, str)) {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.image", "Image onResourceReady urls not equal, url:" + this.g.U + ", get:" + str);
                return;
            }
            if (this.g.fW(295) && this.g.eM != null) {
                bVar.k(new b.a(this) { // from class: com.xunmeng.pinduoduo.lego.v8.component.ad
                    private final x.d b;

                    @Override // com.bumptech.glide.load.resource.a.b.a
                    public void a() {
                        this.b.e();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
            if (bVar != null && bVar.a()) {
                int i2 = -1;
                if (this.g.fW(275)) {
                    i = this.g.et;
                } else {
                    i = -1;
                }
                if (i >= 0) {
                    i2 = i;
                }
                bVar.b(i2);
                if (!this.g.fW(156) || this.g.ce) {
                    bVar.start();
                }
                this.f.setImageDrawable(bVar);
            } else {
                if (this.g.aj == 0 && this.g.ak == 0 && this.g.am == 0 && this.g.al == 0 && !this.g.fW(55) && !this.g.fW(56)) {
                    b = bVar;
                } else {
                    b = com.xunmeng.pinduoduo.lego.b.a.b(bVar);
                }
                x.this.r(b, this.g);
            }
            x.this.b = true;
            x.this.n(this.g, bVar);
            x.this.c = null;
            x.this.q(this.h, (float) (System.currentTimeMillis() - this.i));
            x.this.l(this.f, this.g);
            if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                com.xunmeng.pinduoduo.lego.v8.e.c.c(1, this.h, this.j, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - x.this.legoContext.cF())) / 1000.0f, com.pushsdk.a.d);
                com.xunmeng.pinduoduo.lego.v8.e.c.c(2, this.h, this.j, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - x.this.legoContext.cF())) / 1000.0f, com.pushsdk.a.d);
                com.xunmeng.pinduoduo.lego.v8.e.c.c(5, this.h, this.j, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - x.this.legoContext.cF())) / 1000.0f, com.pushsdk.a.d);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e() {
            x.this.m(this.g);
        }

        @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
        public void onLoadFailed(Exception exc, Drawable drawable) {
            String str;
            ((ImageView) x.this.mView).setImageDrawable(null);
            x.this.p(this.g);
            StringBuilder sb = new StringBuilder();
            sb.append("lego image loaded failed: ");
            String str2 = com.pushsdk.a.d;
            if (exc != null) {
                str = exc.toString() + ", url: ";
            } else {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            sb.append(this.h);
            x.this.legoContext.bw().e("LegoV8.image", sb.toString());
            x.this.q(this.h, (float) (System.currentTimeMillis() - this.i));
            if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                com.xunmeng.pinduoduo.lego.v8.e.c.c(3, this.h, this.j, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - x.this.legoContext.cF())) / 1000.0f, com.pushsdk.a.d);
                com.xunmeng.pinduoduo.lego.v8.e.c.c(2, this.h, this.j, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - x.this.legoContext.cF())) / 1000.0f, com.pushsdk.a.d);
                String str3 = this.h;
                String str4 = this.j;
                long currentTimeMillis = System.currentTimeMillis();
                float currentTimeMillis2 = ((float) (System.currentTimeMillis() - x.this.legoContext.cF())) / 1000.0f;
                if (exc != null) {
                    str2 = exc.toString();
                }
                com.xunmeng.pinduoduo.lego.v8.e.c.c(4, str3, str4, currentTimeMillis, currentTimeMillis2, str2);
            }
        }

        @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
        public void onLoadStarted(Drawable drawable) {
            this.i = System.currentTimeMillis();
            x.this.j(drawable, this.g, this.f);
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.component.x.e
        public void c(String str) {
            this.j = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface e {
        void b(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, String str);

        void c(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class f extends com.xunmeng.pinduoduo.glide.target.a implements e {
        private ImageView e;
        private com.xunmeng.pinduoduo.lego.v8.parser.a f;
        private String g;
        private long h;
        private String i;

        f(ImageView imageView, com.xunmeng.pinduoduo.lego.v8.parser.a aVar, String str) {
            super(null);
            this.i = com.pushsdk.a.d;
            this.e = imageView;
            this.f = aVar;
            this.g = str;
            this.h = System.currentTimeMillis();
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.component.x.e
        public void b(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, String str) {
            this.f = aVar;
            this.g = str;
            this.h = System.currentTimeMillis();
        }

        @Override // com.xunmeng.pinduoduo.glide.target.a
        public void c(Drawable drawable) {
            String str;
            Object tag = this.e.getTag(R.id.pdd_res_0x7f09093d);
            if (tag instanceof String) {
                str = (String) tag;
            } else {
                str = null;
            }
            if (!TextUtils.equals(this.f.U, str)) {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.image", "Image onResourceReady urls not equal, url:" + this.f.U + ", get:" + str);
                return;
            }
            x.this.setBackgroundDrawable(drawable);
            x.this.b = true;
            x.this.n(this.f, null);
            x.this.c = null;
            x.this.q(this.g, (float) (System.currentTimeMillis() - this.h));
            x.this.l(this.e, this.f);
        }

        @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
        public void onLoadFailed(Drawable drawable) {
            x.this.setBackgroundDrawable(null);
            x.this.p(this.f);
            x.this.legoContext.bw().e("LegoV8.image", "lego image loaded failed: " + this.g);
            x.this.q(this.g, (float) (System.currentTimeMillis() - this.h));
        }

        @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(Drawable drawable) {
            this.h = System.currentTimeMillis();
            x.this.j(drawable, this.f, this.e);
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.component.x.e
        public void c(String str) {
            this.i = str;
        }
    }

    public void o(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, Drawable drawable) {
        int i = 1;
        this.z = true;
        try {
            if (this.legoContext != null && aVar.dG != null) {
                boolean aV = this.legoContext.aV();
                if (this.c != null) {
                    JSONObject jSONObject = new JSONObject();
                    if (!this.c.booleanValue()) {
                        i = 0;
                    }
                    jSONObject.put("resourceFrom", i);
                    if (this.d != null) {
                        jSONObject.put("resourceFinalUrl", this.d);
                    }
                    if (aV) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
                        arrayList.add(Parser.Node.a(drawable));
                        this.legoContext.cf().s(aVar.dG, arrayList);
                    } else {
                        this.legoContext.cf().k(aVar.dG, jSONObject);
                    }
                } else if (aV) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Parser.Node.undefinedNode());
                    arrayList2.add(Parser.Node.a(drawable));
                    this.legoContext.cf().s(aVar.dG, arrayList2);
                } else {
                    this.legoContext.cf().r(aVar.dG);
                }
            }
        } catch (Exception e2) {
            this.legoContext.bw().e("LegoV8.image", "call image onload error", e2);
        }
        this.z = false;
    }

    private boolean A() {
        ((ImageView) this.mView).setImageDrawable(null);
        setBackgroundDrawable(null);
        ((ImageView) this.mView).setTag(R.id.pdd_res_0x7f09093d, null);
        return true;
    }

    private void B(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        String str;
        String str2;
        String str3;
        Runnable cVar;
        boolean z;
        Target dVar;
        Runnable cVar2;
        StringBuilder sb = new StringBuilder();
        sb.append("setImageUrl: ");
        if (G(aVar.U)) {
            str = "base64, src length :" + com.xunmeng.pinduoduo.aop_defensor.l.m(aVar.U);
        } else {
            str = aVar.U;
        }
        sb.append(str);
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.image", sb.toString());
        if (aVar.fO.d(42)) {
            str2 = aVar.U;
        } else {
            str2 = null;
        }
        if (aVar.fO.d(43)) {
            str3 = aVar.V;
        } else {
            str3 = null;
        }
        boolean z2 = true;
        if (aVar.es != null) {
            if (this.legoContext.aV()) {
                try {
                    Parser.Node s = this.legoContext.cf().s(aVar.es, new ArrayList());
                    if (s.l instanceof com.bumptech.glide.load.resource.a.b) {
                        com.bumptech.glide.load.resource.a.b bVar = (com.bumptech.glide.load.resource.a.b) s.l;
                        if (!bVar.c().isRecycled()) {
                            this.b = true;
                            ((ImageView) this.mView).setTag(R.id.pdd_res_0x7f09093d, "setImage:" + bVar.hashCode());
                            r(bVar, aVar);
                            return;
                        }
                    }
                } catch (Exception e2) {
                    this.legoContext.bw().e("LegoV8.image", "call set image error", e2);
                }
            } else {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.image", "android不支持setImage属性");
                this.legoContext.bz().f(this.legoContext, this.legoContext.bI(), 1002, "android不支持setImage属性");
            }
        }
        if (!TextUtils.isEmpty(str2) && !G(str2)) {
            Object tag = ((ImageView) this.mView).getTag(R.id.pdd_res_0x7f09093d);
            if ((tag instanceof String) && !TextUtils.equals(str2, (CharSequence) tag)) {
                ((ImageView) this.mView).setImageDrawable(null);
                setBackgroundDrawable(null);
            }
            String scheme = com.xunmeng.pinduoduo.aop_defensor.r.a(str2).getScheme();
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("http", scheme) && !com.xunmeng.pinduoduo.aop_defensor.l.R("https", scheme)) {
                z = false;
            } else {
                z = true;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("local", scheme)) {
                D(str2, aVar);
                return;
            }
            GlideUtils.Builder load = GlideUtils.with(this.e).priority(Priority.IMMEDIATE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.x.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z3, boolean z4) {
                    String str4;
                    x.this.c = Boolean.valueOf(z3);
                    x xVar = x.this;
                    if (obj2 instanceof String) {
                        str4 = (String) obj2;
                    } else {
                        str4 = null;
                    }
                    xVar.d = str4;
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z3) {
                    return false;
                }
            }).load(str2);
            if (aVar.fO.d(113)) {
                load.scene(aVar.bn);
            }
            if (aVar.fO.d(45)) {
                load.watermark(aVar.X);
            }
            if (aVar.fW(286)) {
                load.cacheConfig(aVar.eD);
            }
            if (aVar.fW(305) && aVar.eW) {
                load.ignoreComponentPackage();
            }
            if (aVar.fW(280)) {
                int i = aVar.ex;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                load.diskCacheStrategy(DiskCacheStrategy.RESULT);
                            }
                        } else {
                            load.diskCacheStrategy(DiskCacheStrategy.SOURCE);
                        }
                    } else {
                        load.diskCacheStrategy(DiskCacheStrategy.NONE);
                    }
                } else {
                    load.diskCacheStrategy(DiskCacheStrategy.ALL);
                }
            }
            if (aVar.fW(306) && aVar.eX != 0 && aVar.fW(307) && aVar.eY != 0) {
                load.imageCDNParams(aVar.eY, aVar.eX);
            } else if (aVar.fW(267)) {
                int i2 = aVar.el;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    load.imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN);
                                }
                            } else {
                                load.imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN);
                            }
                        } else {
                            load.imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
                        }
                    } else {
                        load.imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN);
                    }
                } else if (aVar.g > 0.0f) {
                    load.width((int) aVar.g);
                }
            } else if (aVar.g > 0.0f && z) {
                load.width((int) aVar.g);
            }
            if (aVar.fW(297) && aVar.eO.length == 2) {
                load.override((int) com.xunmeng.pinduoduo.lego.v8.parser.d.b(com.xunmeng.pinduoduo.aop_defensor.l.d(aVar.eO, 0), this.legoContext), (int) com.xunmeng.pinduoduo.lego.v8.parser.d.b(com.xunmeng.pinduoduo.aop_defensor.l.d(aVar.eO, 1), this.legoContext));
            }
            if (!z) {
                if (aVar.fW(282) || aVar.fW(281)) {
                    load.transform(new com.xunmeng.pinduoduo.glide.g.a(this.legoContext.bI(), (int) aVar.ey, (int) aVar.ez));
                }
            } else {
                if (aVar.fW(281)) {
                    load.gaussRadius((int) aVar.ey);
                }
                if (aVar.fW(282)) {
                    load.gaussSigma((int) aVar.ez);
                }
            }
            this.b = false;
            if (!TextUtils.isEmpty(str3)) {
                if (str3.startsWith("local")) {
                    load.placeholder(F(str3));
                } else {
                    if (!this.legoContext.aY()) {
                        cVar2 = new c(str3, aVar);
                    } else {
                        cVar2 = new b(str3, aVar, true);
                    }
                    if (!aVar.eE) {
                        com.xunmeng.pinduoduo.lego.dependency.a.g().o("ImageViewComponent#V8ImageSetImageUrlNew", cVar2);
                    } else {
                        com.xunmeng.pinduoduo.lego.a.f(cVar2);
                    }
                }
            } else if (aVar.fO.d(235)) {
                load.placeholder(new ColorDrawable(aVar.dF));
            }
            String as = this.legoContext.as();
            if (aVar.fF + aVar.fG + aVar.fH + aVar.fI == 0) {
                z2 = false;
            }
            Target target = this.y;
            if (target != null && z2 != (target instanceof f)) {
                this.y = null;
            }
            Target target2 = this.y;
            if (target2 == null) {
                if (z2) {
                    dVar = new f((ImageView) this.mView, aVar, str2);
                } else {
                    dVar = new d((ImageView) this.mView, aVar, str2);
                }
                this.y = dVar;
            } else {
                ((e) target2).b(aVar, str2);
            }
            if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                ((e) this.y).c(as);
                com.xunmeng.pinduoduo.lego.v8.e.c.c(0, str2, as, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - this.legoContext.cF())) / 1000.0f, com.pushsdk.a.d);
            }
            ((ImageView) this.mView).setTag(R.id.pdd_res_0x7f09093d, str2);
            load.build().into(this.y);
            return;
        }
        if (str3 == null && G(str2)) {
            z2 = false;
        } else {
            str2 = str3;
        }
        ((ImageView) this.mView).setImageDrawable(null);
        setBackgroundDrawable(null);
        this.b = false;
        if (!TextUtils.isEmpty(str2)) {
            if (str2.startsWith("local")) {
                C(str2, aVar);
                return;
            }
            if (this.legoContext.aY()) {
                cVar = new b(str2, aVar, z2);
            } else {
                cVar = new c(str2, aVar);
            }
            if (!aVar.eE) {
                com.xunmeng.pinduoduo.lego.dependency.a.g().o("ImageViewComponent#V8ImageSetImageUrlNew", cVar);
            } else {
                com.xunmeng.pinduoduo.lego.a.f(cVar);
            }
        }
    }

    private Drawable E(String str) {
        try {
            String[] split = str.split("/");
            return this.e.getResources().getDrawable(this.e.getResources().getIdentifier(split[split.length - 1], "drawable", this.e.getPackageName()));
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.lego.log.d.d("LegoV8.image", "getDrawableFromResource failed:" + str, e2);
            return null;
        }
    }

    private Drawable F(String str) {
        try {
            String[] split = str.split("/");
            String str2 = split[split.length - 1];
            AssetManager assets = this.e.getAssets();
            Bitmap decodeStream = BitmapFactory.decodeStream(assets.open(str2 + ".png"));
            if (decodeStream != null) {
                return new BitmapDrawable(this.e.getResources(), decodeStream);
            }
            return null;
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.lego.log.d.d("LegoV8.image", "getDrawableFromAssets failed: " + str, e2);
            return null;
        }
    }

    private static boolean G(String str) {
        if (str != null && str.startsWith("data:")) {
            return true;
        }
        return false;
    }

    public void j(Drawable drawable, com.xunmeng.pinduoduo.lego.v8.parser.a aVar, ImageView imageView) {
        if (drawable != null) {
            if (aVar.aj != 0 || aVar.ak != 0 || aVar.am != 0 || aVar.al != 0 || aVar.fW(55) || aVar.fW(56)) {
                drawable = com.xunmeng.pinduoduo.lego.b.a.b(drawable);
            }
            r(drawable, aVar);
        }
    }

    public void l(final ImageView imageView, final com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (this.legoContext != null && !(this.f instanceof com.xunmeng.pinduoduo.lego.v8.core.q)) {
            if (android.support.v4.view.u.ai(imageView)) {
                int measuredHeight = imageView.getMeasuredHeight() * imageView.getMeasuredWidth();
                if (measuredHeight == 0) {
                    measuredHeight = (int) (aVar.g * aVar.m);
                }
                this.f.Y(measuredHeight);
                return;
            }
            com.xunmeng.pinduoduo.lego.dependency.a.g().aq(imageView, "ImageViewComponent#onResourceReady", com.xunmeng.pinduoduo.lego.dependency.a.g().ar(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.component.x.2
                @Override // java.lang.Runnable
                public void run() {
                    int measuredHeight2 = imageView.getMeasuredHeight() * imageView.getMeasuredWidth();
                    if (measuredHeight2 == 0) {
                        measuredHeight2 = (int) (aVar.g * aVar.m);
                    }
                    x.this.f.Y(measuredHeight2);
                }
            }));
        }
    }

    public void m(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        try {
            if (this.legoContext != null && aVar.eM != null) {
                this.legoContext.cf().r(aVar.eM);
            }
        } catch (Exception e2) {
            this.legoContext.bw().e("LegoV8.image", "call image onload error", e2);
        }
    }

    public void n(final com.xunmeng.pinduoduo.lego.v8.parser.a aVar, final Drawable drawable) {
        if (this.z) {
            com.xunmeng.pinduoduo.lego.a.g(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.component.x.3
                @Override // java.lang.Runnable
                public void run() {
                    x.this.o(aVar, drawable);
                }
            });
        } else {
            o(aVar, drawable);
        }
    }

    public void p(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        try {
            if (this.legoContext != null && aVar.dH != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = this.legoContext.bw();
                bw.e("LegoV8.image", "call image onerror: " + aVar.U);
                this.legoContext.cf().r(aVar.dH);
            }
        } catch (Exception e2) {
            this.legoContext.bw().e("LegoV8.image", "call image onerror catch exception", e2);
        }
    }

    public void q(String str, float f2) {
        com.xunmeng.pinduoduo.lego.v8.core.ac acVar = this.f;
        if (acVar != null) {
            acVar.ab(str, f2, this.legoContext);
        }
    }

    public void r(Drawable drawable, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (drawable instanceof com.makeramen.roundedimageview.a) {
            com.makeramen.roundedimageview.a aVar2 = (com.makeramen.roundedimageview.a) drawable;
            try {
                aVar2.o(aVar.aj, aVar.ak, aVar.am, aVar.al);
            } catch (Exception e2) {
                this.legoContext.bw().e("LegoV8.image", com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
            }
            aVar2.q(aVar.ah);
            aVar2.p(aVar.ai);
            if (aVar.fW(199)) {
                aVar2.t(aVar.cV);
            } else if (aVar.fW(44)) {
                aVar2.t(aVar.W);
            } else {
                aVar2.t(ImageView.ScaleType.FIT_XY);
            }
            if (this.mView != 0) {
                ((ImageView) this.mView).setScaleType(ImageView.ScaleType.FIT_XY);
            }
        } else if (aVar.fW(199)) {
            ((ImageView) this.mView).setScaleType(aVar.cV);
        } else if (aVar.fW(44)) {
            ((ImageView) this.mView).setScaleType(aVar.W);
        }
        if (this.mView != 0) {
            ((ImageView) this.mView).setImageDrawable(drawable);
        }
    }

    public com.bumptech.glide.load.resource.a.b s() {
        if (this.mView == 0) {
            return null;
        }
        Drawable drawable = ((ImageView) this.mView).getDrawable();
        if (!(drawable instanceof com.bumptech.glide.load.resource.a.b)) {
            return null;
        }
        com.bumptech.glide.load.resource.a.b bVar = (com.bumptech.glide.load.resource.a.b) drawable;
        if (!bVar.a()) {
            return null;
        }
        return bVar;
    }

    public x(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        this.b = false;
        this.e = cVar.bI();
        this.f = cVar.by();
    }

    private void C(String str, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Drawable F = F(str);
        try {
            if (F == null) {
                try {
                    F = E(str);
                } catch (Exception unused) {
                    com.xunmeng.pinduoduo.lego.log.d.e("LegoV8.image", "load drawable failed, image url:" + str);
                }
            }
            if (F != null) {
                if (aVar.aj != 0 || aVar.ak != 0 || aVar.am != 0 || aVar.al != 0 || aVar.fW(55) || aVar.fW(56)) {
                    F = com.xunmeng.pinduoduo.lego.b.a.b(F);
                }
                r(F, aVar);
            } else {
                ((ImageView) this.mView).setImageDrawable(F);
            }
            q(str, (float) (SystemClock.elapsedRealtime() - elapsedRealtime));
        } catch (Throwable th) {
            q(str, (float) (SystemClock.elapsedRealtime() - elapsedRealtime));
            throw th;
        }
    }

    private void D(String str, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Drawable F = F(str);
        if (F == null) {
            F = E(str);
        }
        if (F != null) {
            if (aVar.aj != 0 || aVar.ak != 0 || aVar.am != 0 || aVar.al != 0 || aVar.fW(55) || aVar.fW(56)) {
                F = com.xunmeng.pinduoduo.lego.b.a.b(F);
            }
            r(F, aVar);
            n(aVar, null);
        } else {
            r(null, aVar);
            p(aVar);
        }
        q(str, (float) (SystemClock.elapsedRealtime() - elapsedRealtime));
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        if (acVar.d(44)) {
            ((ImageView) this.mView).setScaleType(aVar.W);
        }
        if (acVar.d(199)) {
            aVar.W = aVar.cV;
            ((ImageView) this.mView).setScaleType(aVar.cV);
        }
        int[] f2 = acVar.f();
        int length = f2.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f2, i);
            if (b2 != 42 && b2 != 43) {
                if (b2 != 45) {
                    if (b2 != 113) {
                        if (b2 != 235) {
                            if (b2 != 267) {
                                if (b2 != 274) {
                                    if (b2 == 275 && !z) {
                                        B(aVar);
                                        z = true;
                                    }
                                } else if (!z) {
                                    B(aVar);
                                    z = true;
                                }
                            } else if (!z) {
                                B(aVar);
                                z = true;
                            }
                        } else if (!z) {
                            B(aVar);
                            z = true;
                        }
                    } else if (!z) {
                        B(aVar);
                        z = true;
                    }
                } else if (!z) {
                    B(aVar);
                    z = true;
                }
            } else if (!z) {
                B(aVar);
                z = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        super.clearAttribute(acVar, acVar2);
        int[] f2 = acVar.f();
        int length = f2.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f2, i);
            if (b2 != 103) {
                if (b2 != 113) {
                    if (b2 != 199) {
                        if (b2 != 235) {
                            if (b2 != 267) {
                                if (b2 != 275) {
                                    switch (b2) {
                                        case 42:
                                        case 43:
                                            if (!z) {
                                                z = A();
                                                break;
                                            } else {
                                                continue;
                                            }
                                        case 44:
                                            ((ImageView) this.mView).setScaleType(ImageView.ScaleType.FIT_XY);
                                            continue;
                                        case 45:
                                            if (!z) {
                                                z = A();
                                                break;
                                            } else {
                                                continue;
                                            }
                                    }
                                } else if (!z) {
                                    z = A();
                                }
                            } else if (!z) {
                                z = A();
                            }
                        } else if (!z) {
                            z = A();
                        }
                    } else {
                        ((ImageView) this.mView).setScaleType(ImageView.ScaleType.FIT_XY);
                    }
                } else if (!z) {
                    z = A();
                }
            } else if (!z) {
                z = A();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: i */
    public ImageView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        ImageView imageView;
        if (isEnableUseComponentViewPool()) {
            imageView = com.xunmeng.pinduoduo.lego.v8.c.b.p().y(cVar);
        } else {
            imageView = new ImageView(cVar.bI());
        }
        if (Build.VERSION.SDK_INT >= 16) {
            imageView.setCropToPadding(true);
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return imageView;
    }

    public boolean t() {
        com.bumptech.glide.load.resource.a.b s = s();
        if (s == null || s.isRunning()) {
            return false;
        }
        s.start();
        return true;
    }

    public boolean u() {
        com.bumptech.glide.load.resource.a.b s = s();
        if (s == null || !s.isRunning()) {
            return false;
        }
        s.stop();
        return true;
    }

    public boolean v() {
        com.bumptech.glide.load.resource.a.b s = s();
        if (s == null) {
            return false;
        }
        return s.isRunning();
    }

    public int w() {
        Drawable drawable = getView().getDrawable();
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        com.xunmeng.pinduoduo.lego.log.d.c("LegoV8.image", "image-component %d, getDrawable return null, naturalHeight fallback to 0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this)));
        return 0;
    }

    public int x() {
        Drawable drawable = getView().getDrawable();
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        com.xunmeng.pinduoduo.lego.log.d.c("LegoV8.image", "image-component %d, getDrawable return null, naturalWidth fallback to 0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this)));
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected boolean handleBorder(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return g;
    }
}
