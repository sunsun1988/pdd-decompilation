package com.xunmeng.pinduoduo.map.chat;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.map.poi.MapPoiResponseModel;
import com.xunmeng.pinduoduo.map.poi.POIEntityModel;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v extends BaseLoadingListAdapter {

    /* renamed from: a  reason: collision with root package name */
    public ProductListView f18017a;
    private Context g;
    private LayoutInflater h;
    private ChatMapViewModel j;
    private List<POIEntityModel> i = new ArrayList();
    public int b = -1;

    public void e(MapPoiResponseModel mapPoiResponseModel, boolean z) {
        Boolean value;
        if (mapPoiResponseModel == null) {
            stopLoadingMore(false);
            return;
        }
        setHasMorePage(mapPoiResponseModel.isHasMore());
        if (z) {
            List<POIEntityModel> poiList = mapPoiResponseModel.getPoiList();
            this.i.clear();
            this.i.addAll(poiList);
            if (this.j.g().getValue() != null) {
                this.b = this.i.indexOf(this.j.g().getValue());
            } else if (!this.i.isEmpty() && ((value = this.j.m().getValue()) == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(value))) {
                this.b = 0;
                this.j.i((POIEntityModel) com.xunmeng.pinduoduo.aop_defensor.l.y(poiList, 0), false);
            }
            ProductListView productListView = this.f18017a;
            int i = this.b;
            productListView.scrollToPosition(i != -1 ? i : 0);
            notifyDataSetChanged();
            return;
        }
        CollectionUtils.removeDuplicate(this.i, mapPoiResponseModel.getPoiList());
        int itemCount = getItemCount();
        this.i.addAll(mapPoiResponseModel.getPoiList());
        notifyItemRangeInserted(itemCount - 1, com.xunmeng.pinduoduo.aop_defensor.l.u(mapPoiResponseModel.getPoiList()));
        notifyItemChanged(getItemCount() - 1);
    }

    public void c() {
        this.i.clear();
        setHasMorePage(false);
        notifyDataSetChanged();
    }

    public POIEntityModel d() {
        if (this.i.isEmpty()) {
            return null;
        }
        return (POIEntityModel) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        EventTrackSafetyUtils.with(this.g).pageElSn(4224240).click().track();
        this.j.i((POIEntityModel) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) view.getTag())), true);
        notifyItemChanged(this.b);
        notifyItemChanged(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) view.getTag()));
        if (this.j.g().getValue() != null) {
            this.b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) view.getTag());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.i.isEmpty()) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) + 1;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof t) {
            ((t) viewHolder).b((POIEntityModel) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i), i, this.b);
        } else if (viewHolder instanceof s) {
            ((s) viewHolder).b(TextUtils.isEmpty(this.j.j()));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 10001) {
            return s.a(this.h, viewGroup);
        }
        return t.a(this.h, viewGroup, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.map.chat.w

            /* renamed from: a  reason: collision with root package name */
            private final v f18018a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f18018a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18018a = this;
            }
        }, this.j);
    }

    public v(Context context, ChatMapViewModel chatMapViewModel) {
        this.g = context;
        this.h = LayoutInflater.from(context);
        this.j = chatMapViewModel;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            if (getItemCount() == 1) {
                return 10001;
            }
            return 9998;
        }
        return super.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        if (viewHolder instanceof LoadingFooterHolder) {
            ((LoadingFooterHolder) viewHolder).noMoreView.setText(R.string.app_map_no_more_locations);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void setRecyclerView(ProductListView productListView) {
        super.setRecyclerView(productListView);
        this.f18017a = productListView;
    }
}
