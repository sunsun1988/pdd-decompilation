package com.xunmeng.pinduoduo.app_favorite_mall.widget.a;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.f.ad;
import com.xunmeng.pinduoduo.app_favorite_mall.f.o;
import com.xunmeng.pinduoduo.app_favorite_mall.f.w;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements View.OnClickListener {
    private TextView b;
    private ImageView c;
    private TextView d;
    private TextView e;
    private View f;
    private FavoriteMallInfo g;
    private FavoriteMallInfo.Goods h;

    public void a(FavoriteMallInfo favoriteMallInfo) {
        this.g = favoriteMallInfo;
        if (l.u(favoriteMallInfo.getGoodsList()) > 0) {
            this.h = (FavoriteMallInfo.Goods) l.y(favoriteMallInfo.getGoodsList(), 0);
        }
        if (this.h == null) {
            return;
        }
        l.O(this.b, favoriteMallInfo.getSectionNavText());
        String thumbUrl = this.h.getThumbUrl();
        String waterMarkUrl = this.h.getWaterMarkUrl();
        if (thumbUrl != null && !TextUtils.isEmpty(thumbUrl)) {
            GlideUtils.Builder build = GlideUtils.with(this.c.getContext()).load(thumbUrl).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).placeHolder(R.color.pdd_res_0x7f06012b).error(R.color.pdd_res_0x7f06012b).asBitmap().build();
            if (!TextUtils.isEmpty(waterMarkUrl)) {
                build = build.watermark(waterMarkUrl).wmSize(400);
            }
            build.into(this.c);
            l.U(this.c, 0);
        } else {
            l.U(this.c, 8);
        }
        l.O(this.d, this.h.getGoodsName());
        TextView textView = this.e;
        l.O(textView, w.c(textView.getContext(), this.h, false, R.style.pdd_res_0x7f11023c, R.style.pdd_res_0x7f11023b));
    }

    public a(View view) {
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091b75);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c0e);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091b73);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091b74);
        this.f = view.findViewById(R.id.pdd_res_0x7f091d3a);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.a() && this.g != null && this.h != null) {
            Map<String, String> track = o.b(this.f.getContext()).pageElSn(2287907).appendSafely("is_unread", (Object) Integer.valueOf(this.g.getUnreadValue())).appendSafely("p_rec", (Object) this.g.getPRec()).appendSafely("publisher_id", this.g.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.g.getPublisherType())).appendSafely("mall_type", this.g.getMallShowType()).appendSafely("goods_cnt", "1").click().track();
            ad.b(track, this.g);
            RouterService.getInstance().go(this.f.getContext(), this.h.getGoodsUrl(), track);
        }
    }
}
