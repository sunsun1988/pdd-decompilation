package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.n;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n extends com.xunmeng.pinduoduo.app_favorite_mall.adapter.a {
    public FavoriteMallInfo.Goods c;
    public ItemFlex d;
    private FavoriteMallInfo f;
    private LayoutInflater g;
    private Context h;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    class a extends RecyclerView.ViewHolder {
        private ImageView d;
        private View e;
        private ImageView f;
        private TextView g;
        private TextView h;

        a(View view) {
            super(view);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
            this.e = view.findViewById(R.id.pdd_res_0x7f091ce2);
            this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f091465);
            this.g = (TextView) view.findViewById(R.id.tv_title);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        }

        public void b(final FavoriteMallInfo.Goods goods, int i) {
            if (goods == null) {
                return;
            }
            String hdUrl = goods.getHdUrl();
            String waterMarkUrl = goods.getWaterMarkUrl();
            if (hdUrl != null) {
                GlideUtils.Builder imageCDNParams = GlideUtils.with(this.itemView.getContext()).load(hdUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN);
                if (!TextUtils.isEmpty(waterMarkUrl)) {
                    imageCDNParams = imageCDNParams.watermark(waterMarkUrl).wmSize(400);
                }
                imageCDNParams.into(this.d);
            }
            FavoriteMallInfo.c goodsUnifiedTag = goods.getGoodsUnifiedTag();
            ImageView imageView = this.f;
            if (imageView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
                if (goodsUnifiedTag != null) {
                    String e = goodsUnifiedTag.e();
                    if (!TextUtils.isEmpty(e)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(this.f, 0);
                        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
                        layoutParams.width = ScreenUtil.dip2px(goodsUnifiedTag.g());
                        layoutParams.height = ScreenUtil.dip2px(goodsUnifiedTag.i());
                        this.f.setLayoutParams(layoutParams);
                        GlideUtils.with(this.itemView.getContext()).load(e).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.f);
                    }
                }
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setVisibility(8);
                String title = goods.getTitle();
                if (!TextUtils.isEmpty(title)) {
                    this.g.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, title);
                }
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setVisibility(8);
                String subTitle = goods.getSubTitle();
                if (!TextUtils.isEmpty(subTitle)) {
                    this.h.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, subTitle);
                }
            }
            this.e.setOnClickListener(new View.OnClickListener(this, goods) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.o

                /* renamed from: a  reason: collision with root package name */
                private final n.a f7316a;
                private final FavoriteMallInfo.Goods b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7316a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7316a = this;
                    this.b = goods;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(FavoriteMallInfo.Goods goods, View view) {
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), goods.getGoodsUrl(), n.this.e());
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    class b extends RecyclerView.ViewHolder {
        private ImageView d;
        private View e;
        private ImageView f;
        private TextView g;

        b(View view) {
            super(view);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
            this.e = view.findViewById(R.id.pdd_res_0x7f091ce2);
            this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f091463);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        }

        public void b(final FavoriteMallInfo.Goods goods, int i) {
            if (goods == null) {
                return;
            }
            String hdUrl = goods.getHdUrl();
            String waterMarkUrl = goods.getWaterMarkUrl();
            if (hdUrl != null) {
                GlideUtils.Builder imageCDNParams = GlideUtils.with(this.itemView.getContext()).load(hdUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN);
                if (!TextUtils.isEmpty(waterMarkUrl)) {
                    imageCDNParams = imageCDNParams.watermark(waterMarkUrl).wmSize(400);
                }
                imageCDNParams.into(this.d);
            }
            FavoriteMallInfo.c goodsUnifiedTag = goods.getGoodsUnifiedTag();
            ImageView imageView = this.f;
            if (imageView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
                if (goodsUnifiedTag != null) {
                    String e = goodsUnifiedTag.e();
                    if (!TextUtils.isEmpty(e)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(this.f, 0);
                        GlideUtils.with(this.itemView.getContext()).load(e).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.f);
                    }
                }
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setVisibility(8);
                String subTitle = goods.getSubTitle();
                if (!TextUtils.isEmpty(subTitle)) {
                    this.g.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, subTitle);
                }
            }
            this.e.setOnClickListener(new View.OnClickListener(this, goods) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.p

                /* renamed from: a  reason: collision with root package name */
                private final n.b f7317a;
                private final FavoriteMallInfo.Goods b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7317a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7317a = this;
                    this.b = goods;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(FavoriteMallInfo.Goods goods, View view) {
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), goods.getGoodsUrl(), n.this.e());
        }
    }

    public Map<String, String> e() {
        Integer num;
        HashMap hashMap = new HashMap();
        if (this.f != null && com.xunmeng.pinduoduo.util.x.a(this.h)) {
            EventTrackSafetyUtils.Builder appendSafely = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.h).pageElSn(1364831).appendSafely("is_unread", (Object) Integer.valueOf(this.f.getUnreadValue()));
            FavoriteMallInfo.Goods goods = this.c;
            if (goods != null) {
                num = Integer.valueOf(goods.getStatus());
            } else {
                num = null;
            }
            Map<String, String> track = appendSafely.appendSafely("live_status", (Object) num).appendSafely("publisher_id", this.f.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.f.getPublisherType())).appendSafely("mall_type", this.f.getMallShowType()).appendSafely("feeds_type", this.f.getFeedsType()).click().track();
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(track, this.f);
            return track;
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (this.f != null && (getItemViewType(b2) == 1 || getItemViewType(b2) == 0)) {
                    arrayList.add(new c(this.c));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.d.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.d.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof b) {
            ((b) viewHolder).b(this.c, i);
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).b(this.c, i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int displayWidth = ScreenUtil.getDisplayWidth(this.h);
        if (i == 1) {
            View inflate = this.g.inflate(R.layout.pdd_res_0x7f0c021e, viewGroup, false);
            int dip2px = ScreenUtil.dip2px(180.0f);
            inflate.getLayoutParams().height = dip2px;
            inflate.getLayoutParams().width = dip2px;
            return new b(inflate);
        }
        View inflate2 = this.g.inflate(R.layout.pdd_res_0x7f0c021d, viewGroup, false);
        inflate2.setLayoutParams((ViewGroup.MarginLayoutParams) inflate2.getLayoutParams());
        inflate2.getLayoutParams().width = displayWidth - ScreenUtil.dip2px(68.0f);
        return new a(inflate2);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Trackable trackable;
        Integer num;
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext() && (trackable = (Trackable) V.next()) != null && this.f != null) {
            if (trackable instanceof c) {
                EventTrackSafetyUtils.Builder pageElSn = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.h).pageElSn(1364831);
                FavoriteMallInfo.Goods goods = this.c;
                if (goods != null) {
                    num = Integer.valueOf(goods.getStatus());
                } else {
                    num = null;
                }
                pageElSn.appendSafely("live_status", (Object) num).appendSafely("is_unread", (Object) Integer.valueOf(this.f.getUnreadValue())).appendSafely("publisher_id", this.f.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.f.getPublisherType())).appendSafely("mall_type", this.f.getMallShowType()).appendSafely("feeds_type", this.f.getFeedsType()).impr().track();
            }
        }
    }

    public n(Context context) {
        ItemFlex itemFlex = new ItemFlex();
        this.d = itemFlex;
        itemFlex.add(1, new ICondition() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.n.2
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (n.this.c != null && n.this.c.getStatus() == 1) {
                    return true;
                }
                return false;
            }
        }).add(0, new ICondition() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.n.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (n.this.c != null && n.this.c.getStatus() == 0) {
                    return true;
                }
                return false;
            }
        }).build();
        this.h = context;
        this.g = LayoutInflater.from(context);
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.adapter.a
    public void b(List<FavoriteMallInfo.Goods> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.c = (FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        } else {
            this.c = null;
        }
        notifyDataSetChanged();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class c extends Trackable<FavoriteMallInfo.Goods> {
        public c(FavoriteMallInfo.Goods goods) {
            super(goods);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.adapter.a
    public void a(FavoriteMallInfo favoriteMallInfo) {
        this.f = favoriteMallInfo;
    }
}
