package com.xunmeng.pinduoduo.goods.holder;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.b.t;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.entity.c;
import com.xunmeng.pinduoduo.goods.holder.z;
import com.xunmeng.pinduoduo.goods.model.GoodsDetailSkuDataProvider;
import com.xunmeng.pinduoduo.goods.service.IGoodsSkuService;
import com.xunmeng.pinduoduo.goods.service.video.IGoodsBannerVideoService;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.goods.widget.GoodsFlexibleViewPager;
import com.xunmeng.pinduoduo.goods.widget.b;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z extends RecyclerView.ViewHolder implements MessageReceiver, c, com.xunmeng.pinduoduo.goods.holder.c.a, com.xunmeng.pinduoduo.goods.i.b, GoodsFlexibleViewPager.a, b.a {
    private TextView G;
    private FlexibleConstraintLayout H;
    private FlexibleImageView I;
    private FlexibleImageView J;
    private TextView K;
    private ViewStub L;
    private TextView M;
    private com.xunmeng.pinduoduo.goods.y.g N;
    private com.xunmeng.pinduoduo.goods.widget.a O;
    private boolean P;
    private boolean Q;
    private com.xunmeng.pinduoduo.goods.util.aq R;
    private String S;
    private Context T;
    private final com.xunmeng.pinduoduo.goods.widget.b U;
    private ICommentTrack V;
    private boolean W;
    private boolean X;
    private boolean Y;

    /* renamed from: a  reason: collision with root package name */
    public GoodsFlexibleViewPager f15966a;
    public TextView b;
    protected View c;
    protected ImageView d;
    protected LinearLayout e;
    public ImageView f;
    public ImageView g;
    public final com.xunmeng.pinduoduo.goods.b.t h;
    public List<GoodsEntity.GalleryEntity> i;
    IGoodsSkuService j;
    public int k;
    public float l;
    public com.xunmeng.pinduoduo.goods.model.m m;
    public ProductDetailFragment n;
    public com.xunmeng.pinduoduo.goods.m.b o;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.holder.z$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements GlideUtils.Listener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void b(Object obj, GoodsViewModel goodsViewModel) {
            Bitmap a2 = com.xunmeng.pinduoduo.goods.util.a.a.a(((com.bumptech.glide.load.resource.bitmap.j) obj).c(), TDnsSourceType.kDSourceProxy, TDnsSourceType.kDSourceProxy);
            goodsViewModel.setPreviewRBitmap(com.xunmeng.pinduoduo.goods.util.a.a.c(a2, 1.0f, 0.0f, 0.0f));
            goodsViewModel.setPreviewGBitmap(com.xunmeng.pinduoduo.goods.util.a.a.c(a2, 0.0f, 1.0f, 0.0f));
            goodsViewModel.setPreviewBBitmap(com.xunmeng.pinduoduo.goods.util.a.a.c(a2, 0.0f, 0.0f, 1.0f));
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onResourceReady(final Object obj, Object obj2, Target target, boolean z, boolean z2) {
            if (com.xunmeng.pinduoduo.util.x.c(z.this.n) && z.this.o != null) {
                z.this.o.z("pre_image");
            }
            final GoodsViewModel from = GoodsViewModel.from(z.this.n);
            if (from != null) {
                from.onShowBannerImage();
                if ((obj instanceof com.bumptech.glide.load.resource.bitmap.j) && com.xunmeng.pinduoduo.goods.util.j.bI()) {
                    ThreadPool.getInstance().computeTask(ThreadBiz.Goods, "ProductDetailBanner#onResourceReady", new Runnable(obj, from) { // from class: com.xunmeng.pinduoduo.goods.holder.ad

                        /* renamed from: a  reason: collision with root package name */
                        private final Object f15901a;
                        private final GoodsViewModel b;

                        @Override // java.lang.Runnable
                        public void run() {
                            z.AnonymousClass2.b(this.f15901a, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f15901a = obj;
                            this.b = from;
                        }
                    });
                    return false;
                }
                return false;
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onException(Exception exc, Object obj, Target target, boolean z) {
            return false;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private class a implements t.a {
        private boolean f;

        private a() {
            this.f = false;
        }

        private int g(int i) {
            return z.this.h.w(i);
        }

        @Override // com.xunmeng.pinduoduo.goods.b.t.a
        public void a(int i, boolean z, String str) {
            if (z && g(i) == 0) {
                GlideUtils.clear(z.this.g);
                z.this.g.setImageDrawable(null);
            }
        }

        @Override // com.xunmeng.pinduoduo.goods.b.t.a
        public void b(View view, int i) {
            if (z.this.i != null && z.this.n != null && z.this.n.getActivity() != null && !z.this.B(i)) {
                z.this.x(i, true);
            }
        }

        @Override // com.xunmeng.pinduoduo.goods.b.t.a
        public void c(ViewGroup viewGroup, int i) {
            if (z.this.i != null && !this.f) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(z.this.f, 0);
                if (z.this.b != null && !TextUtils.isEmpty(z.this.b.getText())) {
                    z.this.b.setVisibility(0);
                }
                this.f = true;
            }
            if (i > 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(z.this.i)) {
                GoodsEntity.GalleryEntity galleryEntity = (GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(z.this.i, i);
                if (galleryEntity == null || TextUtils.isEmpty(galleryEntity.getUrl())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(z.this.f, 8);
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.goods.b.t.a
        public void d() {
            if (z.this.m != null) {
                z.this.m.C = true;
            }
        }
    }

    public static float E(PostcardExt postcardExt, GoodsEntity.GalleryEntity galleryEntity) {
        String str;
        int i;
        float f;
        int i2 = 0;
        if (postcardExt != null) {
            i2 = postcardExt.getPicH();
            i = postcardExt.getPicW();
            str = postcardExt.getThumb_url();
        } else {
            str = null;
            i = 0;
        }
        if ((i2 == 0 || i == 0) && TextUtils.isEmpty(str) && galleryEntity != null) {
            i2 = galleryEntity.getHeight();
            i = galleryEntity.getWidth();
        }
        if (i2 > 0 && i > 0) {
            f = i2 / (i * 1.0f);
            if (f >= 1.3f) {
                f = 1.3333334f;
            }
        } else {
            f = 1.0f;
        }
        if (!com.xunmeng.pinduoduo.goods.util.j.Y()) {
            return 1.0f;
        }
        return f;
    }

    private void ae(int i) {
        List<GoodsEntity.GalleryEntity> list;
        int i2;
        int u;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        if (i != 0 && (list = this.i) != null && !list.isEmpty()) {
            int C = this.h.C(this.k);
            if (C != 0) {
                if (C != 1) {
                    com.xunmeng.pinduoduo.goods.utils.b.r(this.b, null);
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
                    i2 = 0;
                    u = 0;
                    z = false;
                } else {
                    com.xunmeng.pinduoduo.goods.util.aq aqVar = this.R;
                    if (aqVar != null && aqVar.b != null && !TextUtils.isEmpty(this.R.f16204a)) {
                        com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 0);
                        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
                        i2 = this.k - com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
                        u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.R.b);
                        if (i2 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.R.b)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.O(this.G, ((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R.b, i2)).displayDesc);
                            if (((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R.b, i2)).isHotItem && com.xunmeng.pinduoduo.goods.a.c.f()) {
                                i3 = com.xunmeng.pinduoduo.goods.utils.a.p;
                                com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 0);
                                GlideUtils.with(this.T).load(ImString.getString((int) R.string.goods_detail_sku_gallery_browser_hot_sale_icon_url)).decodeDesiredSize(com.xunmeng.pinduoduo.goods.utils.a.p, com.xunmeng.pinduoduo.goods.utils.a.t).error(R.drawable.pdd_res_0x7f070570).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).priority(Priority.IMMEDIATE).into(this.d);
                                z2 = true;
                            } else {
                                com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 8);
                                i3 = 0;
                                z2 = false;
                            }
                            if (com.xunmeng.pinduoduo.goods.utils.b.k(this.e) == 0) {
                                i4 = com.xunmeng.pinduoduo.goods.utils.a.ae;
                            } else {
                                i4 = 0;
                            }
                            com.xunmeng.pinduoduo.goods.utils.b.A(this.G, ((ScreenUtil.getDialogWidth() - (com.xunmeng.pinduoduo.goods.utils.a.Q * 2)) - i4) - i3);
                            com.xunmeng.pinduoduo.goods.util.w.a("goods_banner_selected_changed_v2", true, i2, this.R);
                        } else {
                            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
                            com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
                            z2 = false;
                        }
                        com.xunmeng.pinduoduo.goods.utils.track.b.c(this.n).b(8177119).e("is_hotsale", z2).f("pic_num", this.k + 1).o().p();
                        z = false;
                    } else {
                        com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
                        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
                        return;
                    }
                }
            } else if (this.k >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
                com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
                i2 = 0;
                u = 0;
                z = false;
            } else {
                i2 = this.k;
                u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
                com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
                com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
                com.xunmeng.pinduoduo.goods.util.aq aqVar2 = this.R;
                if (aqVar2 != null && aqVar2.j()) {
                    com.xunmeng.pinduoduo.goods.util.w.a("goods_banner_selected_changed_v2", false, 0, this.R);
                }
                z = i2 + 1 == u ? true : true;
                z = false;
            }
            com.xunmeng.pinduoduo.goods.utils.b.r(this.b, ImString.format(R.string.goods_detail_text_str_divide_str, Integer.valueOf(i2 + 1), Integer.valueOf(u)));
            ac(z);
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.r(this.b, null);
        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
    }

    private void ao(com.xunmeng.pinduoduo.goods.model.m mVar) {
        com.xunmeng.pinduoduo.goods.entity.d dVar = null;
        if (mVar != null && mVar.d() != null) {
            dVar = mVar.d().getBrandIcon();
        }
        if (dVar == null) {
            return;
        }
        ay.t(this.K, dVar.c);
        GlideUtils.with(this.T).load(dVar.b).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).into(this.J);
        GlideUtils.with(this.T).load(dVar.f15803a).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).into(this.I);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ap(com.xunmeng.pinduoduo.goods.ProductDetailFragment r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            android.content.Context r1 = r4.getContext()
            goto L9
        L8:
            r1 = r0
        L9:
            boolean r2 = com.xunmeng.pinduoduo.goods.util.b.a.b(r1)
            if (r2 == 0) goto L21
            android.view.View r4 = r3.itemView
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            int r0 = com.xunmeng.pinduoduo.goods.util.b.a.c(r1)
            r4.height = r0
            android.view.View r0 = r3.itemView
            r0.setLayoutParams(r4)
            goto L61
        L21:
            boolean r1 = com.xunmeng.pinduoduo.goods.a.c.b()
            if (r1 == 0) goto L61
            com.xunmeng.pinduoduo.goods.model.m r1 = r3.m
            if (r1 == 0) goto L3f
            com.xunmeng.pinduoduo.goods.model.l r1 = r1.L
            java.util.List r1 = r1.d()
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L3f
            r2 = 0
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.y(r1, r2)
            com.xunmeng.pinduoduo.goods.entity.GoodsEntity$GalleryEntity r1 = (com.xunmeng.pinduoduo.goods.entity.GoodsEntity.GalleryEntity) r1
            goto L40
        L3f:
            r1 = r0
        L40:
            int r2 = r3.al()
            if (r4 == 0) goto L4a
            com.xunmeng.pinduoduo.goods.entity.PostcardExt r0 = r4.X()
        L4a:
            float r4 = E(r0, r1)
            r3.l = r4
            float r0 = (float) r2
            float r0 = r0 * r4
            int r4 = (int) r0
            android.view.View r0 = r3.itemView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r0.height = r4
            android.view.View r4 = r3.itemView
            r4.setLayoutParams(r0)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.holder.z.ap(com.xunmeng.pinduoduo.goods.ProductDetailFragment):void");
    }

    private int Z(int i) {
        List<com.xunmeng.pinduoduo.goods.model.a.a> y = this.h.y();
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(y); i3++) {
            if (com.xunmeng.pinduoduo.goods.util.q.d((com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(y, i3))) {
                i2++;
            }
            if (i3 - i2 == i) {
                return i3;
            }
        }
        return i;
    }

    private void ab() {
        com.xunmeng.pinduoduo.goods.model.m mVar;
        int g;
        int i;
        com.xunmeng.pinduoduo.goods.utils.b.j(this.H, 8);
        if (!com.xunmeng.pinduoduo.goods.util.j.bo() || (mVar = this.m) == null || mVar.d() == null || this.m.d().getBrandIcon() == null || this.h.q().isPlaying()) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.bS()) {
            g = ay.y(this.K, true);
            i = com.xunmeng.pinduoduo.goods.utils.a.aJ;
        } else {
            g = ay.g(this.K);
            i = com.xunmeng.pinduoduo.goods.utils.a.aJ;
        }
        int i2 = g + i;
        Logger.logI("GoodsDetail.ProductDetailBanner", "brandIconWidth = " + i2, "0");
        if (i2 > com.xunmeng.pinduoduo.goods.utils.a.aM) {
            this.X = false;
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.H, 0);
        if (!this.Y) {
            com.xunmeng.pinduoduo.goods.utils.track.b.c(this.n).o().b(8481437).p();
            this.Y = true;
        }
        this.X = true;
        if (com.xunmeng.pinduoduo.goods.utils.b.k(this.c) == 0) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 8);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073BE", "0");
        }
    }

    private void ac(boolean z) {
        if (this.Q && this.O != null) {
            if (!com.xunmeng.pinduoduo.goods.service.a.a.f16158a && z && !this.P) {
                this.O.l(this.m, ad());
            } else {
                this.O.m();
            }
        }
    }

    private int ad() {
        int displayWidth = ScreenUtil.getDisplayWidth(this.T) - ScreenUtil.dip2px(24.0f);
        int f = ay.f(this.b);
        return displayWidth - (f + f);
    }

    private void af() {
        Boolean bool;
        HashMap<Integer, Boolean> A = this.h.A();
        if (A != null && this.N != null && (bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(A, Integer.valueOf(this.k))) != null) {
            this.N.r(this.n.getActivity(), !com.xunmeng.pinduoduo.aop_defensor.p.g(bool), true);
        }
    }

    private void ag(View view, int i, int i2, int i3) {
        if (view != null) {
            if (i2 == 0) {
                view.setTranslationX(-i);
                return;
            }
            int i4 = 1;
            if (i2 == i3 - 1) {
                view.setTranslationX(ScreenUtil.getDisplayWidth(this.T) - i);
                return;
            }
            int displayWidth = ScreenUtil.getDisplayWidth(this.T);
            float translationX = view.getTranslationX();
            if (translationX < displayWidth && translationX > (-displayWidth)) {
                if (translationX < 0.0f) {
                    i4 = -1;
                }
                view.setTranslationX(i4 * displayWidth);
            }
        }
    }

    private void ah(List<GoodsEntity.GalleryEntity> list, GoodsEntity.BannerExtra bannerExtra, GoodsEntity.GalleryEntity galleryEntity, com.xunmeng.pinduoduo.goods.util.aq aqVar, PostcardExt postcardExt) {
        String str;
        com.xunmeng.pinduoduo.goods.m.b bVar;
        boolean z = false;
        com.xunmeng.pinduoduo.goods.utils.b.j(this.f15966a, 0);
        if (!com.xunmeng.pinduoduo.util.x.c(this.n)) {
            return;
        }
        Context context = this.n.getContext();
        if (list != null && !list.isEmpty()) {
            if (!an(list, galleryEntity)) {
                this.k = 0;
            }
            ai(list, aqVar);
            q(this.k);
            if (com.xunmeng.pinduoduo.goods.util.ag.a(galleryEntity)) {
                str = galleryEntity.getUrl();
            } else {
                str = null;
            }
            this.S = str;
            if (this.m != null) {
                boolean h = this.U.h(bannerExtra);
                this.W = h;
                if (!h) {
                    com.xunmeng.pinduoduo.goods.utils.b.e(this.b, 0.0f);
                } else {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(this.itemView.getContext()).b(531684).o().p();
                }
            }
            if (com.xunmeng.pinduoduo.goods.a.c.b() && (bVar = this.o) != null) {
                bVar.B("fold_screen", String.valueOf(com.xunmeng.pinduoduo.goods.util.b.a.b(context)));
            }
            if (com.xunmeng.pinduoduo.goods.util.b.a.b(context)) {
                double al = al();
                Double.isNaN(al);
                ay.p(this.b, ((int) (al * 0.2d)) + com.xunmeng.pinduoduo.goods.utils.a.l);
            } else if (com.xunmeng.pinduoduo.goods.a.c.b()) {
                ay.p(this.b, com.xunmeng.pinduoduo.goods.utils.a.l);
            }
            if (this.W) {
                com.xunmeng.pinduoduo.goods.widget.b bVar2 = this.U;
                if (this.h.C(this.k) != 2) {
                    z = true;
                }
                bVar2.j(z);
            }
        } else if (!com.xunmeng.pinduoduo.goods.util.b.a.a(context) && !com.xunmeng.pinduoduo.goods.util.b.a.b(context)) {
            am(postcardExt);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073C5", "0");
        }
    }

    private void ai(List<GoodsEntity.GalleryEntity> list, com.xunmeng.pinduoduo.goods.util.aq aqVar) {
        GoodsEntity.GalleryEntity galleryEntity;
        this.R = aqVar;
        this.i = list;
        if (list.isEmpty()) {
            galleryEntity = null;
        } else {
            galleryEntity = (GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        }
        ak(galleryEntity);
        this.h.o(list, aqVar, this.m);
    }

    private int al() {
        ProductDetailFragment productDetailFragment = this.n;
        if (productDetailFragment != null) {
            return ScreenUtil.getDisplayWidth(productDetailFragment.getContext());
        }
        return 0;
    }

    private void am(PostcardExt postcardExt) {
        String str;
        String str2;
        String str3;
        boolean z;
        int i;
        String str4;
        long j;
        int i2;
        String str5;
        com.bumptech.glide.a.a aVar = null;
        if (postcardExt != null) {
            str = postcardExt.getThumb_url();
        } else {
            str = null;
        }
        String str6 = com.pushsdk.a.d;
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        if (TextUtils.equals(str, "null")) {
            str = com.pushsdk.a.d;
        }
        ProductDetailFragment productDetailFragment = this.n;
        if (productDetailFragment == null) {
            return;
        }
        boolean V = productDetailFragment.V();
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.n.getReferPageContext(), "refer_page_name");
        if (h instanceof String) {
            str2 = (String) h;
        } else {
            str2 = com.pushsdk.a.d;
        }
        Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(this.n.getReferPageContext(), "refer_page_sn");
        if (h2 instanceof String) {
            str3 = (String) h2;
        } else {
            str3 = com.pushsdk.a.d;
        }
        boolean z2 = true;
        if (this.n.X() != null && this.n.X().isCardStyle()) {
            z = true;
        } else {
            z = false;
        }
        String L = this.n.L();
        if (!TextUtils.isEmpty(str) && this.n.getContext() != null && V) {
            aj(postcardExt);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 0);
            if (postcardExt != null) {
                str4 = postcardExt.getThumbUrlTransform();
            } else {
                str4 = null;
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            if (!TextUtils.isEmpty(str4)) {
                com.bumptech.glide.a.a isInMemoryCache = GlideUtils.isInMemoryCache(this.g.getContext(), str);
                if (isInMemoryCache != null && isInMemoryCache.a()) {
                    GlideUtils.with(this.g.getContext()).loadMemoryCacheInfo(isInMemoryCache).transform(new com.xunmeng.pinduoduo.goods.util.i(str4)).listener(anonymousClass2).into(this.g);
                    Logger.logD("GoodsDetail.ProductDetailBanner", "transformId_has, previewUrl = " + str + ", transformId = " + str4, "0");
                } else {
                    z2 = false;
                }
            } else {
                if (!TextUtils.isEmpty(str)) {
                    aVar = GlideUtils.isInMemoryCache(this.itemView.getContext(), str);
                }
                GlideUtils.Builder with = GlideUtils.with(this.g.getContext());
                if (aVar != null && aVar.a()) {
                    with.loadMemoryCacheInfo(aVar).transform(new com.xunmeng.pinduoduo.goods.util.i(aVar.d()));
                    Logger.logD("GoodsDetail.ProductDetailBanner", "transformId_no , previewUrl = " + str + ", transformId = " + aVar.d() + ", info = " + aVar, "0");
                    z2 = true;
                } else {
                    with.load(str);
                    z2 = false;
                }
                with.listener(anonymousClass2).into(this.g);
            }
            if (z2) {
                j = 1;
            } else {
                j = 0;
            }
            long j2 = j;
            if (postcardExt != null) {
                i2 = postcardExt.getThumbFromH5();
            } else {
                i2 = 0;
            }
            if (postcardExt != null) {
                str5 = postcardExt.getPage_from();
            } else {
                str5 = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.goods.m.a.b.f("HIT_PIC_CACHE", j2, i2, str5, str2, str3, z, L);
            this.h.g = str;
        }
        if (TextUtils.isEmpty(str)) {
            if (postcardExt != null) {
                i = postcardExt.getThumbFromH5();
            } else {
                i = 0;
            }
            if (postcardExt != null) {
                str6 = postcardExt.getPage_from();
            }
            com.xunmeng.pinduoduo.goods.m.a.b.f("HIT_PIC_CACHE", -1L, i, str6, str2, str3, z, L);
        }
    }

    private boolean an(List<GoodsEntity.GalleryEntity> list, GoodsEntity.GalleryEntity galleryEntity) {
        List<GoodsEntity.GalleryEntity> list2 = this.i;
        if (list2 == null || list2.isEmpty()) {
            return false;
        }
        String str = null;
        list.removeAll(Collections.singletonList(null));
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) != com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return false;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i); i++) {
            if (!TextUtils.equals(((GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i)).getUrl(), ((GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getUrl())) {
                return false;
            }
        }
        if (com.xunmeng.pinduoduo.goods.util.ag.a(galleryEntity)) {
            str = galleryEntity.getUrl();
        }
        return TextUtils.equals(this.S, str);
    }

    private void aq(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (mVar != null) {
            com.xunmeng.pinduoduo.goods.model.l lVar = mVar.L;
            ah(lVar.d(), lVar.f16068a, lVar.b, mVar.z, mVar.f);
            return;
        }
        ProductDetailFragment productDetailFragment = this.n;
        if (productDetailFragment != null && productDetailFragment.X() != null) {
            ah(null, null, null, null, this.n.X());
        }
    }

    private void ar(com.xunmeng.pinduoduo.goods.model.m mVar) {
        GoodsResponse goodsResponse;
        boolean z;
        boolean z2;
        if (mVar != null) {
            goodsResponse = mVar.d();
        } else {
            goodsResponse = null;
        }
        if (goodsResponse != null) {
            boolean z3 = false;
            if (!mVar.e() && com.xunmeng.pinduoduo.goods.util.ag.j(goodsResponse) != 1 && !com.xunmeng.pinduoduo.goods.util.k.c(mVar)) {
                z = true;
            } else {
                z = false;
            }
            GoodsControl v = com.xunmeng.pinduoduo.goods.util.ab.v(mVar);
            if (v != null && 1 == v.getHideGalleryCopyWriting()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z && z2) {
                z3 = true;
            }
            y(z3);
        }
    }

    public boolean B(int i) {
        com.xunmeng.pinduoduo.goods.model.a.a aVar;
        List<com.xunmeng.pinduoduo.goods.model.a.a> y = this.h.y();
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(y) || (aVar = (com.xunmeng.pinduoduo.goods.model.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(y, i)) == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.goods.util.q.d(aVar);
    }

    public boolean D() {
        com.xunmeng.pinduoduo.goods.model.m mVar = this.m;
        if (mVar != null && mVar.N) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(View view) {
        com.xunmeng.pinduoduo.goods.util.aq aqVar;
        int u;
        boolean z;
        if (this.n != null && this.i != null && (aqVar = this.R) != null && aqVar.b != null && (u = this.k - com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) >= 0 && u < com.xunmeng.pinduoduo.aop_defensor.l.u(this.R.b)) {
            if (((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R.b, u)).isHotItem && com.xunmeng.pinduoduo.goods.a.c.f()) {
                z = true;
            } else {
                z = false;
            }
            com.xunmeng.pinduoduo.goods.utils.track.b.c(this.n).b(8177119).e("is_hotsale", z).f("pic_num", this.k + 1).n().p();
            if (this.j == null) {
                this.j = com.xunmeng.pinduoduo.goods.service.h.a();
            }
            this.j.setButtonClickEvent(NewEventTrackerUtils.getPageMap(40520));
            this.j.popSkuAutoMatch(this.n.getActivity(), this.m);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        int i;
        List<GoodsEntity.GalleryEntity> list;
        Logger.logI("GoodsDetail.ProductDetailBanner", "onReceive(), message0.name = " + message0.name, "0");
        String str = message0.name;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -562870152:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -8845943:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods_preview_sku_selected_changed_v2")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1066047873:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_goods_detail_banner_video_state")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1296967220:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "GOODS_PHOTO_BROWSE_PAGE_CHANGE_5380")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1718861424:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "sku_graphic_sku_selected_changed_v2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2 && c != 3) {
                    if (c == 4 && TextUtils.equals(message0.payload.optString("video_url"), this.S)) {
                        int optInt = message0.payload.optInt("video_type");
                        if (optInt != 0) {
                            if (optInt == 1 && com.xunmeng.pinduoduo.goods.util.j.bo() && p() && ay.g(this.K) + com.xunmeng.pinduoduo.goods.utils.a.aJ < com.xunmeng.pinduoduo.goods.utils.a.aM) {
                                com.xunmeng.pinduoduo.goods.utils.b.j(this.H, 0);
                                return;
                            }
                            return;
                        } else if (com.xunmeng.pinduoduo.goods.util.j.bo()) {
                            com.xunmeng.pinduoduo.goods.utils.b.j(this.H, 8);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                com.xunmeng.pinduoduo.goods.util.aq aqVar = this.R;
                if (aqVar != null && aqVar.j()) {
                    boolean optBoolean = message0.payload.optBoolean("isSku");
                    String optString = message0.payload.optString("check_value");
                    com.xunmeng.pinduoduo.goods.model.m mVar = this.m;
                    if (mVar != null && TextUtils.equals(optString, mVar.u()) && this.f15966a != null) {
                        if (optBoolean) {
                            String optString2 = message0.payload.optString("sku_item_key");
                            String optString3 = message0.payload.optString("sku_item_value");
                            com.xunmeng.pinduoduo.goods.util.aq aqVar2 = this.m.z;
                            if (aqVar2 != null) {
                                i = aqVar2.m(optString2, optString3);
                            } else {
                                i = -1;
                            }
                            if (i != -1 && (list = this.i) != null) {
                                q(i + com.xunmeng.pinduoduo.aop_defensor.l.u(list));
                            }
                            this.h.q().pauseVideo();
                            return;
                        }
                        q(0);
                        Logger.logI("GoodsDetail.ProductDetailBanner", "onReceive(), message0.name = " + message0.name, "0");
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R("goods_preview_sku_selected_changed_v2", message0.name)) {
                            this.h.q().checkPlayContinue();
                        }
                    }
                }
            } else if (message0.payload.optInt("identify", 0) == com.xunmeng.pinduoduo.aop_defensor.l.q(this)) {
                int optInt2 = message0.payload.optInt("page");
                if (this.f15966a != null) {
                    q(optInt2);
                }
                Logger.logD("GoodsDetail.ProductDetailBanner", "page:" + optInt2, "0");
            }
        } else if (message0.payload.optInt("identify", 0) == com.xunmeng.pinduoduo.aop_defensor.l.q(this)) {
            int Z = Z(message0.payload.optInt("page"));
            if (this.f15966a != null) {
                q(Z);
            }
            Logger.logD("GoodsDetail.ProductDetailBanner", "page:" + Z, "0");
        }
    }

    public boolean p() {
        com.xunmeng.pinduoduo.goods.model.m mVar = this.m;
        if (mVar != null && mVar.d() != null && this.m.d().getBrandIcon() != null) {
            return true;
        }
        return false;
    }

    public void q(int i) {
        if (this.f15966a == null) {
            return;
        }
        if (this.h.B()) {
            this.f15966a.setCurrentItem((this.h.x() * 10) + i, false);
            return;
        }
        this.f15966a.setCurrentItem(i, false);
    }

    public void r(com.xunmeng.pinduoduo.goods.model.m mVar) {
        PostcardExt X;
        this.m = mVar;
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(aa.f15898a).h(ab.f15899a).j(com.pushsdk.a.d);
        this.h.i = str;
        ProductDetailFragment productDetailFragment = this.n;
        if (productDetailFragment != null && (X = productDetailFragment.X()) != null && X.isCardStyle()) {
            this.h.n = X.getAudioFocusPriority();
        }
        ay.j(this.f15966a, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.i.b
    public void s(int i, boolean z) {
        if (this.N != null && com.xunmeng.pinduoduo.util.x.c(this.n) && i == this.k) {
            this.N.r(this.n.getActivity(), z, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void t(int i) {
        com.xunmeng.pinduoduo.goods.model.m mVar;
        int w = this.h.w(i);
        this.k = w;
        if (w > 0 && (mVar = this.m) != null) {
            mVar.B = true;
        }
        this.h.z(this.T, i);
        af();
        int x = this.h.x();
        List<GoodsEntity.GalleryEntity> list = this.i;
        c.b bVar = null;
        if (list != null && this.k < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            b.a o = com.xunmeng.pinduoduo.goods.utils.track.b.c(this.n).b(96601).f("top_img_idx", this.k).h("exps", u().getExtraParams()).o();
            List<GoodsEntity.GalleryEntity> list2 = this.i;
            boolean z = false;
            if (list2 != null && this.k < com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
                GoodsEntity.GalleryEntity galleryEntity = (GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, this.k);
                if (galleryEntity instanceof com.xunmeng.pinduoduo.goods.entity.c) {
                    c.a aVar = ((com.xunmeng.pinduoduo.goods.entity.c) galleryEntity).b;
                    if (aVar != null) {
                        bVar = aVar.d;
                    }
                    if (bVar != null && bVar.b != 0) {
                        z = true;
                    }
                }
                if (galleryEntity != 0) {
                    o.h("pic_id", galleryEntity.getId());
                }
                bVar = galleryEntity;
            }
            if (!z) {
                o.p();
            }
        }
        ae(x);
        if (bVar instanceof com.xunmeng.pinduoduo.goods.entity.c) {
            com.xunmeng.pinduoduo.goods.entity.c cVar = (com.xunmeng.pinduoduo.goods.entity.c) bVar;
            if (cVar.f15799a == 1) {
                this.U.i();
            } else {
                this.U.j(true);
            }
            c.a aVar2 = cVar.b;
            if (aVar2 != null) {
                com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.T, aVar2.e());
            }
        } else {
            this.U.j(true);
        }
        ab();
    }

    public ICommentTrack u() {
        if (this.V == null) {
            this.V = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        }
        return this.V;
    }

    public void v(int i, float f, int i2) {
        int w = this.h.w(i);
        int x = this.h.x();
        if (this.g.getDrawable() != null) {
            ag(this.g, i2, w, x);
        } else {
            this.g.setTranslationX(0.0f);
        }
    }

    public IGoodsBannerVideoService w() {
        return this.h.q();
    }

    public void x(int i, boolean z) {
        EasyTransitionOptions.ViewAttrs viewAttrs;
        boolean z2;
        if (!this.h.y().isEmpty() && this.n != null && this.m != null) {
            Logger.logI("GoodsDetail.ProductDetailBanner", "gotoBrowserPage(), videoUrl = " + this.S + ", position = " + i, "0");
            List<com.xunmeng.pinduoduo.goods.model.a.a> y = this.h.y();
            if (z) {
                viewAttrs = (EasyTransitionOptions.ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.z(EasyTransitionOptions.a(this.f15966a), 0);
            } else {
                viewAttrs = null;
            }
            if (TextUtils.isEmpty(this.S)) {
                com.xunmeng.pinduoduo.goods.util.q.e(this.n, y, i, this.h.B(), viewAttrs, com.xunmeng.pinduoduo.aop_defensor.l.q(this), this.l);
            } else {
                com.xunmeng.pinduoduo.goods.utils.track.b.c(this.n).n().b(1279340).p();
                if (NewAppConfig.e()) {
                    com.xunmeng.pinduoduo.goods.util.q.e(this.n, y, i, this.h.B(), viewAttrs, com.xunmeng.pinduoduo.aop_defensor.l.q(this), this.l);
                } else {
                    this.h.q().createVideoStore();
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "video_url", this.S);
                    ArrayList<com.xunmeng.pinduoduo.goods.share.r> i2 = com.xunmeng.pinduoduo.goods.model.a.a.i(y);
                    ProductDetailFragment productDetailFragment = this.n;
                    boolean p = productDetailFragment.p();
                    int q = com.xunmeng.pinduoduo.aop_defensor.l.q(this);
                    int i3 = this.m.A;
                    boolean isBuySupport = GoodsDetailSkuDataProvider.isBuySupport(this.m);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.v(i2) > 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    com.xunmeng.pinduoduo.goods.util.q.r(productDetailFragment, i, true, hashMap, viewAttrs, p, q, i3, isBuySupport, i2, z2, this.l);
                    com.xunmeng.pinduoduo.goods.utils.track.b.c(this.n).n().b(99043).p();
                }
            }
            List<GoodsEntity.GalleryEntity> list = this.i;
            if (list != null && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(null, "top_banner");
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "has_local_group", String.valueOf(this.n.getHasLocalGroup()));
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "96601");
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "top_img_idx", String.valueOf(i));
                GoodsEntity.GalleryEntity galleryEntity = (GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
                if (galleryEntity != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "pic_id", galleryEntity.getId());
                }
                com.xunmeng.pinduoduo.goods.utils.track.b.a(this.T, EventStat.Event.GOODS_TOP_BANNER_CLICK, pageMap);
            }
        }
    }

    public void y(boolean z) {
        if (z) {
            String str = ImString.get(R.string.goods_detail_banner_sold_out_new);
            if (this.M == null) {
                this.M = (TextView) this.L.inflate().findViewById(R.id.pdd_res_0x7f0910e5);
            }
            TextView textView = this.M;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
                this.M.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.M;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.widget.b.a
    public void z(int i, int i2) {
        com.xunmeng.pinduoduo.goods.widget.a aVar;
        Logger.logD("GoodsDetail.ProductDetailBanner", "moveIndicator, translationY = " + i, "0");
        if (!this.X) {
            this.h.q().moveIndicator(this.S, i, i2);
        }
        this.P = false;
        if (i2 == 1) {
            this.P = true;
            i = 0;
        }
        TextView textView = this.b;
        if (textView != null) {
            float f = i;
            textView.setTranslationY(f);
            View view = this.c;
            if (view != null) {
                view.setTranslationY(f);
            }
        }
        if (this.Q && (aVar = this.O) != null) {
            aVar.k = i;
        }
    }

    public z(ProductDetailFragment productDetailFragment, View view) {
        super(view);
        this.k = 0;
        this.l = 1.0f;
        this.S = null;
        this.U = new com.xunmeng.pinduoduo.goods.widget.b();
        this.X = false;
        this.Y = false;
        this.T = view.getContext();
        this.n = productDetailFragment;
        if (productDetailFragment != null) {
            this.o = productDetailFragment.ai();
            this.N = productDetailFragment.ae();
        }
        aa(view);
        com.xunmeng.pinduoduo.goods.b.t tVar = new com.xunmeng.pinduoduo.goods.b.t(view.getContext(), this, new a(), this.o);
        this.h = tVar;
        tVar.h = this;
        GoodsFlexibleViewPager goodsFlexibleViewPager = this.f15966a;
        if (goodsFlexibleViewPager != null) {
            goodsFlexibleViewPager.setAdapter(tVar);
            this.f15966a.setCurrentItem(0);
        }
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE, "goods_preview_sku_selected_changed_v2", "sku_graphic_sku_selected_changed_v2", "GOODS_PHOTO_BROWSE_PAGE_CHANGE_5380", "msg_goods_detail_banner_video_state"));
        GoodsViewModel fromContext = GoodsViewModel.fromContext(this.T);
        if (fromContext != null) {
            fromContext.putMessageRecycler(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e3, code lost:
        if (com.xunmeng.pinduoduo.goods.util.b.a.b(r0) == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void aa(android.view.View r5) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.holder.z.aa(android.view.View):void");
    }

    private void aj(PostcardExt postcardExt) {
        int al = (int) (al() * E(postcardExt, null));
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        layoutParams.height = al;
        this.g.setLayoutParams(layoutParams);
    }

    private void ak(GoodsEntity.GalleryEntity galleryEntity) {
        PostcardExt postcardExt;
        ProductDetailFragment productDetailFragment;
        int al = al();
        ProductDetailFragment productDetailFragment2 = this.n;
        if (productDetailFragment2 != null) {
            postcardExt = productDetailFragment2.X();
        } else {
            postcardExt = null;
        }
        float E = E(postcardExt, galleryEntity);
        this.l = E;
        int i = (int) (al * E);
        if (this.f15966a != null && (productDetailFragment = this.n) != null) {
            Context context = productDetailFragment.getContext();
            if (com.xunmeng.pinduoduo.goods.util.b.a.b(context)) {
                i = com.xunmeng.pinduoduo.goods.util.b.a.c(context);
                double displayWidth = ScreenUtil.getDisplayWidth(context);
                Double.isNaN(displayWidth);
                int i2 = (int) (displayWidth * 0.2d);
                this.f15966a.setPadding(i2, 0, i2, 0);
                this.f15966a.setPageMargin(com.xunmeng.pinduoduo.goods.utils.a.i);
            } else if (com.xunmeng.pinduoduo.goods.a.c.b()) {
                this.f15966a.setPadding(0, 0, 0, 0);
                this.f15966a.setPageMargin(0);
            }
            ViewGroup.LayoutParams layoutParams = this.f15966a.getLayoutParams();
            layoutParams.height = i;
            this.f15966a.setLayoutParams(layoutParams);
            GoodsViewModel from = GoodsViewModel.from(this.n);
            if (from != null) {
                from.getBannerHeightData().c(Integer.valueOf(layoutParams.height));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        r(mVar);
        ap(productDetailFragment);
        ar(mVar);
        ao(mVar);
        aq(mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c.a
    public void onCleared() {
        MessageCenter.getInstance().unregister(this, Arrays.asList(BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE, "goods_preview_sku_selected_changed_v2", "sku_graphic_sku_selected_changed_v2", "GOODS_PHOTO_BROWSE_PAGE_CHANGE_5380", "msg_goods_detail_banner_video_state"));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        d.c(this, itemFlex);
    }

    public boolean A() {
        return this.X;
    }

    @Override // com.xunmeng.pinduoduo.goods.widget.GoodsFlexibleViewPager.a
    public void C() {
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        d.a(this, mVar, productDetailFragment, i);
    }
}
