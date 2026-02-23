package com.xunmeng.pinduoduo.goods.share;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.RandomUtils;
import com.bumptech.glide.request.target.Target;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.model.w;
import com.xunmeng.pinduoduo.goods.share.c;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ag;
import com.xunmeng.pinduoduo.goods.util.aw;
import com.xunmeng.pinduoduo.goods.util.x;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.OfflineDrawingCacheView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public Context f16168a;
    private final OfflineDrawingCacheView o;
    private PDDFragment p;
    private com.xunmeng.pinduoduo.goods.model.m q;
    private String r;
    private o s;
    private v t;
    private ai u;
    private int v = 0;
    private final boolean w = com.xunmeng.pinduoduo.goods.util.j.bJ();
    private Boolean x;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.share.c$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements PermissionManager.CallBack {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AppShareChannel f16170a;

        AnonymousClass2(AppShareChannel appShareChannel) {
            this.f16170a = appShareChannel;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(AppShareChannel appShareChannel) {
            c.this.j(appShareChannel);
        }

        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
        public void onSuccessCallBack() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ED", "0");
            com.xunmeng.pinduoduo.goods.utils.track.b.b(c.this.f16168a).n().b(99000).p();
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods);
            final AppShareChannel appShareChannel = this.f16170a;
            mainHandler.post("GoodsDetailShareHelperN#onShareImage#onSuccessCallBack", new Runnable(this, appShareChannel) { // from class: com.xunmeng.pinduoduo.goods.share.m

                /* renamed from: a  reason: collision with root package name */
                private final c.AnonymousClass2 f16183a;
                private final AppShareChannel b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16183a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16183a = this;
                    this.b = appShareChannel;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
        public void onFailedCallBack() {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.share.c$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements com.xunmeng.pinduoduo.permission.scene_manager.c {
        final /* synthetic */ AppShareChannel c;

        AnonymousClass3(AppShareChannel appShareChannel) {
            this.c = appShareChannel;
        }

        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
        public void a(boolean z) {
            if (z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ED", "0");
                com.xunmeng.pinduoduo.goods.utils.track.b.b(c.this.f16168a).n().b(99000).p();
                PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods);
                final AppShareChannel appShareChannel = this.c;
                mainHandler.post("GoodsDetailShareHelperN#onShareImage#onSuccessCallBack", new Runnable(this, appShareChannel) { // from class: com.xunmeng.pinduoduo.goods.share.n

                    /* renamed from: a  reason: collision with root package name */
                    private final c.AnonymousClass3 f16184a;
                    private final AppShareChannel b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f16184a.e(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16184a = this;
                        this.b = appShareChannel;
                    }
                });
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073F7", "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(AppShareChannel appShareChannel) {
            c.this.j(appShareChannel);
        }

        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
        public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
            com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.share.c$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16173a;

        static {
            int[] iArr = new int[AppShareChannel.values().length];
            f16173a = iArr;
            try {
                iArr[AppShareChannel.T_CONTACTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16173a[AppShareChannel.T_PDD_CIRCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private List<AppShareChannel> A() {
        ArrayList arrayList = new ArrayList();
        if (!this.w) {
            arrayList.add(AppShareChannel.T_WX);
            arrayList.add(AppShareChannel.T_PDD_CIRCLE);
            if (com.xunmeng.pinduoduo.goods.util.j.bm()) {
                arrayList.add(AppShareChannel.T_WX_CIRCLE);
            }
            arrayList.add(AppShareChannel.T_WX_CIRCLE_IMAGE);
            arrayList.add(AppShareChannel.T_QQ);
            arrayList.add(AppShareChannel.T_QQ_ZONE);
            arrayList.add(AppShareChannel.T_COPY_URL);
            arrayList.add(AppShareChannel.T_IMAGE);
            if (com.aimi.android.common.auth.b.K()) {
                arrayList.add(AppShareChannel.T_CONTACTS);
            }
        } else {
            arrayList.add(AppShareChannel.T_WX);
            arrayList.add(AppShareChannel.T_COPY_URL);
            arrayList.add(AppShareChannel.T_PDD_CIRCLE);
            arrayList.add(AppShareChannel.T_QQ);
            arrayList.add(AppShareChannel.T_IMAGE);
            arrayList.add(AppShareChannel.T_WX_CIRCLE);
            arrayList.add(AppShareChannel.T_WX_CIRCLE_IMAGE);
            arrayList.add(AppShareChannel.T_QQ_ZONE);
            if (com.aimi.android.common.auth.b.K()) {
                arrayList.add(AppShareChannel.T_CONTACTS);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.xunmeng.pinduoduo.share.ai B(com.xunmeng.pinduoduo.share.ai r18, com.xunmeng.pinduoduo.share.AppShareChannel r19) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.share.c.B(com.xunmeng.pinduoduo.share.ai, com.xunmeng.pinduoduo.share.AppShareChannel):com.xunmeng.pinduoduo.share.ai");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void n() {
        GoodsResponse d;
        com.xunmeng.pinduoduo.goods.model.m mVar = this.q;
        if (mVar == null || (d = mVar.d()) == null) {
            return;
        }
        JsonElement shareLinkUpdate = d.getShareLinkUpdate();
        if (com.xunmeng.pinduoduo.goods.util.j.at() && shareLinkUpdate != null) {
            d.setShareLink(aw.k(shareLinkUpdate, d.getShareLink()));
        }
    }

    private boolean E() {
        boolean z;
        if (this.x == null) {
            GoodsControl v = ab.v(this.q);
            if (v != null && v.enableNewSharePrice()) {
                z = true;
            } else {
                z = false;
            }
            this.x = Boolean.valueOf(z);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.x);
    }

    private String F(GoodsResponse goodsResponse) {
        String goods_name;
        if (goodsResponse == null) {
            goods_name = com.pushsdk.a.d;
        } else {
            goods_name = goodsResponse.getGoods_name();
        }
        if (goods_name == null) {
            return com.pushsdk.a.d;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(goods_name) > 37) {
            goods_name = com.xunmeng.pinduoduo.aop_defensor.i.b(goods_name, 0, 37);
        }
        return ImString.format(R.string.goods_detail_share_contacts, goods_name);
    }

    private void G(final AppShareChannel appShareChannel, ai aiVar, v vVar) {
        this.t = vVar;
        this.u = aiVar;
        if (this.f16168a == null) {
            return;
        }
        try {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(appShareChannel);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(appShareChannel);
            if (com.xunmeng.pinduoduo.goods.util.j.az()) {
                if (!x.b("goods_save", anonymousClass3)) {
                    return;
                }
            } else {
                if (PermissionManager.hasReadStoragePermission(this.f16168a, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO")) {
                    if (!x.a(this.f16168a)) {
                    }
                }
                PermissionManager.requestReadStoragePermission(anonymousClass2, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO");
                return;
            }
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f16168a).n().b(99000).p();
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).post("GoodsDetailShareHelperN#onShareImage", new Runnable(this, appShareChannel) { // from class: com.xunmeng.pinduoduo.goods.share.h

                /* renamed from: a  reason: collision with root package name */
                private final c f16178a;
                private final AppShareChannel b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16178a.j(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16178a = this;
                    this.b = appShareChannel;
                }
            });
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailShareHelperN#onShareImage", e);
        }
    }

    private void H() {
        this.o.a(750, 1320);
        Bitmap b = this.o.b(R.id.pdd_res_0x7f090f92);
        Bitmap b2 = this.o.b(R.id.pdd_res_0x7f090dde);
        final Bitmap createBitmap = Bitmap.createBitmap(750, 1320, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(b, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(b2, 0.0f, 750.0f, (Paint) null);
        StorageApi.n(StorageApi.Params.p().r(createBitmap).z(SceneType.GOODS).x(true).u(StorageApi.Params.FileType.IMAGE).A());
        ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "GoodsDetailShareHelperN#drawBitmap", new Runnable(this, createBitmap) { // from class: com.xunmeng.pinduoduo.goods.share.j

            /* renamed from: a  reason: collision with root package name */
            private final c f16180a;
            private final Bitmap b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16180a.f(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16180a = this;
                this.b = createBitmap;
            }
        });
    }

    public static void b(PDDFragment pDDFragment, com.xunmeng.pinduoduo.goods.model.m mVar, o oVar) {
        if (mVar != null && mVar.d() != null) {
            new c(pDDFragment, mVar).y(oVar).z();
        }
    }

    static /* synthetic */ int m(c cVar, int i) {
        int i2 = cVar.v + i;
        cVar.v = i2;
        return i2;
    }

    private void z() {
        boolean z;
        com.xunmeng.pinduoduo.goods.model.m mVar = this.q;
        if (mVar != null && mVar.d() != null) {
            final ai B = B(null, null);
            if (B == null) {
                if (!TextUtils.isEmpty(this.q.d().getShareRoute()) && com.xunmeng.pinduoduo.goods.util.j.bG()) {
                    z = true;
                } else {
                    z = false;
                }
                B = new ai.b().y(z).A();
            }
            Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.share.d

                /* renamed from: a  reason: collision with root package name */
                private final c f16174a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16174a.n();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16174a = this;
                }
            };
            w.q(this.p, this.q, new Runnable(this, B) { // from class: com.xunmeng.pinduoduo.goods.share.e

                /* renamed from: a  reason: collision with root package name */
                private final c f16175a;
                private final ai b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16175a.l(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16175a = this;
                    this.b = B;
                }
            }, runnable);
        }
    }

    public void c(final AppShareChannel appShareChannel, final ai aiVar, final v vVar) {
        if (appShareChannel == null) {
            return;
        }
        if (appShareChannel == AppShareChannel.T_IMAGE) {
            G(appShareChannel, aiVar, vVar);
        } else if (appShareChannel == AppShareChannel.T_WX && E()) {
            w.q(this.p, this.q, new Runnable(this, aiVar, appShareChannel, vVar) { // from class: com.xunmeng.pinduoduo.goods.share.f

                /* renamed from: a  reason: collision with root package name */
                private final c f16176a;
                private final ai b;
                private final AppShareChannel c;
                private final v d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16176a.k(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16176a = this;
                    this.b = aiVar;
                    this.c = appShareChannel;
                    this.d = vVar;
                }
            }, new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.share.g

                /* renamed from: a  reason: collision with root package name */
                private final c f16177a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16177a.n();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16177a = this;
                }
            });
        } else {
            B(aiVar, appShareChannel);
            vVar.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public void j(AppShareChannel appShareChannel) {
        String string;
        String format;
        String str;
        String str2;
        String str3;
        String n;
        String format2;
        o oVar = this.s;
        if (oVar != null) {
            oVar.c();
        }
        boolean K = com.aimi.android.common.auth.b.K();
        if (K) {
            string = com.aimi.android.common.auth.b.v();
        } else {
            string = ImString.getString((int) R.string.goods_detail_nickname_empty);
        }
        if (K) {
            format = com.aimi.android.common.auth.b.p();
        } else {
            format = ImString.format(R.string.goods_detail_user_default_avatar, String.valueOf(RandomUtils.getInstance().nextInt(10) + 1));
        }
        String str4 = null;
        ai B = B(null, appShareChannel);
        if (B != null) {
            str4 = B.q;
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = ShareService.getInstance().handleShareUrlDomain(ImString.get(R.string.app_base_goods_detail_share_url_path) + "?goods_id=" + this.r + "&ts=" + TimeStamp.getRealLocalTime());
        }
        GoodsResponse a2 = ab.a(this.q);
        String str5 = com.pushsdk.a.d;
        if (a2 != null) {
            str2 = this.q.k();
            if (TextUtils.isEmpty(str2)) {
                str2 = a2.getHd_thumb_url();
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = a2.getThumb_url();
            }
            String l = com.xunmeng.pinduoduo.aop_defensor.l.l(StringUtil.opt(a2.getGoods_name(), com.pushsdk.a.d));
            if (com.xunmeng.pinduoduo.goods.util.k.f(this.q, 25)) {
                n = SourceReFormat.regularFormatPrice(a2.getOld_max_on_sale_group_price());
            } else {
                n = ag.n(this.q.d(), this.q.i(), ag.p(this.q));
            }
            SpannableString spannableString = new SpannableString("¥" + n);
            spannableString.setSpan(new AbsoluteSizeSpan(36, false), 0, 1, 33);
            if (this.q.e()) {
                if (a2.getSales() > 0) {
                    format2 = ag.l(a2.getSales());
                } else {
                    GroupEntity W = this.q.W();
                    if (W != null) {
                        format2 = ImString.format(R.string.goods_detail_text_several_people_join_group, Integer.valueOf(W.getCustomer_num()));
                    }
                }
                str5 = format2;
            }
            String f = aw.f(this.q);
            View findViewById = this.o.findViewById(R.id.pdd_res_0x7f090ea1);
            TextView textView = (TextView) this.o.findViewById(R.id.pdd_res_0x7f091917);
            if (TextUtils.isEmpty(f)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.goods_detail_share_insurance_content));
            }
            str = str5;
            str5 = l;
            str3 = spannableString;
        } else {
            str = com.pushsdk.a.d;
            str2 = str;
            str3 = str2;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.o.findViewById(R.id.pdd_res_0x7f091c3e), string);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.o.findViewById(R.id.pdd_res_0x7f0918c2), str5);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.o.findViewById(R.id.pdd_res_0x7f091a6f), str3);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.o.findViewById(R.id.pdd_res_0x7f091b0c), str);
        final ImageView imageView = (ImageView) this.o.findViewById(R.id.pdd_res_0x7f090034);
        GlideUtils.with(this.f16168a).load(str2).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).asBitmap().listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.goods.share.c.4
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                com.xunmeng.pinduoduo.goods.utils.b.D(imageView, (Bitmap) obj);
                c.m(c.this, 1);
                c.this.e();
                return true;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).into(imageView);
        final ImageView imageView2 = (ImageView) this.o.findViewById(R.id.pdd_res_0x7f0909c6);
        GlideUtils.with(this.f16168a).load(format).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).asBitmap().placeholder(R.drawable.pdd_res_0x7f0704a5).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.goods.share.c.5
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                com.xunmeng.pinduoduo.goods.utils.b.D(imageView2, (Bitmap) obj);
                c.m(c.this, 1);
                c.this.e();
                return true;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).into(imageView2);
        com.xunmeng.pinduoduo.goods.utils.b.D((ImageView) this.o.findViewById(R.id.pdd_res_0x7f090bb9), aw.i(str4, ErrorCode.EVENT_DATA_ENCODED, ErrorCode.EVENT_DATA_ENCODED));
        com.xunmeng.pinduoduo.goods.utils.b.E((ImageView) this.o.findViewById(R.id.pdd_res_0x7f090b1f), R.drawable.logo);
        this.v++;
        e();
    }

    public void e() {
        if (com.xunmeng.pinduoduo.util.x.b(this.f16168a) && this.v == 3) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Goods, "GoodsDetailShareHelperN#asyncDrawBitmap2", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.share.i

                /* renamed from: a  reason: collision with root package name */
                private final c f16179a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16179a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16179a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(final Bitmap bitmap) {
        try {
            if (!com.xunmeng.pinduoduo.util.x.b(this.f16168a)) {
                return;
            }
            o oVar = this.s;
            if (oVar != null) {
                oVar.d();
            }
            AlertDialogHelper.build(this.f16168a).image(R.drawable.pdd_res_0x7f070544).content(ImString.get(R.string.goods_detail_share_big_image_title_new)).confirm(ImString.get(R.string.goods_detail_share_big_image_confirm_new)).showCloseBtn(true).onShow(new DialogInterface.OnShowListener(this) { // from class: com.xunmeng.pinduoduo.goods.share.k

                /* renamed from: a  reason: collision with root package name */
                private final c f16181a;

                @Override // android.content.DialogInterface.OnShowListener
                public void onShow(DialogInterface dialogInterface) {
                    this.f16181a.h(dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16181a = this;
                }
            }).onConfirm(new View.OnClickListener(this, bitmap) { // from class: com.xunmeng.pinduoduo.goods.share.l

                /* renamed from: a  reason: collision with root package name */
                private final c f16182a;
                private final Bitmap b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16182a.g(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16182a = this;
                    this.b = bitmap;
                }
            }).canceledOnTouchOutside(true).show();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailShareHelperN#drawBitmap", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Bitmap bitmap, View view) {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f16168a).b(98998).n().p();
        B(this.u, AppShareChannel.T_IMAGE);
        this.u.s = bitmap;
        this.t.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(DialogInterface dialogInterface) {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f16168a).b(98999).o().p();
    }

    private c(PDDFragment pDDFragment, com.xunmeng.pinduoduo.goods.model.m mVar) {
        this.q = mVar;
        this.f16168a = pDDFragment.getActivity();
        this.p = pDDFragment;
        GoodsResponse a2 = ab.a(mVar);
        if (a2 != null) {
            this.r = a2.getGoods_id();
        }
        this.o = new OfflineDrawingCacheView(this.f16168a, (LinearLayout) LayoutInflater.from(this.f16168a).inflate(R.layout.pdd_res_0x7f0c07b9, (ViewGroup) null));
    }

    private String D(GoodsResponse goodsResponse) {
        com.xunmeng.pinduoduo.goods.entity.r newShareTitle = goodsResponse.getNewShareTitle();
        if (newShareTitle != null) {
            return newShareTitle.d();
        }
        return goodsResponse.getShareTitle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        try {
            H();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailShareHelperN#asyncDrawBitmap2", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(ai aiVar, AppShareChannel appShareChannel, v vVar) {
        B(aiVar, appShareChannel);
        vVar.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(ai aiVar) {
        ShareService.getInstance().showSharePopup(this.f16168a, aiVar, A(), new com.xunmeng.pinduoduo.share.g() { // from class: com.xunmeng.pinduoduo.goods.share.c.1
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, ai aiVar2, v vVar) {
                c.this.c(appShareChannel, aiVar2, vVar);
            }
        }, null);
    }

    private c y(o oVar) {
        this.s = oVar;
        return this;
    }
}
