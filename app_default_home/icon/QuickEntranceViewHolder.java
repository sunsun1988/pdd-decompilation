package com.xunmeng.pinduoduo.app_default_home.icon;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.bitmap.j;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.e.i;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class QuickEntranceViewHolder extends AbsHeaderViewHolder implements View.OnLayoutChangeListener, i {
    private RecyclerView categoryList;
    private Context context;
    private FrameLayout flagLayer;
    private HomePageData homeHeaderData;
    private d homeIconIndicator;
    private ImageView indicatorView;
    private int mHeight;
    private QuickEntranceViewModel mQuickEntranceViewModel;
    private int mWidth;
    private View outerMarginTopView;
    private f quickEntranceAdapter;
    private ImpressionTracker quickEntranceImprTracker;
    private CustomScrollingWrapperView scrollingWrapperView;
    private Rect snapshotRect;

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        if (Math.abs(this.mHeight - i9) > 1) {
            this.mHeight = i9;
            this.mWidth = i3 - i;
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "QuickEntranceViewHolder#onLayoutChange", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.icon.a

                /* renamed from: a  reason: collision with root package name */
                private final QuickEntranceViewHolder f7228a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7228a.lambda$onLayoutChange$0$QuickEntranceViewHolder();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7228a = this;
                }
            });
        }
        this.mQuickEntranceViewModel.a();
    }

    private void adaptBackground() {
        if (this.homeHeaderData == null || !x.a(this.itemView.getContext())) {
            return;
        }
        final String l = e.l(this.homeHeaderData.icon_set_skin);
        if (TextUtils.isEmpty(l)) {
            return;
        }
        GlideUtils.with(this.context).load(l).override(this.mWidth, this.mHeight).build().into(new EmptyTarget<Drawable>() { // from class: com.xunmeng.pinduoduo.app_default_home.icon.QuickEntranceViewHolder.1
            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
            /* renamed from: c */
            public void onResourceReady(Drawable drawable) {
                if (QuickEntranceViewHolder.this.homeHeaderData != null && TextUtils.equals(l, e.l(QuickEntranceViewHolder.this.homeHeaderData.icon_set_skin))) {
                    if (drawable == null) {
                        return;
                    }
                    PLog.logI("PddHome.QuickEntranceViewHolder", "setBackgroundDrawable drawable=" + l, "0");
                    if (QuickEntranceViewHolder.this.mWidth < drawable.getIntrinsicWidth()) {
                        try {
                            if (drawable instanceof j) {
                                QuickEntranceViewHolder.this.itemView.setBackgroundDrawable(new BitmapDrawable(Bitmap.createScaledBitmap(((j) drawable).c(), QuickEntranceViewHolder.this.mWidth, QuickEntranceViewHolder.this.mHeight, false)));
                            } else {
                                QuickEntranceViewHolder.this.itemView.setBackgroundDrawable(drawable);
                            }
                            return;
                        } catch (Exception e) {
                            PLog.e("PddHome.QuickEntranceViewHolder", e);
                            return;
                        } catch (OutOfMemoryError e2) {
                            PLog.e("PddHome.QuickEntranceViewHolder", e2);
                            return;
                        }
                    }
                    QuickEntranceViewHolder.this.itemView.setBackgroundDrawable(drawable);
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000722J", "0");
            }
        });
    }

    private void adaptUI(HomePageData homePageData) {
        PLog.logI("PddHome.QuickEntranceViewHolder", "adaptUI " + homePageData, "0");
        if (homePageData == null) {
            return;
        }
        HomeIconSkin homeIconSkin = homePageData.icon_set_skin;
        this.scrollingWrapperView.setPadding(ScreenUtil.dip2px(e.r(homeIconSkin)), ScreenUtil.dip2px(e.t(homeIconSkin)), ScreenUtil.dip2px(e.s(homeIconSkin)), ScreenUtil.dip2px(e.u(homeIconSkin)));
        int k = e.k(homeIconSkin);
        if (k == 0) {
            k = com.xunmeng.pinduoduo.aop_defensor.h.a("#666666");
        }
        int i = e.i(homeIconSkin);
        if (i == 0) {
            i = com.xunmeng.pinduoduo.aop_defensor.h.a("#ff6969");
        }
        int j = e.j(homeIconSkin);
        if (j == 0) {
            j = com.xunmeng.pinduoduo.aop_defensor.h.a("#e8e8e8");
        }
        this.quickEntranceAdapter.k(k);
        this.homeIconIndicator.b(i, j);
        String l = e.l(homeIconSkin);
        PLog.logI("PddHome.QuickEntranceViewHolder", " background image url =" + l, "0");
        if (!TextUtils.isEmpty(l)) {
            if (this.mHeight > 0) {
                adaptBackground();
            }
        } else {
            int m = e.m(homeIconSkin);
            if (m != 0) {
                PLog.logI("PddHome.QuickEntranceViewHolder", "setBackgroundColor color=" + m, "0");
                this.itemView.setBackgroundColor(m);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000722K", "0");
                this.itemView.setBackgroundColor(-1);
            }
        }
        setOuterMargin(homeIconSkin);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public Rect getRect() {
        Rect rect = new Rect();
        rect.left = -1;
        rect.top = -1;
        rect.right = this.itemView.getWidth();
        rect.bottom = this.itemView.getHeight();
        return rect;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public Rect getSnapshotRect() {
        Rect rect = this.snapshotRect;
        if (rect == null) {
            return getRect();
        }
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onLayoutChange$0$QuickEntranceViewHolder() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722U", "0");
        adaptBackground();
    }

    public QuickEntranceViewHolder(View view, PDDFragment pDDFragment, com.xunmeng.pinduoduo.app_default_home.g gVar) {
        super(view);
        this.context = view.getContext();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f0912d5);
        this.categoryList = recyclerView;
        recyclerView.getRecycledViewPool().c(0, 20);
        this.flagLayer = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09021c);
        if (this.categoryList.getItemAnimator() instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) this.categoryList.getItemAnimator()).setSupportsChangeAnimations(false);
        }
        this.outerMarginTopView = findViewById(R.id.pdd_res_0x7f091d48);
        CustomScrollingWrapperView customScrollingWrapperView = (CustomScrollingWrapperView) view.findViewById(R.id.pdd_res_0x7f0914be);
        this.scrollingWrapperView = customScrollingWrapperView;
        customScrollingWrapperView.setContentDescription(ImString.get(R.string.app_default_home_quick_entrance_title));
        if (com.xunmeng.pinduoduo.e.i.a("ab_home_fix_10icon_flag_6780", false)) {
            this.scrollingWrapperView.setClipChildren(false);
        }
        this.quickEntranceAdapter = new f(this.context, this.categoryList, this.scrollingWrapperView, pDDFragment, this.flagLayer, gVar);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f09021d);
        this.indicatorView = imageView;
        l.U(imageView, 0);
        this.mQuickEntranceViewModel = (QuickEntranceViewModel) ViewModelProviders.of(pDDFragment).get(QuickEntranceViewModel.class);
        d dVar = new d(this.categoryList, this.mQuickEntranceViewModel);
        this.homeIconIndicator = dVar;
        this.indicatorView.setImageDrawable(dVar);
        this.categoryList.setLayoutManager(new GridLayoutManager(this.context, 2, 0, false));
        this.categoryList.setNestedScrollingEnabled(true);
        RecyclerView recyclerView2 = this.categoryList;
        f fVar = this.quickEntranceAdapter;
        ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, fVar, fVar));
        this.quickEntranceImprTracker = impressionTracker;
        impressionTracker.startTracking();
        this.categoryList.setAdapter(this.quickEntranceAdapter);
        view.addOnLayoutChangeListener(this);
    }

    private void checkSetForSingleRow(HomePageData homePageData) {
        if ((com.xunmeng.pinduoduo.app_default_home.util.c.o() || com.xunmeng.pinduoduo.app_default_home.util.b.d()) && homePageData != null) {
            int i = 2;
            if (!e.g(homePageData) && !e.h(homePageData)) {
                this.categoryList.setMinimumHeight(ScreenUtil.dip2px(140.0f));
            } else {
                this.categoryList.setMinimumHeight(ScreenUtil.dip2px(70.0f));
                ((ViewGroup.MarginLayoutParams) this.indicatorView.getLayoutParams()).topMargin = ScreenUtil.dip2px(4.0f);
                i = 1;
            }
            if (this.categoryList.getLayoutManager() instanceof GridLayoutManager) {
                ((GridLayoutManager) this.categoryList.getLayoutManager()).setSpanCount(i);
            }
        }
    }

    public static QuickEntranceViewHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment, com.xunmeng.pinduoduo.app_default_home.g gVar) {
        View view;
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_10icon_crate");
        if (com.xunmeng.pinduoduo.app_default_home.util.b.n()) {
            view = com.xunmeng.pinduoduo.home.base.d.e.g(viewGroup.getContext(), viewGroup, "quick_entrance_container", -1, -2);
        } else {
            view = null;
        }
        if (view == null) {
            view = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0909, viewGroup, false);
        }
        return new QuickEntranceViewHolder(view, pDDFragment, gVar);
    }

    private void setOuterMargin(HomeIconSkin homeIconSkin) {
        if (HomeIconSkin.hasOuterMargin(homeIconSkin)) {
            l.T(this.outerMarginTopView, 0);
            if (homeIconSkin.outer_margin != null) {
                this.outerMarginTopView.setBackgroundColor(r.b(homeIconSkin.outer_margin.margin_top_bg_color, -723724));
                return;
            }
            return;
        }
        l.T(this.outerMarginTopView, 8);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public void drawCanvas(Canvas canvas) {
        canvas.save();
        this.itemView.getBackground().draw(canvas);
        if (this.outerMarginTopView.getVisibility() == 0) {
            this.outerMarginTopView.draw(canvas);
            canvas.translate(0.0f, this.outerMarginTopView.getHeight());
        }
        SparseArray<RecyclerView.ViewHolder> q = this.quickEntranceAdapter.q();
        canvas.save();
        canvas.translate(this.scrollingWrapperView.getPaddingLeft(), this.scrollingWrapperView.getPaddingTop());
        int i = 0;
        if (q.size() <= 5) {
            while (i < q.size()) {
                RecyclerView.ViewHolder viewHolder = q.get(i);
                if (viewHolder == null) {
                    canvas.restore();
                    this.itemView.draw(canvas);
                    return;
                }
                viewHolder.itemView.draw(canvas);
                canvas.translate(viewHolder.itemView.getWidth(), 0.0f);
                i++;
            }
        } else {
            while (i < 10) {
                RecyclerView.ViewHolder viewHolder2 = q.get(i);
                if (viewHolder2 == null) {
                    canvas.restore();
                    this.itemView.draw(canvas);
                    return;
                }
                viewHolder2.itemView.draw(canvas);
                if (i % 2 == 0) {
                    canvas.translate(0.0f, viewHolder2.itemView.getHeight());
                } else {
                    canvas.translate(viewHolder2.itemView.getWidth(), -viewHolder2.itemView.getHeight());
                }
                i++;
            }
        }
        canvas.restore();
        canvas.translate(0.0f, this.scrollingWrapperView.getHeight());
        canvas.translate((this.itemView.getWidth() - this.indicatorView.getWidth()) / 2.0f, ScreenUtil.dip2px(5.0f));
        this.homeIconIndicator.c(canvas, this.indicatorView.getHeight(), this.indicatorView.getWidth());
        canvas.restore();
    }

    public void setIcons(HomePageData homePageData, boolean z, String str) {
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_10icon_set_data");
        this.homeHeaderData = homePageData;
        checkSetForSingleRow(homePageData);
        adaptUI(homePageData);
        if (homePageData != null) {
            this.quickEntranceAdapter.l(homePageData, z, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public void setSnapshotRect(Rect rect) {
        this.snapshotRect = rect;
    }
}
