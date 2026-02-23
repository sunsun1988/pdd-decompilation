package com.xunmeng.pinduoduo.review.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.review.entity.CommentPicture;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.aa;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.aj;
import com.xunmeng.pinduoduo.share.w;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements aa<aj> {
    private static String l = "CommentBrowseShareHelper";
    public PDDFragment b;
    public String c;
    public ai d;
    public View e;
    public C0808a f;
    private int m = com.xunmeng.pinduoduo.review.c.c.c();
    private int n = com.xunmeng.pinduoduo.review.c.c.d();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.review.utils.a$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.share.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f19885a;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
            if (r1 != 5) goto L12;
         */
        @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void d(com.xunmeng.pinduoduo.share.AppShareChannel r14, com.xunmeng.pinduoduo.share.ai r15, com.xunmeng.pinduoduo.share.v r16) {
            /*
                r13 = this;
                r0 = r13
                r8 = r14
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.base.fragment.PDDFragment r1 = r1.b
                boolean r1 = com.xunmeng.pinduoduo.util.x.c(r1)
                if (r1 != 0) goto Ld
                return
            Ld:
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                r5 = r15
                r1.d = r5
                int[] r1 = com.xunmeng.pinduoduo.review.utils.a.AnonymousClass2.f19886a
                int r2 = r14.ordinal()
                r1 = r1[r2]
                r9 = 5
                r10 = 4
                r11 = 3
                r12 = 1
                if (r1 == r12) goto L47
                r2 = 2
                if (r1 == r2) goto L47
                if (r1 == r11) goto L2b
                if (r1 == r10) goto L43
                if (r1 == r9) goto L43
                goto L9f
            L2b:
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.share.ai r1 = r1.d
                java.lang.String r2 = r0.g
                r1.p = r2
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.share.ai r1 = r1.d
                java.lang.String r2 = r0.h
                r1.n = r2
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.share.ai r1 = r1.d
                java.lang.String r2 = r0.i
                r1.o = r2
            L43:
                r16.f()
                goto L9f
            L47:
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r1 = r1.f
                if (r1 == 0) goto L9f
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r1 = r1.f
                boolean r1 = r1.u()
                if (r1 == 0) goto L9f
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r1 = r1.f
                java.lang.String r1 = r1.d
                com.xunmeng.pinduoduo.review.utils.a r2 = com.xunmeng.pinduoduo.review.utils.a.this
                java.lang.String r2 = r2.c
                com.xunmeng.pinduoduo.review.utils.a r3 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r3 = r3.f
                java.lang.String r3 = r3.c
                java.lang.String r2 = com.xunmeng.pinduoduo.review.utils.o.a(r2, r3)
                r3 = 10058(0x274a, float:1.4094E-41)
                com.xunmeng.pinduoduo.review.utils.a r4 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r4 = r4.f
                java.lang.String r4 = r4.b
                com.xunmeng.pinduoduo.api_review.entity.d r1 = com.xunmeng.pinduoduo.api_review.entity.d.l(r1, r2, r3, r12, r4)
                com.xunmeng.pinduoduo.review.utils.a r2 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r2 = r2.f
                java.lang.String r2 = r2.f
                com.xunmeng.pinduoduo.review.utils.a r3 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r3 = r3.f
                java.lang.String r3 = r3.e
                com.xunmeng.pinduoduo.review.utils.a r4 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.review.utils.a$a r4 = r4.f
                java.lang.String r4 = r4.g
                com.xunmeng.pinduoduo.api_review.entity.d r4 = r1.m(r2, r3, r4)
                com.xunmeng.pinduoduo.api_review.a.c r1 = new com.xunmeng.pinduoduo.api_review.a.c
                r1.<init>(r12)
                android.content.Context r6 = r0.f19885a
                com.xunmeng.pinduoduo.review.utils.a r2 = com.xunmeng.pinduoduo.review.utils.a.this
                android.view.View r7 = r2.e
                r2 = r14
                r3 = r16
                r5 = r15
                r1.q(r2, r3, r4, r5, r6, r7)
            L9f:
                r1 = 0
                com.xunmeng.pinduoduo.share.AppShareChannel r2 = com.xunmeng.pinduoduo.share.AppShareChannel.T_WX
                if (r8 != r2) goto La6
                r9 = 1
                goto Lb8
            La6:
                com.xunmeng.pinduoduo.share.AppShareChannel r2 = com.xunmeng.pinduoduo.share.AppShareChannel.T_QQ_IMAGE
                if (r8 != r2) goto Lac
                r9 = 3
                goto Lb8
            Lac:
                com.xunmeng.pinduoduo.share.AppShareChannel r2 = com.xunmeng.pinduoduo.share.AppShareChannel.T_QQ_ZONE_IMAGE
                if (r8 != r2) goto Lb2
                r9 = 4
                goto Lb8
            Lb2:
                com.xunmeng.pinduoduo.share.AppShareChannel r2 = com.xunmeng.pinduoduo.share.AppShareChannel.T_PDD_CIRCLE
                if (r8 != r2) goto Lb7
                goto Lb8
            Lb7:
                r9 = 0
            Lb8:
                com.xunmeng.pinduoduo.review.utils.a r1 = com.xunmeng.pinduoduo.review.utils.a.this
                com.xunmeng.pinduoduo.base.fragment.PDDFragment r1 = r1.b
                com.xunmeng.pinduoduo.review.k.e.C(r1, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.review.utils.a.AnonymousClass1.d(com.xunmeng.pinduoduo.share.AppShareChannel, com.xunmeng.pinduoduo.share.ai, com.xunmeng.pinduoduo.share.v):void");
        }

        AnonymousClass1(Context context, String str, String str2, String str3) {
            this.f19885a = context;
            this.g = str;
            this.h = str2;
            this.i = str3;
        }

        @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
        public void b(final w wVar) {
            a.this.e = wVar.a();
            a.this.e.setOnClickListener(new View.OnClickListener(wVar) { // from class: com.xunmeng.pinduoduo.review.utils.b

                /* renamed from: a  reason: collision with root package name */
                private final w f19889a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19889a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19889a = wVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
        public void f() {
            super.f();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.review.utils.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0808a {

        /* renamed from: a  reason: collision with root package name */
        public String f19888a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public int j;

        public static C0808a k(int i) {
            return new C0808a(i);
        }

        public boolean u() {
            if (!TextUtils.isEmpty(this.c) && !TextUtils.isEmpty(this.d) && this.j != 0) {
                return true;
            }
            return false;
        }

        public C0808a(int i) {
            this.j = i;
        }

        public C0808a l(String str) {
            this.b = str;
            return this;
        }

        public C0808a m(String str) {
            this.h = str;
            return this;
        }

        public C0808a n(String str) {
            this.f19888a = str;
            return this;
        }

        public C0808a o(String str) {
            this.c = str;
            return this;
        }

        public C0808a p(String str) {
            this.d = str;
            return this;
        }

        public C0808a q(String str) {
            this.e = str;
            return this;
        }

        public C0808a r(String str) {
            this.f = str;
            return this;
        }

        public C0808a s(String str) {
            this.g = str;
            return this;
        }

        public C0808a t(String str) {
            this.i = str;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.review.utils.a$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19886a;

        static {
            int[] iArr = new int[AppShareChannel.values().length];
            f19886a = iArr;
            try {
                iArr[AppShareChannel.T_QQ_IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19886a[AppShareChannel.T_QQ_ZONE_IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19886a[AppShareChannel.T_WX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19886a[AppShareChannel.T_COPY_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19886a[AppShareChannel.T_PDD_CIRCLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String j(CommentPicture commentPicture) {
        if (commentPicture == null) {
            return com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(commentPicture.picture)) {
            return commentPicture.picture;
        }
        if (commentPicture.commentVideo != null) {
            return commentPicture.commentVideo.c;
        }
        Logger.logE(l, "\u0005\u00074Fb", "0");
        return com.pushsdk.a.d;
    }

    public void g() {
        Context context;
        C0808a c0808a;
        boolean z;
        String string;
        String str;
        String c;
        String str2;
        C0808a c0808a2;
        PDDFragment pDDFragment = this.b;
        if (pDDFragment != null) {
            context = pDDFragment.getContext();
        } else {
            context = null;
        }
        if (context != null && (c0808a = this.f) != null && c0808a.u()) {
            if (this.f.j == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                string = ImString.getString((int) R.string.app_review_share_pdd_circle_title);
            } else {
                string = ImString.getString((int) R.string.app_review_pgc_single_share_title);
            }
            String str3 = string;
            String str4 = this.f.h;
            if (z) {
                str = ImString.getString((int) R.string.app_review_share_pdd_circle_sub_title);
            } else {
                str = str3;
            }
            String d = p.d(str4, str);
            if (z) {
                c = o.a(this.c, this.f.c);
            } else {
                c = o.c(this.c, this.f.i, true, false);
            }
            ai.b z2 = new ai.b().q(ai.x).i(c).e(com.xunmeng.pinduoduo.api_review.a.h.a(this.f.f19888a, this.f.c)).w(1).w(2).r(o.d(str3, d, this.f.d, c, z)).z(true);
            if (com.xunmeng.pinduoduo.review.c.a.o() && (c0808a2 = this.f) != null && c0808a2.j == 1) {
                z2.j(o.b(this.c, this.f.c));
            }
            ai A = z2.A();
            C0808a c0808a3 = this.f;
            if (c0808a3 != null) {
                str2 = c0808a3.d;
            } else {
                str2 = com.pushsdk.a.d;
            }
            ShareService.getInstance().showSharePopup(context, A, h(), new AnonymousClass1(context, GlideUtils.getCropUrlForMicroMessenger(str2, this.m, this.n), str3, d), this);
        }
    }

    protected List<AppShareChannel> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_PDD_CIRCLE);
        arrayList.add(AppShareChannel.T_QQ_IMAGE);
        arrayList.add(AppShareChannel.T_QQ_ZONE_IMAGE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        return arrayList;
    }

    public void k(String str, C0808a c0808a) {
        this.c = str;
        this.f = c0808a;
    }

    public a(PDDFragment pDDFragment) {
        this.b = pDDFragment;
    }

    @Override // com.xunmeng.pinduoduo.share.aa
    /* renamed from: i */
    public void a(aj ajVar) {
    }
}
