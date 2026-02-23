package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.am;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class am extends com.xunmeng.pinduoduo.app_favorite_mall.adapter.a implements ITrack {
    public FavoriteMallInfo d;
    public Context e;
    private LayoutInflater g;
    public List<FavoriteMallInfo.Goods> c = new ArrayList();
    private boolean h = false;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends MetricAffectingSpan {

        /* renamed from: a  reason: collision with root package name */
        private int f7300a;

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            int i = this.f7300a;
            if (i != -1) {
                textPaint.setTextSize(i);
            }
            textPaint.baselineShift += (int) ((textPaint.ascent() * 7.0f) / 192.0f);
        }

        public a(int i) {
            this.f7300a = -1;
            this.f7300a = ScreenUtil.dip2px(i);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            updateDrawState(textPaint);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    class b extends RecyclerView.ViewHolder {
        private ImageView d;
        private TextView e;
        private TextView f;
        private View g;
        private TextView h;

        b(View view) {
            super(view);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0919e9);
            this.f = (TextView) view.findViewById(R.id.tv_tag);
            this.g = view.findViewById(R.id.pdd_res_0x7f091cdb);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091842);
        }

        private boolean i(FavoriteMallInfo.c cVar) {
            if (cVar != null && !TextUtils.isEmpty(cVar.c())) {
                return true;
            }
            return false;
        }

        public void b(FavoriteMallInfo.Goods goods, String str, String str2, int i) {
            if (goods == null) {
                return;
            }
            String thumbUrl = goods.getThumbUrl();
            String waterMarkUrl = goods.getWaterMarkUrl();
            if (thumbUrl != null) {
                GlideUtils.Builder build = GlideUtils.with(this.itemView.getContext()).load(thumbUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).build();
                if (!TextUtils.isEmpty(waterMarkUrl)) {
                    build = build.watermark(waterMarkUrl).wmSize(400);
                }
                build.into(this.d);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, str);
            FavoriteMallInfo.c goodsUnifiedTag = goods.getGoodsUnifiedTag();
            if (i(goodsUnifiedTag)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, goodsUnifiedTag.c());
                this.f.setTextSize(1, 11.0f);
                if (am.this.f(this.f, goodsUnifiedTag) >= 8.0f) {
                    this.f.setVisibility(0);
                } else {
                    this.f.setVisibility(8);
                }
            } else {
                this.f.setVisibility(8);
            }
            if (am.this.d != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, str2);
            }
            this.g.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.an

                /* renamed from: a  reason: collision with root package name */
                private final am.b f7305a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7305a.c(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7305a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(View view) {
            if (!com.xunmeng.pinduoduo.util.aa.a() && am.this.d != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(am.this.d.getViewElementType(), "19")) {
                    com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), am.this.d.getMallAddNLink(), com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(2182809).appendSafely("is_unread", (Object) Integer.valueOf(am.this.d.getUnreadValue())).appendSafely("feeds_id", am.this.d.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(am.this.d.getFollowStatusInt())).appendSafely("p_rec", (Object) am.this.d.getPRec()).appendSafely("more_count", am.this.d.getNewGoodsStatDesc()).appendSafely("feeds_idx", (Object) Integer.valueOf(am.this.d.getFeedsIdx())).click().track());
                    return;
                }
                if (!TextUtils.equals(am.this.d.getFeedsType(), "1")) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("mall_id", am.this.d.getPublisherId());
                        jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 3);
                        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i("/api/light/mall/fav/integration/report", null)).params(jSONObject.toString()).callback(new CMTCallback<JsonElement>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.am.b.1
                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                            /* renamed from: b */
                            public void onResponseSuccess(int i, JsonElement jsonElement) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000724O", "0");
                            }

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                            public void onFailure(Exception exc) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000725k", "0");
                            }

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                            public void onResponseError(int i, HttpError httpError) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000725j", "0");
                            }
                        }).build().execute();
                    } catch (JSONException e) {
                        Logger.e("NineImageAdapter", e);
                    }
                }
                Map<String, String> track = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(96064).appendSafely("is_unread", (Object) Integer.valueOf(am.this.d.getUnreadValue())).appendSafely("publisher_id", am.this.d.getPublisherId()).appendSafely("feeds_id", am.this.d.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(am.this.d.getFollowStatusInt())).appendSafely("p_rec", (Object) am.this.d.getPRec()).appendSafely("publisher_type", (Object) Integer.valueOf(am.this.d.getPublisherType())).appendSafely("mall_type", am.this.d.getMallShowType()).appendSafely("more_count", am.this.d.getNewGoodsStatDesc()).appendSafely("feeds_idx", (Object) Integer.valueOf(am.this.d.getFeedsIdx())).click().track();
                com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(track, am.this.d);
                com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), am.this.d.getMallAddNLink(), track);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    class c extends RecyclerView.ViewHolder {
        private ImageView e;
        private TextView f;
        private TextView g;
        private View h;

        c(View view) {
            super(view);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
            this.g = (TextView) view.findViewById(R.id.tv_tag);
            this.h = view.findViewById(R.id.pdd_res_0x7f091ce2);
        }

        private boolean i(FavoriteMallInfo.c cVar) {
            if (cVar != null && !TextUtils.isEmpty(cVar.c())) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0105  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x016a  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0198  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x01da  */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r6v7 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void b(android.widget.TextView r23, com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo.Goods r24) {
            /*
                Method dump skipped, instructions count: 554
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_favorite_mall.adapter.am.c.b(android.widget.TextView, com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo$Goods):void");
        }

        public void c(final FavoriteMallInfo.Goods goods, final int i) {
            if (goods == null) {
                return;
            }
            String hdUrl = goods.getHdUrl();
            String waterMarkUrl = goods.getWaterMarkUrl();
            if (hdUrl != null) {
                GlideUtils.Builder build = GlideUtils.with(this.itemView.getContext()).load(hdUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).build();
                if (!TextUtils.isEmpty(waterMarkUrl)) {
                    build = build.watermark(waterMarkUrl).wmSize(400);
                }
                build.into(this.e);
            }
            FavoriteMallInfo.c goodsUnifiedTag = goods.getGoodsUnifiedTag();
            if (i(goodsUnifiedTag)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, goodsUnifiedTag.c());
                this.g.setTextSize(1, 11.0f);
                if (am.this.f(this.g, goodsUnifiedTag) >= 8.0f) {
                    this.g.setVisibility(0);
                } else {
                    this.g.setVisibility(8);
                }
            } else {
                this.g.setVisibility(8);
            }
            if (goods.getPriceSection() != null) {
                b(this.f, goods);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, com.pushsdk.a.d);
            }
            this.h.setOnClickListener(new View.OnClickListener(this, i, goods) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ao

                /* renamed from: a  reason: collision with root package name */
                private final am.c f7306a;
                private final int b;
                private final FavoriteMallInfo.Goods c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7306a.d(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7306a = this;
                    this.b = i;
                    this.c = goods;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(int i, FavoriteMallInfo.Goods goods, View view) {
            int i2;
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            Map<String, String> map = null;
            if (am.this.d != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("19", am.this.d.getViewElementType())) {
                    map = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).idx(i).pageElSn(2177984).appendSafely("is_unread", (Object) Integer.valueOf(am.this.d.getUnreadValue())).appendSafely("feeds_id", am.this.d.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(am.this.d.getFollowStatusInt())).appendSafely("p_rec", (Object) am.this.d.getPRec()).append("goods_id", goods.getGoodsId()).appendSafely("feeds_idx", (Object) Integer.valueOf(am.this.d.getFeedsIdx())).click().track();
                } else if (!TextUtils.isEmpty(am.this.d.getPublisherId())) {
                    FavoriteMallInfo.c goodsUnifiedTag = goods.getGoodsUnifiedTag();
                    EventTrackSafetyUtils.Builder append = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(96065).idx(i).appendSafely("is_unread", (Object) Integer.valueOf(am.this.d.getUnreadValue())).appendSafely("publisher_id", am.this.d.getPublisherId()).appendSafely("feeds_id", am.this.d.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(am.this.d.getFollowStatusInt())).appendSafely("p_rec", (Object) am.this.d.getPRec()).appendSafely("feeds_type", am.this.d.getFeedsType()).appendSafely("publisher_type", (Object) Integer.valueOf(am.this.d.getPublisherType())).appendSafely("mall_type", am.this.d.getMallShowType()).appendSafely("feeds_idx", (Object) Integer.valueOf(am.this.d.getFeedsIdx())).append("goods_id", goods.getGoodsId());
                    if (goodsUnifiedTag != null) {
                        i2 = goodsUnifiedTag.a();
                    } else {
                        i2 = 0;
                    }
                    map = append.appendSafely("tag_type", (Object) Integer.valueOf(i2)).click().track();
                }
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(map, am.this.d);
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), goods.getGoodsUrl(), map);
        }
    }

    public float f(TextView textView, FavoriteMallInfo.c cVar) {
        int dip2px;
        float f = 11.0f;
        textView.setTextSize(1, 11.0f);
        TextPaint paint = textView.getPaint();
        float measureText = paint.measureText(cVar.c());
        int displayWidth = ScreenUtil.getDisplayWidth(this.e);
        textView.getLayoutParams().width = -2;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > 4) {
            dip2px = (displayWidth - ScreenUtil.dip2px(76.0f)) / 3;
        } else {
            dip2px = (displayWidth - ScreenUtil.dip2px(104.0f)) / 2;
        }
        while (true) {
            float f2 = (2.0f * f) / 3.0f;
            float f3 = dip2px;
            if (ScreenUtil.dip2px(f2) + measureText <= f3 || f < 8.0f) {
                break;
            }
            f = (f * f3) / (measureText + ScreenUtil.dip2px(f2));
            textView.setTextSize(1, f);
            measureText = paint.measureText(cVar.c());
            textView.setWidth(dip2px);
        }
        textView.setTextSize(1, f);
        return f;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class d extends MetricAffectingSpan {

        /* renamed from: a  reason: collision with root package name */
        private int f7304a;

        public d(int i) {
            this.f7304a = -1;
            this.f7304a = ScreenUtil.dip2px(i);
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            float ascent = textPaint.ascent();
            int i = this.f7304a;
            if (i != -1) {
                textPaint.setTextSize(i);
            }
            textPaint.baselineShift = (int) (ascent - textPaint.ascent());
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            updateDrawState(textPaint);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.adapter.a
    public void b(List<FavoriteMallInfo.Goods> list) {
        this.c.clear();
        if (list != null) {
            this.c.addAll(list);
        }
        boolean z = true;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) != 1) {
            z = false;
        }
        this.h = z;
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                FavoriteMallInfo favoriteMallInfo = this.d;
                if (favoriteMallInfo != null) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("19", favoriteMallInfo.getViewElementType())) {
                        if (getItemViewType(b2) == 1) {
                            arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.l((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, b2), true, com.pushsdk.a.d, b2));
                        } else {
                            arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.l((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, b2), false, b2 + com.pushsdk.a.d, b2));
                        }
                    } else if (getItemViewType(b2) == 1) {
                        arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.n((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, b2), b2, true));
                    } else {
                        arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.n((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, b2), b2, false));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = 4;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > 4) {
            i = 9;
        }
        return Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(this.c), i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (!TextUtils.isEmpty(this.d.getNewGoodsStatDesc()) && i == getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof b) {
            ((b) viewHolder).b((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i), this.d.getNewGoodsStatDesc(), this.d.getNewGoodsSubDesc(), i);
        } else if (viewHolder instanceof c) {
            ((c) viewHolder).c((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i), i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate;
        int dip2px;
        View inflate2;
        int dip2px2;
        int displayWidth = ScreenUtil.getDisplayWidth(this.e);
        if (i == 1) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > 4) {
                inflate2 = this.g.inflate(R.layout.pdd_res_0x7f0c022e, viewGroup, false);
                dip2px2 = (displayWidth - ScreenUtil.dip2px(64.0f)) / 3;
            } else {
                inflate2 = this.g.inflate(R.layout.pdd_res_0x7f0c0214, viewGroup, false);
                dip2px2 = (displayWidth - ScreenUtil.dip2px(88.0f)) / 2;
            }
            inflate2.getLayoutParams().height = dip2px2;
            inflate2.getLayoutParams().width = dip2px2;
            return new b(inflate2);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > 4) {
            inflate = this.g.inflate(R.layout.pdd_res_0x7f0c022d, viewGroup, false);
            dip2px = (displayWidth - ScreenUtil.dip2px(64.0f)) / 3;
        } else {
            inflate = this.g.inflate(R.layout.pdd_res_0x7f0c0213, viewGroup, false);
            dip2px = (displayWidth - ScreenUtil.dip2px(88.0f)) / 2;
        }
        inflate.getLayoutParams().height = dip2px;
        inflate.getLayoutParams().width = dip2px;
        return new c(inflate);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        FavoriteMallInfo favoriteMallInfo;
        int i;
        Iterator it;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable != null) {
                if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.l) {
                    com.xunmeng.pinduoduo.app_favorite_mall.track.l lVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.l) trackable;
                    int i10 = -1;
                    if (lVar.f7458a) {
                        EventTrackSafetyUtils.Builder appendSafely = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.e).pageElSn(2182809).idx(lVar.b).appendSafely("is_unread", (Object) Integer.valueOf(this.d.getUnreadValue()));
                        FavoriteMallInfo favoriteMallInfo2 = this.d;
                        if (favoriteMallInfo2 != null) {
                            i6 = favoriteMallInfo2.getFeedsId();
                        } else {
                            i6 = -1;
                        }
                        EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("feeds_id", i6);
                        FavoriteMallInfo favoriteMallInfo3 = this.d;
                        if (favoriteMallInfo3 != null) {
                            i7 = favoriteMallInfo3.getFollowStatusInt();
                        } else {
                            i7 = -1;
                        }
                        EventTrackSafetyUtils.Builder appendSafely3 = appendSafely2.appendSafely("follow_status", (Object) Integer.valueOf(i7));
                        FavoriteMallInfo favoriteMallInfo4 = this.d;
                        if (favoriteMallInfo4 != null) {
                            i8 = favoriteMallInfo4.getPRec();
                        } else {
                            i8 = -1;
                        }
                        EventTrackSafetyUtils.Builder appendSafely4 = appendSafely3.appendSafely("p_rec", i8);
                        FavoriteMallInfo favoriteMallInfo5 = this.d;
                        if (favoriteMallInfo5 != null) {
                            i9 = favoriteMallInfo5.getNewGoodsStatDesc();
                        } else {
                            i9 = -1;
                        }
                        EventTrackSafetyUtils.Builder appendSafely5 = appendSafely4.appendSafely("more_count", i9);
                        FavoriteMallInfo favoriteMallInfo6 = this.d;
                        if (favoriteMallInfo6 != null) {
                            i10 = favoriteMallInfo6.getFeedsIdx();
                        }
                        appendSafely5.appendSafely("feeds_idx", (Object) Integer.valueOf(i10)).impr().track();
                    } else if (lVar.t != 0) {
                        EventTrackSafetyUtils.Builder appendSafely6 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.e).pageElSn(2177984).idx(lVar.b).appendSafely("is_unread", (Object) Integer.valueOf(this.d.getUnreadValue()));
                        FavoriteMallInfo favoriteMallInfo7 = this.d;
                        if (favoriteMallInfo7 != null) {
                            i2 = favoriteMallInfo7.getFeedsIdx();
                        } else {
                            i2 = -1;
                        }
                        EventTrackSafetyUtils.Builder appendSafely7 = appendSafely6.appendSafely("feeds_idx", (Object) Integer.valueOf(i2));
                        FavoriteMallInfo favoriteMallInfo8 = this.d;
                        if (favoriteMallInfo8 != null) {
                            i3 = favoriteMallInfo8.getFollowStatusInt();
                        } else {
                            i3 = -1;
                        }
                        EventTrackSafetyUtils.Builder appendSafely8 = appendSafely7.appendSafely("follow_status", (Object) Integer.valueOf(i3));
                        FavoriteMallInfo favoriteMallInfo9 = this.d;
                        if (favoriteMallInfo9 != null) {
                            i4 = favoriteMallInfo9.getFeedsId();
                        } else {
                            i4 = -1;
                        }
                        EventTrackSafetyUtils.Builder appendSafely9 = appendSafely8.appendSafely("feeds_id", i4);
                        FavoriteMallInfo favoriteMallInfo10 = this.d;
                        if (favoriteMallInfo10 != null) {
                            i5 = favoriteMallInfo10.getPRec();
                        } else {
                            i5 = -1;
                        }
                        appendSafely9.appendSafely("p_rec", i5).append("goods_id", ((FavoriteMallInfo.Goods) lVar.t).getGoodsId()).impr().track();
                    }
                } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.n) {
                    com.xunmeng.pinduoduo.app_favorite_mall.track.n nVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.n) trackable;
                    if (!TextUtils.isEmpty(((FavoriteMallInfo.Goods) nVar.t).getGoodsId()) && (favoriteMallInfo = this.d) != null && !TextUtils.isEmpty(favoriteMallInfo.getPublisherId())) {
                        if (nVar.b) {
                            com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.e).pageElSn(96064).appendSafely("is_unread", (Object) Integer.valueOf(this.d.getUnreadValue())).appendSafely("publisher_id", this.d.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.d.getPublisherType())).appendSafely("mall_type", this.d.getMallShowType()).appendSafely("feeds_type", this.d.getFeedsType()).appendSafely("feeds_id", this.d.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.d.getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(this.d.getFeedsIdx())).appendSafely("follow_status", (Object) Integer.valueOf(this.d.getFollowStatusInt())).appendSafely("p_rec", (Object) this.d.getPRec()).appendSafely("more_count", this.d.getNewGoodsStatDesc()).append("idx", String.valueOf(nVar.f7460a)).impr().track();
                        } else {
                            FavoriteMallInfo.c goodsUnifiedTag = ((FavoriteMallInfo.Goods) nVar.t).getGoodsUnifiedTag();
                            if (goodsUnifiedTag != null) {
                                i = goodsUnifiedTag.a();
                            } else {
                                i = 0;
                            }
                            it = V;
                            com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.e).pageElSn(96065).appendSafely("is_unread", (Object) Integer.valueOf(this.d.getUnreadValue())).appendSafely("publisher_id", this.d.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.d.getPublisherType())).appendSafely("mall_type", this.d.getMallShowType()).appendSafely("feeds_type", this.d.getFeedsType()).appendSafely("feeds_id", this.d.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.d.getFollowStatusInt())).appendSafely("p_rec", (Object) this.d.getPRec()).append("idx", String.valueOf(nVar.f7460a)).append("goods_id", ((FavoriteMallInfo.Goods) nVar.t).getGoodsId()).appendSafely("tag_type", (Object) Integer.valueOf(i)).appendSafely("feeds_idx", (Object) Integer.valueOf(this.d.getFeedsIdx())).impr().track();
                            V = it;
                        }
                    }
                }
                it = V;
                V = it;
            }
        }
    }

    public am(Context context) {
        this.e = context;
        this.g = LayoutInflater.from(context);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.am.1
                @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(am.this.c) > 4) {
                        return 2;
                    }
                    return 3;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.adapter.a
    public void a(FavoriteMallInfo favoriteMallInfo) {
        this.d = favoriteMallInfo;
    }
}
