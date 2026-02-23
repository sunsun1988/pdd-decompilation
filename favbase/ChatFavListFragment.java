package com.xunmeng.pinduoduo.favbase;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2;
import com.xunmeng.pinduoduo.favbase.entity.DiscountInfo;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;
import com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatFavListFragment extends PDDTabFragment implements OnRetryListener, ProductListView.OnRefreshListener, ao, com.xunmeng.pinduoduo.favbase.c.c, FavListModel.b {
    private boolean V;
    private View W;
    private View X;
    private View Y;
    private View Z;

    /* renamed from: a  reason: collision with root package name */
    public View f14949a;
    private com.xunmeng.pinduoduo.favbase.entity.r aB;
    private boolean aE;
    private Boolean aF;
    private TextView aa;
    private TextView ab;
    private TextView ac;
    private TextView af;
    private TextView ag;
    private TextView ah;
    private IconSVGView ai;
    private TextView aj;
    private TextView ak;
    private SelectedManagerFragment al;
    private ViewGroup am;
    private View an;
    private FrameLayout ao;
    private LinearLayout ap;
    private LinearLayout aq;
    private TextView ar;
    private LinearLayout as;
    private TextView at;
    private ImpressionTracker au;
    private ak av;
    private long aw;
    public ProductListView b;
    public FavListModel c;
    public FavViewModel d;
    @EventTrackInfo(key = "is_refactor", value = "true")
    private String isRefactor;
    boolean e = false;
    @EventTrackInfo(key = "page_name", value = "chat_cart")
    private String pageName = "chat_cart";
    @EventTrackInfo(key = "page_sn", value = "23259")
    private String pageSn = "23259";
    private String U = "chat_list";
    private boolean ax = false;
    private boolean ay = false;
    private boolean az = true;
    private boolean aA = false;
    private boolean aC = false;
    private boolean aD = false;
    protected String f = "chat_fav_list";
    protected String g = com.pushsdk.a.d;
    protected String k = com.pushsdk.a.d;

    private void aR() {
        this.aD = true;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public int v() {
        View findViewById;
        int[] iArr = new int[2];
        View view = getView();
        if (view != null && (findViewById = view.findViewById(R.id.pdd_res_0x7f091caf)) != null) {
            findViewById.getLocationInWindow(iArr);
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + com.xunmeng.pinduoduo.favbase.f.a.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aH() {
        TextView textView = this.aa;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_chat_payment_title));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aI() {
        TextView textView = this.aa;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_favorite_title_mall_other_goods));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aK(boolean z) {
        FavListAdapter favListAdapter;
        com.xunmeng.pinduoduo.favbase.entity.r rVar;
        this.ax = z;
        if (!z) {
            TextView textView = this.at;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_favorite_cancel));
                this.at.setContentDescription(ImString.get(R.string.app_favorite_cancel));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Y, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.X, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Z, 8);
            if (this.aA && (rVar = this.aB) != null) {
                this.aA = false;
                m(rVar);
                this.aB = null;
            } else if (this.ao.getVisibility() == 8 && this.aA) {
                this.aA = false;
                this.ao.setVisibility(0);
                FavListModel favListModel = this.c;
                if (favListModel != null) {
                    favListModel.v().postValue(true);
                }
            }
        } else {
            TextView textView2 = this.at;
            if (textView2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_favorite_multi_select));
                this.at.setContentDescription(ImString.get(R.string.app_favorite_multi_select));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Y, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Z, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.X, 8);
            if (this.ao.getVisibility() == 0) {
                this.aA = true;
                this.ao.setVisibility(8);
            }
        }
        ak akVar = this.av;
        if (akVar != null && (favListAdapter = akVar.c) != null) {
            favListAdapter.I(true ^ this.ax);
        }
    }

    private void aL() {
        TextView textView = this.aa;
        if (textView != null) {
            textView.setVisibility(0);
            if (com.xunmeng.pinduoduo.aop_defensor.l.t(this.aa.getText()) == 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.aa, ImString.get(R.string.app_favorite_title_chat));
            }
        }
        com.xunmeng.pinduoduo.favbase.n.v.a().c();
        View findViewById = this.am.findViewById(R.id.pdd_res_0x7f090dfc);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.favbase.ChatFavListFragment.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ChatFavListFragment.this.finish();
                }
            });
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(18897).impr().track();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.aj, ImString.getString((int) R.string.app_favorite_pay_btn_text_ab));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.a

            /* renamed from: a  reason: collision with root package name */
            private final ChatFavListFragment f14967a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14967a.F(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14967a = this;
            }
        };
        this.ai.setOnClickListener(onClickListener);
        this.ah.setOnClickListener(onClickListener);
        this.aj.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.b

            /* renamed from: a  reason: collision with root package name */
            private final ChatFavListFragment f15001a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15001a.E(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15001a = this;
            }
        });
        this.ak.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.d

            /* renamed from: a  reason: collision with root package name */
            private final ChatFavListFragment f15035a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15035a.D(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15035a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.an, 8);
        ProductListView productListView = this.b;
        if (productListView != null && this.av != null) {
            productListView.setItemAnimator(null);
            this.b.addItemDecoration(new com.xunmeng.pinduoduo.favbase.view.c(this.av.c));
            this.b.setLayoutManager(new GridLayoutManager(getContext(), 2, 1, false));
            this.b.setAdapter(this.av.c);
            this.b.setOnRefreshListener(this);
        }
        this.f14949a.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.e

            /* renamed from: a  reason: collision with root package name */
            private final ChatFavListFragment f15041a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15041a.C(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15041a = this;
            }
        });
        ak akVar = this.av;
        if (akVar != null) {
            ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(this.b, akVar.c, this.av.c));
            this.au = impressionTracker;
            impressionTracker.startTracking();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aM */
    public void Q(Long l) {
        boolean z;
        boolean z2;
        int i;
        ak akVar;
        boolean z3;
        boolean z4 = true;
        if (this.aF == null) {
            if (this.c != null) {
                if (FavListModel.av(this.f) >= this.c.b) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.aF = Boolean.valueOf(z3);
            }
        } else {
            if (this.c != null && FavListModel.av(this.f) >= this.c.b) {
                z = true;
            } else {
                z = false;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(this.aF) != z) {
                this.aF = Boolean.valueOf(z);
                ak akVar2 = this.av;
                if (akVar2 != null && akVar2.c != null) {
                    this.av.c.notifyDataSetChanged();
                }
            }
        }
        if (l == null) {
            return;
        }
        String regularReFormatPrice = SourceReFormat.regularReFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(l));
        aN(regularReFormatPrice);
        if (com.xunmeng.pinduoduo.aop_defensor.p.c(l) == 0 && (akVar = this.av) != null) {
            akVar.T();
        }
        this.aw = com.xunmeng.pinduoduo.aop_defensor.p.c(l);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ac, regularReFormatPrice);
        TextView textView = this.ah;
        if (FavListModel.aa(this.f).size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        textView.setEnabled(z2);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ah, ImString.format(R.string.app_favorite_selected_num_text_multi_sku, Integer.valueOf(FavListModel.aw(this.f))));
        IconSVGView iconSVGView = this.ai;
        if (FavListModel.aa(this.f).size() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        if (FavListModel.aa(this.f).size() <= 0) {
            z4 = false;
        }
        this.e = z4;
        if (!z4) {
            this.ag.setVisibility(8);
        }
        this.ak.setVisibility(0);
        if (FavListModel.aa(this.f).values().size() >= 2) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, ImString.getString((int) R.string.app_favorite_combine_send));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, ImString.getString((int) R.string.app_favorite_send));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aO */
    public void O(DiscountInfo.a.C0640a c0640a) {
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073tb", "0");
        this.ag.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aP */
    public void P(Long l) {
        if (l == null) {
            return;
        }
        if (this.e && com.xunmeng.pinduoduo.aop_defensor.p.c(l) > 0) {
            String regularReFormatPrice = SourceReFormat.regularReFormatPrice(com.xunmeng.pinduoduo.aop_defensor.p.c(l));
            SpannableString spannableString = new SpannableString(ImString.getString((int) R.string.app_favorite_pay_immediately) + ImString.getString((int) R.string.app_base_rmb) + regularReFormatPrice);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.pdd_res_0x7f060351)), 4, spannableString.length(), 17);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, spannableString);
            if (this.ag.getVisibility() != 0) {
                NewEventTrackerUtils.with(getContext()).pageElSn(431168).impr().track();
            }
            this.ag.setVisibility(0);
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.c(l) == -1) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, ImString.getString((int) R.string.app_favorite_discounts_see_order_page));
            this.ag.setVisibility(0);
        } else if (com.xunmeng.pinduoduo.aop_defensor.p.c(l) == -2) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, ImString.getString((int) R.string.app_favorite_discounts_in_calculated));
            this.ag.setVisibility(0);
        } else {
            this.ag.setVisibility(8);
        }
    }

    private void aQ() {
        ProductListView productListView = this.b;
        if (productListView != null) {
            productListView.scrollToPosition(15);
            this.b.smoothScrollToPosition(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(View view) {
        if (this.al == null) {
            try {
                SelectedManagerFragment selectedManagerFragment = new SelectedManagerFragment();
                this.al = selectedManagerFragment;
                selectedManagerFragment.show(getChildFragmentManager(), (String) null);
                this.aE = true;
                this.ai.animate().rotation(90.0f).setDuration(250L).start();
                return;
            } catch (Exception e) {
                PLog.logD("FavListFragment", e.toString(), "0");
                return;
            }
        }
        t();
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void l(String str) {
        if (this.aa != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aa, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void o() {
        ProductListView productListView = this.b;
        if (productListView != null) {
            productListView.stopRefresh();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        ak akVar = this.av;
        if (akVar != null) {
            akVar.K();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        FavViewModel favViewModel;
        int i;
        com.xunmeng.pinduoduo.favbase.model.f fVar;
        com.xunmeng.pinduoduo.favbase.model.f fVar2;
        if (!isAdded()) {
            return;
        }
        String str = message0.name;
        int i2 = -1;
        int i3 = 2;
        boolean z = false;
        int i4 = 1;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -859326464:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDUpdateFavoriteNotification")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -775575329:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -707447101:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "cancel_select_all")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -630930416:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_CANCEL)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -619219183:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.FAVORITE_CHANED)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 132374240:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "message_chat_payment_send_goods_card_notify")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 294215368:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mall_take_coupon_notify_goods_fav")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1299289573:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "OrderCreatedNotification")) {
                    c = 7;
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
                int optInt = message0.payload.optInt("type");
                if (optInt == 0) {
                    onPullRefresh();
                    Q(null);
                    return;
                } else if (optInt == 1) {
                    com.xunmeng.pinduoduo.api_login.b.a.a().b().a(getActivity());
                    return;
                } else {
                    return;
                }
            case 1:
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            case 2:
                JSONObject jSONObject = message0.payload;
                if (jSONObject != null) {
                    int optInt2 = jSONObject.optInt("type", -1);
                    String optString = jSONObject.optString("goods_id");
                    if (optInt2 != 1) {
                        if (optInt2 == 0) {
                            aR();
                            return;
                        }
                        return;
                    }
                    ak akVar = this.av;
                    if (akVar == null || (favViewModel = this.d) == null) {
                        return;
                    }
                    akVar.O(favViewModel.d(optString).getValue());
                    return;
                }
                return;
            case 3:
                JSONObject jSONObject2 = message0.payload;
                if (jSONObject2 != null) {
                    JSONArray optJSONArray = jSONObject2.optJSONArray("changes");
                    if (optJSONArray != null) {
                        int i5 = 0;
                        boolean z2 = false;
                        while (i5 < optJSONArray.length()) {
                            JSONObject optJSONObject = optJSONArray.optJSONObject(i5);
                            if (optJSONObject != null) {
                                int optInt3 = optJSONObject.optInt(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, i2);
                                String optString2 = optJSONObject.optString("goods_id", com.pushsdk.a.d);
                                int optInt4 = optJSONObject.optInt("add_to_cart");
                                if (!TextUtils.isEmpty(optString2)) {
                                    if (optInt3 == i3) {
                                        ak akVar2 = this.av;
                                        if (akVar2 != null) {
                                            akVar2.O(this.d.d(optString2).getValue());
                                        }
                                    } else {
                                        if (optInt3 == i4 && optInt4 == i4) {
                                            boolean containsKey = FavListModel.aa(this.f).containsKey(String.valueOf(optString2));
                                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("goods_info");
                                            if (optJSONObject2 != null) {
                                                long optLong = optJSONObject2.optLong("sku_id");
                                                long optLong2 = optJSONObject2.optLong("group_id");
                                                i = i5;
                                                long optInt5 = optJSONObject2.optInt("selected_number");
                                                int optInt6 = optJSONObject2.optInt("like_from");
                                                if (this.c != null) {
                                                    if (FavListModel.av(this.f) < this.c.b) {
                                                        SkuInfo skuInfo = new SkuInfo();
                                                        skuInfo.setSkuId(String.valueOf(optLong));
                                                        skuInfo.amount = optInt5;
                                                        if (containsKey) {
                                                            com.xunmeng.pinduoduo.favbase.model.f fVar3 = FavListModel.aa(this.f).get(String.valueOf(optString2));
                                                            if (fVar3 != null) {
                                                                fVar3.O().add(skuInfo);
                                                            }
                                                        } else {
                                                            ArrayList arrayList = new ArrayList();
                                                            arrayList.add(skuInfo);
                                                            com.xunmeng.pinduoduo.favbase.model.f fVar4 = new com.xunmeng.pinduoduo.favbase.model.f(arrayList, this.f);
                                                            fVar4.i = optInt6;
                                                            fVar4.b = String.valueOf(optString2);
                                                            fVar4.x = optLong2;
                                                            FavListModel.aa(this.f).put(optString2, fVar4);
                                                        }
                                                    } else if (!TextUtils.isEmpty(this.c.e)) {
                                                        ActivityToastUtil.showActivityToast(getActivity(), this.c.e);
                                                    }
                                                }
                                            } else {
                                                i = i5;
                                                if (this.c != null) {
                                                    if (FavListModel.av(this.f) < this.c.b) {
                                                        if (!containsKey) {
                                                            FavViewModel favViewModel2 = this.d;
                                                            if (favViewModel2 != null) {
                                                                fVar2 = favViewModel2.d(optString2).getValue();
                                                            } else {
                                                                fVar2 = null;
                                                            }
                                                            if (fVar2 == null) {
                                                                fVar2 = new com.xunmeng.pinduoduo.favbase.model.f(Collections.singletonList(new SkuInfo()), this.f);
                                                                fVar2.b = String.valueOf(optString2);
                                                            }
                                                            fVar2.U();
                                                            FavListModel.aa(this.f).put(optString2, fVar2);
                                                        }
                                                    } else if (!TextUtils.isEmpty(this.c.e)) {
                                                        ActivityToastUtil.showActivityToast(getActivity(), this.c.e);
                                                    }
                                                }
                                            }
                                            z2 = true;
                                        } else {
                                            i = i5;
                                            if (optInt4 == 0 && FavListModel.aa(this.f).containsKey(optString2)) {
                                                FavViewModel favViewModel3 = this.d;
                                                if (favViewModel3 != null) {
                                                    fVar = favViewModel3.d(optString2).getValue();
                                                } else {
                                                    fVar = null;
                                                }
                                                if (fVar != null && com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.O()) > 0) {
                                                    SkuInfo skuInfo2 = (SkuInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(fVar.O(), 0);
                                                    if (skuInfo2 != null && !TextUtils.isEmpty(skuInfo2.getSkuId())) {
                                                        FavListModel favListModel = this.c;
                                                        if (favListModel != null) {
                                                            favListModel.as(this).m(fVar);
                                                        }
                                                    } else {
                                                        FavListModel.aa(this.f).remove(optString2);
                                                    }
                                                } else {
                                                    FavListModel.aa(this.f).remove(optString2);
                                                }
                                            }
                                        }
                                        i5 = i + 1;
                                        i2 = -1;
                                        i3 = 2;
                                        i4 = 1;
                                    }
                                }
                            }
                            i = i5;
                            i5 = i + 1;
                            i2 = -1;
                            i3 = 2;
                            i4 = 1;
                        }
                        z = z2;
                    }
                    int optInt7 = jSONObject2.optInt("need_refresh");
                    if (z || optInt7 == 1) {
                        aR();
                        return;
                    }
                    return;
                }
                return;
            case 4:
            default:
                return;
            case 5:
                this.ar.setActivated(false);
                FavListModel favListModel2 = this.c;
                if (favListModel2 != null) {
                    favListModel2.E().postValue(2);
                    return;
                }
                return;
            case 6:
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Search, "ChatFavListFragment#onReceive#sendGoodsCardNotify", new Runnable(this) { // from class: com.xunmeng.pinduoduo.favbase.c

                    /* renamed from: a  reason: collision with root package name */
                    private final ChatFavListFragment f15011a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15011a.R();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15011a = this;
                    }
                }, 1000L);
                return;
            case 7:
                PLog.logI("ChatFavListFragment", "chat payment received order creat message:" + message0.payload, "0");
                if (message0.payload == null || !TextUtils.equals("5", message0.payload.optString("source_channel")) || TextUtils.isEmpty(this.g) || !TextUtils.equals(this.g, message0.payload.optString("mall_id"))) {
                    return;
                }
                this.k = message0.payload.optString("order_sn");
                PLog.logI("ChatFavListFragment", "chat payment received order creat message:getordersn:" + this.k, "0");
                FavListModel favListModel3 = this.c;
                if (favListModel3 != null) {
                    favListModel3.at();
                }
                ak akVar3 = this.av;
                if (akVar3 != null && akVar3.c != null) {
                    this.av.c.notifyDataSetChanged();
                }
                NewEventTrackerUtils.with(getActivity()).pageElSn(691996).append("order_sn", this.k).append("mall_id", this.g).click().track();
                return;
            case '\b':
                PLog.logI("ChatFavListFragment", "chat payment received paid:" + message0.payload, "0");
                if (message0.payload == null || TextUtils.isEmpty(this.k) || !TextUtils.equals(this.k, message0.payload.optString("order_sn"))) {
                    return;
                }
                int optInt8 = message0.payload.optInt("pay_status");
                PLog.logI("ChatFavListFragment", "chat payment received paid pay_status:" + optInt8, "0");
                if (2 == optInt8) {
                    NewEventTrackerUtils.with(getActivity()).pageElSn(692009).append("order_sn", this.k).append("mall_id", this.g).click().track();
                    finish();
                    return;
                }
                return;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        ak akVar = this.av;
        if (akVar != null) {
            akVar.K();
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void p() {
        if (this.av != null) {
            generateListId();
            this.av.C(getListId());
        }
        ImpressionTracker impressionTracker = this.au;
        if (impressionTracker != null) {
            impressionTracker.startTracking(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void q(int i) {
        boolean z;
        if (i >= com.xunmeng.pinduoduo.favbase.f.b.f15080a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.f14949a.getVisibility() == 8) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f14949a, 0);
            }
        } else if (this.f14949a.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f14949a, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public boolean t() {
        if (this.al != null) {
            this.ai.animate().rotation(0.0f).setDuration(250L).start();
            this.al.i();
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void u() {
        SelectedManagerFragment selectedManagerFragment = this.al;
        if (selectedManagerFragment != null) {
            if (selectedManagerFragment.getFragmentManager() != null) {
                this.al.dismissAllowingStateLoss();
            }
            this.aE = false;
            this.al = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.model.FavListModel.b
    public void z() {
        if (this.ax) {
            aK(false);
        }
    }

    private void aG(View view) {
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e6c);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c0200);
            viewStub.inflate();
        }
        this.Y = view.findViewById(R.id.pdd_res_0x7f09063e);
        this.X = view.findViewById(R.id.pdd_res_0x7f091cac);
        this.as = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ed5);
        this.ar = (TextView) view.findViewById(R.id.pdd_res_0x7f09090a);
        this.aa = (TextView) view.findViewById(R.id.pdd_res_0x7f090519);
        this.aj = (TextView) view.findViewById(R.id.pdd_res_0x7f0903a5);
        this.ak = (TextView) view.findViewById(R.id.pdd_res_0x7f0903ab);
        this.ac = (TextView) view.findViewById(R.id.pdd_res_0x7f091c05);
        this.af = (TextView) view.findViewById(R.id.pdd_res_0x7f091a7c);
        this.ab = (TextView) view.findViewById(R.id.pdd_res_0x7f091c06);
        this.ag = (TextView) view.findViewById(R.id.pdd_res_0x7f091821);
        this.ah = (TextView) view.findViewById(R.id.pdd_res_0x7f091b37);
        this.ai = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091d27);
        this.an = view.findViewById(R.id.pdd_res_0x7f09165b);
        this.ao = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090de5);
        this.ap = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fc1);
        this.aq = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fc0);
        this.am = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091656);
        this.b = (ProductListView) view.findViewById(R.id.pdd_res_0x7f090530);
        this.f14949a = view.findViewById(R.id.pdd_res_0x7f090856);
        if (this.as != null) {
            aJ(view);
        }
        ProductListView productListView = this.b;
        if (productListView != null) {
            productListView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.favbase.ChatFavListFragment.1
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    LinearLayoutManager linearLayoutManager;
                    super.onScrolled(recyclerView, i, i2);
                    if (i2 > 0 && ChatFavListFragment.this.V) {
                        return;
                    }
                    if ((i2 >= 0 || ChatFavListFragment.this.V) && (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()) != null && ChatFavListFragment.this.av != null) {
                        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        FavListAdapter favListAdapter = ChatFavListFragment.this.av.c;
                        if (favListAdapter != null && favListAdapter.H(findFirstVisibleItemPosition)) {
                            if (i2 > 0) {
                                ChatFavListFragment.this.V = true;
                                ChatFavListFragment.this.aI();
                            }
                        } else if (i2 < 0) {
                            ChatFavListFragment.this.V = false;
                            ChatFavListFragment.this.aH();
                        }
                    }
                }

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    super.onScrollStateChanged(recyclerView, i);
                }
            });
        }
    }

    private void aJ(View view) {
        this.at = (TextView) view.findViewById(R.id.pdd_res_0x7f09198b);
        this.Z = view.findViewById(R.id.pdd_res_0x7f090dfc);
        LinearLayout linearLayout = this.as;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            this.as.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.favbase.ChatFavListFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (com.xunmeng.pinduoduo.util.aa.a()) {
                        return;
                    }
                    ChatFavListFragment chatFavListFragment = ChatFavListFragment.this;
                    chatFavListFragment.aK(!chatFavListFragment.ax);
                }
            });
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.X, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.Y, 8);
        if (this.at != null) {
            aK(FavListModel.aa(this.f).isEmpty());
        }
    }

    private void aN(String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= 7) {
            this.ac.setTextSize(1, 21.0f);
            this.ab.setTextSize(1, 13.0f);
            this.af.setTextSize(1, 13.0f);
            this.ah.setTextSize(1, 14.0f);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= 9) {
            this.ac.setTextSize(1, 18.0f);
            this.ab.setTextSize(1, 12.0f);
            this.af.setTextSize(1, 12.0f);
            this.ah.setTextSize(1, 13.0f);
        } else {
            this.ac.setTextSize(1, 15.0f);
            this.ab.setTextSize(1, 11.0f);
            this.af.setTextSize(1, 11.0f);
            this.ah.setTextSize(1, 12.0f);
        }
    }

    private void aS(String str, Fragment fragment) {
        Bundle arguments;
        FragmentActivity activity;
        Intent intent;
        Bundle n;
        String string;
        if (!TextUtils.isEmpty(str) && fragment != null && (arguments = fragment.getArguments()) != null && (activity = fragment.getActivity()) != null && (intent = activity.getIntent()) != null && (n = com.xunmeng.pinduoduo.aop_defensor.j.n(intent)) != null && (string = n.getString(str)) != null) {
            arguments.putString(str, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(Boolean bool) {
        ak akVar;
        if (com.xunmeng.pinduoduo.favbase.n.a.h() && (akVar = this.av) != null) {
            akVar.E();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(Integer num) {
        if (com.xunmeng.pinduoduo.favbase.n.a.g()) {
            ak akVar = this.av;
            if (akVar != null) {
                akVar.H();
                return;
            }
            return;
        }
        ak akVar2 = this.av;
        if (akVar2 != null) {
            akVar2.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view) {
        aQ();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.f14949a, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int aw = FavListModel.aw(this.f);
        if (aw <= 0) {
            ActivityToastUtil.showActivityToast(getActivity(), ImString.getString((int) R.string.app_favorite_please_select_goods));
            return;
        }
        ArrayList arrayList = new ArrayList(FavListModel.aa(this.f).values());
        NewEventTrackerUtils.with(getActivity()).pageElSn(2496759).append("mall_id", ((com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0)).ah()).click().track();
        if (aw > 1) {
            ArrayList arrayList2 = new ArrayList();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) == 1) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(((com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0)).O());
                while (V.hasNext()) {
                    SkuInfo skuInfo = (SkuInfo) V.next();
                    ChatGoodsModelV2 chatGoodsModelV2 = (ChatGoodsModelV2) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0)), ChatGoodsModelV2.class);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0) != null && TextUtils.isEmpty(chatGoodsModelV2.goods_id)) {
                        chatGoodsModelV2 = ((com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0)).aa();
                    }
                    chatGoodsModelV2.selected_sku_list = Collections.singletonList(skuInfo.skuFavToChat());
                    arrayList2.add(chatGoodsModelV2);
                }
            } else {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                while (V2.hasNext()) {
                    arrayList2.add(((com.xunmeng.pinduoduo.favbase.model.f) V2.next()).aa());
                }
            }
            new com.xunmeng.pinduoduo.favbase.chat.combinePay2.d(getContext(), arrayList2, new com.xunmeng.pinduoduo.favbase.chat.combinePay2.b() { // from class: com.xunmeng.pinduoduo.favbase.ChatFavListFragment.4
                @Override // com.xunmeng.pinduoduo.favbase.chat.combinePay2.b
                public void b(List<String> list) {
                    if (ChatFavListFragment.this.c != null) {
                        ChatFavListFragment.this.c.at();
                    }
                }
            }).d().c(((com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0)).ah());
            return;
        }
        new com.xunmeng.pinduoduo.favbase.chat.combinePay2.c(getContext(), this, ((com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0)).aa(), new com.xunmeng.pinduoduo.favbase.chat.combinePay2.b() { // from class: com.xunmeng.pinduoduo.favbase.ChatFavListFragment.5
            @Override // com.xunmeng.pinduoduo.favbase.chat.combinePay2.b
            public void b(List<String> list) {
                if (ChatFavListFragment.this.c != null) {
                    ChatFavListFragment.this.c.at();
                }
            }
        }).e().d(((com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0)).ah());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(View view) {
        FavListModel favListModel;
        int al;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.n.w.b("click merge pay");
        if (com.xunmeng.pinduoduo.favbase.n.a.g() && (favListModel = this.c) != null && FavListModel.aw(this.f) > (al = favListModel.al(favListModel.af()))) {
            w(ImString.format(R.string.app_favorite_max_num_buy_tips, Integer.valueOf(al)));
            return;
        }
        t();
        ak akVar = this.av;
        if (akVar != null) {
            akVar.L(this.aw);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        FragmentActivity activity = getActivity();
        if (this.d == null && activity != null) {
            this.d = (FavViewModel) ViewModelProviders.of(activity).get(FavViewModel.class);
        }
        if (this.c == null && activity != null) {
            this.c = (FavListModel) ViewModelProviders.of(activity).get(FavListModel.class);
        }
        FavListModel favListModel = this.c;
        if (favListModel != null) {
            favListModel.L(this.d);
            this.c.J(this);
        }
        if (this.av == null) {
            ForwardProps forwardProps = getForwardProps();
            JsonElement jsonElement = null;
            if (forwardProps != null) {
                try {
                    JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(StringUtil.getNonNullString(forwardProps.getProps()));
                    this.c.aD(this.U);
                    this.c.aE(this.pageSn);
                    jsonElement = (JsonElement) JSONFormatUtils.fromJson(a2.optString("trans_params"), JsonElement.class);
                } catch (JSONException e) {
                    PLog.e("ChatFavListFragment", e);
                }
            }
            JsonElement jsonElement2 = (JsonElement) JSONFormatUtils.fromJson(jsonElement, JsonElement.class);
            String i = com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement2, "mall_id");
            if (!TextUtils.isEmpty(i)) {
                this.f = i + com.aimi.android.common.auth.b.g();
                this.g = i;
            }
            this.c.K(this.f);
            com.xunmeng.pinduoduo.favbase.search.a.a(this.f, this.c);
            com.xunmeng.pinduoduo.favbase.search.a.b(this.f, this.d);
            FavListModel favListModel2 = this.c;
            FavViewModel favViewModel = this.d;
            if (favViewModel == null) {
                favViewModel = new FavViewModel();
            }
            this.av = new ak(favListModel2, favViewModel, null, this.U, this.pageSn, jsonElement2, this.f, null);
        }
        return this.av;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void dismissErrorStateView() {
        if (!isAdded()) {
            return;
        }
        super.dismissErrorStateView();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c01eb, viewGroup, false);
        this.W = inflate;
        aG(inflate);
        return this.W;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void m(com.xunmeng.pinduoduo.favbase.entity.r rVar) {
        if (!isAdded()) {
            return;
        }
        if (this.ax && rVar != null && !rVar.f()) {
            this.aA = true;
            this.aB = rVar;
            return;
        }
        Context context = getContext();
        if (context != null) {
            this.c.v().postValue(Boolean.valueOf(com.xunmeng.pinduoduo.favbase.n.ab.b(rVar, context, this.ao, this.ap, this.aq, getChildFragmentManager(), null, this, this.c)));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        FavListModel favListModel = this.c;
        if (favListModel != null) {
            favListModel.u().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.f

                /* renamed from: a  reason: collision with root package name */
                private final ChatFavListFragment f15078a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f15078a.m((com.xunmeng.pinduoduo.favbase.entity.r) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15078a = this;
                }
            });
            this.c.z().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.g

                /* renamed from: a  reason: collision with root package name */
                private final ChatFavListFragment f15081a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f15081a.O((DiscountInfo.a.C0640a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15081a = this;
                }
            });
            this.c.w().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.h

                /* renamed from: a  reason: collision with root package name */
                private final ChatFavListFragment f15083a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f15083a.Q((Long) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15083a = this;
                }
            });
            this.c.C().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.i

                /* renamed from: a  reason: collision with root package name */
                private final ChatFavListFragment f15150a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f15150a.B((Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15150a = this;
                }
            });
            this.c.A().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.j

                /* renamed from: a  reason: collision with root package name */
                private final ChatFavListFragment f15151a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f15151a.A((Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15151a = this;
                }
            });
        }
        this.c.y().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.k

            /* renamed from: a  reason: collision with root package name */
            private final ChatFavListFragment f15152a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15152a.P((Long) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15152a = this;
            }
        });
        if (this.ay && this.av != null) {
            if (com.xunmeng.pinduoduo.favbase.n.a.g()) {
                this.av.H();
            } else {
                this.av.P();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ak akVar = this.av;
        if (akVar != null) {
            akVar.G(false);
        }
        generateListId();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (t()) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        if (z) {
            ImpressionTracker impressionTracker = this.au;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
                return;
            }
            return;
        }
        ImpressionTracker impressionTracker2 = this.au;
        if (impressionTracker2 != null) {
            impressionTracker2.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.overridePendingTransition(R.anim.pdd_res_0x7f010002, R.anim.pdd_res_0x7f010004);
        }
        registerEvent(BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.LOGIN_CANCEL, BotMessageConstants.FAVORITE_CHANED, "PDDUpdateFavoriteNotification", "mall_take_coupon_notify_goods_fav", "cancel_select_all", "message_chat_payment_send_goods_card_notify", BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION, "OrderCreatedNotification");
        if (bundle != null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073sA", "0");
            this.ay = bundle.getBoolean("is_recreate", false);
            FavListModel favListModel = this.c;
            if (favListModel != null) {
                favListModel.w().postValue(Long.valueOf(bundle.getLong("total_price", 0L)));
            }
        }
        aS("pre_fav_load_param_rec_list_id", this);
        ak akVar = this.av;
        if (akVar != null) {
            akVar.j = getArguments();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.W = super.onCreateView(layoutInflater, viewGroup, bundle);
        showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT.name);
        return this.W;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.favbase.n.a.D();
        if (AbTest.instance().isFlowControl("ab_chat_goods_fav_fix_leak_5980", false)) {
            com.xunmeng.pinduoduo.favbase.search.a.a(this.f, null);
            com.xunmeng.pinduoduo.favbase.search.a.b(this.f, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.overridePendingTransition(0, R.anim.pdd_res_0x7f010003);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            SelectedManagerFragment selectedManagerFragment = this.al;
            if (selectedManagerFragment != null) {
                selectedManagerFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        SelectedManagerFragment selectedManagerFragment2 = this.al;
        if (selectedManagerFragment2 != null && this.aE) {
            selectedManagerFragment2.showNow(getChildFragmentManager(), null);
            this.aE = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        FavListModel favListModel;
        super.onResume();
        if (!this.az && !this.aD && (favListModel = this.c) != null) {
            FavListModel.ax(this.f, this, favListModel);
        }
        if (this.aD) {
            aQ();
            ak akVar = this.av;
            if (akVar != null) {
                akVar.K();
            }
            this.aD = false;
        }
        this.az = false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Long l;
        super.onSaveInstanceState(bundle);
        FavListModel favListModel = this.c;
        if (favListModel != null) {
            l = favListModel.w().getValue();
        } else {
            l = null;
        }
        if (l != null) {
            bundle.putLong("total_price", com.xunmeng.pinduoduo.aop_defensor.p.c(l));
        }
        bundle.putBoolean("is_recreate", true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        ak akVar = this.av;
        if (akVar != null) {
            akVar.R();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        aL();
        FavListModel favListModel = this.c;
        if (favListModel != null) {
            favListModel.O();
        }
        if (this.av != null) {
            if (com.xunmeng.pinduoduo.favbase.n.a.g()) {
                this.av.H();
            } else {
                this.av.P();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        if (!isAdded()) {
            return;
        }
        super.showErrorStateView(i);
        ErrorStateView errorStateView = getErrorStateView();
        if (errorStateView == null) {
            return;
        }
        errorStateView.setOnRetryListener(this);
        errorStateView.setRequestFailedHint(ImString.getString((int) R.string.app_favorite_system_busy));
        errorStateView.setRequestFailedDrawableResource(R.drawable.pdd_res_0x7f070208);
    }

    @Override // com.xunmeng.pinduoduo.favbase.c.a
    public void w(String str) {
        if (!isAdded()) {
            return;
        }
        ActivityToastUtil.cancelActivityToast(getActivity());
        ActivityToastUtil.showActivityToast(getActivity(), str);
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void S(boolean z) {
        ap.c(this, z);
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void T(com.xunmeng.pinduoduo.favbase.entity.l lVar) {
        ap.d(this, lVar);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.favbase.c.c
    public void x(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R() {
        finish();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
        hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public FavListModel r() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public FavViewModel s() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public String y() {
        return this.f;
    }

    @Override // com.xunmeng.pinduoduo.favbase.ao
    public void n(int i, IDialog.OnClickListener onClickListener) {
    }
}
