package com.xunmeng.pinduoduo.app_favorite_mall.c.a;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavIconTag;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.s;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.t;
import com.xunmeng.pinduoduo.app_favorite_mall.f.ad;
import com.xunmeng.pinduoduo.app_favorite_mall.f.o;
import com.xunmeng.pinduoduo.app_favorite_mall.f.r;
import com.xunmeng.pinduoduo.app_favorite_mall.f.w;
import com.xunmeng.pinduoduo.app_favorite_mall.f.y;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.e;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.MyLeadingMarginSpan2;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends RecyclerView.ViewHolder implements View.OnClickListener {
    private ImageView f;
    private ImageView g;
    private TextView h;
    private View i;
    private TextView j;
    private ProgressBar k;
    private ImageView l;
    private ImageView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private int q;
    private FavoriteMallInfo r;
    private FavoriteMallInfo.Goods s;
    private int t;
    private int u;
    private int v;
    private TextView w;

    private void x(TextView textView, CharSequence charSequence) {
        int i;
        if (textView == null) {
            return;
        }
        l.O(textView, charSequence);
        if (charSequence != null && l.t(charSequence) > 0) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void b(FavoriteMallInfo favoriteMallInfo, FavoriteMallInfo.Goods goods, int i) {
        if (favoriteMallInfo != null && goods != null) {
            this.r = favoriteMallInfo;
            this.s = goods;
            this.q = i;
            w.d(this.f, true);
            String thumbUrl = goods.getThumbUrl();
            String waterMarkUrl = goods.getWaterMarkUrl();
            if (thumbUrl != null && !TextUtils.isEmpty(thumbUrl)) {
                GlideUtils.Builder build = GlideUtils.with(this.itemView.getContext()).load(thumbUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).fade().placeHolder(R.drawable.pdd_res_0x7f07020e).error(R.drawable.pdd_res_0x7f07020e).build();
                if (!TextUtils.isEmpty(waterMarkUrl)) {
                    build = build.watermark(waterMarkUrl).wmSize(400);
                }
                build.into(this.f);
            }
            int d = e.d(goods.getGoodsTagIcon(), this.g, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(goods.getGoodsName());
            spannableStringBuilder.setSpan(new MyLeadingMarginSpan2(1, d), 0, spannableStringBuilder.length(), 0);
            l.O(this.h, spannableStringBuilder);
            l.T(this.i, 8);
            t promotionInfo = this.s.getPromotionInfo();
            if (promotionInfo != null) {
                FavIconTag d2 = promotionInfo.d();
                e.c(d2, this.m, null, r.i);
                c(d2, this.s);
                com.xunmeng.pinduoduo.app_favorite_mall.f.t.c(this.h, this.g);
            }
            d(this.s);
        }
    }

    void c(FavIconTag favIconTag, FavoriteMallInfo.Goods goods) {
        int i;
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        l.U(this.l, 8);
        l.U(this.m, 8);
        this.n.setVisibility(8);
        t promotionInfo = goods.getPromotionInfo();
        FavoriteMallInfo.h percentSection = goods.getPercentSection();
        if (promotionInfo == null) {
            return;
        }
        int c = promotionInfo.c();
        if (percentSection != null) {
            i = percentSection.a();
        } else {
            i = 0;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            if (c == 5) {
                                e.c(favIconTag, this.m, null, r.i);
                                l.U(this.m, 0);
                                return;
                            }
                            return;
                        }
                        l.U(this.l, 0);
                        l.U(this.m, 0);
                        FavoriteMallInfo.c goodsUnifiedTag = goods.getGoodsUnifiedTag();
                        if (goodsUnifiedTag != null) {
                            String e = goodsUnifiedTag.e();
                            if (e != null) {
                                GlideUtils.with(this.itemView.getContext()).load(e).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).fade().placeHolder(R.drawable.pdd_res_0x7f07020e).error(R.drawable.pdd_res_0x7f07020e).build().into(this.l);
                                return;
                            }
                            return;
                        }
                        l.U(this.l, 8);
                        l.U(this.m, 8);
                        return;
                    }
                    l.U(this.m, 0);
                    return;
                }
                e.c(favIconTag, this.m, null, r.i);
                l.U(this.m, 0);
                return;
            }
            this.k.setVisibility(0);
            this.n.setVisibility(0);
            TextView textView = this.n;
            l.O(textView, i + "%");
            if (i >= 70) {
                i = 100;
            } else if (i <= 10 && i > 0) {
                i = 10;
            }
            this.k.setProgress(i);
            return;
        }
        this.j.setVisibility(0);
        String subTitle = goods.getSubTitle();
        if (TextUtils.isEmpty(subTitle)) {
            subTitle = com.pushsdk.a.d;
        }
        if (this.j.getPaint().measureText(subTitle) > this.v && l.u(goods.getSubTitleList()) == 2) {
            TextView textView2 = this.j;
            l.O(textView2, ((String) l.y(goods.getSubTitleList(), 0)) + "\n" + ((String) l.y(goods.getSubTitleList(), 1)));
            return;
        }
        l.O(this.j, subTitle);
    }

    void d(FavoriteMallInfo.Goods goods) {
        e(this.o, this.p, goods.getOldPriceSection(), goods.getPriceSection());
    }

    int e(TextView textView, TextView textView2, s sVar, s sVar2) {
        int i;
        int i2 = 0;
        if (sVar2 != null) {
            if (!TextUtils.isEmpty(sVar2.a())) {
                this.w.setVisibility(0);
            } else {
                this.w.setVisibility(8);
            }
            CharSequence e = w.e(this.itemView.getContext(), sVar2.b());
            if (!TextUtils.isEmpty(sVar2.a())) {
                i = r.b + 0;
            } else {
                i = 0;
            }
            if (!TextUtils.isEmpty(e)) {
                i2 = (int) (i + textView.getPaint().measureText(e, 0, l.t(e)));
            } else {
                i2 = i;
            }
            x(textView, e);
        } else {
            textView.setVisibility(8);
        }
        return i2;
    }

    public d(View view) {
        super(view);
        this.t = ScreenUtil.getDisplayWidth();
        int i = com.xunmeng.pinduoduo.app_favorite_mall.a.a.P;
        this.u = i;
        this.v = this.t - i;
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c16);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c15);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091ba1);
        this.i = view.findViewById(R.id.pdd_res_0x7f091d3e);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f0915a0);
        this.k = (ProgressBar) view.findViewById(R.id.pdd_res_0x7f0915a1);
        this.l = (ImageView) view.findViewById(R.id.pdd_res_0x7f09081a);
        this.m = (ImageView) view.findViewById(R.id.pdd_res_0x7f09159f);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091272);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091ba3);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f091a76);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f091a7c);
        view.setOnClickListener(this);
    }

    public static d a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0216, viewGroup, false));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FavoriteMallInfo.Goods goods;
        String str;
        if (!aa.a() && this.r != null && (goods = this.s) != null) {
            t promotionInfo = goods.getPromotionInfo();
            EventTrackSafetyUtils.Builder appendSafely = o.b(this.itemView.getContext()).idx(this.q).pageElSn(2099522).appendSafely("is_unread", (Object) Integer.valueOf(this.r.getUnreadValue())).appendSafely("publisher_id", this.r.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.r.getPublisherType())).appendSafely("mall_type", this.r.getMallShowType());
            Integer num = null;
            if (promotionInfo != null) {
                str = promotionInfo.a();
            } else {
                str = null;
            }
            EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("activity_id", str);
            if (promotionInfo != null) {
                num = Integer.valueOf(promotionInfo.b());
            }
            Map<String, String> track = appendSafely2.appendSafely("activity_type", (Object) num).appendSafely("goods_id", this.s.getGoodsId()).appendSafely("feeds_type", this.r.getFeedsType()).appendSafely("feeds_id", this.r.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.r.getFollowStatusInt())).appendSafely("p_rec", (Object) this.r.getPRec()).click().track();
            ad.b(track, this.r);
            y.a(view.getContext(), this.s.getGoodsUrl(), track);
        }
    }
}
