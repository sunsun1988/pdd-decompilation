package com.xunmeng.pinduoduo.timeline.goods_selection;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.internal.RegisterEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.c.bm;
import com.xunmeng.pinduoduo.timeline.entity.MomentsGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.MomentsCommentGoodsViewModel;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialWithoutMomentFragment;
import com.xunmeng.pinduoduo.timeline.presenter.MomentsCommentGoodsSearchPresenter;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.timeline.view.MomentsCommentGoodsEmptyDataStateView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@RegisterEvent({"moments_comment_selected_postcard"})
/* loaded from: classes6.dex */
public class MomentsCommentGoodsSearchFragment extends BaseSocialWithoutMomentFragment<TimelineInternalServiceImpl, com.xunmeng.pinduoduo.timeline.presenter.bb, MomentsCommentGoodsSearchPresenter> implements View.OnClickListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.timeline.presenter.bb {
    private EditText E;
    private ProductListView F;
    private bm G;
    private int H;
    private String I;
    private List<CommentPostcard> J;
    private int K;
    private MomentsCommentGoodsViewModel L;
    private String M;
    private String N;

    public void l() {
        this.H = 0;
        this.M = null;
        S(0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean x(TextView textView, int i, KeyEvent keyEvent) {
        EditText editText;
        if (i != 3 || (editText = this.E) == null) {
            return false;
        }
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(editText.getText().toString());
        this.I = l;
        if (!TextUtils.isEmpty(l)) {
            showLoading(com.pushsdk.a.d, new String[0]);
            l();
            hideSoftInputFromWindow(textView.getContext(), textView);
            return true;
        }
        return true;
    }

    private void P() {
        String str;
        MomentsCommentGoodsEmptyDataStateView momentsCommentGoodsEmptyDataStateView = new MomentsCommentGoodsEmptyDataStateView(getErrorStateView().getContext());
        momentsCommentGoodsEmptyDataStateView.setHint(ImString.get(R.string.app_timeline_comment_goods_search_empty_tip));
        if (this.L != null) {
            str = com.pushsdk.a.d;
        } else {
            str = ImString.get(R.string.app_timeline_comments_goods_head);
        }
        momentsCommentGoodsEmptyDataStateView.setTipLite(str);
        momentsCommentGoodsEmptyDataStateView.setEmptyImgIconView(ImString.get(R.string.app_timeline_comment_goods_search_empty_icon));
        momentsCommentGoodsEmptyDataStateView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        getErrorStateView().replaceNoDataHintView(momentsCommentGoodsEmptyDataStateView);
        dismissErrorStateView();
    }

    private void Q() {
        EditText editText = this.E;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
        if (!dk.d(getActivity())) {
            O();
        }
    }

    private void S(final int i, String str) {
        boolean z;
        if (this.L != null) {
            if (this.B != 0) {
                ((MomentsCommentGoodsSearchPresenter) this.B).queryNewCommentsGoodsList(this.I, str, T(), this.N);
            }
        } else if (T()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.L).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, i) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.be
                private final MomentsCommentGoodsSearchFragment b;
                private final int c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.p(this.c, (MomentsCommentGoodsViewModel) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = i;
                }
            });
        } else if (this.B != 0) {
            MomentsCommentGoodsSearchPresenter momentsCommentGoodsSearchPresenter = (MomentsCommentGoodsSearchPresenter) this.B;
            String str2 = this.I;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            momentsCommentGoodsSearchPresenter.queryCommentsGoodsList(str2, i, z);
        }
    }

    private boolean T() {
        if (this.K == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean t(com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c cVar) {
        if (cVar.e == 4) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        S(this.H, this.M);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (message0 == null) {
            return;
        }
        String str = message0.name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        char c = 65535;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 1448082472 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_comment_selected_postcard")) {
            c = 0;
        }
        if (c == 0) {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c cVar) {
        m((MomentsGoodsListResponse) cVar.f23293a, cVar.b, cVar.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(CommentPostcard commentPostcard) {
        if (commentPostcard != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(commentPostcard);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("selected_goods_list", JSONFormatUtils.toJson(arrayList));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            Message0 message0 = new Message0("moments_goods_selected_postcard");
            message0.payload = jSONObject;
            MessageCenter.getInstance().send(message0);
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(MomentsCommentGoodsViewModel momentsCommentGoodsViewModel) {
        momentsCommentGoodsViewModel.f(this.K);
    }

    private void O() {
        if (i()) {
            getActivity().getWindow().setSoftInputMode(48);
        }
        ThreadPool.getInstance().newMainHandler(ThreadBiz.PXQ).postDelayed("MomentsCommentGoodsSearchFragment#showSoftInput", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.bb

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsSearchFragment f23275a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23275a.u();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23275a = this;
            }
        }, 200L);
    }

    private void R() {
        if (i()) {
            getActivity().onBackPressed();
            getActivity().overridePendingTransition(0, R.anim.pdd_res_0x7f010068);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void d(View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091783);
        final View findViewById2 = view.findViewById(R.id.pdd_res_0x7f0908d7);
        findViewById.setOnClickListener(this);
        findViewById2.setOnClickListener(this);
        EditText editText = (EditText) view.findViewById(R.id.pdd_res_0x7f090623);
        this.E = editText;
        boolean z = true;
        editText.setFocusable(true);
        this.E.setFocusableInTouchMode(true);
        this.E.requestFocus();
        this.E.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsSearchFragment.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable != null && !TextUtils.isEmpty(editable.toString())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 8);
                MomentsCommentGoodsSearchFragment.this.dismissErrorStateView();
                MomentsCommentGoodsSearchFragment.this.G.c();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        O();
        this.E.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.aw

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsSearchFragment f23271a;

            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f23271a.x(textView, i, keyEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23271a = this;
            }
        });
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f091228);
        this.F = productListView;
        productListView.setPullRefreshEnabled(true);
        this.F.setOnRefreshListener(this);
        this.F.setLoadWhenScrollSlow(false);
        this.F.setLayoutManager(new LinearLayoutManager(getContext()));
        if (this.L == null) {
            z = false;
        }
        bm bmVar = new bm(z);
        this.G = bmVar;
        bmVar.setOnLoadMoreListener(this);
        this.F.setAdapter(this.G);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.L).h(az.f23273a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ba
            private final MomentsCommentGoodsSearchFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.v((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bb
    public void m(MomentsGoodsListResponse momentsGoodsListResponse, int i, int i2) {
        if (i()) {
            hideLoading();
            dismissErrorStateView();
            boolean z = false;
            if (momentsGoodsListResponse == null) {
                this.F.stopRefresh();
                this.G.stopLoadingMore(false);
                if (i != 0) {
                    showErrorStateView(i);
                    return;
                } else if (this.G.b()) {
                    getErrorStateView().updateState(ErrorState.EMPTY_DATA);
                    return;
                } else {
                    return;
                }
            }
            List<CommentPostcard> goodsList = momentsGoodsListResponse.getGoodsList();
            boolean isHasMore = momentsGoodsListResponse.isHasMore();
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            bm bmVar = this.G;
                            if (bmVar != null) {
                                bmVar.stopLoadingMore(false);
                            }
                            ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_base_request_fail));
                            return;
                        }
                        return;
                    }
                    this.G.stopLoadingMore(true);
                    this.G.setHasMorePage((com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) <= 0 || !isHasMore) ? false : false);
                    this.H = momentsGoodsListResponse.getOffset();
                    this.M = momentsGoodsListResponse.getCursor();
                    this.G.a(goodsList, false);
                    return;
                }
                this.F.stopRefresh();
                showErrorStateView(i);
                ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_base_request_fail));
                return;
            }
            this.F.stopRefresh();
            bm bmVar2 = this.G;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) > 0 && isHasMore) {
                z = true;
            }
            bmVar2.setHasMorePage(z);
            this.H = momentsGoodsListResponse.getOffset();
            this.M = momentsGoodsListResponse.getCursor();
            this.G.a(goodsList, true);
            if (this.G.b()) {
                getErrorStateView().updateState(ErrorState.EMPTY_DATA);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.social.common.apm.TimelineLifecycleFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        P();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.L).h(bc.f23276a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.bd
            private final MomentsCommentGoodsSearchFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.q((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091783) {
            R();
        } else if (id == R.id.pdd_res_0x7f0908d7) {
            Q();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                String props = forwardProps.getProps();
                this.J = JSONFormatUtils.a(props, "list", new TypeToken<List<CommentPostcard>>() { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsSearchFragment.1
                }.getType());
                JSONObject jSONObject = new JSONObject(props);
                this.K = jSONObject.optInt("scene_type", 0);
                this.N = jSONObject.optString("chat_group_id", com.pushsdk.a.d);
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
            }
        }
        MomentsCommentGoodsViewModel a2 = MomentsCommentGoodsViewModel.a(getContext());
        this.L = a2;
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(a2).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.av
            private final MomentsCommentGoodsSearchFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.y((MomentsCommentGoodsViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(int i, MomentsCommentGoodsViewModel momentsCommentGoodsViewModel) {
        boolean z;
        Object requestTag = requestTag();
        String str = this.I;
        String str2 = this.N;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        momentsCommentGoodsViewModel.m(requestTag, str, str2, i, 20, 4, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(MutableLiveData mutableLiveData) {
        mutableLiveData.observe(getViewLifecycleOwner(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.bf

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsSearchFragment f23277a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23277a.r((com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23277a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c cVar) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(cVar).g(bg.f23278a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ax
            private final MomentsCommentGoodsSearchFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.s((com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u() {
        if (i()) {
            showSoftInputFromWindow(getContext(), this.E);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(MutableLiveData mutableLiveData) {
        mutableLiveData.observe(getViewLifecycleOwner(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ay

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsSearchFragment f23272a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23272a.w((CommentPostcard) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23272a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public int b() {
        return R.layout.pdd_res_0x7f0c0644;
    }

    public List<CommentPostcard> n() {
        return this.J;
    }

    public int o() {
        return this.K;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        l();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        l();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }
}
