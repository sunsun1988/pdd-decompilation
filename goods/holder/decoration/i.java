package com.xunmeng.pinduoduo.goods.holder.decoration;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDecoration;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.holder.at;
import com.xunmeng.pinduoduo.goods.share.r;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.q;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends a {
    private GoodsDecoration A;
    private int B;
    private int C;
    private boolean D;
    private String E;
    private Context F;
    private GoodsDecoration.DecorationItem G;
    private at H;
    public ImageView v;
    private List<r> z;

    private void I() {
        at atVar = this.H;
        if (atVar != null) {
            atVar.b();
        }
    }

    private int J(List<r> list) {
        String str = this.E;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        for (int i = 0; i < u; i++) {
            r rVar = (r) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (rVar != null && TextUtils.equals(rVar.f16185a, str)) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void r(GoodsDecoration goodsDecoration, GoodsDecoration goodsDecoration2) {
        this.A = goodsDecoration;
        List<GoodsDecoration.DecorationItem> contents = goodsDecoration.getContents();
        if (contents != null && !contents.isEmpty()) {
            if (goodsDecoration2 != null && !com.xunmeng.pinduoduo.aop_defensor.l.R("image", goodsDecoration2.getType())) {
                ay.r(this.itemView, com.xunmeng.pinduoduo.goods.utils.a.d);
            } else {
                ay.r(this.itemView, 0);
            }
            GoodsDecoration.DecorationItem decorationItem = (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 0);
            this.G = decorationItem;
            ImageView imageView = this.v;
            if (imageView != null) {
                imageView.getLayoutParams().height = K(goodsDecoration);
            }
            this.z.clear();
            this.E = decorationItem.getImgUrl();
            boolean z = true;
            if (goodsDecoration.getEnableShare() != 1) {
                z = false;
            }
            this.D = z;
            this.z.add(new r(this.E, decorationItem.getWidth(), decorationItem.getHeight(), this.D));
            this.B = 0;
            if (decorationItem.getWidth() > 0 && decorationItem.getHeight() > 0) {
                this.B = (decorationItem.getHeight() * this.f15946a) / decorationItem.getWidth();
                ImageView imageView2 = this.v;
                if (imageView2 != null) {
                    imageView2.getLayoutParams().height = this.B;
                }
            }
            if (this.f15946a <= 0 || this.B <= 0) {
                this.f15946a = -1;
            }
            if (com.xunmeng.pinduoduo.goods.util.j.v()) {
                I();
            }
            GlideUtils.with(this.F).load(this.E).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).diskCacheStrategy(DiskCacheStrategy.RESULT).placeHolder(R.drawable.pdd_res_0x7f0706b3).error(R.drawable.pdd_res_0x7f0706b3).decodeDesiredSize(this.f15946a, this.B).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.goods.holder.decoration.i.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073BQ", "0");
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                    if (obj instanceof Drawable) {
                        Drawable drawable = (Drawable) obj;
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        if (intrinsicWidth > 0) {
                            int i = (intrinsicHeight * i.this.f15946a) / intrinsicWidth;
                            ay.l(i.this.v, i);
                            i.this.x(intrinsicWidth, i);
                        }
                        if (com.xunmeng.pinduoduo.goods.util.j.q()) {
                            com.xunmeng.pinduoduo.goods.utils.b.F(i.this.v, ImageView.ScaleType.FIT_XY);
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            }).into(this.v);
            this.C = this.c.af();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void s() {
        ImageView imageView = this.v;
        if (imageView != null) {
            GlideUtils.clear(imageView);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void t(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073BX", "0");
        Context context = view.getContext();
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(2340650).h("floor_id", this.A.getFloorId()).h("floor_key", this.A.getKey()).f("priority", this.A.getPriority()).h("type", this.A.getType()).h("img_url", this.E).n().p();
        HashMap hashMap = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_plugin_sku_data_key", String.valueOf(this.C));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "TYPE_SOURCE_KEY", "TYPE_SOURCE_DECORATION");
        if (!this.D) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cj", "0");
            List<r> list = this.z;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            q.f(context, list, 0, null, z3, hashMap);
            return;
        }
        GoodsResponse a2 = ab.a(this.d);
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ck", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.ProductDecorationImageHolder#click", "response is null");
            return;
        }
        List<r> decorationBrowserList = a2.getDecorationBrowserList();
        int J = J(decorationBrowserList);
        if (J >= 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(decorationBrowserList) > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            q.f(context, decorationBrowserList, J, null, z2, hashMap);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Cu", "0");
        List<r> list2 = this.z;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > 1) {
            z = true;
        } else {
            z = false;
        }
        q.f(context, list2, 0, null, z, hashMap);
    }

    public at y() {
        if (this.H == null) {
            this.H = new at(this.itemView, 7342086);
        }
        return this.H;
    }

    private i(View view) {
        super(view);
        this.z = new LinkedList();
        this.F = view.getContext();
    }

    private int K(GoodsDecoration goodsDecoration) {
        List<GoodsDecoration.DecorationItem> contents = goodsDecoration.getContents();
        if (contents == null || contents.isEmpty()) {
            return 0;
        }
        GoodsDecoration.DecorationItem decorationItem = (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 0);
        int width = decorationItem.getWidth();
        if (decorationItem.getHeight() <= 0 || width <= 0 || this.f15946a <= 0) {
            return 0;
        }
        return (decorationItem.getHeight() * this.f15946a) / decorationItem.getWidth();
    }

    public static i w(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new i(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0782, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void q(View view) {
        this.v = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public int u(GoodsDecoration goodsDecoration) {
        return K(goodsDecoration);
    }

    public void x(int i, int i2) {
        GoodsDecoration.DecorationItem decorationItem;
        if (com.xunmeng.pinduoduo.goods.util.j.v() && (decorationItem = this.G) != null) {
            String similarWearText = decorationItem.getSimilarWearText();
            String similarWearUrl = this.G.getSimilarWearUrl();
            if (this.itemView instanceof FrameLayout) {
                y().a(similarWearText, similarWearUrl, i, i2);
            }
        }
    }
}
