package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.BrandMallView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends RecyclerView.ViewHolder implements View.OnClickListener {
    private ImageView c;
    private BrandMallView d;
    private FavoriteMallInfo e;

    public void b(FavoriteMallInfo favoriteMallInfo) {
        if (favoriteMallInfo == null) {
            return;
        }
        this.e = favoriteMallInfo;
        if (favoriteMallInfo.logo != null) {
            GlideUtils.with(this.itemView.getContext()).load(favoriteMallInfo.logo).fade().transform(new com.xunmeng.pinduoduo.glide.c(this.itemView.getContext(), ScreenUtil.dip2px(2.0f))).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.c);
        }
        com.xunmeng.pinduoduo.app_favorite_mall.widget.a.a(favoriteMallInfo, this.d);
        if (!TextUtils.isEmpty(favoriteMallInfo.getPublisherId())) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(375376).appendSafely("publisher_id", favoriteMallInfo.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo.getPublisherType())).appendSafely("mall_type", favoriteMallInfo.getMallShowType()).appendSafely("feeds_type", favoriteMallInfo.getFeedsType()).impr().track();
        }
    }

    private f(View view) {
        super(view);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a6c);
        this.d = (BrandMallView) view.findViewById(R.id.pdd_res_0x7f09184a);
        view.findViewById(R.id.pdd_res_0x7f091d05).setOnClickListener(this);
    }

    public static f a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c020d, viewGroup, false));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FavoriteMallInfo favoriteMallInfo;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (favoriteMallInfo = this.e) != null) {
            Map<String, String> map = null;
            if (!TextUtils.isEmpty(favoriteMallInfo.getPublisherId())) {
                map = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(375376).appendSafely("publisher_id", this.e.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.e.getPublisherType())).appendSafely("mall_type", this.e.getMallShowType()).appendSafely("feeds_type", this.e.getFeedsType()).click().track();
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(map, this.e);
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.e.getPublisherLink(), map);
        }
    }
}
