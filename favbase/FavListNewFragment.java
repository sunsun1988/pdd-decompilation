package com.xunmeng.pinduoduo.favbase;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.android_ui.swipe.SwipeMenuLayout;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_activity.service.IPagePreloadService;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.favbase.apm.FavApmViewModel;
import com.xunmeng.pinduoduo.favbase.b.a.a;
import com.xunmeng.pinduoduo.favbase.coupon.ExtendProductListView;
import com.xunmeng.pinduoduo.favbase.e.b;
import com.xunmeng.pinduoduo.favbase.entity.DiscountInfo;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;
import com.xunmeng.pinduoduo.favbase.preload.FavGoodsPreloadNewListener;
import com.xunmeng.pinduoduo.favbase.same_goods.SameGoodsEntity;
import com.xunmeng.pinduoduo.favbase.search.SearchHistoryFragment;
import com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FavListNewFragment extends PDDTabFragment implements OnRetryListener, ProductListView.OnRefreshListener, ao, com.xunmeng.pinduoduo.favbase.c.c, com.xunmeng.pinduoduo.favbase.coupon.d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14959a;
    private LinearLayout aA;
    private TextView aB;
    private ConstraintLayout aC;
    private ImpressionTracker aD;
    private ak aE;
    private FavApmViewModel aF;
    private SwipeMenuLayoutViewModel aG;
    private long aH;
    private boolean aK;
    private com.xunmeng.pinduoduo.favbase.entity.r aN;
    private boolean aO;
    private boolean aU;
    private float aV;
    private float aW;
    private View aX;
    private IconSVGView aY;
    private com.xunmeng.pinduoduo.favbase.e.b aZ;
    private View af;
    private View ag;
    private TextView ah;
    private TextView ai;
    private TextView aj;
    private TextView ak;
    private TextView al;
    private TextView am;
    private IconSVGView an;
    private TextView ao;
    private SelectedManagerFragment ap;
    private ViewGroup aq;
    private IconSVGView ar;
    private IconSVGView as;
    private ViewGroup at;
    private ViewGroup au;
    private View av;
    private FrameLayout aw;
    private LinearLayout ax;
    private LinearLayout ay;
    private TextView az;
    public View b;
    private ErrorStateView bd;
    private com.xunmeng.pinduoduo.favbase.d.a be;
    private com.xunmeng.pinduoduo.favbase.g.a bf;
    public ExtendProductListView c;
    public FavListModel d;
    public FavViewModel e;
    @EventTrackInfo(key = "page_name", value = "likes")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10034")
    private String pageSn;
    boolean f = false;
    boolean g = false;
    private boolean aI = false;
    private boolean aJ = false;
    private boolean aL = true;
    private boolean aM = false;
    private boolean aP = false;
    private boolean aQ = false;
    private boolean aR = false;
    private boolean aS = false;
    private boolean aT = false;
    private final ProductListView.c ba = new ProductListView.c(this);
    private final FavListModel.c bb = new FavListModel.c(this) { // from class: com.xunmeng.pinduoduo.favbase.r
        private final FavListNewFragment b;

        @Override // com.xunmeng.pinduoduo.favbase.model.FavListModel.c
        public void a(int i, com.xunmeng.pinduoduo.favbase.model.f fVar) {
            this.b.ab(i, fVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };
    private boolean bc = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bA */
    public void Y(DiscountInfo.a.C0640a c0640a) {
        if (com.android.efix.d.c(new Object[]{c0640a}, this, f14959a, false, 6534).f1422a || this.al == null) {
            return;
        }
        if (c0640a == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073tC", "0");
            this.al.setVisibility(8);
        } else if (c0640a.f15051a != 1) {
            if (c0640a.f15051a == -1) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, ImString.getString((int) R.string.app_favorite_discounts_see_order_page));
                this.al.setVisibility(0);
            } else if (c0640a.f15051a == -2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, ImString.getString((int) R.string.app_favorite_discounts_in_calculated));
                this.al.setVisibility(0);
            } else {
                this.al.setVisibility(8);
            }
        } else if (c0640a.c != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, com.xunmeng.pinduoduo.favbase.n.k.f(c0640a.c, getResources().getColor(R.color.pdd_res_0x7f060114)));
            this.al.setTextSize(1, 13.0f);
            float bz = bz(this.al);
            float f = this.aW;
            if (f > 0.0f && f < bz) {
                this.al.setTextSize(1, (f * 13.0f) / bz);
            }
            if (this.al.getVisibility() != 0) {
                NewEventTrackerUtils.with(getContext()).pageElSn(431168).impr().track();
            }
            this.al.setVisibility(0);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073u4", "0");
            this.al.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bB */
    public void X(Long l) {
        if (!com.android.efix.d.c(new Object[]{l}, this, f14959a, false, 6541).f1422a && l != null && this.al != null) {
            if (this.g && com.xunmeng.pinduoduo.aop_defensor.p.c(l) > 0) {
                String regularReFormatPrice = SourceReFormat.regularReFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(l));
                SpannableString spannableString = new SpannableString(ImString.getString((int) R.string.app_favorite_pay_immediately) + ImString.getString((int) R.string.app_base_rmb) + regularReFormatPrice);
                spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.pdd_res_0x7f060351)), 4, spannableString.length(), 17);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, spannableString);
                if (this.al.getVisibility() != 0) {
                    NewEventTrackerUtils.with(getContext()).pageElSn(431168).impr().track();
                }
                this.al.setVisibility(0);
            } else if (com.xunmeng.pinduoduo.aop_defensor.p.c(l) == -1) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, ImString.getString((int) R.string.app_favorite_discounts_see_order_page));
                this.al.setVisibility(0);
            } else if (com.xunmeng.pinduoduo.aop_defensor.p.c(l) == -2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, ImString.getString((int) R.string.app_favorite_discounts_in_calculated));
                this.al.setVisibility(0);
            } else {
                this.al.setVisibility(8);
            }
        }
    }

    private void bC(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f14959a, false, 6563).f1422a) {
            return;
        }
        boolean optBoolean = message0.payload.optBoolean("exitPage");
        ak akVar = this.aE;
        if (akVar != null) {
            akVar.ak();
        }
        if (optBoolean) {
            bm();
        }
    }

    private void bD(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f14959a, false, 6564).f1422a || !com.xunmeng.pinduoduo.favbase.n.a.O()) {
            return;
        }
        boolean optBoolean = message0.payload.optBoolean("isClose");
        String optString = message0.payload.optString("parentOrderSn");
        if (optBoolean && !TextUtils.isEmpty(optString) && this.aE != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073u7", "0");
            this.aE.ai(optString);
        }
    }

    private void bE(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f14959a, false, 6565).f1422a || !com.xunmeng.pinduoduo.favbase.n.a.O()) {
            return;
        }
        boolean optBoolean = message0.payload.optBoolean("isClose");
        String optString = message0.payload.optString("orderSn");
        if (optBoolean && !TextUtils.isEmpty(optString) && this.aE != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073uB", "0");
            this.aE.ai(optString);
        }
    }

    private void bF() {
        ExtendProductListView extendProductListView;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6566).f1422a && (extendProductListView = this.c) != null) {
            extendProductListView.scrollToPosition(15);
            this.c.smoothScrollToPosition(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bG */
    public void aa(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14959a, false, 6567).f1422a) {
            return;
        }
        ExtendProductListView extendProductListView = this.c;
        if (extendProductListView != null) {
            extendProductListView.setPullRefreshEnabled(!z ? 1 : 0);
        }
        ak akVar = this.aE;
        if (akVar != null) {
            akVar.D(z);
        }
    }

    private void bH() {
        TextView textView;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6568).f1422a && (textView = this.az) != null && this.d != null) {
            boolean isActivated = textView.isActivated();
            this.az.setActivated(!isActivated);
            this.d.ao(!isActivated);
        }
    }

    private void bI() {
        ak akVar;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6569).f1422a && !this.aP && (akVar = this.aE) != null) {
            this.aP = true;
            akVar.G(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bJ */
    public void ac(Integer num) {
        if (!com.android.efix.d.c(new Object[]{num}, this, f14959a, false, 6570).f1422a && num != null && this.az != null && this.aE != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 0) {
                this.az.setActivated(false);
            } else if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 1) {
                this.az.setActivated(true);
            }
            this.aE.F(num);
        }
    }

    private void bK(String str, Fragment fragment) {
        Bundle arguments;
        FragmentActivity activity;
        Intent intent;
        Bundle n;
        String string;
        if (!com.android.efix.d.c(new Object[]{str, fragment}, this, f14959a, false, 6572).f1422a && !TextUtils.isEmpty(str) && fragment != null && (arguments = fragment.getArguments()) != null && (activity = fragment.getActivity()) != null && (intent = activity.getIntent()) != null && (n = com.xunmeng.pinduoduo.aop_defensor.j.n(intent)) != null && (string = n.getString(str)) != null) {
            arguments.putString(str, string);
        }
    }

    private void bL() {
        View view;
        ViewStub viewStub;
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6591).f1422a || this.aZ != null || (view = this.af) == null || (viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f0903fc)) == null) {
            return;
        }
        viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c01e9);
        this.aZ = new com.xunmeng.pinduoduo.favbase.e.b(viewStub.inflate(), new b.c() { // from class: com.xunmeng.pinduoduo.favbase.FavListNewFragment.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14962a;

            @Override // com.xunmeng.pinduoduo.favbase.e.b.c
            public void c(com.xunmeng.pinduoduo.favbase.entity.d dVar) {
                String str;
                if (com.android.efix.d.c(new Object[]{dVar}, this, f14962a, false, 6210).f1422a) {
                    return;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("all", dVar.b)) {
                    str = ImString.getStringForAop(FavListNewFragment.this.requireActivity().getResources(), R.string.app_favorite_all_fav_goods);
                } else {
                    str = dVar.c;
                }
                if (FavListNewFragment.this.ah != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(FavListNewFragment.this.ah, str);
                }
                if (FavListNewFragment.this.aE != null) {
                    FavListNewFragment.this.aE.u(dVar);
                    FavListNewFragment.this.aE.G(true);
                    if (FavListNewFragment.this.aE.c != null) {
                        FavListNewFragment.this.aE.c.o();
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.favbase.e.b.c
            public void d() {
                if (!com.android.efix.d.c(new Object[0], this, f14962a, false, 6215).f1422a && FavListNewFragment.this.aY != null) {
                    FavListNewFragment.this.aY.setText(ImString.getString((int) R.string.app_favorite_if_e9e4));
                }
            }

            @Override // com.xunmeng.pinduoduo.favbase.e.b.c
            public void e() {
            }
        });
        NewEventTrackerUtils.with(requireActivity()).impr().pageElSn(7084533).track();
        View view2 = this.aX;
        if (view2 != null) {
            view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.favbase.FavListNewFragment.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f14963a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view3, MotionEvent motionEvent) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{view3, motionEvent}, this, f14963a, false, 6203);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        if (FavListNewFragment.this.aY != null) {
                            FavListNewFragment.this.aY.setTextColor(-6513508);
                        }
                        if (FavListNewFragment.this.ah != null) {
                            FavListNewFragment.this.ah.setTextColor(-10987173);
                        }
                    } else if (action == 1 || action == 3) {
                        if (FavListNewFragment.this.aY != null) {
                            FavListNewFragment.this.aY.setTextColor(-10987173);
                        }
                        if (FavListNewFragment.this.ah != null) {
                            FavListNewFragment.this.ah.setTextColor(-15395562);
                        }
                    }
                    return false;
                }
            });
            this.aX.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.favbase.FavListNewFragment.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f14964a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    if (com.android.efix.d.c(new Object[]{view3}, this, f14964a, false, 6207).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
                        return;
                    }
                    NewEventTrackerUtils.with(FavListNewFragment.this.requireActivity()).click().pageElSn(7084533).track();
                    if (FavListNewFragment.this.aY == null || FavListNewFragment.this.aZ == null || FavListNewFragment.this.aY.getVisibility() != 0) {
                        return;
                    }
                    if (FavListNewFragment.this.aZ.h()) {
                        FavListNewFragment.this.aZ.i(false);
                        FavListNewFragment.this.aY.setText(ImString.getString((int) R.string.app_favorite_if_e9e4));
                        return;
                    }
                    FavListNewFragment.this.aY.setText(ImString.getString((int) R.string.app_favorite_if_e9e3));
                    FavListNewFragment.this.aZ.i(true);
                    com.xunmeng.pinduoduo.favbase.k.b.a(new CMTCallback<com.xunmeng.pinduoduo.favbase.entity.e>() { // from class: com.xunmeng.pinduoduo.favbase.FavListNewFragment.5.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f14965a;

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                        /* renamed from: c */
                        public void onResponseSuccess(int i, com.xunmeng.pinduoduo.favbase.entity.e eVar) {
                            List<com.xunmeng.pinduoduo.favbase.entity.d> list;
                            if (com.android.efix.d.c(new Object[]{new Integer(i), eVar}, this, f14965a, false, 6212).f1422a || !FavListNewFragment.this.isAdded() || FavListNewFragment.this.aZ == null) {
                                return;
                            }
                            com.xunmeng.pinduoduo.favbase.e.b bVar = FavListNewFragment.this.aZ;
                            if (eVar != null) {
                                list = eVar.c();
                            } else {
                                list = null;
                            }
                            bVar.bindData(list);
                        }

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                        public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f14965a, false, 6219).f1422a) {
                                return;
                            }
                            super.onErrorWithOriginResponse(i, httpError, str);
                            if (!FavListNewFragment.this.isAdded() || FavListNewFragment.this.aZ == null) {
                                return;
                            }
                            FavListNewFragment.this.aZ.bindData(null);
                        }

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                        public void onFailure(Exception exc) {
                            if (com.android.efix.d.c(new Object[]{exc}, this, f14965a, false, 6216).f1422a) {
                                return;
                            }
                            super.onFailure(exc);
                            if (!FavListNewFragment.this.isAdded() || FavListNewFragment.this.aZ == null) {
                                return;
                            }
                            FavListNewFragment.this.aZ.bindData(null);
                        }
                    });
                }
            });
        }
    }

    private void bh(FragmentActivity fragmentActivity) {
        FavViewModel favViewModel;
        if (com.android.efix.d.c(new Object[]{fragmentActivity}, this, f14959a, false, 6463).f1422a) {
            return;
        }
        if (this.e == null && fragmentActivity != null) {
            this.e = (FavViewModel) ViewModelProviders.of(fragmentActivity).get(FavViewModel.class);
        }
        if (this.d == null && fragmentActivity != null) {
            this.d = (FavListModel) ViewModelProviders.of(fragmentActivity).get(FavListModel.class);
        }
        if (this.aG == null && fragmentActivity != null) {
            this.aG = (SwipeMenuLayoutViewModel) ViewModelProviders.of(fragmentActivity).get(SwipeMenuLayoutViewModel.class);
        }
        com.xunmeng.pinduoduo.favbase.search.a.a("fav_list", this.d);
        com.xunmeng.pinduoduo.favbase.search.a.b("fav_list", this.e);
        FavListModel favListModel = this.d;
        if (favListModel != null && (favViewModel = this.e) != null) {
            favListModel.L(favViewModel);
        }
        if (this.aF == null && fragmentActivity != null) {
            this.aF = (FavApmViewModel) ViewModelProviders.of(fragmentActivity).get(FavApmViewModel.class);
            if (!com.xunmeng.pinduoduo.favbase.n.a.b("fav_list")) {
                this.aF.setRouterTimeTimeMills(com.xunmeng.pinduoduo.app_apm_page.apm.a.a());
            }
            this.aF.setFragmentAttachedTimeMills();
        }
    }

    private void bi() {
        boolean z;
        int i;
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6467).f1422a) {
            return;
        }
        TextView textView = this.ah;
        if (textView != null) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ah, ImString.get(R.string.app_favorite_title_goods));
        }
        if (this.au != null) {
            if (com.aimi.android.common.auth.b.K()) {
                this.au.setVisibility(0);
            }
            this.au.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.s

                /* renamed from: a  reason: collision with root package name */
                private final FavListNewFragment f15217a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15217a.N(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15217a = this;
                }
            });
        }
        TextView textView2 = this.ao;
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString((int) R.string.app_favorite_pay_btn_text_ab));
        }
        ViewGroup viewGroup = this.at;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.ac

                /* renamed from: a  reason: collision with root package name */
                private final FavListNewFragment f14971a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f14971a.M(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14971a = this;
                }
            });
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.ad

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f14972a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14972a.L(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14972a = this;
            }
        };
        if (FavListModel.aa("fav_list").size() > 0) {
            z = true;
        } else {
            z = false;
        }
        IconSVGView iconSVGView = this.an;
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(onClickListener);
            IconSVGView iconSVGView2 = this.an;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            iconSVGView2.setVisibility(i);
        }
        View view = this.ag;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            this.ag.setEnabled(z);
        }
        TextView textView3 = this.am;
        if (textView3 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.format(R.string.app_favorite_selected_num_text_multi_sku, Integer.valueOf(FavListModel.aw("fav_list"))));
            this.am.setOnClickListener(onClickListener);
            this.am.setEnabled(z);
        }
        this.ao.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.ae

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f14973a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f14973a.K(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14973a = this;
            }
        });
        View view2 = this.av;
        if (view2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
        }
        ExtendProductListView extendProductListView = this.c;
        if (extendProductListView != null) {
            extendProductListView.setItemAnimator(null);
            ExtendProductListView extendProductListView2 = this.c;
            extendProductListView2.addItemDecoration(new q(extendProductListView2, this.aE.c));
            this.c.setLayoutManager(new GridLayoutManager(getContext(), 2, 1, false));
            this.c.setAdapter(this.aE.c);
            this.c.setOnRefreshListener(this.ba);
        }
        View view3 = this.b;
        if (view3 != null) {
            view3.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.af

                /* renamed from: a  reason: collision with root package name */
                private final FavListNewFragment f14974a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    this.f14974a.Z(view4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14974a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bj */
    public void Z(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f14959a, false, 6473).f1422a) {
            return;
        }
        bF();
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
    }

    private void bk() {
        FavListModel favListModel;
        int al;
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6476).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.n.w.b("click merge pay");
        if (com.xunmeng.pinduoduo.favbase.n.a.f() && (favListModel = this.d) != null && FavListModel.aw("fav_list") > (al = favListModel.al(favListModel.af()))) {
            w(ImString.format(R.string.app_favorite_max_num_buy_tips, Integer.valueOf(al)));
            return;
        }
        t();
        ak akVar = this.aE;
        if (akVar != null) {
            akVar.L(this.aH);
        }
    }

    private void bl() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6479).f1422a) {
            return;
        }
        if (this.ap == null) {
            try {
                SelectedManagerFragment selectedManagerFragment = new SelectedManagerFragment();
                this.ap = selectedManagerFragment;
                selectedManagerFragment.show(getChildFragmentManager(), (String) null);
                this.aU = true;
                IconSVGView iconSVGView = this.an;
                if (iconSVGView != null) {
                    iconSVGView.animate().rotation(90.0f).setDuration(250L).start();
                    return;
                }
                return;
            } catch (Exception e) {
                PLog.logD("FavListFragment", e.toString(), "0");
                return;
            }
        }
        t();
    }

    private void bm() {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6482).f1422a && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    private void bn() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6484).f1422a) {
            return;
        }
        try {
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            com.xunmeng.pinduoduo.favbase.e.b bVar = this.aZ;
            if (bVar != null) {
                bVar.i(false);
            }
            NewEventTrackerUtils.with(getContext()).pageElSn(1236926).click().track();
            SearchHistoryFragment searchHistoryFragment = new SearchHistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_full_screen", this.aO);
            searchHistoryFragment.setArguments(bundle);
            getChildFragmentManager().beginTransaction().setCustomAnimations(0, 0, 0, R.anim.pdd_res_0x7f010046).add(R.id.pdd_res_0x7f090536, searchHistoryFragment).addToBackStack(null).commit();
        } catch (Exception e) {
            PLog.logD("FavListNewFragment", e.toString(), "0");
        }
    }

    private void bo(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f14959a, false, 6487).f1422a) {
            return;
        }
        this.ag = view.findViewById(R.id.pdd_res_0x7f091cac);
        this.aA = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ed5);
        this.az = (TextView) view.findViewById(R.id.pdd_res_0x7f09090a);
        bq(view);
        this.ah = (TextView) view.findViewById(R.id.pdd_res_0x7f090519);
        this.at = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090dd7);
        this.au = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090f4d);
        this.ao = (TextView) view.findViewById(R.id.pdd_res_0x7f0903a5);
        this.aj = (TextView) view.findViewById(R.id.pdd_res_0x7f091c05);
        this.ak = (TextView) view.findViewById(R.id.pdd_res_0x7f091a7c);
        this.ai = (TextView) view.findViewById(R.id.pdd_res_0x7f091c06);
        this.al = (TextView) view.findViewById(R.id.pdd_res_0x7f091821);
        this.am = (TextView) view.findViewById(R.id.pdd_res_0x7f091b37);
        this.an = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091d27);
        this.av = view.findViewById(R.id.pdd_res_0x7f09165b);
        this.aw = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090de5);
        this.ax = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fc1);
        this.ay = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fc0);
        this.aq = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091656);
        this.as = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090bea);
        this.ar = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090afc);
        this.c = (ExtendProductListView) view.findViewById(R.id.pdd_res_0x7f090530);
        this.b = view.findViewById(R.id.pdd_res_0x7f090856);
        ViewGroup viewGroup = this.at;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        this.aY = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c46);
        this.aX = view.findViewById(R.id.pdd_res_0x7f09165c);
    }

    private void bp(boolean z) {
        LinearLayout linearLayout;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14959a, false, 6492).f1422a && (linearLayout = this.aA) != null && this.au != null) {
            if (z) {
                linearLayout.setVisibility(0);
                this.au.setVisibility(0);
                return;
            }
            linearLayout.setVisibility(8);
            this.au.setVisibility(8);
        }
    }

    private void bq(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f14959a, false, 6493).f1422a) {
            return;
        }
        this.aC = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090456);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09198b);
        this.aB = textView;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_favorite_manager));
            this.aB.setContentDescription(ImString.getString((int) R.string.app_favorite_manager));
        }
        LinearLayout linearLayout = this.aA;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            this.aA.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.ag

                /* renamed from: a  reason: collision with root package name */
                private final FavListNewFragment f14975a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f14975a.J(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14975a = this;
                }
            });
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090374);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.ah

                /* renamed from: a  reason: collision with root package name */
                private final FavListNewFragment f14976a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f14976a.I(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14976a = this;
                }
            });
        }
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f09069b);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.ai

                /* renamed from: a  reason: collision with root package name */
                private final FavListNewFragment f14977a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f14977a.H(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14977a = this;
                }
            });
        }
    }

    private void br() {
        com.xunmeng.pinduoduo.favbase.entity.r rVar;
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6494).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.e.b bVar = this.aZ;
        if (bVar != null) {
            bVar.i(false);
        }
        bs(!this.aI);
        if (this.aI) {
            this.aI = false;
            ConstraintLayout constraintLayout = this.aC;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            ViewGroup viewGroup = this.au;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            if (this.aM && (rVar = this.aN) != null) {
                this.aM = false;
                m(rVar);
                this.aN = null;
            } else {
                FrameLayout frameLayout = this.aw;
                if (frameLayout != null && frameLayout.getVisibility() == 8 && this.aM) {
                    this.aM = false;
                    this.aw.setVisibility(0);
                    FavListModel favListModel = this.d;
                    if (favListModel != null) {
                        favListModel.v().postValue(true);
                    }
                }
            }
            TextView textView = this.aB;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_favorite_manager));
                this.aB.setContentDescription(ImString.getString((int) R.string.app_favorite_manager));
            }
            FavListModel favListModel2 = this.d;
            if (favListModel2 != null) {
                favListModel2.an(false);
            }
            B();
            return;
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(1236925).click().track();
        this.aI = true;
        ConstraintLayout constraintLayout2 = this.aC;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.au;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.aw;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
            this.aM = true;
            this.aw.setVisibility(8);
        }
        TextView textView2 = this.aB;
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString((int) R.string.app_favorite_finish));
            this.aB.setContentDescription(ImString.getString((int) R.string.app_favorite_finish));
        }
        TextView textView3 = this.az;
        if (textView3 != null) {
            textView3.setActivated(false);
        }
        FavListModel favListModel3 = this.d;
        if (favListModel3 != null) {
            favListModel3.an(true);
        }
    }

    private void bs(boolean z) {
        ak akVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14959a, false, 6495).f1422a && (akVar = this.aE) != null) {
            akVar.V(z);
        }
    }

    private void bt() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6497).f1422a) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (this.aK && activity != null && BarUtils.n(activity.getWindow(), 0)) {
            z = true;
        } else {
            z = false;
        }
        this.aO = z;
        if (z) {
            ConstraintLayout.LayoutParams layoutParams = null;
            ViewGroup viewGroup = this.aq;
            if (viewGroup != null) {
                layoutParams = (ConstraintLayout.LayoutParams) viewGroup.getLayoutParams();
            }
            if (layoutParams != null) {
                layoutParams.topMargin = ScreenUtil.getStatusBarHeight(getContext());
            }
            ViewGroup viewGroup2 = this.aq;
            if (viewGroup2 != null) {
                viewGroup2.setLayoutParams(layoutParams);
            }
            if (activity instanceof BaseActivity) {
                ((BaseActivity) activity).changeStatusBarColor(0, true);
            }
        }
    }

    private void bu() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6498).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.n.v.a().c();
        com.xunmeng.pinduoduo.favbase.d.a aVar = this.be;
        if (aVar != null) {
            aVar.e();
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(18897).impr().track();
        if (this.aE.c != null) {
            this.aE.c.k = this.bb;
        }
        ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(this.c, this.aE.c, this.aE.c));
        this.aD = impressionTracker;
        impressionTracker.startTracking();
    }

    private void bv() {
        FavListModel favListModel;
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6506).f1422a || (favListModel = this.d) == null) {
            return;
        }
        favListModel.u().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.aj

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f14978a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f14978a.m((com.xunmeng.pinduoduo.favbase.entity.r) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14978a = this;
            }
        });
        this.d.z().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.t

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f15259a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15259a.Y((DiscountInfo.a.C0640a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15259a = this;
            }
        });
        this.d.w().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.u

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f15260a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15260a.W((Long) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15260a = this;
            }
        });
        this.d.C().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.v

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f15261a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15261a.G((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15261a = this;
            }
        });
        this.d.A().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.w

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f15268a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15268a.F((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15268a = this;
            }
        });
        this.d.E().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.x

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f15269a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15269a.ac((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15269a = this;
            }
        });
        this.d.D().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.y

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f15270a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15270a.aa(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) obj));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15270a = this;
            }
        });
        this.d.y().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.z

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f15271a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15271a.X((Long) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15271a = this;
            }
        });
        this.d.H().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.aa

            /* renamed from: a  reason: collision with root package name */
            private final FavListNewFragment f14969a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f14969a.E((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14969a = this;
            }
        });
        this.d.B().observe(this, new Observer<Boolean>() { // from class: com.xunmeng.pinduoduo.favbase.FavListNewFragment.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14961a;

            @Override // android.arch.lifecycle.Observer
            /* renamed from: c */
            public void onChanged(Boolean bool) {
                if (com.android.efix.d.c(new Object[]{bool}, this, f14961a, false, 6193).f1422a) {
                    return;
                }
                FavListNewFragment.this.d.ah(true);
                if (bool == Boolean.FALSE && FavListNewFragment.this.d.P()) {
                    FavListNewFragment.this.d.Q(false);
                    if (FavListNewFragment.this.aE != null) {
                        FavListNewFragment.this.aE.K();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bw */
    public void W(Long l) {
        boolean z;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{l}, this, f14959a, false, 6521).f1422a || l == null) {
            return;
        }
        String regularReFormatPrice = SourceReFormat.regularReFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(l));
        int bx = (int) bx(regularReFormatPrice);
        if (this.aj != null) {
            if (com.xunmeng.pinduoduo.favbase.n.a.R()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.aj, com.xunmeng.pinduoduo.favbase.n.k.i(regularReFormatPrice, bx, 15));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.aj, regularReFormatPrice);
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.p.c(l) == 0) {
            ak akVar = this.aE;
            if (akVar != null) {
                akVar.T();
                if (com.xunmeng.pinduoduo.favbase.n.a.p()) {
                    this.aE.ag();
                }
            }
            FavListModel favListModel = this.d;
            if (favListModel != null) {
                com.xunmeng.pinduoduo.favbase.n.g.j(favListModel);
                this.d.x().postValue(null);
            }
        }
        this.aH = com.xunmeng.pinduoduo.aop_defensor.p.c(l);
        if (FavListModel.aa("fav_list").size() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        View view = this.ag;
        if (view != null) {
            view.setEnabled(z);
        }
        TextView textView = this.am;
        if (textView != null) {
            textView.setEnabled(this.g);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, ImString.format(R.string.app_favorite_selected_num_text_multi_sku, Integer.valueOf(FavListModel.aw("fav_list"))));
        IconSVGView iconSVGView = this.an;
        if (iconSVGView != null) {
            if (!this.g) {
                i = 8;
            }
            iconSVGView.setVisibility(i);
        }
        if (!this.g) {
            TextView textView2 = this.al;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            t();
        }
    }

    private float bx(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f14959a, false, 6525);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= 7) {
            TextView textView = this.aj;
            if (textView != null) {
                textView.setTextSize(1, 21.0f);
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= 9) {
            TextView textView2 = this.aj;
            if (textView2 != null) {
                textView2.setTextSize(1, 18.0f);
                return 18.0f;
            }
        } else {
            return by(str);
        }
        return 21.0f;
    }

    private float by(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f14959a, false, 6528);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        TextView textView = this.am;
        float f = 21.0f;
        if (textView != null && this.ak != null && this.ai != null && this.aj != null) {
            float bz = this.aV - ((bz(textView) + bz(this.ak)) + bz(this.ai));
            this.aj.setTextSize(1, 21.0f);
            float measureText = this.aj.getPaint().measureText(str);
            if (bz > 0.0f && bz < measureText) {
                float f2 = (bz * 21.0f) / measureText;
                if (com.xunmeng.pinduoduo.favbase.n.a.R() && f2 < 15.0f) {
                    f = 15.0f;
                } else {
                    f = f2;
                }
                this.aj.setTextSize(1, f);
            }
        }
        return f;
    }

    private float bz(TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView}, this, f14959a, false, 6531);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        CharSequence text = textView.getText();
        if (text != null) {
            String charSequence = text.toString();
            if (!TextUtils.isEmpty(charSequence)) {
                return textView.getPaint().measureText(charSequence);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public boolean A() {
        com.xunmeng.pinduoduo.favbase.e.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6589);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        IconSVGView iconSVGView = this.aY;
        if (iconSVGView == null || iconSVGView.getVisibility() != 0 || (bVar = this.aZ) == null) {
            return false;
        }
        return !com.xunmeng.pinduoduo.favbase.entity.d.g(bVar.b);
    }

    public void B() {
        IconSVGView iconSVGView;
        com.xunmeng.pinduoduo.favbase.e.b bVar;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6590).f1422a && (iconSVGView = this.aY) != null && iconSVGView.getVisibility() == 0 && (bVar = this.aZ) != null && !com.xunmeng.pinduoduo.favbase.entity.d.g(bVar.b)) {
            FavListAdapter favListAdapter = null;
            ak akVar = this.aE;
            if (akVar != null) {
                favListAdapter = akVar.c;
            }
            if (favListAdapter != null) {
                if (favListAdapter.N()) {
                    favListAdapter.O();
                } else {
                    favListAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void S(boolean z) {
        TextView textView;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14959a, false, 6585).f1422a) {
            return;
        }
        ap.c(this, z);
        boolean A = com.xunmeng.pinduoduo.favbase.n.a.A();
        Logger.logI("FavListNewFragment", "title category sab=" + z + ",ab=" + A, "0");
        if (!A) {
            return;
        }
        IconSVGView iconSVGView = this.aY;
        if (iconSVGView != null) {
            if (!z) {
                i = 4;
            }
            iconSVGView.setVisibility(i);
        }
        if (z && this.af != null) {
            bL();
            com.xunmeng.pinduoduo.favbase.e.b bVar = this.aZ;
            if (bVar != null && com.xunmeng.pinduoduo.favbase.entity.d.g(bVar.b) && (textView = this.ah) != null) {
                textView.setText(R.string.app_favorite_all_fav_goods);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void T(com.xunmeng.pinduoduo.favbase.entity.l lVar) {
        com.xunmeng.pinduoduo.favbase.d.a aVar;
        if (!com.android.efix.d.c(new Object[]{lVar}, this, f14959a, false, 6587).f1422a && (aVar = this.be) != null) {
            aVar.b(getContext(), lVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void checkPreRender() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6504).f1422a) {
            return;
        }
        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.PddUI, "BaseFragment#checkPreRender") { // from class: com.xunmeng.pinduoduo.favbase.FavListNewFragment.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14960a;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14960a, false, 6196);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (FavListNewFragment.this.bc && com.xunmeng.pinduoduo.favbase.n.a.I()) {
                    FavListNewFragment.this.bc = false;
                } else {
                    com.xunmeng.pinduoduo.prerender.b.f().a(FavListNewFragment.this);
                }
                if (Router.hasRoute("PAGE_PRELOAD_ROUTER")) {
                    ((IPagePreloadService) Router.build("PAGE_PRELOAD_ROUTER").getGlobalService(IPagePreloadService.class)).onPageIdleToPreload(FavListNewFragment.this);
                }
                return false;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter<ao> createPresenter() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6426);
        if (c.f1422a) {
            return (MvpBasePresenter) c.b;
        }
        FragmentActivity activity = getActivity();
        bh(activity);
        if (this.aE == null) {
            bg(activity);
        }
        return this.aE;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void dismissErrorStateView() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6518).f1422a || !isAdded()) {
            return;
        }
        ErrorStateView errorStateView = this.bd;
        if (errorStateView != null && errorStateView.getVisibility() == 0) {
            bp(true);
        }
        super.dismissErrorStateView();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f14959a, false, 6439);
        if (c.f1422a) {
            return (View) c.b;
        }
        FavApmViewModel favApmViewModel = this.aF;
        if (favApmViewModel != null) {
            favApmViewModel.setFragmentInitViewStartTimeMills();
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c01f4, viewGroup, false);
        this.af = inflate;
        bo(inflate);
        bi();
        this.aF.setFragmentInitViewEndTimeMills();
        return this.af;
    }

    public void k() {
        this.aR = true;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void l(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f14959a, false, 6600).f1422a) {
            return;
        }
        ap.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void m(com.xunmeng.pinduoduo.favbase.entity.r rVar) {
        if (com.android.efix.d.c(new Object[]{rVar}, this, f14959a, false, 6545).f1422a || !isAdded()) {
            return;
        }
        if (this.aI && rVar != null && !rVar.f()) {
            this.aM = true;
            this.aN = rVar;
            return;
        }
        Context context = getContext();
        if (context != null) {
            this.d.v().postValue(Boolean.valueOf(com.xunmeng.pinduoduo.favbase.n.ab.b(rVar, context, this.aw, this.ax, this.ay, getChildFragmentManager(), this, this, this.d)));
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void n(int i, IDialog.OnClickListener onClickListener) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), onClickListener}, this, f14959a, false, 6548).f1422a) {
            return;
        }
        DialogHelper.showContentWithBottomTwoBtn(getActivity(), true, ImString.getString(R.string.app_favorite_determine_delete_goods, Integer.valueOf(i)), ImString.getString((int) R.string.app_favorite_cancel), ab.f14970a, ImString.getString((int) R.string.app_favorite_cancel_fav), onClickListener, null, null);
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void o() {
        ExtendProductListView extendProductListView;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6549).f1422a && (extendProductListView = this.c) != null) {
            extendProductListView.stopRefresh();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f14959a, false, 6446).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        bv();
        if (this.aJ && this.aE != null) {
            if (com.xunmeng.pinduoduo.favbase.n.a.f()) {
                this.aE.H();
            } else {
                this.aE.P();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        ak akVar;
        if (com.android.efix.d.c(new Object[]{context}, this, f14959a, false, 6432).f1422a) {
            return;
        }
        super.onAttach(context);
        if (!com.xunmeng.pinduoduo.favbase.n.a.b("fav_list") && (akVar = this.aE) != null) {
            akVar.G(false);
        }
        generateListId();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6553);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        BaseFragment baseFragment = (BaseFragment) getChildFragmentManager().findFragmentById(R.id.pdd_res_0x7f090536);
        BaseFragment baseFragment2 = (BaseFragment) getChildFragmentManager().findFragmentById(R.id.pdd_res_0x7f090537);
        if (t()) {
            return true;
        }
        if (baseFragment2 != null) {
            return baseFragment2.onBackPressed();
        }
        if (baseFragment != null) {
            return baseFragment.onBackPressed();
        }
        if (com.xunmeng.pinduoduo.favbase.n.a.C() && this.aI) {
            this.aA.performClick();
            return true;
        }
        com.xunmeng.pinduoduo.favbase.g.a aVar = this.bf;
        if (aVar != null && aVar.c(getContext())) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14959a, false, 6576).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            ImpressionTracker impressionTracker = this.aD;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
                return;
            }
            return;
        }
        ImpressionTracker impressionTracker2 = this.aD;
        if (impressionTracker2 != null) {
            impressionTracker2.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{bundle}, this, f14959a, false, 6435).f1422a) {
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps != null && com.xunmeng.pinduoduo.aop_defensor.l.R("pdd_favorite_immersive", forwardProps.getType())) {
                z = true;
            } else {
                z = false;
            }
            this.aK = z;
        }
        registerEvent(BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.LOGIN_CANCEL, BotMessageConstants.FAVORITE_CHANED, "PDDUpdateFavoriteNotification", "mall_take_coupon_notify_goods_fav", "cancel_select_all", "KPDDMallSkuChanged", "onOrderCreatedEvent", "grpLiteGroupMounted", "grpLitePaidGroupMounted", "shoppingCartMonthCouponClosed");
        if (bundle != null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073sX", "0");
            this.aJ = bundle.getBoolean("is_recreate", false);
            FavListModel favListModel = this.d;
            if (favListModel != null) {
                favListModel.w().postValue(Long.valueOf(bundle.getLong("total_price", 0L)));
            }
        }
        bK("pre_fav_load_param_rec_list_id", this);
        ak akVar = this.aE;
        if (akVar != null) {
            akVar.j = getArguments();
            if (!this.aQ) {
                this.aQ = true;
                ak akVar2 = this.aE;
                if (akVar2 != null) {
                    akVar2.w();
                }
            }
        }
        if (com.xunmeng.pinduoduo.favbase.n.a.b("fav_list")) {
            bI();
        }
        FavApmViewModel favApmViewModel = this.aF;
        if (favApmViewModel != null) {
            favApmViewModel.setFragmentCreatedTimeMills();
        }
        int displayWidth = ScreenUtil.getDisplayWidth(getContext());
        this.aV = displayWidth - com.xunmeng.pinduoduo.favbase.f.a.aa;
        this.aW = displayWidth - com.xunmeng.pinduoduo.favbase.f.a.Z;
        this.be = new com.xunmeng.pinduoduo.favbase.d.a(this);
        com.xunmeng.pinduoduo.favbase.g.a aVar = new com.xunmeng.pinduoduo.favbase.g.a();
        this.bf = aVar;
        ak akVar3 = this.aE;
        if (akVar3 != null) {
            akVar3.t(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6515).f1422a) {
            return;
        }
        super.onDestroy();
        com.xunmeng.pinduoduo.favbase.n.a.D();
        ak akVar = this.aE;
        if (akVar != null) {
            akVar.X();
        }
        if (AbTest.instance().isFlowControl("ab_goods_fav_fix_leak_5980", false)) {
            com.xunmeng.pinduoduo.favbase.search.a.a("fav_list", null);
            com.xunmeng.pinduoduo.favbase.search.a.b("fav_list", null);
        }
        ExtendProductListView extendProductListView = this.c;
        if (extendProductListView != null) {
            extendProductListView.setAdapter(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14959a, false, 6574).f1422a) {
            return;
        }
        super.onHiddenChanged(z);
        if (z) {
            SelectedManagerFragment selectedManagerFragment = this.ap;
            if (selectedManagerFragment != null) {
                selectedManagerFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        SelectedManagerFragment selectedManagerFragment2 = this.ap;
        if (selectedManagerFragment2 != null && this.aU) {
            selectedManagerFragment2.showNow(getChildFragmentManager(), null);
            this.aU = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14959a, false, 6598).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        ak akVar;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6501).f1422a && (akVar = this.aE) != null) {
            akVar.K();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6503).f1422a) {
            return;
        }
        hideLoading();
        if (com.xunmeng.pinduoduo.favbase.n.a.I()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073tw", "0");
            com.xunmeng.pinduoduo.prerender.b.f().a(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        IconSVGView iconSVGView;
        FavListModel favListModel;
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6508).f1422a) {
            return;
        }
        super.onResume();
        if (!this.aL && !this.aR && !this.aT && (favListModel = this.d) != null) {
            FavListModel.ax("fav_list", this, favListModel);
        }
        if (this.aR) {
            if (this.aS && (iconSVGView = this.aY) != null && iconSVGView.getVisibility() == 0) {
                TextView textView = this.ah;
                if (textView != null) {
                    textView.setText(R.string.app_favorite_all_fav_goods);
                }
                com.xunmeng.pinduoduo.favbase.e.b bVar = this.aZ;
                if (bVar != null) {
                    bVar.j();
                    ak akVar = this.aE;
                    if (akVar != null) {
                        akVar.u(this.aZ.b);
                    }
                }
            }
            bF();
            ak akVar2 = this.aE;
            if (akVar2 != null) {
                akVar2.K();
            }
            this.aR = false;
        } else if (this.aT) {
            this.aT = false;
            ak akVar3 = this.aE;
            if (akVar3 != null) {
                akVar3.ae();
            }
        }
        this.aS = false;
        this.aL = false;
        FavApmViewModel favApmViewModel = this.aF;
        if (favApmViewModel != null) {
            favApmViewModel.setFragmentResumedTimeMills();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        ak akVar;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6455).f1422a && (akVar = this.aE) != null) {
            akVar.K();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f14959a, false, 6543).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        Long l = null;
        FavListModel favListModel = this.d;
        if (favListModel != null) {
            l = favListModel.w().getValue();
        }
        if (l != null) {
            bundle.putLong("total_price", com.xunmeng.pinduoduo.aop_defensor.p.c(l));
        }
        bundle.putBoolean("is_recreate", true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6510).f1422a) {
            return;
        }
        super.onStart();
        if (this.f && com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.aimi.android.common.e.d.a().j("jsCommonKey_batchOrdered"))) {
            com.aimi.android.common.e.d.a().l().putString("jsCommonKey_batchOrdered", "0").apply();
            ak akVar = this.aE;
            if (akVar != null) {
                akVar.N();
            }
        }
        this.f = false;
        ak akVar2 = this.aE;
        if (akVar2 != null) {
            akVar2.R();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6513).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.d.a aVar = this.be;
        if (aVar != null) {
            aVar.f();
        }
        this.f = true;
        SwipeMenuLayout swipeMenuLayout = null;
        SwipeMenuLayoutViewModel swipeMenuLayoutViewModel = this.aG;
        if (swipeMenuLayoutViewModel != null) {
            swipeMenuLayout = swipeMenuLayoutViewModel.a();
        }
        if (swipeMenuLayout != null) {
            swipeMenuLayout.b();
        }
        super.onStop();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, f14959a, false, 6442).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        bu();
        bt();
        FavListModel favListModel = this.d;
        if (favListModel != null) {
            favListModel.O();
        }
        if (this.aE != null) {
            if (com.xunmeng.pinduoduo.favbase.n.a.f()) {
                this.aE.H();
            } else {
                this.aE.P();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void p() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6550).f1422a) {
            return;
        }
        if (this.aE != null) {
            generateListId();
            this.aE.C(getListId());
        }
        ImpressionTracker impressionTracker = this.aD;
        if (impressionTracker != null) {
            impressionTracker.startTracking(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void q(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14959a, false, 6551).f1422a || this.b == null) {
            return;
        }
        if (i >= com.xunmeng.pinduoduo.favbase.f.b.f15080a) {
            if (this.b.getVisibility() == 8) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.b, 0);
            }
        } else if (this.b.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.b, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.TagFactory
    public Object requestTag() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6580);
        if (c.f1422a) {
            return c.b;
        }
        Object requestTag = super.requestTag();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073uE\u0005\u0007%s", "0", requestTag);
        return requestTag;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14959a, false, 6450).f1422a || !isAdded()) {
            return;
        }
        super.showErrorStateView(i);
        ErrorStateView errorStateView = getErrorStateView();
        this.bd = errorStateView;
        if (errorStateView == null) {
            return;
        }
        errorStateView.setOnRetryListener(this);
        this.bd.setRequestFailedHint(ImString.getString((int) R.string.app_favorite_system_busy));
        this.bd.setRequestFailedDrawableResource(R.drawable.pdd_res_0x7f070208);
        bp(false);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, f14959a, false, 6599).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6554);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.ap != null) {
            IconSVGView iconSVGView = this.an;
            if (iconSVGView != null) {
                iconSVGView.animate().rotation(0.0f).setDuration(250L).start();
            }
            this.ap.i();
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void u() {
        SelectedManagerFragment selectedManagerFragment;
        if (!com.android.efix.d.c(new Object[0], this, f14959a, false, 6555).f1422a && (selectedManagerFragment = this.ap) != null) {
            if (selectedManagerFragment.getFragmentManager() != null) {
                this.ap.dismissAllowingStateLoss();
            }
            this.aU = false;
            this.ap = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public int v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6556);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int[] iArr = new int[2];
        View view = getView();
        if (view != null) {
            view.findViewById(R.id.pdd_res_0x7f091caf).getLocationInWindow(iArr);
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + com.xunmeng.pinduoduo.favbase.f.a.c;
    }

    @Override // com.xunmeng.pinduoduo.favbase.c.a
    public void w(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f14959a, false, 6557).f1422a || !isAdded()) {
            return;
        }
        ActivityToastUtil.cancelActivityToast(getActivity());
        ActivityToastUtil.showActivityToast(getActivity(), str);
    }

    @Override // com.xunmeng.pinduoduo.favbase.c.c
    public void x(int i) {
        ak akVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14959a, false, 6582).f1422a && isAdded() && (akVar = this.aE) != null && i == 0) {
            akVar.af();
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public String y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6601);
        if (c.f1422a) {
            return (String) c.b;
        }
        return ap.b(this);
    }

    @Override // com.xunmeng.pinduoduo.favbase.coupon.d
    public String z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14959a, false, 6584);
        if (c.f1422a) {
            return (String) c.b;
        }
        LinkedHashMap<String, com.xunmeng.pinduoduo.favbase.model.f> aa = FavListModel.aa("fav_list");
        if (aa.isEmpty()) {
            return null;
        }
        Set<Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.f>> entrySet = aa.entrySet();
        StringBuilder sb = new StringBuilder("[");
        for (Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.f> entry : entrySet) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                sb.append(key);
                sb.append(",");
            }
        }
        int length = sb.length();
        if (length > 1) {
            sb.delete(length - 1, length);
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bM */
    public void ab(final int i, final com.xunmeng.pinduoduo.favbase.model.f fVar) {
        boolean z;
        ak akVar;
        SkuInfo skuInfo;
        if (com.android.efix.d.c(new Object[]{new Integer(i), fVar}, this, f14959a, false, 6593).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.favbase.n.a.B()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073v7", "0");
            return;
        }
        com.xunmeng.pinduoduo.favbase.e.b bVar = this.aZ;
        if (bVar != null && !com.xunmeng.pinduoduo.aop_defensor.l.R("all", bVar.b.b)) {
            z = false;
        } else {
            z = true;
        }
        if (z && (akVar = this.aE) != null && akVar.c != null) {
            if (com.xunmeng.pinduoduo.favbase.n.a.F()) {
                Object z2 = this.aE.c.z(i);
                if ((z2 instanceof FavGoodsNew) && this.aE.c.Q().containsKey(((FavGoodsNew) z2).getGoodsId())) {
                    return;
                }
            }
            int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_goods_fav_back_rec_goods_count", GalerieService.APPID_C), 3);
            Map<String, a.b> P = this.aE.c.P();
            int M = com.xunmeng.pinduoduo.aop_defensor.l.M(P);
            if (M >= e) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073vd\u0005\u0007%d", "0", Integer.valueOf(M));
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.h(P, fVar.b) != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ve", "0");
            } else {
                JSONArray jSONArray = new JSONArray();
                int i2 = i + 20;
                for (int i3 = i - 20; i3 < i2; i3++) {
                    Object z3 = this.aE.c.z(i3);
                    if (z3 instanceof FavGoodsNew) {
                        String goodsId = ((FavGoodsNew) z3).getGoodsId();
                        if (!TextUtils.equals(fVar.b, goodsId)) {
                            jSONArray.put(goodsId);
                        }
                    }
                }
                CommonListIdProvider commonListIdProvider = new CommonListIdProvider();
                commonListIdProvider.generateListId();
                final String listId = commonListIdProvider.getListId();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("goods_id", fVar.b);
                    jSONObject.put("list_id", listId);
                    jSONObject.put("collected_goods_list", jSONArray);
                    jSONObject.put("price", String.valueOf(fVar.D));
                    List<SkuInfo> O = fVar.O();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(O) > 0 && (skuInfo = (SkuInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(O, 0)) != null && !TextUtils.isEmpty(skuInfo.getSkuId())) {
                        jSONObject.put("sku_id", skuInfo.getSkuId());
                        jSONObject.put("price", skuInfo.getSkuPrice());
                    }
                } catch (JSONException e2) {
                    Logger.e("FavListNewFragment", e2);
                }
                String str = fVar.k;
                if (TextUtils.isEmpty(str)) {
                    str = fVar.j;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.O()) > 0) {
                    String skuThumbUrl = ((SkuInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(fVar.O(), 0)).getSkuThumbUrl();
                    if (!TextUtils.isEmpty(skuThumbUrl)) {
                        str = skuThumbUrl;
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONObject.put("image_url", str);
                    } catch (JSONException e3) {
                        Logger.e("FavListNewFragment", e3);
                    }
                }
                HttpCall.get().url(com.xunmeng.pinduoduo.aj.b.i("/api/imalgo-l2/collect/goods_rec", null)).params(jSONObject.toString()).method("POST").callback(new CMTCallback<com.xunmeng.pinduoduo.favbase.b.a.a>() { // from class: com.xunmeng.pinduoduo.favbase.FavListNewFragment.6

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f14966a;

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: f */
                    public void onResponseSuccess(int i4, com.xunmeng.pinduoduo.favbase.b.a.a aVar) {
                        a.b bVar2;
                        if (!com.android.efix.d.c(new Object[]{new Integer(i4), aVar}, this, f14966a, false, 6217).f1422a && FavListNewFragment.this.isAdded() && aVar != null && (bVar2 = aVar.f15002a) != null && !bVar2.e().isEmpty()) {
                            bVar2.f(fVar.b);
                            bVar2.b = listId;
                            FavListNewFragment.this.aE.c.n(i, bVar2);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onErrorWithOriginResponse(int i4, HttpError httpError, String str2) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i4), httpError, str2}, this, f14966a, false, 6221).f1422a) {
                            return;
                        }
                        super.onErrorWithOriginResponse(i4, httpError, str2);
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        if (com.android.efix.d.c(new Object[]{exc}, this, f14966a, false, 6224).f1422a) {
                            return;
                        }
                        super.onFailure(exc);
                    }
                }).build().execute();
            }
        }
    }

    private void bg(FragmentActivity fragmentActivity) {
        Intent intent;
        if (com.android.efix.d.c(new Object[]{fragmentActivity}, this, f14959a, false, 6457).f1422a) {
            return;
        }
        ForwardProps forwardProps = getForwardProps();
        String str = "fav_list";
        String str2 = "10034";
        String str3 = null;
        String str4 = com.pushsdk.a.d;
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(StringUtil.getNonNullString(forwardProps.getProps()));
                str = a2.optString("scene_id", "fav_list");
                str2 = a2.optString("page_sn", "10034");
                FavGoodsPreloadNewListener.parseToTransParamsIfNeeded(a2);
                str3 = a2.optString("trans_params");
                str4 = a2.optString("anchor_goods_id", com.pushsdk.a.d);
            } catch (JSONException e) {
                PLog.e("FavListNewFragment", e);
            }
        }
        String str5 = str;
        String str6 = str2;
        String str7 = str4;
        FavListModel favListModel = this.d;
        if (favListModel != null) {
            favListModel.aE(str6);
        }
        FavListModel favListModel2 = this.d;
        if (favListModel2 == null) {
            favListModel2 = new FavListModel();
        }
        FavListModel favListModel3 = favListModel2;
        FavViewModel favViewModel = this.e;
        if (favViewModel == null) {
            favViewModel = new FavViewModel();
        }
        this.aE = new ak(favListModel3, favViewModel, null, str5, str6, (JsonElement) JSONFormatUtils.fromJson(str3, JsonElement.class), "fav_list", str7);
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null) {
            this.aE.r = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "fav_pre_load_time");
        }
    }

    public String C() {
        com.xunmeng.pinduoduo.favbase.e.b bVar = this.aZ;
        if (bVar != null) {
            return bVar.b.f15060a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(String str) {
        com.xunmeng.pinduoduo.favbase.d.a aVar = this.be;
        if (aVar != null) {
            aVar.a(getContext(), str, this.am);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(Boolean bool) {
        ak akVar = this.aE;
        if (akVar != null) {
            akVar.E();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(Integer num) {
        if (this.aE != null) {
            if (com.xunmeng.pinduoduo.favbase.n.a.f()) {
                this.aE.H();
            } else {
                this.aE.P();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(View view) {
        ak akVar = this.aE;
        if (akVar != null) {
            akVar.S();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        boolean z;
        JSONArray jSONArray;
        FavViewModel favViewModel;
        FavListAdapter favListAdapter;
        int i = 1;
        if (com.android.efix.d.c(new Object[]{message0}, this, f14959a, false, 6558).f1422a || !isAdded()) {
            return;
        }
        String str = message0.name;
        int i2 = 2;
        int i3 = -1;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -859326464:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDUpdateFavoriteNotification")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -707447101:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "cancel_select_all")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -630930416:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_CANCEL)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -619219183:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.FAVORITE_CHANED)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -530192072:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "grpLitePaidGroupMounted")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -415090975:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "onOrderCreatedEvent")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 294215368:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mall_take_coupon_notify_goods_fav")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 375367116:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "grpLiteGroupMounted")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 691642384:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "KPDDMallSkuChanged")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 936206346:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "shoppingCartMonthCouponClosed")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                bC(message0);
                return;
            case 1:
                bE(message0);
                return;
            case 2:
                bD(message0);
                return;
            case 3:
                int optInt = message0.payload.optInt("type");
                if (optInt == 0) {
                    onPullRefresh();
                    bp(true);
                    return;
                } else if (optInt == 1) {
                    com.xunmeng.pinduoduo.api_login.b.a.a().b().a(getActivity());
                    return;
                } else {
                    return;
                }
            case 4:
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            case 5:
                JSONObject jSONObject = message0.payload;
                if (jSONObject != null) {
                    int optInt2 = jSONObject.optInt("type", -1);
                    String optString = jSONObject.optString("goods_id");
                    if (optInt2 == 1) {
                        ak akVar = this.aE;
                        if (akVar != null) {
                            FavViewModel favViewModel2 = this.e;
                            if (favViewModel2 != null) {
                                akVar.O(favViewModel2.d(optString).getValue());
                            }
                            if (this.aE.c != null) {
                                this.aE.c.D(this.aI);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (optInt2 == 0) {
                        this.aS = true;
                        k();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                boolean z2 = false;
                JSONObject jSONObject2 = message0.payload;
                if (jSONObject2 != null) {
                    JSONArray optJSONArray = jSONObject2.optJSONArray("selected_goods_list");
                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("unselected_goods_list");
                    if (optJSONArray != null) {
                        this.aT = optJSONArray.length() > 0;
                    }
                    if (optJSONArray2 != null && !this.aT) {
                        if (optJSONArray2.length() > 0) {
                            z2 = true;
                        }
                        this.aT = z2;
                    }
                    ak akVar2 = this.aE;
                    if (akVar2 != null) {
                        akVar2.ad(optJSONArray, optJSONArray2);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                JSONObject jSONObject3 = message0.payload;
                if (jSONObject3 != null) {
                    JSONArray optJSONArray3 = jSONObject3.optJSONArray("changes");
                    if (optJSONArray3 != null) {
                        int i4 = 0;
                        boolean z3 = false;
                        while (i4 < optJSONArray3.length()) {
                            JSONObject optJSONObject = optJSONArray3.optJSONObject(i4);
                            if (optJSONObject != null) {
                                int optInt3 = optJSONObject.optInt(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, i3);
                                String optString2 = optJSONObject.optString("goods_id", com.pushsdk.a.d);
                                int optInt4 = optJSONObject.optInt("add_to_cart");
                                if (!TextUtils.isEmpty(optString2)) {
                                    if (optInt3 == i2) {
                                        ak akVar3 = this.aE;
                                        if (akVar3 != null && (favViewModel = this.e) != null) {
                                            akVar3.O(favViewModel.d(optString2).getValue());
                                        }
                                    } else {
                                        com.xunmeng.pinduoduo.favbase.model.f fVar = null;
                                        if (optInt3 == i && optInt4 == i) {
                                            boolean containsKey = FavListModel.aa("fav_list").containsKey(String.valueOf(optString2));
                                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("goods_info");
                                            if (optJSONObject2 != null) {
                                                long optLong = optJSONObject2.optLong("sku_id");
                                                long optLong2 = optJSONObject2.optLong("group_id");
                                                jSONArray = optJSONArray3;
                                                long optInt5 = optJSONObject2.optInt("selected_number");
                                                int optInt6 = optJSONObject2.optInt("like_from");
                                                if (this.d != null) {
                                                    if (FavListModel.av("fav_list") < this.d.b) {
                                                        SkuInfo skuInfo = new SkuInfo();
                                                        skuInfo.setSkuId(String.valueOf(optLong));
                                                        skuInfo.amount = optInt5;
                                                        if (containsKey) {
                                                            com.xunmeng.pinduoduo.favbase.model.f fVar2 = FavListModel.aa("fav_list").get(String.valueOf(optString2));
                                                            if (fVar2 != null) {
                                                                fVar2.O().add(skuInfo);
                                                            }
                                                        } else {
                                                            ArrayList arrayList = new ArrayList();
                                                            arrayList.add(skuInfo);
                                                            com.xunmeng.pinduoduo.favbase.model.f fVar3 = new com.xunmeng.pinduoduo.favbase.model.f(arrayList, "fav_list");
                                                            fVar3.i = optInt6;
                                                            fVar3.b = String.valueOf(optString2);
                                                            fVar3.x = optLong2;
                                                            FavListModel.aa("fav_list").put(optString2, fVar3);
                                                        }
                                                    } else if (!TextUtils.isEmpty(this.d.e)) {
                                                        ActivityToastUtil.showActivityToast(getActivity(), this.d.e);
                                                    }
                                                }
                                            } else {
                                                jSONArray = optJSONArray3;
                                                if (this.d != null) {
                                                    if (FavListModel.av("fav_list") < this.d.b) {
                                                        if (!containsKey) {
                                                            FavViewModel favViewModel3 = this.e;
                                                            if (favViewModel3 != null) {
                                                                fVar = favViewModel3.d(optString2).getValue();
                                                            }
                                                            if (fVar == null) {
                                                                fVar = new com.xunmeng.pinduoduo.favbase.model.f(Collections.singletonList(new SkuInfo()), "fav_list");
                                                                fVar.b = String.valueOf(optString2);
                                                            }
                                                            fVar.U();
                                                            FavListModel.aa("fav_list").put(optString2, fVar);
                                                        }
                                                    } else if (!TextUtils.isEmpty(this.d.e)) {
                                                        ActivityToastUtil.showActivityToast(getActivity(), this.d.e);
                                                    }
                                                }
                                            }
                                            z3 = true;
                                        } else {
                                            jSONArray = optJSONArray3;
                                            if (optInt4 == 0 && FavListModel.aa("fav_list").containsKey(optString2)) {
                                                FavViewModel favViewModel4 = this.e;
                                                if (favViewModel4 != null) {
                                                    fVar = favViewModel4.d(optString2).getValue();
                                                }
                                                if (fVar != null && com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.O()) > 0) {
                                                    SkuInfo skuInfo2 = (SkuInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(fVar.O(), 0);
                                                    if (skuInfo2 != null && !TextUtils.isEmpty(skuInfo2.getSkuId())) {
                                                        FavListModel favListModel = this.d;
                                                        if (favListModel != null) {
                                                            favListModel.as(this).m(fVar);
                                                        }
                                                    } else {
                                                        FavListModel.aa("fav_list").remove(optString2);
                                                    }
                                                } else {
                                                    FavListModel.aa("fav_list").remove(optString2);
                                                }
                                            }
                                        }
                                        i4++;
                                        optJSONArray3 = jSONArray;
                                        i = 1;
                                        i2 = 2;
                                        i3 = -1;
                                    }
                                }
                            }
                            jSONArray = optJSONArray3;
                            i4++;
                            optJSONArray3 = jSONArray;
                            i = 1;
                            i2 = 2;
                            i3 = -1;
                        }
                        z = z3;
                    } else {
                        z = false;
                    }
                    int optInt7 = jSONObject3.optInt("need_refresh");
                    if (z || optInt7 == 1) {
                        k();
                        return;
                    }
                    return;
                }
                return;
            case '\b':
            default:
                return;
            case '\t':
                TextView textView = this.az;
                if (textView != null) {
                    textView.setActivated(false);
                }
                FavListModel favListModel2 = this.d;
                if (favListModel2 != null) {
                    favListModel2.E().postValue(2);
                    return;
                }
                return;
            case '\n':
                String optString3 = message0.payload.optString("goods_id");
                ak akVar4 = this.aE;
                if (akVar4 == null || (favListAdapter = akVar4.c) == null) {
                    return;
                }
                Map<String, a.b> P = favListAdapter.P();
                if (P.containsKey(optString3)) {
                    for (Map.Entry<String, a.b> entry : P.entrySet()) {
                        favListAdapter.R(entry.getValue());
                    }
                }
                P.clear();
                if (com.xunmeng.pinduoduo.favbase.n.a.F()) {
                    Map<String, SameGoodsEntity> Q = favListAdapter.Q();
                    if (Q.containsKey(optString3)) {
                        for (Map.Entry<String, SameGoodsEntity> entry2 : Q.entrySet()) {
                            favListAdapter.R(entry2.getValue());
                        }
                    }
                    Q.clear();
                    return;
                }
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(View view) {
        bH();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(View view) {
        br();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(View view) {
        bk();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(View view) {
        bl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(View view) {
        bm();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(View view) {
        bn();
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public FavListModel r() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public FavViewModel s() {
        return this.e;
    }
}
