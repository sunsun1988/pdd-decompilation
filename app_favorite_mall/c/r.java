package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class r extends RecyclerView.ViewHolder implements View.OnClickListener {
    private ImageView c;
    private TextView d;
    private FavoriteMallInfo e;
    private String f;
    private int g;
    private int h;
    private int i;

    public void a(int i) {
        if (i <= 0) {
            return;
        }
        this.g = i;
    }

    public void b(FavoriteMallInfo.Goods goods, int i, FavoriteMallInfo favoriteMallInfo, int i2) {
        String thumbUrl;
        this.e = favoriteMallInfo;
        if (goods == null) {
            return;
        }
        this.i = i;
        this.h = i2;
        this.itemView.setTag(goods);
        this.itemView.setTag(R.id.pdd_res_0x7f091625, Integer.valueOf(i));
        com.xunmeng.pinduoduo.app_favorite_mall.entity.s priceSection = goods.getPriceSection();
        if (priceSection != null && !TextUtils.isEmpty(priceSection.a())) {
            String a2 = priceSection.a();
            if (!TextUtils.isEmpty(a2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, a2 + ((Object) com.xunmeng.pinduoduo.app_favorite_mall.f.w.a(this.itemView.getContext(), priceSection.b())));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, com.xunmeng.pinduoduo.app_favorite_mall.f.w.a(this.itemView.getContext(), priceSection.b()));
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, com.xunmeng.pinduoduo.app_favorite_mall.f.w.a(this.itemView.getContext(), goods.getPrice()));
        }
        String waterMarkUrl = goods.getWaterMarkUrl();
        if (!TextUtils.isEmpty(goods.getHdUrl()) && GlideUtils.checkTencentyunOsUrl(goods.getHdUrl())) {
            if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.v()) {
                thumbUrl = goods.getHdUrl();
            } else {
                int[] widthAndQuality = GlideUtils.getWidthAndQuality(this.c.getWidth());
                thumbUrl = GlideUtils.getTencentYunWaterMarkUrl(goods.getHdUrl(), com.xunmeng.pinduoduo.aop_defensor.l.b(widthAndQuality, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(widthAndQuality, 1), 1, com.pushsdk.a.d);
            }
        } else {
            thumbUrl = goods.getThumbUrl();
        }
        this.f = thumbUrl;
        if (thumbUrl != null) {
            GlideUtils.Builder build = GlideUtils.with(this.itemView.getContext()).load(thumbUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).fade().placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build();
            if (!TextUtils.isEmpty(waterMarkUrl)) {
                build = build.watermark(waterMarkUrl).wmSize(400);
            }
            build.into(this.c);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Map<String, String> track;
        if (this.itemView.getTag() != null) {
            FavoriteMallInfo.Goods goods = (FavoriteMallInfo.Goods) this.itemView.getTag();
            String goodsId = goods.getGoodsId();
            if (this.h > -1) {
                track = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).idx(this.i).pageElSn(6755386).appendSafely("publisher_id", this.e.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.e.getPublisherType())).appendSafely("mall_type", this.e.getMallShowType()).appendSafely("feeds_type", this.e.getFeedsType()).appendSafely("mall_idx", (Object) Integer.valueOf(this.e.getFeedsIdx())).appendSafely("rec_card_type", (Object) Integer.valueOf(this.e.getRecCardType())).appendSafely("p_rec", (Object) goods.getPRec()).appendSafely("tab_type", (Object) Integer.valueOf(this.h)).appendSafely("refer_tab_type", (Object) Integer.valueOf(this.h)).appendSafely("goods_id", goodsId).appendSafely("mall_id", this.e.getPublisherId()).click().track();
            } else {
                EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(this.g).idx(getAdapterPosition()).append("p_rec", (Object) goods.getPRec()).append("goods_id", goodsId).appendSafely("publisher_id", this.e.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.e.getPublisherType())).appendSafely("mall_type", this.e.getMallShowType());
                if (this.g == 601178) {
                    appendSafely.appendSafely("rec_card_type", (Object) Integer.valueOf(this.e.getRecCardType()));
                }
                track = appendSafely.click().track();
            }
            String goodsUrl = goods.getGoodsUrl();
            if (!TextUtils.isEmpty(goodsUrl) && !TextUtils.isEmpty(this.f)) {
                try {
                    Uri.Builder buildUpon = Uri.parse(goodsUrl).buildUpon();
                    buildUpon.appendQueryParameter("thumb_url", Uri.encode(this.f));
                    goodsUrl = buildUpon.build().toString();
                } catch (Exception unused) {
                    PLog.logE("FavoriteMallPriceCoverHolder", "Uri add param Exception, routerUrl = " + goodsUrl, "0");
                }
            }
            PLog.logI("FavoriteMallPriceCoverHolder", "onClick() + routerUrl = " + goodsUrl, "0");
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(track, this.e);
            ForwardProps C = com.xunmeng.pinduoduo.router.e.C(goodsUrl);
            if (C != null) {
                com.xunmeng.pinduoduo.router.e.a(this.itemView.getContext(), C, track);
            }
        }
    }

    public r(View view) {
        super(view);
        this.g = 96070;
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa4);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0918b5);
        view.findViewById(R.id.pdd_res_0x7f091ce4).setOnClickListener(this);
    }
}
