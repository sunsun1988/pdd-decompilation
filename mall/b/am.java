package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.mall.entity.MallComRelatedGood;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.entity.a;
import com.xunmeng.pinduoduo.mall.entity.as;
import com.xunmeng.pinduoduo.mall.entity.e;
import com.xunmeng.pinduoduo.mall.holder.br;
import com.xunmeng.pinduoduo.mall.holder.cb;
import com.xunmeng.pinduoduo.mall.holder.cl;
import com.xunmeng.pinduoduo.mall.holder.cs;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class am extends BaseLoadingListAdapter implements com.xunmeng.pinduoduo.mall.a.g, a, ITrack {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private ICommentTrack F;
    private Context G;
    private LayoutInflater H;
    private com.xunmeng.pinduoduo.mall.a.a I;
    private com.xunmeng.pinduoduo.mall.entity.e M;
    private ItemFlex N;
    private int P;
    private RecyclerView Q;
    private WeakReference<PDDFragment> R;
    private com.xunmeng.pinduoduo.mall.holder.bm S;
    private String T;
    private String z;
    private static final int y = ScreenUtil.dip2px(1.0f);
    public static final int g = ScreenUtil.dip2px(8.0f);
    private final List<MallCommentInfoEntity.LabelsEntity> J = new ArrayList();
    private final List<MallCommentInfoEntity.CommentEntity> K = new ArrayList();
    private final List<MallCommentInfoEntity.CommentRelatedInfo> L = new ArrayList();
    private int O = -1;
    private final boolean U = com.xunmeng.pinduoduo.mall.c.s.bI();

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        return EmptyHolder.create(viewGroup, R.layout.pdd_res_0x7f0c00ad);
                    }
                    return new com.xunmeng.pinduoduo.mall.holder.bm(this.H.inflate(R.layout.pdd_res_0x7f0c02e0, viewGroup, false), this.G, this.R);
                }
                return new br(this.H.inflate(R.layout.pdd_res_0x7f0c02ee, viewGroup, false), this.G, this.I);
            } else if (this.P == 2 && com.xunmeng.pinduoduo.mall.c.s.ai()) {
                return new cs(new as.a().a(this.H.inflate(R.layout.pdd_res_0x7f0c02f4, viewGroup, false)).b(this.G).c(this.I).d(this).e());
            } else {
                return new cb(new a.C0723a().a(this.H.inflate(R.layout.pdd_res_0x7f0c02ea, viewGroup, false)).b(this.G).c(this.A).d(this.B).e(this.C).f(this).g(this.D).h(this.I).j(this.Q).k(this.R.get()).i(this.F).l());
            }
        }
        return cl.g(viewGroup, this.J, this.z, this.I, this.F);
    }

    private void V() {
        ItemFlex itemFlex = new ItemFlex();
        this.N = itemFlex;
        itemFlex.add(9999).add(1, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.mall.b.an
            private final am b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.x();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(3, this.L).add(2, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.mall.b.ao
            private final am b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.w();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(9998).build();
    }

    private void Y(br brVar) {
        MallCommentInfoEntity.CommentRelatedInfo commentRelatedInfo;
        if (!this.L.isEmpty() && (commentRelatedInfo = (MallCommentInfoEntity.CommentRelatedInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, 0)) != null) {
            brVar.a(this.z, commentRelatedInfo, new br.a(this) { // from class: com.xunmeng.pinduoduo.mall.b.ap
                private final am b;

                @Override // com.xunmeng.pinduoduo.mall.holder.br.a
                public void a(String str) {
                    this.b.v(str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    private void Z(com.xunmeng.pinduoduo.mall.holder.bm bmVar) {
        com.xunmeng.pinduoduo.mall.entity.e eVar = this.M;
        if (eVar != null) {
            this.S = bmVar;
            bmVar.a(eVar, this.B);
        }
    }

    private int ab(int i) {
        return i - this.N.getPositionStart(2);
    }

    private Map<String, String> ac(MallCommentInfoEntity.CommentEntity commentEntity) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exps", com.xunmeng.pinduoduo.mall.c.a.a(commentEntity));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", com.xunmeng.pinduoduo.mall.c.a.b(commentEntity));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag_id", this.z);
        return hashMap;
    }

    private void ad(MallCommentInfoEntity.CommentEntity commentEntity, Comment.VideoEntity videoEntity, boolean z) {
        String extraParams;
        int i;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.G).pageElSn(4147662);
        ICommentTrack iCommentTrack = this.F;
        if (iCommentTrack == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        EventTrackSafetyUtils.Builder append = pageElSn.append("exps", extraParams).append("review_video_url", videoEntity.getUrl()).append("review_id", commentEntity.getReviewId()).append("pgc_id", commentEntity.getPgcId());
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        append.append("review_type", i).impr().track();
    }

    private void ag(MallCommentInfoEntity.CommentEntity commentEntity) {
        NewEventTrackerUtils.with(this.G).pageElSn(1204987).append(ac(commentEntity)).impr().track();
    }

    private void aj(final MallCommentInfoEntity.CommentEntity commentEntity, final PhotoBrowserConfig photoBrowserConfig, final int i) {
        final ForwardProps forwardProps = new ForwardProps("mall_comment_browse.html");
        final JSONObject jSONObject = new JSONObject();
        forwardProps.setType("pdd_mall_comment_browse");
        com.xunmeng.pinduoduo.mall.comment.u.d(ak());
        com.xunmeng.pinduoduo.mall.bg.a().d("mall_goComBrowserPage", new Runnable(this, jSONObject, commentEntity, i, forwardProps, photoBrowserConfig) { // from class: com.xunmeng.pinduoduo.mall.b.aq

            /* renamed from: a  reason: collision with root package name */
            private final am f17377a;
            private final JSONObject b;
            private final MallCommentInfoEntity.CommentEntity c;
            private final int d;
            private final ForwardProps e;
            private final PhotoBrowserConfig f;

            @Override // java.lang.Runnable
            public void run() {
                this.f17377a.t(this.b, this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17377a = this;
                this.b = jSONObject;
                this.c = commentEntity;
                this.d = i;
                this.e = forwardProps;
                this.f = photoBrowserConfig;
            }
        });
    }

    private List<MallCommentInfoEntity.CommentEntity> ak() {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.K);
        while (V.hasNext()) {
            MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) V.next();
            if (commentEntity != null && !com.xunmeng.pinduoduo.mall.c.ad.b(commentEntity, false).isEmpty()) {
                arrayList.add(commentEntity);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.mall.a.g
    public void b(String str) {
        com.xunmeng.pinduoduo.mall.c.d.e(this.G, str, this.D);
    }

    @Override // com.xunmeng.pinduoduo.mall.b.a
    public void e(MallCommentInfoEntity.CommentEntity commentEntity, int i) {
        com.xunmeng.pinduoduo.mall.a.a aVar = this.I;
        if (aVar != null) {
            aVar.b(commentEntity, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int i;
        MallCommentInfoEntity.CommentEntity commentEntity;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int ab = ab(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next()));
            com.xunmeng.pinduoduo.mall.entity.e eVar = this.M;
            if (eVar != null && this.O == ab) {
                arrayList.add(new com.xunmeng.pinduoduo.mall.r.b(eVar));
            } else {
                if (eVar != null && ab > this.O) {
                    i = ab - 1;
                } else {
                    i = ab;
                }
                if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.K) && (commentEntity = (MallCommentInfoEntity.CommentEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.K, i)) != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.mall.r.c(commentEntity, ab, i));
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.N.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int itemViewType = this.N.getItemViewType(i);
        int ab = ab(i);
        if (this.M != null && ab == this.O) {
            return 5;
        }
        return itemViewType;
    }

    public void i(List<MallCommentInfoEntity.LabelsEntity> list) {
        this.J.clear();
        this.J.addAll(list);
        notifyDataSetChanged();
    }

    public void m(com.xunmeng.pinduoduo.mall.entity.e eVar) {
        if (eVar != null) {
            this.M = eVar;
            this.O = eVar.d();
            V();
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.am.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int itemViewType = am.this.getItemViewType(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition());
                if (itemViewType != 2 && itemViewType != 5) {
                    if (itemViewType == 3) {
                        rect.set(0, ScreenUtil.dip2px(0.5f), 0, 0);
                        return;
                    } else {
                        rect.set(0, 0, 0, 0);
                        return;
                    }
                }
                rect.set(0, am.g, 0, 0);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof cl) {
            ((cl) viewHolder).f();
        } else if (viewHolder instanceof cb) {
            W(viewHolder, i);
        } else if (viewHolder instanceof cs) {
            X(viewHolder, i);
        } else if (viewHolder instanceof br) {
            Y((br) viewHolder);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.bm) {
            Z((com.xunmeng.pinduoduo.mall.holder.bm) viewHolder);
        }
    }

    public void p() {
        this.K.clear();
        this.L.clear();
        this.M = null;
        this.O = -1;
        V();
        notifyDataSetChanged();
    }

    public HashSet<String> r() {
        List<MallComRelatedGood> goods;
        MallCommentInfoEntity.GoodsEntity goodsInfo;
        HashSet<String> hashSet = new HashSet<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.K);
        while (V.hasNext()) {
            MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) V.next();
            if (commentEntity != null && (goodsInfo = commentEntity.getGoodsInfo()) != null) {
                hashSet.add(goodsInfo.getGoodsId());
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.L);
        while (V2.hasNext()) {
            MallCommentInfoEntity.CommentRelatedInfo commentRelatedInfo = (MallCommentInfoEntity.CommentRelatedInfo) V2.next();
            if (commentRelatedInfo != null && (goods = commentRelatedInfo.getGoods()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(goods) > 0) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(goods);
                while (V3.hasNext()) {
                    MallComRelatedGood mallComRelatedGood = (MallComRelatedGood) V3.next();
                    if (mallComRelatedGood != null) {
                        hashSet.add(mallComRelatedGood.getGoodsId());
                    }
                }
            }
        }
        com.xunmeng.pinduoduo.mall.holder.bm bmVar = this.S;
        if (bmVar != null) {
            hashSet.addAll(bmVar.b());
        }
        return hashSet;
    }

    public void s(Map<String, PriceInfo> map) {
        int i;
        MallCommentInfoEntity.GoodsEntity goodsInfo;
        PriceInfo priceInfo;
        com.xunmeng.pinduoduo.mall.holder.bm bmVar;
        List<MallComRelatedGood> goods;
        PriceInfo priceInfo2;
        int positionStart = this.N.getPositionStart(3);
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.L) + positionStart;
        for (int i2 = positionStart; i2 < u; i2++) {
            MallCommentInfoEntity.CommentRelatedInfo commentRelatedInfo = (MallCommentInfoEntity.CommentRelatedInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, i2 - positionStart);
            if (commentRelatedInfo != null && (goods = commentRelatedInfo.getGoods()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(goods) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(goods);
                while (V.hasNext()) {
                    MallComRelatedGood mallComRelatedGood = (MallComRelatedGood) V.next();
                    if (mallComRelatedGood != null && map.containsKey(mallComRelatedGood.getGoodsId()) && (priceInfo2 = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, mallComRelatedGood.getGoodsId())) != null) {
                        mallComRelatedGood.priceType = priceInfo2.getPriceType();
                        mallComRelatedGood.setPrice(priceInfo2.getPriceInfo());
                        notifyItemChanged(i2);
                    }
                }
            }
        }
        int positionStart2 = this.N.getPositionStart(2);
        int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.K) + positionStart2;
        if (this.M != null) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = u2 + i;
        while (positionStart2 < i3) {
            if (this.M != null && positionStart2 == this.O && (bmVar = this.S) != null) {
                bmVar.c(map);
            }
            int ab = ab(positionStart2);
            if (this.M != null && positionStart2 > this.O) {
                ab--;
            }
            MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.K, ab);
            if (commentEntity != null && (goodsInfo = commentEntity.getGoodsInfo()) != null && map.containsKey(goodsInfo.getGoodsId()) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goodsInfo.getGoodsId())) != null) {
                goodsInfo.priceType = priceInfo.getPriceType();
                goodsInfo.setPrice(priceInfo.getPriceInfo());
                notifyItemChanged(positionStart2);
            }
            positionStart2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(JSONObject jSONObject, MallCommentInfoEntity.CommentEntity commentEntity, int i, final ForwardProps forwardProps, final PhotoBrowserConfig photoBrowserConfig) {
        try {
            jSONObject.put("activity_style_", 1);
            jSONObject.put(CommentInfo.CARD_COMMENT, JSONFormatUtils.toJson(commentEntity));
            jSONObject.put("offset", i);
            jSONObject.put("mall_id", this.A);
            jSONObject.put("msn", this.B);
            jSONObject.put("goods_id", this.C);
            jSONObject.put("mall_props", this.D);
            jSONObject.put("mall_comment_type", this.P);
            jSONObject.put("friends_com_cursor", this.E);
            forwardProps.setProps(jSONObject.toString());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.mall.bg.a().c("mall_goComBrowserPage_sub", new Runnable(this, photoBrowserConfig, forwardProps) { // from class: com.xunmeng.pinduoduo.mall.b.ar

            /* renamed from: a  reason: collision with root package name */
            private final am f17378a;
            private final PhotoBrowserConfig b;
            private final ForwardProps c;

            @Override // java.lang.Runnable
            public void run() {
                this.f17378a.u(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17378a = this;
                this.b = photoBrowserConfig;
                this.c = forwardProps;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        int i;
        MallCommentInfoEntity.AppendEntity appendEntity;
        Comment.VideoEntity appendVideo;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.mall.r.c) {
                    if (trackable.t != 0) {
                        com.xunmeng.pinduoduo.mall.r.c cVar = (com.xunmeng.pinduoduo.mall.r.c) trackable;
                        MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) trackable.t;
                        if (this.P == 2) {
                            MallCommentInfoEntity.GoodsEntity goodsInfo = commentEntity.getGoodsInfo();
                            if (goodsInfo != null) {
                                boolean z = !TextUtils.isEmpty(commentEntity.getReviewId());
                                EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this.G);
                                if (z) {
                                    i = 4329598;
                                } else {
                                    i = 4329597;
                                }
                                with.pageElSn(i).append("goods_id", goodsInfo.getGoodsId()).impr().track();
                            }
                        } else {
                            Map<String, String> ac = ac(commentEntity);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(ac, "page_el_sn", "1204072");
                            com.xunmeng.pinduoduo.aop_defensor.l.I(ac, "op", EventStat.Op.IMPR.value());
                            EventTrackSafetyUtils.trackEvent(this.G, (IEvent) null, ac);
                            Comment.VideoEntity commentVideo = commentEntity.getCommentVideo();
                            if (commentVideo != null) {
                                ad(commentEntity, commentVideo, false);
                            }
                            List<MallCommentInfoEntity.AppendEntity> appendList = commentEntity.getAppendList();
                            if (appendList != null && !appendList.isEmpty() && (appendEntity = (MallCommentInfoEntity.AppendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(appendList, 0)) != null && (appendVideo = appendEntity.getAppendVideo()) != null) {
                                ad(commentEntity, appendVideo, true);
                            }
                            NewEventTrackerUtils.with(this.G).pageElSn(1204073).append(ac(commentEntity)).append("idx", cVar.b()).impr().track();
                            ae(commentEntity);
                            af(commentEntity, cVar.f17827a);
                            ag(commentEntity);
                            ah(commentEntity);
                            ai(commentEntity);
                        }
                    }
                } else if ((trackable instanceof com.xunmeng.pinduoduo.mall.r.b) && trackable.t != 0) {
                    NewEventTrackerUtils.with(this.G).pageElSn(4595536).append("idx", this.O).impr().track();
                    List<e.a> b = ((com.xunmeng.pinduoduo.mall.entity.e) trackable.t).b();
                    if (b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(b) > 3) {
                        NewEventTrackerUtils.with(this.G).pageElSn(4253689).impr().track();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(PhotoBrowserConfig photoBrowserConfig, ForwardProps forwardProps) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("photo_browser_config", photoBrowserConfig);
        com.xunmeng.pinduoduo.router.e.b(this.G, forwardProps, null, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int w() {
        int i;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.K);
        if (this.M != null) {
            i = 1;
        } else {
            i = 0;
        }
        return u + i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int x() {
        return !this.J.isEmpty() ? 1 : 0;
    }

    public am(com.xunmeng.pinduoduo.mall.entity.al alVar) {
        this.G = alVar.j();
        this.A = alVar.k();
        this.B = alVar.l();
        this.C = alVar.m();
        this.D = alVar.n();
        this.P = alVar.p();
        this.F = alVar.o();
        this.H = LayoutInflater.from(this.G);
        this.Q = alVar.q();
        this.R = alVar.r();
        setHasMorePage(true);
        V();
    }

    private void W(RecyclerView.ViewHolder viewHolder, int i) {
        int aa = aa(i);
        if (aa >= 0 && aa < com.xunmeng.pinduoduo.aop_defensor.l.u(this.K)) {
            ((cb) viewHolder).n((MallCommentInfoEntity.CommentEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.K, aa), aa, i, this.T);
        }
    }

    private void X(RecyclerView.ViewHolder viewHolder, int i) {
        int aa = aa(i);
        if (aa >= 0 && aa < com.xunmeng.pinduoduo.aop_defensor.l.u(this.K)) {
            ((cs) viewHolder).e((MallCommentInfoEntity.CommentEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.K, aa));
        }
    }

    private int aa(int i) {
        int i2;
        int ab = ab(i);
        if (this.M != null && ab > this.O) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        return ab - i2;
    }

    private void ae(MallCommentInfoEntity.CommentEntity commentEntity) {
        int i;
        if (commentEntity.getAppendNum() > 0) {
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this.G);
            if (!commentEntity.isShowMoreAddComment()) {
                i = 5444168;
            } else {
                i = 5444169;
            }
            with.pageElSn(i).append(ac(commentEntity)).impr().track();
        }
    }

    private void af(MallCommentInfoEntity.CommentEntity commentEntity, int i) {
        int i2;
        String str;
        boolean z;
        MallCommentInfoEntity.GoodsEntity goodsInfo = commentEntity.getGoodsInfo();
        if (goodsInfo == null) {
            return;
        }
        JsonElement jsonElement = commentEntity.getpRec();
        if (goodsInfo.isOnSale()) {
            i2 = 1204074;
        } else if (com.xunmeng.pinduoduo.mall.c.s.aD()) {
            i2 = 8063094;
        } else {
            i2 = 1353344;
        }
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(this.G).pageElSn(i2).append(ac(commentEntity)).append("goods_id", goodsInfo.getGoodsId());
        if (jsonElement != null) {
            str = jsonElement.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.Builder append2 = append.append("p_rec", str);
        if (this.U && goodsInfo.isOnSale()) {
            z = true;
        } else {
            z = false;
        }
        append2.appendIf(z, "idx", String.valueOf(i)).impr().track();
    }

    private void ah(MallCommentInfoEntity.CommentEntity commentEntity) {
        List<Comment.PicturesEntity> commentPictures = commentEntity.getCommentPictures();
        if (commentPictures != null && com.xunmeng.pinduoduo.aop_defensor.l.u(commentPictures) != 0) {
            NewEventTrackerUtils.with(this.G).pageElSn(1204946).append(ac(commentEntity)).impr().track();
        }
    }

    private void ai(MallCommentInfoEntity.CommentEntity commentEntity) {
        if (commentEntity.getTagTip() != null && commentEntity.enableTrackTag) {
            NewEventTrackerUtils.with(this.G).pageElSn(8319429).append(ac(commentEntity)).append("mall_id", this.A).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.a.g
    public void a(MallCommentInfoEntity.CommentEntity commentEntity, List<ViewAttrs> list, int i) {
        aj(commentEntity, PhotoBrowserConfig.newInstance().setEnablePagerLoop(true).setEnableDrag(true).setEnableVideoLoop(false).setEnableVideoAutoPlay(true).setViewAttrsList(list), i);
    }

    public void j(MallCommentInfoEntity.CommentRelatedInfo commentRelatedInfo, MallCommentInfoEntity.CommentResult commentResult) {
        List<MallComRelatedGood> goods = commentRelatedInfo.getGoods();
        if (goods != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(goods); i++) {
                MallComRelatedGood mallComRelatedGood = (MallComRelatedGood) com.xunmeng.pinduoduo.aop_defensor.l.y(goods, i);
                if (mallComRelatedGood != null) {
                    mallComRelatedGood.setExps(commentResult.getExps());
                }
            }
        }
        this.L.clear();
        this.L.add(commentRelatedInfo);
        notifyDataSetChanged();
    }

    public void k(List<MallCommentInfoEntity.CommentEntity> list, String str) {
        boolean z;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 5) {
            z = true;
        } else {
            z = false;
        }
        setHasMorePage(z);
        CollectionUtils.removeDuplicate(this.K, list);
        this.K.addAll(list);
        this.T = str;
        notifyDataSetChanged();
    }

    public void l(List<MallCommentInfoEntity.CommentEntity> list, boolean z) {
        setHasMorePage(z);
        CollectionUtils.removeDuplicate(this.K, list);
        this.K.addAll(list);
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        int i;
        super.onBindLoadingFooter(viewHolder);
        if (this.P == 2) {
            i = R.string.app_mall_detail_com_no_more;
        } else {
            i = R.string.app_mall_comment_no_more;
        }
        this.loadingFooterHolder.setNoMoreViewText(ImString.getString(i));
        if (!getHasMorePage()) {
            EventTrackSafetyUtils.with(viewHolder.itemView.getContext()).pageElSn(1205019).impr().track();
        }
    }

    public void q(com.xunmeng.pinduoduo.mall.entity.b bVar, int i) {
        int aa = aa(i);
        if (aa >= 0 && aa < com.xunmeng.pinduoduo.aop_defensor.l.u(this.K)) {
            MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.K, aa);
            List<MallCommentInfoEntity.AppendEntity> a2 = bVar.a();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(a2) > 0) {
                commentEntity.setShowMoreAddComment(true);
                commentEntity.setAppendEntityList(a2);
                notifyItemChanged(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(String str) {
        RouterService.getInstance().go(this.G, str, null);
    }

    @Override // com.xunmeng.pinduoduo.mall.b.a
    public void f(JSONObject jSONObject) {
        b.a(this, jSONObject);
    }

    public void h(String str) {
        this.E = str;
    }

    public void n(com.xunmeng.pinduoduo.mall.a.a aVar) {
        this.I = aVar;
    }

    public void o(String str) {
        this.z = str;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    @Override // com.xunmeng.pinduoduo.mall.b.a
    public String c() {
        return this.z;
    }

    @Override // com.xunmeng.pinduoduo.mall.b.a
    public List<MallCommentInfoEntity.CommentEntity> d() {
        return this.K;
    }
}
