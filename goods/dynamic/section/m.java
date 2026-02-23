package com.xunmeng.pinduoduo.goods.dynamic.section;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.holder.at;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends RecyclerView.ViewHolder implements View.OnClickListener, PDDRecyclerView.IRecycleHolder, com.xunmeng.pinduoduo.goods.holder.c {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f15751a;
    public int b;
    private com.xunmeng.pinduoduo.goods.model.m g;
    private ItemFlex h;
    private ProductDetailFragment i;
    private int j;
    private Context k;
    private GoodsEntity.GalleryEntity l;
    private at m;

    private void n(GoodsEntity.GalleryEntity galleryEntity, int i) {
        if (galleryEntity == null) {
            return;
        }
        this.l = galleryEntity;
        this.itemView.setTag(R.id.pdd_res_0x7f091625, Integer.valueOf(i));
        String url = galleryEntity.getUrl();
        int i2 = 0;
        if (galleryEntity.getWidth() != 0) {
            i2 = (galleryEntity.getHeight() * this.b) / galleryEntity.getWidth();
            ViewGroup.LayoutParams c = com.xunmeng.pinduoduo.goods.utils.b.c(this.f15751a);
            if (c != null) {
                c.height = i2;
            }
        }
        this.itemView.getLayoutParams().height = -2;
        o(url, i2);
    }

    private void o(String str, int i) {
        if (this.f15751a == null || !com.xunmeng.pinduoduo.util.x.a(this.k)) {
            return;
        }
        this.f15751a.setImageDrawable(null);
        if (this.b < 0 || i < 0) {
            this.b = -1;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.v()) {
            p();
        }
        GlideUtils.with(this.k).load(str).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).diskCacheStrategy(DiskCacheStrategy.RESULT).decodeDesiredSize(this.b, i).placeHolder(R.drawable.pdd_res_0x7f0706b3).error(R.drawable.pdd_res_0x7f0706b3).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.m.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if (obj instanceof Drawable) {
                    Drawable drawable = (Drawable) obj;
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    if (intrinsicWidth > 0) {
                        int i2 = (intrinsicHeight * m.this.b) / intrinsicWidth;
                        ay.l(m.this.f15751a, i2);
                        m.this.c(intrinsicWidth, i2);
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
        }).into(this.f15751a);
    }

    private void p() {
        at atVar = this.m;
        if (atVar != null) {
            atVar.b();
        }
    }

    private Activity q() {
        if (this.itemView.getContext() instanceof Activity) {
            return (Activity) this.itemView.getContext();
        }
        return null;
    }

    private int r(int i) {
        ItemFlex itemFlex = this.h;
        if (itemFlex != null) {
            return i - itemFlex.getPositionStart(16455168);
        }
        return -1;
    }

    public at d() {
        if (this.m == null) {
            this.m = new at(this.itemView, 7342087);
        }
        return this.m;
    }

    public void e(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (z) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 4);
            layoutParams.width = 0;
            layoutParams.height = 0;
        }
        this.itemView.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        if (mVar != null && productDetailFragment != null) {
            this.i = productDetailFragment;
            this.g = mVar;
            List<GoodsEntity.GalleryEntity> e = mVar.L.e();
            int r = r(i);
            if (r >= 0 && r < com.xunmeng.pinduoduo.aop_defensor.l.u(e)) {
                n((GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(e, r), r);
                e(true);
                this.j = productDetailFragment.af();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073AB", "0");
        if (this.g == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073B4", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.IllustrationSectionHolder#click", "goodsModel is null");
        } else if (!com.xunmeng.pinduoduo.util.x.c(this.i)) {
        } else {
            List<GoodsEntity.GalleryEntity> e = this.g.L.e();
            if (!e.isEmpty() && view.getTag(R.id.pdd_res_0x7f091625) != null) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) view.getTag(R.id.pdd_res_0x7f091625));
                ArrayList arrayList = new ArrayList();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(e);
                while (true) {
                    boolean z2 = false;
                    if (!V.hasNext()) {
                        break;
                    }
                    GoodsEntity.GalleryEntity galleryEntity = (GoodsEntity.GalleryEntity) V.next();
                    if (galleryEntity != null) {
                        String url = galleryEntity.getUrl();
                        int width = galleryEntity.getWidth();
                        int height = galleryEntity.getHeight();
                        if (galleryEntity.getEnableShare() == 1) {
                            z2 = true;
                        }
                        arrayList.add(new com.xunmeng.pinduoduo.goods.share.r(url, width, height, z2));
                    }
                }
                HashMap hashMap = new HashMap(4);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_plugin_sku_data_key", String.valueOf(this.j));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "TYPE_SOURCE_KEY", "TYPE_SOURCE_ILLUSTRATION");
                Activity q = q();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 1) {
                    z = true;
                } else {
                    z = false;
                }
                com.xunmeng.pinduoduo.goods.util.q.f(q, arrayList, b, null, z, hashMap);
                return;
            }
            String str = "goodsImage = " + e + ", v.getTag = " + view.getTag(R.id.pdd_res_0x7f091625);
            Logger.logE("GoodsDetail.IllustrationSectionHolder", str, "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.IllustrationSectionHolder#click", str);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        ImageView imageView = this.f15751a;
        if (imageView != null) {
            GlideUtils.clear(imageView);
            this.f15751a.setImageDrawable(null);
        }
    }

    public m(View view) {
        super(view);
        this.k = view.getContext();
        this.f15751a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        GoodsViewModel fromContext = GoodsViewModel.fromContext(view.getContext());
        if (fromContext != null) {
            this.b = com.xunmeng.pinduoduo.aop_defensor.p.b(fromContext.getDisplayWidthData().e());
            fromContext.getDisplayWidthData().a(new com.xunmeng.pinduoduo.goods.o.b(this) { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.n

                /* renamed from: a  reason: collision with root package name */
                private final m f15766a;

                @Override // com.xunmeng.pinduoduo.goods.o.b
                public void update(Object obj) {
                    this.f15766a.f((Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15766a = this;
                }
            });
        } else {
            this.b = ScreenUtil.getDisplayWidth(view.getContext());
        }
        view.setOnClickListener(this);
    }

    public void c(int i, int i2) {
        GoodsEntity.GalleryEntity galleryEntity;
        if (com.xunmeng.pinduoduo.goods.util.j.v() && (galleryEntity = this.l) != null) {
            String similarWearText = galleryEntity.getSimilarWearText();
            String similarWearUrl = this.l.getSimilarWearUrl();
            if (this.itemView instanceof FrameLayout) {
                d().a(similarWearText, similarWearUrl, i, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Integer num) {
        this.b = com.xunmeng.pinduoduo.aop_defensor.p.b(num);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        this.h = itemFlex;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        com.xunmeng.pinduoduo.goods.holder.d.b(this, mVar, productDetailFragment);
    }
}
