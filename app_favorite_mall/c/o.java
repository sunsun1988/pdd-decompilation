package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.constraint.Group;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.BrandMallView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.RecommendEntranceView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.lang.ref.WeakReference;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o extends RecyclerView.ViewHolder implements View.OnClickListener {
    private TextView c;
    private TextView d;
    private Group e;
    private PDDRecyclerView f;
    private View g;
    private ImageView h;
    private BrandMallView i;
    private View j;
    private View k;
    private RecommendEntranceView l;
    private View m;
    private ImageView n;
    private TextView o;
    private com.xunmeng.pinduoduo.app_favorite_mall.adapter.q p;
    private TextView q;
    private View r;
    private GridLayoutManager s;
    private FavoriteMallInfo t;
    private final WeakReference<com.xunmeng.pinduoduo.app_favorite_mall.adapter.u> u;

    public void a(FavoriteMallInfo favoriteMallInfo, int i, com.xunmeng.pinduoduo.app_favorite_mall.entity.v vVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, boolean z, boolean z2, String str, String str2, int i2, String str3) {
        if (favoriteMallInfo == null) {
            return;
        }
        this.t = favoriteMallInfo;
        boolean a2 = com.xunmeng.pinduoduo.app_favorite_mall.f.x.a(this.k, this.e, this.j, this.g, this.l, aVar, vVar, i2, i, favoriteMallInfo.isEnableShowStatDate(), z);
        int a3 = com.xunmeng.pinduoduo.app_favorite_mall.widget.d.a(aVar, i, a2, i2);
        if (a2 && !TextUtils.isEmpty(str3) && (a3 == 4 || a3 == 3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str3);
        } else if (favoriteMallInfo.isEnableShowStatDate()) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, favoriteMallInfo.getStatDate());
        }
        String pubFeedsTimeDesc = this.t.getPubFeedsTimeDesc();
        com.xunmeng.pinduoduo.app_favorite_mall.f.x.b(this.k, this.e, this.j, this.q, this.r, pubFeedsTimeDesc, aVar, vVar, i2, i, z);
        boolean z3 = false;
        if (favoriteMallInfo.logo != null) {
            GlideUtils.with(this.itemView.getContext()).load(favoriteMallInfo.logo).fade().imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).transform(new com.xunmeng.pinduoduo.glide.c(this.itemView.getContext(), ScreenUtil.dip2px(2.0f))).placeHolder(R.drawable.pdd_res_0x7f07020e).error(R.drawable.pdd_res_0x7f07020e).build().into(this.h);
        }
        com.xunmeng.pinduoduo.app_favorite_mall.widget.a.b(favoriteMallInfo, this.i, true);
        com.xunmeng.pinduoduo.app_favorite_mall.widget.e.a(favoriteMallInfo, this.m, this.n, this.o);
        this.f.setLayoutManager(this.s);
        this.p.b(favoriteMallInfo.getGallery(), favoriteMallInfo, str2);
        if (TextUtils.isEmpty(pubFeedsTimeDesc)) {
            TextView textView = this.c;
            if (z2 && i == 0) {
                z3 = true;
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.b.a(textView, z3, str, this.u.get(), i2);
        }
    }

    private o(View view, com.xunmeng.pinduoduo.app_favorite_mall.adapter.u uVar, RecyclerView recyclerView, PDDFragment pDDFragment) {
        super(view);
        this.u = new WeakReference<>(uVar);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091bae);
        this.j = view.findViewById(R.id.pdd_res_0x7f09167d);
        this.k = view.findViewById(R.id.pdd_res_0x7f091ca2);
        this.d = (TextView) view.findViewById(R.id.tv_date);
        this.e = (Group) view.findViewById(R.id.pdd_res_0x7f090867);
        this.g = view.findViewById(R.id.pdd_res_0x7f091d0f);
        this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b33);
        this.i = (BrandMallView) view.findViewById(R.id.pdd_res_0x7f09197f);
        this.f = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f09056e);
        this.l = (RecommendEntranceView) view.findViewById(R.id.pdd_res_0x7f0916e1);
        this.m = view.findViewById(R.id.pdd_res_0x7f090587);
        this.n = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c7a);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091752);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091cad);
        this.r = view.findViewById(R.id.pdd_res_0x7f091d0e);
        this.p = new com.xunmeng.pinduoduo.app_favorite_mall.adapter.q(view.getContext());
        PDDRecyclerView pDDRecyclerView = this.f;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 2);
        this.s = gridLayoutManager;
        pDDRecyclerView.setLayoutManager(gridLayoutManager);
        this.f.setAdapter(this.p);
        this.f.setFocusableInTouchMode(false);
        this.f.requestFocus();
        view.findViewById(R.id.pdd_res_0x7f09167a).setOnClickListener(this);
        PDDRecyclerView pDDRecyclerView2 = this.f;
        com.xunmeng.pinduoduo.app_favorite_mall.adapter.q qVar = this.p;
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(pDDRecyclerView2, qVar, qVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(childRecyclerViewTrackableManager), this.f, recyclerView, pDDFragment);
    }

    public static o b(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.app_favorite_mall.adapter.u uVar, RecyclerView recyclerView, PDDFragment pDDFragment) {
        return new o(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0220, viewGroup, false), uVar, recyclerView, pDDFragment);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FavoriteMallInfo favoriteMallInfo;
        Map<String, String> track;
        if (!com.xunmeng.pinduoduo.util.aa.a() && view.getId() == R.id.pdd_res_0x7f09167a && (favoriteMallInfo = this.t) != null) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("2", favoriteMallInfo.getPublishSubjectType()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_C, this.t.getPublishSubjectType())) {
                track = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(1810494).appendSafely("publisher_id", this.t.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.t.getPublisherType())).appendSafely("mall_type", this.t.getMallShowType()).appendSafely("feeds_type", this.t.getFeedsType()).appendSafely("feeds_id", this.t.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.t.getFollowStatusInt())).appendSafely("p_rec", (Object) this.t.getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(this.t.getFeedsIdx())).click().track();
            } else {
                track = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(2283077).appendSafely("is_unread", (Object) Integer.valueOf(this.t.getUnreadValue())).appendSafely("publisher_id", this.t.getPublisherId()).appendSafely("publisher_subject_type", this.t.getPublishSubjectType()).appendSafely("view_element_type", this.t.getViewElementType()).appendSafely("feeds_type", this.t.getFeedsType()).appendSafely("feeds_id", this.t.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.t.getFollowStatusInt())).appendSafely("p_rec", (Object) this.t.getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(this.t.getFeedsIdx())).click().track();
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(track, this.t);
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.t.getPublisherLink(), track);
        }
    }
}
