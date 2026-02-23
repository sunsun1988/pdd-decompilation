package com.xunmeng.pinduoduo.image_search;

import android.app.Dialog;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResponse;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity;
import com.xunmeng.pinduoduo.image_search.h.q;
import com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchModel;
import com.xunmeng.pinduoduo.image_search.widget.MonitorOverFlingRecyclerView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchResultTabFragment extends PDDFragment implements View.OnClickListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, com.xunmeng.pinduoduo.widget.l {
    private Dialog A;
    private int D;
    private String E;
    private String F;
    private com.xunmeng.pinduoduo.image_search.c.d G;
    private com.xunmeng.pinduoduo.image_search.c.f v;
    private MonitorOverFlingRecyclerView w;
    private View x;
    private com.xunmeng.pinduoduo.image_search.a.g y;
    private ImpressionTracker z;
    private int B = 1;
    private com.xunmeng.pinduoduo.app_search_common.d.g H = new com.xunmeng.pinduoduo.app_search_common.d.g() { // from class: com.xunmeng.pinduoduo.image_search.ImageSearchResultTabFragment.1
        @Override // com.xunmeng.pinduoduo.app_search_common.d.g
        public void a(int i) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073HY", "0");
            com.xunmeng.pinduoduo.image_search.entity.g J = ImageSearchResultTabFragment.this.G.l(ImageSearchResultTabFragment.this.D).t().J(i);
            if (J == null) {
                return;
            }
            boolean isSelected = J.isSelected();
            if (isSelected) {
                ImageSearchResultTabFragment.this.G.o(ImageSearchResultTabFragment.this.D, J);
            } else {
                ImageSearchResultTabFragment.this.G.p(ImageSearchResultTabFragment.this.D);
            }
            ImageSearchResultTabFragment.this.L(1, 2);
            EventTrackSafetyUtils.with(ImageSearchResultTabFragment.this).pageElSn(2042364).click().append("is_selected", isSelected ? 1 : 0).append("promotion_params", J.g()).appendSafely("prop_id", J.f()).appendSafely("prop_name", J.c()).track();
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void initGoTopPosition(BaseActivity baseActivity, int[] iArr) {
        if (iArr.length >= 2) {
            iArr[1] = 70;
        }
        super.initGoTopPosition(baseActivity, iArr);
    }

    private void J() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073In", "0");
        if (K()) {
            MonitorOverFlingRecyclerView monitorOverFlingRecyclerView = this.w;
            if (monitorOverFlingRecyclerView != null) {
                monitorOverFlingRecyclerView.a();
            }
            N();
            if (this.G.m(this.D)) {
                this.G.n(h());
            } else {
                L(1, 4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(int i, int i2) {
        boolean z;
        PLog.logI("PDD.ImageSearchResultTabFragment", "requestImageSearch searchPage=" + i + " from=" + i2, "0");
        com.xunmeng.pinduoduo.image_search.j.j l = this.G.l(this.D);
        com.xunmeng.pinduoduo.image_search.entity.j o = com.xunmeng.pinduoduo.image_search.entity.j.a().o(i);
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.image_search.entity.j i3 = o.s(z).n(l).l(false).e(this.D).j(this.E).H(this.F).i(i2);
        l.l();
        if (i == 1) {
            l.b = null;
            l.f7838a = 1;
        } else {
            l.j();
            i3.w(l.k());
        }
        M(i3);
    }

    private void M(com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        PLog.logI("PDD.ImageSearchResultTabFragment", "requestImageSearch searchQuery=" + jVar, "0");
        Q();
        com.xunmeng.pinduoduo.image_search.j.j m = jVar.m();
        if (m != null) {
            m.n(true);
        }
        if (jVar.g() == 4 && TextUtils.equals(jVar.u(), "default")) {
            m.b.a(jVar).g(c.f16415a).g(d.f16421a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.image_search.e

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchResultTabFragment f16426a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f16426a.p((com.xunmeng.pinduoduo.image_search.j.i) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16426a = this;
                }
            });
        }
        com.xunmeng.pinduoduo.image_search.c.f fVar = this.v;
        if (fVar != null) {
            fVar.c(jVar, this.D);
        }
    }

    private void N() {
        com.xunmeng.pinduoduo.image_search.j.j l = this.G.l(this.D);
        if (!com.xunmeng.pinduoduo.image_search.h.k.e()) {
            l.t().O();
        }
        int e = l.e();
        PLog.logI("PDD.ImageSearchResultTabFragment", "clearCurrentResultData itemCount=" + e, "0");
        if (e > 0) {
            if (com.xunmeng.pinduoduo.image_search.h.d.e()) {
                com.xunmeng.pinduoduo.image_search.a.g gVar = this.y;
                if (gVar != null) {
                    gVar.notifyItemRangeRemoved(0, e);
                }
                l.f();
                return;
            }
            l.f();
            com.xunmeng.pinduoduo.image_search.a.g gVar2 = this.y;
            if (gVar2 != null) {
                gVar2.notifyItemRangeRemoved(0, e);
            }
        }
    }

    private void O(List<ImageSearchResultEntity> list, boolean z, boolean z2) {
        boolean z3;
        PLog.logI("PDD.ImageSearchResultTabFragment", "setData isAdd=" + z + " fromViewfinder=" + z2, "0");
        if (z2 && this.G.m(this.D)) {
            this.G.n(h());
        }
        com.xunmeng.pinduoduo.image_search.a.g gVar = this.y;
        if (gVar != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            gVar.setHasMorePage(z3);
            this.y.stopLoadingMore(true);
        }
    }

    private void Q() {
        Dialog dialog = this.A;
        if (dialog != null) {
            if (dialog.isShowing()) {
                this.A.dismiss();
            }
            this.A = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.l
    public void C() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073IW", "0");
        MonitorOverFlingRecyclerView monitorOverFlingRecyclerView = this.w;
        if (monitorOverFlingRecyclerView != null) {
            monitorOverFlingRecyclerView.scrollToPosition(12);
            this.w.smoothScrollToPosition(0);
        }
        View view = this.x;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    public void a(com.xunmeng.pinduoduo.image_search.c.f fVar) {
        this.v = fVar;
        if (com.xunmeng.pinduoduo.image_search.h.d.L()) {
            fVar.i(this.w, this.D);
        }
    }

    public RecyclerView.LayoutManager b() {
        return new StaggeredGridLayoutManager(2, 1);
    }

    public void d(int i, ImageSearchResponse imageSearchResponse, com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073J9", "0");
        MonitorOverFlingRecyclerView monitorOverFlingRecyclerView = this.w;
        if (monitorOverFlingRecyclerView != null) {
            monitorOverFlingRecyclerView.b();
        }
        this.B = jVar.p();
        O(imageSearchResponse.getItems(), jVar.q(), jVar.x());
        Q();
    }

    public void f(String str, final com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        PLog.logI("PDD.ImageSearchResultTabFragment", "showErrorAndAction errorMsg=" + str + " searchQuery" + jVar, "0");
        com.xunmeng.pinduoduo.image_search.a.g gVar = this.y;
        if (gVar != null) {
            gVar.setHasMorePage(false);
            this.y.stopLoadingMore(false);
            this.y.notifyDataSetChanged();
            if (this.y.e()) {
                StandardDialog create = AlertDialogHelper.build(getActivity()).title(str).cancelable(false).canceledOnTouchOutside(false).cancel().onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.f

                    /* renamed from: a  reason: collision with root package name */
                    private final ImageSearchResultTabFragment f16429a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16429a.o(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16429a = this;
                    }
                }).confirm(ImString.get(R.string.app_image_search_failure_try_again)).onConfirm(new View.OnClickListener(this, jVar) { // from class: com.xunmeng.pinduoduo.image_search.g

                    /* renamed from: a  reason: collision with root package name */
                    private final ImageSearchResultTabFragment f16466a;
                    private final com.xunmeng.pinduoduo.image_search.entity.j b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16466a.n(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16466a = this;
                        this.b = jVar;
                    }
                }).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.h

                    /* renamed from: a  reason: collision with root package name */
                    private final ImageSearchResultTabFragment f16467a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16467a.m(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16467a = this;
                    }
                }).create();
                this.A = create;
                create.show();
            }
        }
        h().n(false);
    }

    public com.xunmeng.pinduoduo.image_search.j.j h() {
        return this.G.l(this.D);
    }

    public com.xunmeng.pinduoduo.image_search.entity.g j() {
        return this.G.q(this.D);
    }

    public void k() {
        com.xunmeng.pinduoduo.image_search.entity.j B;
        com.xunmeng.pinduoduo.image_search.c.d dVar = this.G;
        if ((dVar instanceof NewImageSearchModel) && (B = ((NewImageSearchModel) dVar).B()) != null) {
            B.o(1);
            com.xunmeng.pinduoduo.image_search.c.f fVar = this.v;
            if (fVar != null) {
                fVar.p(B);
            }
        }
    }

    public boolean l() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jt", "0");
        com.xunmeng.pinduoduo.image_search.c.d dVar = this.G;
        boolean z = false;
        if (dVar instanceof NewImageSearchModel) {
            com.xunmeng.pinduoduo.image_search.entity.j B = ((NewImageSearchModel) dVar).B();
            if (B != null && TextUtils.equals(B.u(), "default")) {
                z = true;
            }
            PLog.logI("PDD.ImageSearchResultTabFragment", "NewImageSearchModel:" + z, "0");
        }
        return z;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        View view = this.x;
        if (view != null) {
            if (i >= 12 && view.getVisibility() == 8) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 0);
            } else if (i < 12 && this.x.getVisibility() == 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 8);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073IB", "0");
        L(this.B + 1, 1);
    }

    private void I(View view) {
        this.x = view.findViewById(R.id.pdd_res_0x7f090856);
        this.w = (MonitorOverFlingRecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        com.xunmeng.pinduoduo.image_search.j.j l = this.G.l(this.D);
        com.xunmeng.pinduoduo.image_search.a.g gVar = new com.xunmeng.pinduoduo.image_search.a.g(this.w, this, l);
        this.y = gVar;
        gVar.setOnLoadMoreListener(this);
        this.y.setOnBindListener(this);
        this.y.h(this.H);
        l.v(this.y);
        MonitorOverFlingRecyclerView monitorOverFlingRecyclerView = this.w;
        if (monitorOverFlingRecyclerView != null) {
            monitorOverFlingRecyclerView.setLayoutManager(b());
            this.w.setAdapter(this.y);
            this.w.setItemAnimator(null);
            this.w.addItemDecoration(new l());
        }
        MonitorOverFlingRecyclerView monitorOverFlingRecyclerView2 = this.w;
        com.xunmeng.pinduoduo.image_search.a.g gVar2 = this.y;
        this.z = new ImpressionTracker(new RecyclerViewTrackableManager(monitorOverFlingRecyclerView2, gVar2, gVar2));
        View view2 = this.x;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
    }

    private boolean K() {
        boolean z;
        com.xunmeng.pinduoduo.image_search.j.j h = h();
        if ((!h.m() && !h.o(this.G.h())) || h.e() == 0) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI("PDD.ImageSearchResultTabFragment", "needRefresh=" + z, "0");
        return z;
    }

    private void P() {
        FragmentActivity activity = getActivity();
        if (isAdded() && activity != null) {
            q.a(activity);
        }
    }

    public void c(int i) {
        boolean z;
        boolean i2 = com.xunmeng.pinduoduo.image_search.h.d.i();
        PLog.logI("PDD.ImageSearchResultTabFragment", "enableFixApi=" + i2, "0");
        if (i2 && (!isAdded() || this.w == null)) {
            PLog.logI("PDD.ImageSearchResultTabFragment", "isAdded=" + isAdded(), "0");
            PLog.logI("PDD.ImageSearchResultTabFragment", "recycler=" + this.w, "0");
            return;
        }
        if (i != this.D) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI("PDD.ImageSearchResultTabFragment", "onCurrentCategoryIndexChanged currentIndex=" + this.D + " position=" + i, "0");
        if (z) {
            this.D = i;
            com.xunmeng.pinduoduo.image_search.j.j h = h();
            h.n(false);
            com.xunmeng.pinduoduo.image_search.a.g gVar = this.y;
            if (gVar != null) {
                gVar.f(h);
            }
        }
        if (this.w != null) {
            J();
        }
    }

    public void e(ImageSearchResponse imageSearchResponse) {
        com.xunmeng.pinduoduo.image_search.a.g gVar;
        if (imageSearchResponse.enablePriceChange() && (gVar = this.y) != null) {
            gVar.p();
        }
    }

    public void g() {
        h().n(false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0296, viewGroup, false);
        I(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073HZ", "0");
        com.xunmeng.pinduoduo.image_search.c.f fVar = this.v;
        if (fVar != null) {
            fVar.i(this.w, this.D);
        }
        J();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.D = arguments.getInt("current_index");
            this.E = arguments.getString("ext");
            this.F = arguments.getString("scene_id");
        }
        this.G = (com.xunmeng.pinduoduo.image_search.c.d) ViewModelProviders.of(activity).get(NewImageSearchModel.class);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        if (z) {
            ImpressionTracker impressionTracker = this.z;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
                return;
            }
            return;
        }
        ImpressionTracker impressionTracker2 = this.z;
        if (impressionTracker2 != null) {
            impressionTracker2.stopTracking();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090856) {
            C();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImpressionTracker impressionTracker = this.z;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        com.xunmeng.pinduoduo.image_search.a.g gVar = this.y;
        if (gVar != null) {
            gVar.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(com.xunmeng.pinduoduo.image_search.j.i iVar) {
        iVar.I(j());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view) {
        P();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        P();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    public int i() {
        return this.D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(com.xunmeng.pinduoduo.image_search.entity.j jVar, View view) {
        M(jVar);
    }
}
