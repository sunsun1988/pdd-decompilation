package com.xunmeng.pinduoduo.goods.holder.decoration;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDecoration;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends a {
    private float A;
    private ImageView w;
    private FrameLayout x;
    private List<String> y;
    private GoodsDecoration z;

    private void B(final FrameLayout frameLayout, final GoodsDecoration.DecorationHotZone decorationHotZone, float f) {
        if (decorationHotZone != null && decorationHotZone.checkValid()) {
            View view = new View(frameLayout.getContext());
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) (decorationHotZone.getWidth() * f), (int) (decorationHotZone.getHeight() * f));
            marginLayoutParams.topMargin = (int) (decorationHotZone.getTop() * f);
            marginLayoutParams.leftMargin = (int) (decorationHotZone.getLeft() * f);
            view.setLayoutParams(marginLayoutParams);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.holder.decoration.j.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (aa.a()) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cp", "0");
                    if (com.xunmeng.pinduoduo.goods.util.j.w()) {
                        com.xunmeng.pinduoduo.goods.utils.track.b.b(frameLayout.getContext()).b(7889326).h(BaseFragment.EXTRA_KEY_PUSH_URL, decorationHotZone.getLinkUrl()).n().p();
                    }
                    RouterService.getInstance().go(view2.getContext(), decorationHotZone.getLinkUrl(), null);
                }
            });
            frameLayout.addView(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void r(GoodsDecoration goodsDecoration, GoodsDecoration goodsDecoration2) {
        this.z = goodsDecoration;
        List<GoodsDecoration.DecorationItem> contents = goodsDecoration.getContents();
        if (contents != null && !contents.isEmpty()) {
            if (goodsDecoration2 == null) {
                ay.r(this.itemView, 0);
            } else {
                ay.r(this.itemView, com.xunmeng.pinduoduo.goods.utils.a.d);
            }
            GoodsDecoration.DecorationItem decorationItem = (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 0);
            ImageView imageView = this.w;
            if (imageView != null) {
                imageView.getLayoutParams().height = C(goodsDecoration);
            }
            this.y.clear();
            this.y.add(decorationItem.getImgUrl());
            GlideUtils.with(this.itemView.getContext()).load(decorationItem.getImgUrl()).asBitmap().imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).diskCacheStrategy(DiskCacheStrategy.RESULT).placeHolder(R.drawable.pdd_res_0x7f0706b3).error(R.drawable.pdd_res_0x7f0706b3).into(this.w);
            this.x.removeAllViews();
            List<GoodsDecoration.DecorationHotZone> hotZoneList = decorationItem.getHotZoneList();
            if (hotZoneList != null && !hotZoneList.isEmpty()) {
                this.x.setVisibility(0);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(hotZoneList);
                while (V.hasNext()) {
                    B(this.x, (GoodsDecoration.DecorationHotZone) V.next(), this.A);
                }
                return;
            }
            this.x.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void s() {
        ImageView imageView = this.w;
        if (imageView != null) {
            GlideUtils.clear(imageView);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void t(View view) {
        String str;
        List<String> list = this.y;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.y, 0);
        } else {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(view.getContext()).b(2340650).h("floor_id", this.z.getFloorId()).h("floor_key", this.z.getKey()).f("priority", this.z.getPriority()).h("type", this.z.getType()).h("img_url", str).n().p();
    }

    private j(View view) {
        super(view);
        this.y = new LinkedList();
    }

    private int C(GoodsDecoration goodsDecoration) {
        List<GoodsDecoration.DecorationItem> contents = goodsDecoration.getContents();
        if (contents != null && !contents.isEmpty()) {
            GoodsDecoration.DecorationItem decorationItem = (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 0);
            int width = decorationItem.getWidth();
            if (decorationItem.getHeight() > 0 && width > 0 && this.f15946a > 0) {
                this.A = (this.f15946a * 1.0f) / decorationItem.getWidth();
                return (int) (decorationItem.getHeight() * this.A);
            }
        }
        return 0;
    }

    public static j v(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new j(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0783, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void q(View view) {
        this.w = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.x = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09071d);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public int u(GoodsDecoration goodsDecoration) {
        return C(goodsDecoration);
    }
}
