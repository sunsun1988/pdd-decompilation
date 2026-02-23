package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.MyLeadingMarginSpan2;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class x extends SimpleHolder<FavoriteMallInfo.Goods> implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    protected FavoriteMallInfo.Goods f7375a;
    private ImageView c;
    private ImageView d;
    private TextView e;
    private View f;
    private TextView g;
    private TextView h;
    private FavoriteMallInfo i;
    private int j;
    private Context k;
    private t l;
    private TextView m;
    private int n;

    public x(View view) {
        super(view);
        this.k = view.getContext();
        this.c = (ImageView) findById(R.id.pdd_res_0x7f0909f4);
        this.d = (ImageView) findById(R.id.pdd_res_0x7f0909f3);
        this.e = (TextView) findById(R.id.pdd_res_0x7f091753);
        this.f = findById(R.id.pdd_res_0x7f091ca9);
        this.g = (TextView) findById(R.id.pdd_res_0x7f091a7c);
        this.h = (TextView) findById(R.id.pdd_res_0x7f091a6f);
        int displayWidth = ScreenUtil.getDisplayWidth(view.getContext());
        this.n = (displayWidth - com.xunmeng.pinduoduo.app_favorite_mall.a.a.K) - ((displayWidth - com.xunmeng.pinduoduo.app_favorite_mall.a.a.R) / 2);
        this.l = new t((ViewGroup) view.findViewById(R.id.pdd_res_0x7f090f80), this.n);
        view.setOnClickListener(this);
        this.m = (TextView) findById(R.id.pdd_res_0x7f091a81);
    }

    public void b(FavoriteMallInfo favoriteMallInfo, FavoriteMallInfo.Goods goods, int i) {
        CharSequence e;
        CharSequence e2;
        CharSequence e3;
        CharSequence e4;
        super.bindData(goods);
        if (favoriteMallInfo != null && goods != null) {
            this.i = favoriteMallInfo;
            this.f7375a = goods;
            this.j = i;
            this.l.c(true, goods.getSubTitleTagList(), false);
            com.xunmeng.pinduoduo.app_favorite_mall.f.w.d(this.c, true);
            String thumbUrl = this.f7375a.getThumbUrl();
            String waterMarkUrl = this.f7375a.getWaterMarkUrl();
            if (thumbUrl != null) {
                GlideUtils.Builder build = GlideUtils.with(this.itemView.getContext()).load(thumbUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).fade().placeHolder(R.drawable.pdd_res_0x7f07020e).error(R.drawable.pdd_res_0x7f07020e).build();
                if (!TextUtils.isEmpty(waterMarkUrl)) {
                    build = build.watermark(waterMarkUrl).wmSize(400);
                }
                build.into(this.c);
            }
            int d = com.xunmeng.pinduoduo.app_favorite_mall.widget.e.d(this.f7375a.getGoodsTagIcon(), this.d, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f7375a.getGoodsName());
            spannableStringBuilder.setSpan(new MyLeadingMarginSpan2(1, d), 0, spannableStringBuilder.length(), 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, spannableStringBuilder);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
            com.xunmeng.pinduoduo.app_favorite_mall.entity.s priceSection = this.f7375a.getPriceSection();
            if (priceSection != null) {
                priceSection.a();
            }
            if (this.f7375a.getPriceType() == 2) {
                this.g.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.getString((int) R.string.app_favorite_mall_price_after_coupon));
                String priceInfo = this.f7375a.getPriceInfo();
                if (priceInfo != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, com.xunmeng.pinduoduo.app_favorite_mall.f.w.f(this.itemView.getContext(), priceInfo));
                } else if (priceSection != null) {
                    if (!TextUtils.isEmpty(priceSection.c())) {
                        e4 = priceSection.c();
                    } else {
                        e4 = com.xunmeng.pinduoduo.app_favorite_mall.f.w.e(this.itemView.getContext(), priceSection.b());
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, e4);
                }
            } else if (this.f7375a.getPriceType() == 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, com.pushsdk.a.d);
                this.g.setVisibility(8);
                String priceInfo2 = this.f7375a.getPriceInfo();
                if (priceInfo2 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, com.xunmeng.pinduoduo.app_favorite_mall.f.w.f(this.itemView.getContext(), priceInfo2));
                } else if (priceSection != null) {
                    if (!TextUtils.isEmpty(priceSection.c())) {
                        e3 = priceSection.c();
                    } else {
                        e3 = com.xunmeng.pinduoduo.app_favorite_mall.f.w.e(this.itemView.getContext(), priceSection.b());
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, e3);
                }
            } else if (!TextUtils.equals(this.f7375a.getGoodsType(), GalerieService.APPID_C) && !TextUtils.equals(this.f7375a.getGoodsType(), "2")) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, com.pushsdk.a.d);
                this.g.setVisibility(8);
                if (priceSection != null) {
                    if (!TextUtils.isEmpty(priceSection.c())) {
                        e2 = priceSection.c();
                    } else {
                        e2 = com.xunmeng.pinduoduo.app_favorite_mall.f.w.e(this.itemView.getContext(), priceSection.b());
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, e2);
                }
            } else {
                this.g.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.getString((int) R.string.app_favorite_mall_price_after_coupon));
                if (priceSection != null) {
                    if (!TextUtils.isEmpty(priceSection.c())) {
                        e = priceSection.c();
                    } else {
                        e = com.xunmeng.pinduoduo.app_favorite_mall.f.w.e(this.itemView.getContext(), priceSection.b());
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, e);
                }
            }
            List<Goods.TagEntity> tagEntities = goods.getTagEntities();
            if (tagEntities != null && com.xunmeng.pinduoduo.aop_defensor.l.u(tagEntities) != 0) {
                TextView textView = this.m;
                if (textView != null) {
                    textView.setVisibility(0);
                    float f = 12.0f;
                    this.m.setTextSize(1, 12.0f);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, ((Goods.TagEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(tagEntities, 0)).getText());
                    int measureText = (int) (((this.n - this.h.getPaint().measureText(String.valueOf(this.h.getText()))) - this.g.getPaint().measureText(String.valueOf(this.g.getText()))) - ScreenUtil.dip2px(8.0f));
                    this.m.setMaxWidth(measureText);
                    float measureText2 = this.m.getPaint().measureText(String.valueOf(this.m.getText()));
                    for (int i2 = com.xunmeng.android_ui.a.a.i; measureText2 + i2 > measureText; i2 = com.xunmeng.android_ui.a.a.i) {
                        this.m.setEllipsize(null);
                        f -= 1.0f;
                        this.m.setTextSize(1, f);
                        measureText2 = this.m.getPaint().measureText(String.valueOf(this.m.getText()));
                    }
                    this.m.setTextSize(1, f);
                    this.m.setMaxLines(1);
                    return;
                }
                return;
            }
            TextView textView2 = this.m;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FavoriteMallInfo.Goods goods;
        String str;
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.i != null && (goods = this.f7375a) != null) {
            com.xunmeng.pinduoduo.app_favorite_mall.entity.t promotionInfo = goods.getPromotionInfo();
            EventTrackSafetyUtils.Builder appendSafely = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).idx(this.j).pageElSn(2283078).appendSafely("is_unread", (Object) Integer.valueOf(this.i.getUnreadValue())).appendSafely("publisher_id", this.i.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.i.getPublisherType())).appendSafely("view_element_type", this.i.getViewElementType()).appendSafely("publisher_subject_type", this.i.getPublishSubjectType()).appendSafely("mall_type", this.i.getMallShowType());
            Object obj = com.pushsdk.a.d;
            if (promotionInfo != null) {
                str = promotionInfo.a();
            } else {
                str = com.pushsdk.a.d;
            }
            EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("activity_id", str);
            if (promotionInfo != null) {
                obj = Integer.valueOf(promotionInfo.b());
            }
            Map<String, String> track = appendSafely2.appendSafely("activity_type", obj).appendSafely("goods_id", this.f7375a.getGoodsId()).appendSafely("goods_type", this.f7375a.getGoodsType()).appendSafely("feeds_type", this.i.getFeedsType()).appendSafely("feeds_id", this.i.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.i.getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(this.i.getFeedsIdx())).appendSafely("p_rec", (Object) this.i.getPRec()).click().track();
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(track, this.i);
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(this.k, this.f7375a.getGoodsUrl(), track);
        }
    }
}
