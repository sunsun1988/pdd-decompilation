package com.xunmeng.pinduoduo.app_base_ui.adapter;

import android.content.Context;
import android.os.Message;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.aimi.android.common.util.j;
import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_base_ui.widget.LoadingHeader;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChildRecyclerView;
import com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class BaseLoadingListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static a efixTag;
    private ChildRecyclerView childRecyclerView;
    public LoadingFooterHolder loadingFooterHolder;
    protected LoadingHeader loadingHeader;
    public boolean loadingMore;
    private OnBindListener onBindListener;
    public OnLoadMoreListener onLoadMoreListener;
    protected boolean preLoading;
    private ProductListView productListView;
    private List<IViewHolderLifecycle> viewHolderLifecycleList;
    public boolean hasMorePage = false;
    protected long min_loading_delay = 20;
    private boolean showLoadingImg = true;
    private boolean openAbLoadingImgCtrl = true;
    private int preLoadingOffset = 4;
    private int loadMoreScene = 0;
    private boolean changePreloadPos = true;
    private PddHandler.b mPddCallback = new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.1

        /* renamed from: a  reason: collision with root package name */
        public static a f6981a;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            if (d.c(new Object[]{message}, this, f6981a, false, 3452).f1422a) {
                return;
            }
            BaseLoadingListAdapter.this.checkLoading();
        }
    };
    protected PddHandler mainHandler = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, this.mPddCallback);
    private RecyclerView.OnScrollListener mInternalOnScrollListener = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.2

        /* renamed from: a  reason: collision with root package name */
        public static a f6982a;

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (d.c(new Object[]{recyclerView, new Integer(i)}, this, f6982a, false, 3453).f1422a) {
                return;
            }
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || BaseLoadingListAdapter.this.productListView.getStatus() != 4) {
                return;
            }
            if (BaseLoadingListAdapter.this.mainHandler.hasMessages(0)) {
                BaseLoadingListAdapter.this.mainHandler.removeMessages(0);
            }
            BaseLoadingListAdapter.this.mainHandler.sendEmptyMessageDelayed("BaseLoadingListAdapter#onScrollStateChanged", 0, 10L);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f6982a, false, 3455).f1422a) {
                return;
            }
            super.onScrolled(recyclerView, i, i2);
            if (BaseLoadingListAdapter.this.mainHandler.hasMessages(0)) {
                BaseLoadingListAdapter.this.mainHandler.removeMessages(0);
            }
            if (!BaseLoadingListAdapter.this.checkLoadingDirection(i, i2) || recyclerView.getChildCount() == BaseLoadingListAdapter.this.getItemCount()) {
                return;
            }
            BaseLoadingListAdapter.this.mainHandler.sendEmptyMessageDelayed("BaseLoadingListAdapter#onScrolled", 0, BaseLoadingListAdapter.this.min_loading_delay);
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface OnBindListener {
        void onBind(RecyclerView.Adapter adapter, int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface OnLoadMoreListener {
        void onLoadMore();

        void tellLoadMoreScene(int i);
    }

    private void adaptStaggeredLayoutManager(View view) {
        if (!d.c(new Object[]{view}, this, efixTag, false, 3469).f1422a && (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b)) {
            ((StaggeredGridLayoutManager.b) view.getLayoutParams()).c(true);
        }
    }

    public void addViewHolderLifecycle(IViewHolderLifecycle iViewHolderLifecycle) {
        if (d.c(new Object[]{iViewHolderLifecycle}, this, efixTag, false, 3477).f1422a || iViewHolderLifecycle == null) {
            return;
        }
        if (this.viewHolderLifecycleList == null) {
            this.viewHolderLifecycleList = new ArrayList();
        }
        this.viewHolderLifecycleList.add(iViewHolderLifecycle);
    }

    public void checkLoading() {
        ProductListView productListView;
        RecyclerView.LayoutManager layoutManager;
        int itemCount;
        int i;
        if (d.c(new Object[0], this, efixTag, false, 3473).f1422a || !getHasMorePage() || getItemCount() == 0 || this.loadingMore || (productListView = this.productListView) == null || (layoutManager = productListView.getLayoutManager()) == null) {
            return;
        }
        if (this.preLoading) {
            itemCount = (getItemCount() - 1) - getPreLoadingOffset();
        } else {
            itemCount = getItemCount() - 1;
        }
        if (itemCount < 0) {
            if (this.changePreloadPos) {
                itemCount = 0;
            } else {
                itemCount = getItemCount() - 1;
            }
        }
        if (layoutManager instanceof LinearLayoutManager) {
            i = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] v = ((StaggeredGridLayoutManager) layoutManager).v(null);
            int length = v.length;
            int i2 = -1;
            for (int i3 = 0; i3 < length; i3++) {
                int b = l.b(v, i3);
                if (b != -1 && b > i2) {
                    i2 = b;
                }
            }
            i = i2;
        } else {
            i = -1;
        }
        if (i != -1 && i >= itemCount) {
            this.loadingMore = true;
            OnLoadMoreListener onLoadMoreListener = this.onLoadMoreListener;
            if (onLoadMoreListener != null) {
                onLoadMoreListener.tellLoadMoreScene(this.loadMoreScene);
                this.onLoadMoreListener.onLoadMore();
                this.loadMoreScene = 0;
                LoadingFooterHolder loadingFooterHolder = this.loadingFooterHolder;
                if (loadingFooterHolder != null) {
                    onBindLoadingFooter(loadingFooterHolder);
                }
            }
        }
    }

    public int getPreLoadingOffset() {
        e c = d.c(new Object[0], this, efixTag, false, 3479);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int itemCount = getItemCount();
        int i = this.preLoadingOffset;
        if (itemCount <= i) {
            return getItemCount();
        }
        return i;
    }

    public abstract void onBindHolder(RecyclerView.ViewHolder viewHolder, int i);

    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (!d.c(new Object[]{viewHolder}, this, efixTag, false, 3468).f1422a && (viewHolder instanceof LoadingFooterHolder)) {
            LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
            adaptStaggeredLayoutManager(loadingFooterHolder.itemView);
            if (getHasMorePage()) {
                if (this.loadingMore) {
                    if (loadingFooterHolder.noMoreView != null) {
                        loadingFooterHolder.noMoreView.setVisibility(8);
                    }
                    if (loadingFooterHolder.footerLinearLayout != null) {
                        loadingFooterHolder.footerLinearLayout.setVisibility(8);
                    }
                    if (loadingFooterHolder.loadingView != null) {
                        l.T(loadingFooterHolder.loadingView, 0);
                    }
                    if (loadingFooterHolder.loadingImage != null) {
                        l.U(loadingFooterHolder.loadingImage, 0);
                        loadingFooterHolder.loadingImage.startAnimation(AnimationUtils.loadAnimation(viewHolder.itemView.getContext(), R.anim.pdd_res_0x7f01002c));
                    }
                    if (loadingFooterHolder.loadingText != null) {
                        loadingFooterHolder.loadingText.setVisibility(0);
                    }
                } else {
                    if (loadingFooterHolder.loadingView != null) {
                        l.T(loadingFooterHolder.loadingView, 8);
                    }
                    if (loadingFooterHolder.loadingImage != null) {
                        l.U(loadingFooterHolder.loadingImage, 8);
                        if (loadingFooterHolder.loadingImage.getAnimation() != null) {
                            loadingFooterHolder.loadingImage.getAnimation().cancel();
                        }
                    }
                    if (loadingFooterHolder.loadingText != null) {
                        loadingFooterHolder.loadingText.setVisibility(8);
                    }
                    if (loadingFooterHolder.noMoreView != null) {
                        loadingFooterHolder.noMoreView.setVisibility(8);
                    }
                    if (loadingFooterHolder.footerLinearLayout != null) {
                        loadingFooterHolder.footerLinearLayout.setVisibility(8);
                    }
                }
            } else {
                if (loadingFooterHolder.loadingView != null) {
                    l.T(loadingFooterHolder.loadingView, 8);
                }
                if (loadingFooterHolder.loadingImage != null) {
                    l.U(loadingFooterHolder.loadingImage, 8);
                    if (loadingFooterHolder.loadingImage.getAnimation() != null) {
                        loadingFooterHolder.loadingImage.getAnimation().cancel();
                    }
                }
                if (loadingFooterHolder.loadingText != null) {
                    loadingFooterHolder.loadingText.setVisibility(8);
                }
                if (loadingFooterHolder.noMoreView != null) {
                    loadingFooterHolder.noMoreView.setVisibility(0);
                    l.O(loadingFooterHolder.noMoreView, loadingFooterHolder.getNoMoreViewText());
                }
                if (loadingFooterHolder.footerLinearLayout != null) {
                    loadingFooterHolder.footerLinearLayout.setVisibility(8);
                }
            }
            if (this.loadingFooterHolder == null) {
                this.loadingFooterHolder = loadingFooterHolder;
            }
        }
    }

    public void onBindLoadingHeader(RecyclerView.ViewHolder viewHolder) {
        if (!d.c(new Object[]{viewHolder}, this, efixTag, false, 3466).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.app_base_ui.holder.a)) {
            com.xunmeng.pinduoduo.app_base_ui.holder.a aVar = (com.xunmeng.pinduoduo.app_base_ui.holder.a) viewHolder;
            adaptStaggeredLayoutManager(aVar.itemView);
            LoadingHeader loadingHeader = aVar.f6989a;
            if (loadingHeader != null && loadingHeader.d()) {
                if (loadingHeader.getVisibility() == 8) {
                    loadingHeader.setVisibility(0);
                }
                loadingHeader.b();
            }
            if (this.loadingHeader == null) {
                this.loadingHeader = aVar.f6989a;
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (d.c(new Object[]{viewHolder, new Integer(i)}, this, efixTag, false, 3458).f1422a) {
            return;
        }
        OnBindListener onBindListener = this.onBindListener;
        if (onBindListener != null) {
            onBindListener.onBind(this, i);
        }
        switch (getItemViewType(i)) {
            case 9997:
                return;
            case 9998:
                onBindLoadingFooter(viewHolder);
                return;
            case 9999:
                onBindLoadingHeader(viewHolder);
                return;
            default:
                onBindHolder(viewHolder, i);
                return;
        }
    }

    public RecyclerView.ViewHolder onCreateEmptyHolder(ViewGroup viewGroup) {
        e c = d.c(new Object[]{viewGroup}, this, efixTag, false, 3480);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false);
        adaptStaggeredLayoutManager(inflate);
        return new EmptyHolder(inflate);
    }

    public abstract RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i);

    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        e c = d.c(new Object[]{viewGroup}, this, efixTag, false, 3472);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        LoadingFooterHolder loadingFooterHolder = new LoadingFooterHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c00ae, viewGroup, false));
        this.loadingFooterHolder = loadingFooterHolder;
        return loadingFooterHolder;
    }

    public RecyclerView.ViewHolder onCreateLoadingHeader(ViewGroup viewGroup) {
        int i = 0;
        e c = d.c(new Object[]{viewGroup}, this, efixTag, false, 3470);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c00bd, viewGroup, false);
        com.xunmeng.pinduoduo.app_base_ui.holder.a aVar = new com.xunmeng.pinduoduo.app_base_ui.holder.a(inflate);
        LoadingHeader loadingHeader = (LoadingHeader) inflate.findViewById(R.id.pdd_res_0x7f090fcb);
        this.loadingHeader = loadingHeader;
        if (loadingHeader != null) {
            if (this.showLoadingImg || !this.openAbLoadingImgCtrl) {
                i = R.drawable.pdd_res_0x7f070502;
            }
            loadingHeader.setLoadingImage(i);
        }
        aVar.f6989a = this.loadingHeader;
        getLoadingHeader().setVisibility(8);
        return aVar;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        e c = d.c(new Object[]{viewGroup, new Integer(i)}, this, efixTag, false, 3457);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        switch (i) {
            case 9997:
                return onCreateEmptyHolder(viewGroup);
            case 9998:
                return onCreateLoadingFooter(viewGroup);
            case 9999:
                return onCreateLoadingHeader(viewGroup);
            default:
                return onCreateHolder(viewGroup, i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        if (d.c(new Object[]{recyclerView}, this, efixTag, false, 3456).f1422a) {
            return;
        }
        super.onDetachedFromRecyclerView(recyclerView);
        recyclerView.removeOnScrollListener(this.mInternalOnScrollListener);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (d.c(new Object[]{viewHolder}, this, efixTag, false, 3474).f1422a) {
            return;
        }
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof IViewHolderLifecycle) {
            ((IViewHolderLifecycle) viewHolder).onViewAttachedToWindow(viewHolder);
        }
        List<IViewHolderLifecycle> list = this.viewHolderLifecycleList;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                IViewHolderLifecycle iViewHolderLifecycle = (IViewHolderLifecycle) V.next();
                if (iViewHolderLifecycle != null) {
                    iViewHolderLifecycle.onViewAttachedToWindow(viewHolder);
                }
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (d.c(new Object[]{viewHolder}, this, efixTag, false, 3475).f1422a) {
            return;
        }
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof IViewHolderLifecycle) {
            ((IViewHolderLifecycle) viewHolder).onViewDetachedFromWindow(viewHolder);
        }
        List<IViewHolderLifecycle> list = this.viewHolderLifecycleList;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                IViewHolderLifecycle iViewHolderLifecycle = (IViewHolderLifecycle) V.next();
                if (iViewHolderLifecycle != null) {
                    iViewHolderLifecycle.onViewDetachedFromWindow(viewHolder);
                }
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (d.c(new Object[]{viewHolder}, this, efixTag, false, 3476).f1422a) {
            return;
        }
        super.onViewRecycled(viewHolder);
        if (viewHolder instanceof IViewHolderLifecycle) {
            ((IViewHolderLifecycle) viewHolder).onViewRecycled(viewHolder);
        }
        List<IViewHolderLifecycle> list = this.viewHolderLifecycleList;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                IViewHolderLifecycle iViewHolderLifecycle = (IViewHolderLifecycle) V.next();
                if (iViewHolderLifecycle != null) {
                    iViewHolderLifecycle.onViewRecycled(viewHolder);
                }
            }
        }
    }

    public void protectedLoading() {
        if (d.c(new Object[0], this, efixTag, false, 3464).f1422a) {
            return;
        }
        this.loadingMore = false;
        LoadingFooterHolder loadingFooterHolder = this.loadingFooterHolder;
        if (loadingFooterHolder == null) {
            return;
        }
        Animation animation = loadingFooterHolder.loadingImage.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        l.U(this.loadingFooterHolder.loadingImage, 8);
        this.loadingFooterHolder.loadingText.setVisibility(8);
        l.T(this.loadingFooterHolder.loadingView, 8);
        this.loadingFooterHolder.noMoreView.setVisibility(0);
        this.loadingFooterHolder.footerLinearLayout.setVisibility(8);
        this.loadingFooterHolder.noMoreView.setText(R.string.app_base_ui_no_more_goods);
    }

    public void removeViewHolderLifecycle(IViewHolderLifecycle iViewHolderLifecycle) {
        List<IViewHolderLifecycle> list;
        if (!d.c(new Object[]{iViewHolderLifecycle}, this, efixTag, false, 3478).f1422a && iViewHolderLifecycle != null && (list = this.viewHolderLifecycleList) != null) {
            list.remove(iViewHolderLifecycle);
        }
    }

    public void setRecyclerView(ProductListView productListView) {
        if (d.c(new Object[]{productListView}, this, efixTag, false, 3460).f1422a) {
            return;
        }
        productListView.addOnScrollListener(this.mInternalOnScrollListener);
        this.productListView = productListView;
    }

    public void showLoadingImg(boolean z) {
        int i = 0;
        if (!d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 3471).f1422a && z != this.showLoadingImg) {
            this.showLoadingImg = z;
            LoadingHeader loadingHeader = this.loadingHeader;
            if (loadingHeader != null) {
                if (z || !this.openAbLoadingImgCtrl) {
                    i = R.drawable.pdd_res_0x7f070502;
                }
                loadingHeader.setLoadingImage(i);
            }
        }
    }

    @Deprecated
    public void stopLoadingMore() {
        ImageView imageView;
        this.loadingMore = false;
        LoadingFooterHolder loadingFooterHolder = this.loadingFooterHolder;
        if (loadingFooterHolder != null && (imageView = loadingFooterHolder.loadingImage) != null && imageView.getVisibility() == 0 && imageView.getAnimation() != null) {
            imageView.getAnimation().cancel();
        }
    }

    public void stopLoadingMore(boolean z) {
        boolean z2 = true;
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 3462).f1422a) {
            return;
        }
        this.loadingMore = false;
        LoadingFooterHolder loadingFooterHolder = this.loadingFooterHolder;
        if (loadingFooterHolder == null) {
            return;
        }
        Animation animation = loadingFooterHolder.loadingImage.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        l.U(this.loadingFooterHolder.loadingImage, 8);
        this.loadingFooterHolder.loadingText.setVisibility(8);
        l.T(this.loadingFooterHolder.loadingView, 8);
        if (z) {
            this.loadingFooterHolder.noMoreView.setVisibility(0);
            this.loadingFooterHolder.footerLinearLayout.setVisibility(8);
            this.loadingFooterHolder.noMoreView.setText(R.string.app_base_ui_load_success);
            return;
        }
        this.loadingFooterHolder.noMoreView.setVisibility(8);
        this.loadingFooterHolder.footerLinearLayout.setVisibility(0);
        Context context = NewBaseApplication.getContext();
        if ((NetworkDowngradeManager.e().h() && j.l(context)) ? false : false) {
            l.O(this.loadingFooterHolder.netTipTextView, ImString.getStringForAop(context, R.string.app_base_ui_down_grade_text));
            this.loadingFooterHolder.refreshTextView.setVisibility(8);
            return;
        }
        l.O(this.loadingFooterHolder.netTipTextView, ImString.getStringForAop(context, R.string.app_base_ui_net_error_footer));
        this.loadingFooterHolder.refreshTextView.setVisibility(0);
        this.loadingFooterHolder.refreshTextView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.3

            /* renamed from: a  reason: collision with root package name */
            public static a f6983a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.c(new Object[]{view}, this, f6983a, false, 3454).f1422a) {
                    return;
                }
                BaseLoadingListAdapter.this.loadingFooterHolder.noMoreView.setVisibility(8);
                BaseLoadingListAdapter.this.loadingFooterHolder.footerLinearLayout.setVisibility(8);
                BaseLoadingListAdapter.this.loadMoreScene = -1;
                BaseLoadingListAdapter.this.checkLoading();
            }
        });
    }

    public boolean checkLoadingDirection(int i, int i2) {
        if (i2 > 0) {
            return true;
        }
        return false;
    }

    public ChildRecyclerView getCurrentChildRecyclerView() {
        return this.childRecyclerView;
    }

    public boolean getHasMorePage() {
        return this.hasMorePage;
    }

    public LoadingHeader getLoadingHeader() {
        return this.loadingHeader;
    }

    public boolean isBaseAdapterLoadingMore() {
        return this.loadingMore;
    }

    public boolean isFirstPageLoaded() {
        return false;
    }

    public int getDataPosition(int i) {
        return i;
    }

    public void setCurrentChildRecyclerView(ChildRecyclerView childRecyclerView) {
        this.childRecyclerView = childRecyclerView;
    }

    public void setHasMorePage(boolean z) {
        this.hasMorePage = z;
    }

    public void setOnBindListener(OnBindListener onBindListener) {
        this.onBindListener = onBindListener;
    }

    public void setOnLoadMoreListener(OnLoadMoreListener onLoadMoreListener) {
        this.onLoadMoreListener = onLoadMoreListener;
    }

    public void setPreLoading(boolean z) {
        this.preLoading = z;
    }

    public void setPreLoadingOffset(int i) {
        this.preLoadingOffset = i;
    }

    public void trackPosition(int i) {
    }
}
