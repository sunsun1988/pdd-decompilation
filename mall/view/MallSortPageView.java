package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.b.bf;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallSortPageView extends MallDefaultSortPageView {
    private RecyclerView l;
    private LinearLayoutManager m;
    private final bf n;
    private com.xunmeng.pinduoduo.mall.a.f o;
    private com.xunmeng.pinduoduo.mall.entity.m p;
    private ErrorStateView q;
    private com.xunmeng.pinduoduo.mall.l.b r;
    private final WeakReference<BaseFragment> s;

    private GoodsCategoryEntity t(String str) {
        return this.n.b(str);
    }

    private ErrorStateView u(View view) {
        ErrorStateView errorStateView;
        if (view != null) {
            errorStateView = (ErrorStateView) view.findViewById(R.id.pdd_res_0x7f09011d);
        } else {
            errorStateView = null;
        }
        if (errorStateView != null) {
            errorStateView.setNetworkOffInfoIconOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallSortPageView.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Router.build("error_info").go(MallSortPageView.this.aE);
                }
            });
            errorStateView.setOnRetryListener(new OnRetryListener(this) { // from class: com.xunmeng.pinduoduo.mall.view.ag

                /* renamed from: a  reason: collision with root package name */
                private final MallSortPageView f17922a;

                @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
                public void onRetry() {
                    this.f17922a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17922a = this;
                }
            });
        }
        return errorStateView;
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallDefaultSortPageView
    public void a(final List<GoodsCategoryEntity> list, final boolean z) {
        if (this.hasInit) {
            j(list, z);
        } else {
            this.runnableList.add(new Runnable(this, list, z) { // from class: com.xunmeng.pinduoduo.mall.view.af

                /* renamed from: a  reason: collision with root package name */
                private final MallSortPageView f17921a;
                private final List b;
                private final boolean c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17921a.j(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17921a = this;
                    this.b = list;
                    this.c = z;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallTabPageView
    protected void d(WeakReference<BaseFragment> weakReference) {
        this.aC = new com.xunmeng.pinduoduo.mall.q.i(weakReference, this.m, this.n);
        this.aD = new ImpressionTracker(this.aC);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallTabPageView
    public void e(boolean z) {
        RecyclerView recyclerView;
        if (!z && (recyclerView = this.l) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public void g(int i) {
        if (this.q != null) {
            if (NetworkDowngradeManager.e().h()) {
                this.q.updateState(ErrorState.DOWN_GRADE);
            } else if (!com.aimi.android.common.util.j.l(this.aE)) {
                this.q.updateState(ErrorState.NETWORK_OFF);
            } else if (i == 54001) {
                this.q.updateState(ErrorState.RISK);
            } else if (i == 700001) {
                this.q.updateState(ErrorState.FUSING);
            } else if (i == -1) {
                this.q.updateState(ErrorState.NETWORK_OFF);
            } else {
                this.q.updateState(ErrorState.FAILED);
            }
        }
    }

    public void h() {
        ErrorStateView errorStateView = this.q;
        if (errorStateView != null) {
            errorStateView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        com.xunmeng.pinduoduo.mall.l.b bVar = this.r;
        if (bVar != null) {
            bVar.J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(GoodsCategoryEntity goodsCategoryEntity, int i, int i2) {
        com.xunmeng.pinduoduo.mall.a.f fVar = this.o;
        if (fVar != null) {
            fVar.h(goodsCategoryEntity, i, i2);
        }
    }

    public MallSortPageView(Context context, WeakReference<BaseFragment> weakReference, com.xunmeng.pinduoduo.mall.entity.m mVar, com.xunmeng.pinduoduo.mall.l.b bVar) {
        super(context);
        this.p = mVar;
        this.o = mVar.l();
        this.r = bVar;
        this.s = weakReference;
        this.n = new bf(context, new com.xunmeng.pinduoduo.mall.a.n(this) { // from class: com.xunmeng.pinduoduo.mall.view.ae
            private final MallSortPageView b;

            @Override // com.xunmeng.pinduoduo.mall.a.n
            public void a(GoodsCategoryEntity goodsCategoryEntity, int i, int i2) {
                this.b.k(goodsCategoryEntity, i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }, this.o);
        grayInitView();
    }

    /* renamed from: c */
    public void j(List<GoodsCategoryEntity> list, boolean z) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && z) {
            h();
            this.n.a(list);
            return;
        }
        g(-1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.mall.view.MallBaseTabPageView
    public void lazyInitView(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0330, (ViewGroup) null);
        this.l = (RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f091488);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
        this.m = linearLayoutManager;
        this.l.setLayoutManager(linearLayoutManager);
        this.l.setAdapter(this.n);
        this.l.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.view.MallSortPageView.1

            /* renamed from: a  reason: collision with root package name */
            int f17905a = ScreenUtil.dip2px(11.0f);

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                boolean z;
                int i;
                super.getItemOffsets(rect, view, recyclerView, state);
                if (recyclerView.getChildAdapterPosition(view) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = this.f17905a;
                } else {
                    i = 0;
                }
                rect.set(0, i, 0, this.f17905a);
            }

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                int childCount = recyclerView.getChildCount();
                int paddingLeft = recyclerView.getPaddingLeft();
                int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                Paint paint = new Paint();
                paint.setColor(16777215);
                for (int i = 0; i < childCount - 1; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    canvas.drawRect(paddingLeft, childAt.getTop(), width, childAt.getBottom() + this.f17905a, paint);
                }
            }
        });
        this.l.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallSortPageView.2
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                boolean z;
                super.onScrollStateChanged(recyclerView, i);
                if (MallSortPageView.this.aC != null) {
                    MallSortPageView.this.aC.g();
                    com.xunmeng.pinduoduo.mall.q.h hVar = MallSortPageView.this.aC;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hVar.f(z);
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (MallSortPageView.this.aC != null) {
                    MallSortPageView.this.aC.h();
                }
            }
        });
        this.q = u(inflate);
        addView(inflate);
        d(this.s);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallDefaultSortPageView
    public void b(GoodsCategoryEntity goodsCategoryEntity, String str, int i, int i2, String str2, boolean z, String str3, boolean z2, String str4, com.xunmeng.pinduoduo.mall.l.e eVar) {
        EventTrackSafetyUtils.with(getContext()).pageElSn(i).append("cate_id", goodsCategoryEntity.getCategory_id()).click().track();
        ForwardProps forwardProps = new ForwardProps("comm_mall_cate_view.html");
        forwardProps.setType("mall_sort");
        JSONObject jSONObject = new JSONObject();
        try {
            String i3 = this.p.i();
            if (!TextUtils.isEmpty(i3)) {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(i3);
            }
            CustomMallInfo h = this.p.h();
            if (h != null) {
                jSONObject.put("mall_id", h.mall_id);
                jSONObject.put("msn", this.p.g());
                jSONObject.put("mall_name", h.mall_name);
                jSONObject.put("mall_logo", h.logo);
                jSONObject.put("category_id", goodsCategoryEntity.getCategory_id());
                jSONObject.put("category_type", goodsCategoryEntity.getType());
                jSONObject.put("category_name", goodsCategoryEntity.getName());
                jSONObject.put("coupons", str3);
                jSONObject.put("isMemberCoupon", z2);
                jSONObject.put("oc_promotion_tag", str4);
                if (com.xunmeng.pinduoduo.mall.c.s.y()) {
                    jSONObject.put("collect_assistance_lego", str2);
                }
                eVar.c(jSONObject);
                jSONObject.put("mall_is_combined_mode", z);
                List<Integer> k = this.p.k();
                if (k != null && !k.isEmpty()) {
                    jSONObject.put("has_other_list_type", com.xunmeng.pinduoduo.aop_defensor.l.y(k, 0));
                }
                jSONObject.put("refer_page_sn", this.p.j());
                jSONObject.put("main_product_list_type", str);
                if (!goodsCategoryEntity.isSubCategory()) {
                    List<GoodsCategoryEntity> categoryList = goodsCategoryEntity.getCategoryList();
                    if (categoryList != null && !categoryList.isEmpty()) {
                        jSONObject.put("first_level_category", JSONFormatUtils.toJson(goodsCategoryEntity));
                    }
                } else {
                    GoodsCategoryEntity t = t(goodsCategoryEntity.getParentCategoryId());
                    if (t != null) {
                        jSONObject.put("first_level_category", JSONFormatUtils.toJson(t));
                    }
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        forwardProps.setProps(jSONObject.toString());
        com.xunmeng.pinduoduo.router.e.a(this.aE, forwardProps, null);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallTabPageView
    public RecyclerView getScrollView() {
        return this.l;
    }
}
