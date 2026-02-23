package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.c;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class w extends SimpleHolder<FavoriteMallInfo> implements View.OnClickListener {
    private com.xunmeng.pinduoduo.app_favorite_mall.adapter.i b;
    private FavoriteMallInfo c;
    private ViewGroup d;
    private TextView e;
    private ViewGroup f;
    private TextView g;
    private PDDFragment h;
    private int i;

    public w(View view, RecyclerView recyclerView, PDDFragment pDDFragment, int i) {
        super(view);
        this.h = pDDFragment;
        this.i = i;
        this.d = (ViewGroup) findById(R.id.pdd_res_0x7f091d03);
        this.e = (TextView) findById(R.id.pdd_res_0x7f09196d);
        this.d.setOnClickListener(this);
        this.f = (ViewGroup) findById(R.id.pdd_res_0x7f091d2b);
        this.g = (TextView) findById(R.id.pdd_res_0x7f091afc);
        this.f.setOnClickListener(this);
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) findById(R.id.pdd_res_0x7f09056e);
        if (i == 65) {
            this.b = new com.xunmeng.pinduoduo.app_favorite_mall.adapter.c(view.getContext());
            pDDRecyclerView.setLayoutManager(new GridLayoutManager(pDDRecyclerView.getContext(), 2));
            pDDRecyclerView.setAdapter(this.b);
            ViewGroup.LayoutParams layoutParams = pDDRecyclerView.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                layoutParams.width = -2;
                ((ConstraintLayout.LayoutParams) layoutParams).horizontalBias = 0.0f;
                pDDRecyclerView.setPadding(0, 0, 0, com.xunmeng.pinduoduo.app_favorite_mall.f.r.y);
            }
            pDDRecyclerView.addItemDecoration(new c.a());
        } else {
            this.b = new com.xunmeng.pinduoduo.app_favorite_mall.adapter.b(view.getContext());
            pDDRecyclerView.setLayoutManager(new LinearLayoutManager(pDDRecyclerView.getContext()));
            pDDRecyclerView.setAdapter(this.b);
            pDDRecyclerView.addItemDecoration(new com.xunmeng.pinduoduo.app_favorite_mall.adapter.a.a());
        }
        pDDRecyclerView.setFocusableInTouchMode(false);
        com.xunmeng.pinduoduo.app_favorite_mall.adapter.i iVar = this.b;
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(pDDRecyclerView, iVar, iVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(childRecyclerViewTrackableManager), pDDRecyclerView, recyclerView, pDDFragment);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: a */
    public void bindData(FavoriteMallInfo favoriteMallInfo) {
        String sectionNavText;
        super.bindData(favoriteMallInfo);
        this.c = favoriteMallInfo;
        if (favoriteMallInfo != null) {
            this.b.a(favoriteMallInfo, this.h.getListId());
            if (FavoriteMallInfo.isShowMore(favoriteMallInfo)) {
                if (!TextUtils.isEmpty(favoriteMallInfo.getPubFeedsTimeDesc())) {
                    this.d.setVisibility(8);
                    this.f.setVisibility(0);
                    this.g.setVisibility(0);
                    return;
                }
                this.f.setVisibility(8);
                this.d.setVisibility(0);
                TextView textView = this.e;
                if (TextUtils.isEmpty(favoriteMallInfo.getSectionNavText())) {
                    sectionNavText = ImString.getString((int) R.string.app_favorite_mall_see_more);
                } else {
                    sectionNavText = favoriteMallInfo.getSectionNavText();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, sectionNavText);
                return;
            }
            this.d.setVisibility(8);
            this.f.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if ((view.getId() == R.id.pdd_res_0x7f091d03 || view.getId() == R.id.pdd_res_0x7f091d2b) && this.c != null) {
            EventTrackSafetyUtils.Builder b = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext());
            b.click();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("19", this.c.getViewElementType())) {
                b.pageElSn(2623556);
            } else {
                b.pageElSn(2099365);
            }
            b.appendSafely("publisher_id", this.c.getPublisherId()).appendSafely("is_unread", (Object) Integer.valueOf(this.c.getUnreadValue())).appendSafely("publisher_type", (Object) Integer.valueOf(this.c.getPublisherType())).appendSafely("view_element_type", this.c.getViewElementType()).appendSafely("publisher_subject_type", this.c.getPublishSubjectType()).appendSafely("mall_type", this.c.getMallShowType()).appendSafely("feeds_type", this.c.getFeedsType()).appendSafely("feeds_id", this.c.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(this.c.getFollowStatusInt())).appendSafely("feeds_idx", (Object) Integer.valueOf(this.c.getFeedsIdx())).appendSafely("p_rec", (Object) this.c.getPRec());
            Map<String, String> track = b.track();
            com.xunmeng.pinduoduo.app_favorite_mall.f.ad.b(track, this.c);
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.c.getSectionNavUrl(), track);
        }
    }
}
