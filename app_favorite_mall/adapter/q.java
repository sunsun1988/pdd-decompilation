package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.q;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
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
public class q extends RecyclerView.Adapter implements ITrack {
    private static final int c = ScreenUtil.dip2px(52.0f);
    private static final int d = ScreenUtil.dip2px(34.0f);

    /* renamed from: a  reason: collision with root package name */
    public FavoriteMallInfo f7318a;
    private Context f;
    private LayoutInflater g;
    private String i;
    private List<FavoriteMallInfo.MerchantVideoGallery> e = new ArrayList();
    private boolean h = false;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    class a extends RecyclerView.ViewHolder {
        private ImageView d;
        private TextView e;
        private View f;

        a(View view) {
            super(view);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0919e9);
            this.f = view.findViewById(R.id.pdd_res_0x7f091cdb);
        }

        public void b(final FavoriteMallInfo.MerchantVideoGallery merchantVideoGallery, String str) {
            if (merchantVideoGallery == null) {
                return;
            }
            String picUrl = merchantVideoGallery.getPicUrl();
            if (picUrl != null) {
                GlideUtils.with(this.itemView.getContext()).load(picUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).fade().build().into(this.d);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, str);
            this.f.setOnClickListener(new View.OnClickListener(this, merchantVideoGallery) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.r

                /* renamed from: a  reason: collision with root package name */
                private final q.a f7321a;
                private final FavoriteMallInfo.MerchantVideoGallery b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7321a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7321a = this;
                    this.b = merchantVideoGallery;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(FavoriteMallInfo.MerchantVideoGallery merchantVideoGallery, View view) {
            Map<String, String> track;
            if (!com.xunmeng.pinduoduo.util.aa.a() && q.this.f7318a != null) {
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R("2", q.this.f7318a.getPublishSubjectType()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_C, q.this.f7318a.getPublishSubjectType())) {
                    track = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(1810496).appendSafely("is_unread", (Object) Integer.valueOf(q.this.f7318a.getUnreadValue())).appendSafely("publisher_id", q.this.f7318a.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(q.this.f7318a.getPublisherType())).appendSafely("mall_type", q.this.f7318a.getMallShowType()).appendSafely("feeds_type", q.this.f7318a.getFeedsType()).appendSafely("feeds_id", q.this.f7318a.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(q.this.f7318a.getFollowStatusInt())).appendSafely("p_rec", (Object) q.this.f7318a.getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(q.this.f7318a.getFeedsIdx())).click().track();
                } else {
                    track = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(2283078).appendSafely("is_unread", (Object) Integer.valueOf(q.this.f7318a.getUnreadValue())).appendSafely("publisher_id", q.this.f7318a.getPublisherId()).appendSafely("publisher_subject_type", q.this.f7318a.getPublishSubjectType()).appendSafely("view_element_type", q.this.f7318a.getViewElementType()).appendSafely("feeds_type", q.this.f7318a.getFeedsType()).appendSafely("feeds_id", q.this.f7318a.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(q.this.f7318a.getFollowStatusInt())).appendSafely("p_rec", (Object) q.this.f7318a.getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(q.this.f7318a.getFeedsIdx())).append("more_n", 1).click().track();
                }
                com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(track, q.this.f7318a);
                com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), merchantVideoGallery.getLinkUrl(), track);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    class b extends RecyclerView.ViewHolder {
        private ImageView e;
        private View f;

        b(View view) {
            super(view);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b3b);
            this.f = view.findViewById(R.id.pdd_res_0x7f091d09);
        }

        public void b(final FavoriteMallInfo.MerchantVideoGallery merchantVideoGallery, final int i) {
            if (merchantVideoGallery == null) {
                return;
            }
            final String picUrl = merchantVideoGallery.getPicUrl();
            if (picUrl != null) {
                this.e.post(new Runnable(this, picUrl) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.s

                    /* renamed from: a  reason: collision with root package name */
                    private final q.b f7322a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7322a.d(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7322a = this;
                        this.b = picUrl;
                    }
                });
            }
            this.itemView.setOnClickListener(new View.OnClickListener(this, i, merchantVideoGallery) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.t

                /* renamed from: a  reason: collision with root package name */
                private final q.b f7323a;
                private final int b;
                private final FavoriteMallInfo.MerchantVideoGallery c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7323a.c(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7323a = this;
                    this.b = i;
                    this.c = merchantVideoGallery;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(String str) {
            GlideUtils.with(this.itemView.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).fade().build().into(this.e);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(int i, FavoriteMallInfo.MerchantVideoGallery merchantVideoGallery, View view) {
            Map<String, String> map;
            if (com.xunmeng.pinduoduo.util.aa.a() || q.this.f7318a == null) {
                return;
            }
            JSONObject jSONObject = null;
            if (!TextUtils.isEmpty(q.this.f7318a.getPublisherId())) {
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R("2", q.this.f7318a.getPublishSubjectType()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_C, q.this.f7318a.getPublishSubjectType())) {
                    map = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(1810495).appendSafely("is_unread", (Object) Integer.valueOf(q.this.f7318a.getUnreadValue())).appendSafely("publisher_id", q.this.f7318a.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(q.this.f7318a.getPublisherType())).appendSafely("mall_type", q.this.f7318a.getMallShowType()).appendSafely("feeds_type", q.this.f7318a.getFeedsType()).appendSafely("feeds_id", q.this.f7318a.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(q.this.f7318a.getFollowStatusInt())).appendSafely("p_rec", (Object) q.this.f7318a.getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(q.this.f7318a.getFeedsIdx())).append("v_idx", String.valueOf(i)).click().track();
                } else {
                    map = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(2283078).idx(i).appendSafely("is_unread", (Object) Integer.valueOf(q.this.f7318a.getUnreadValue())).appendSafely("publisher_id", q.this.f7318a.getPublisherId()).appendSafely("publisher_subject_type", q.this.f7318a.getPublishSubjectType()).appendSafely("view_element_type", q.this.f7318a.getViewElementType()).appendSafely("feeds_type", q.this.f7318a.getFeedsType()).appendSafely("feeds_id", q.this.f7318a.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(q.this.f7318a.getFollowStatusInt())).appendSafely("p_rec", (Object) q.this.f7318a.getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(q.this.f7318a.getFeedsIdx())).append("more_n", 0).click().track();
                }
            } else {
                map = null;
            }
            if (q.this.f7318a.getFeedsTransmission() != null) {
                try {
                    jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(q.this.f7318a.getFeedsTransmission().toString());
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(map, q.this.f7318a);
            com.xunmeng.pinduoduo.router.e.a(view.getContext(), RouterService.getInstance().getForwardProps(merchantVideoGallery.getLinkUrl(), jSONObject), map);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new a(this.g.inflate(R.layout.pdd_res_0x7f0c022b, viewGroup, false));
        }
        return new b(this.g.inflate(R.layout.pdd_res_0x7f0c022a, viewGroup, false));
    }

    public void b(List<FavoriteMallInfo.MerchantVideoGallery> list, FavoriteMallInfo favoriteMallInfo, String str) {
        this.f7318a = favoriteMallInfo;
        this.e.clear();
        this.e.addAll(list);
        this.i = str;
        boolean z = true;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.e) != 1) {
            z = false;
        }
        this.h = z;
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int i;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R("2", this.f7318a.getPublishSubjectType()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_C, this.f7318a.getPublishSubjectType())) {
                    FavoriteMallInfo.MerchantVideoGallery merchantVideoGallery = (FavoriteMallInfo.MerchantVideoGallery) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, b2);
                    FavoriteMallInfo favoriteMallInfo = this.f7318a;
                    String str = this.i;
                    if (getItemViewType(b2) == 1) {
                        i = 1810496;
                    } else {
                        i = 1810495;
                    }
                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.j(merchantVideoGallery, favoriteMallInfo, str, b2, i));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(this.e), 4);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (!TextUtils.isEmpty(this.f7318a.getGalleryStatDesc()) && i == getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof a) {
            ((a) viewHolder).b((FavoriteMallInfo.MerchantVideoGallery) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i), this.f7318a.getGalleryStatDesc());
        } else if (viewHolder instanceof b) {
            ((b) viewHolder).b((FavoriteMallInfo.MerchantVideoGallery) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i), i);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable != null && (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.j)) {
                ((com.xunmeng.pinduoduo.app_favorite_mall.track.j) trackable).a(this.f);
            }
        }
    }

    public q(Context context) {
        this.f = context;
        this.g = LayoutInflater.from(context);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
