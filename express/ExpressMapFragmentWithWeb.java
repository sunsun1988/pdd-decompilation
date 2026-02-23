package com.xunmeng.pinduoduo.express;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChildRecyclerView;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.express.entry.AcquireResponse;
import com.xunmeng.pinduoduo.express.entry.CabinetInfo;
import com.xunmeng.pinduoduo.express.entry.ExternalShareTokenEntity;
import com.xunmeng.pinduoduo.express.entry.NewExpressEntity;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.express.entry.OrderButton;
import com.xunmeng.pinduoduo.express.entry.QueryExtendReceiptResponse;
import com.xunmeng.pinduoduo.express.entry.QueryReceiptResponse;
import com.xunmeng.pinduoduo.express.entry.ShareTokenEntity;
import com.xunmeng.pinduoduo.express.entry.TimeForecast;
import com.xunmeng.pinduoduo.express.view.ExpressMapWebView;
import com.xunmeng.pinduoduo.express.view.bottomsheet.SlidingUpPanelLayout;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.location_api.ILocationService;
import com.xunmeng.pinduoduo.location_api.LIdData;
import com.xunmeng.pinduoduo.location_api.e;
import com.xunmeng.pinduoduo.map.express.GisTrace;
import com.xunmeng.pinduoduo.map.express.MapFragment;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ap;
import com.xunmeng.pinduoduo.util.aq;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.web.WebFragment;
import com.xunmeng.router.Router;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ExpressMapFragmentWithWeb extends PDDFragment implements IDataLoaderStateListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.express.interfaces.a<NewExpressEntity>, com.xunmeng.pinduoduo.express.interfaces.c, com.xunmeng.pinduoduo.express.interfaces.d {
    public static long b = 0;
    private static String bt = "map_type";
    private static String bu = "no_map";
    private static String bv = "data_legal";
    public static long c;
    private View aA;
    private ImageView aB;
    private RelativeLayout aC;
    private RelativeLayout aD;
    private View aE;
    private String aF;
    private String aG;
    private com.xunmeng.pinduoduo.express.d.b aH;
    private com.xunmeng.pinduoduo.express.a.b aK;
    private boolean aL;
    private String aM;
    private ImpressionTracker aN;
    private MapFragment aQ;
    private String aR;
    private int aU;
    private int aV;
    private int aX;
    private int aY;
    private int aZ;
    private boolean ar;
    private ProductListView as;
    private View at;
    private LinearLayout au;
    private ConstraintLayout av;
    private View aw;
    private TextView ax;
    private TabLayout ay;
    private View az;
    private com.xunmeng.pinduoduo.popup.highlayer.a bC;
    private float bD;
    private com.xunmeng.pinduoduo.popup.highlayer.a bE;
    private ConstraintLayout bF;
    private View bG;
    private ImageView bH;
    private MessageReceiver bI;
    private com.xunmeng.pinduoduo.express.view.a bL;
    private SlidingUpPanelLayout ba;
    private ExpressMapWebView bc;
    private boolean bd;
    private com.xunmeng.pinduoduo.express.d.c bf;
    private boolean bh;
    private ILocationService bl;
    private com.xunmeng.pinduoduo.location_api.e bm;
    private boolean bq;
    private NewShipping bw;
    private com.xunmeng.pinduoduo.popup.highlayer.a bz;
    @EventTrackInfo(key = "external")
    private int external;
    @EventTrackInfo(key = "goods_id")
    private String goodsId;
    @EventTrackInfo(key = "entry_source")
    private String mEntrySource;
    @EventTrackInfo(key = "refer_scene")
    private String mReferScene;
    @EventTrackInfo(key = "order_sn")
    private String orderSn;
    @EventTrackInfo(key = "page_name", value = "goods_express")
    private String pageName;
    @EventTrackInfo(key = "shipping_status")
    private int shippingStatus;
    @EventTrackInfo(key = "trace_status_desc")
    private String traceStatus;
    @EventTrackInfo(key = "page_sn", value = "10007")
    private String pageSn = "10007";
    private int aI = 0;
    private int aJ = GoodsConfig.getPageSize();
    private boolean aO = false;
    private boolean aP = false;

    /* renamed from: a  reason: collision with root package name */
    public boolean f14685a = false;
    private boolean aS = true;
    private boolean aT = false;
    private float aW = 0.6f;
    private boolean bb = com.xunmeng.pinduoduo.express.util.a.a();
    private boolean be = com.xunmeng.pinduoduo.express.util.a.b();
    private boolean bg = true;
    private boolean bi = false;
    private boolean bj = false;
    private boolean bk = false;
    private long bn = -1;
    private long bo = -1;
    private long bp = -1;
    private String br = com.xunmeng.pinduoduo.express.util.a.c();
    protected int d = -1;
    private Map<String, String> bs = new HashMap();
    private com.xunmeng.pinduoduo.express.util.b bx = new com.xunmeng.pinduoduo.express.util.b();
    private boolean by = com.xunmeng.pinduoduo.express.util.a.w();
    private boolean bA = false;
    private boolean bB = false;
    CMTCallback<CabinetInfo> e = new CMTCallback<CabinetInfo>() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.18
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, CabinetInfo cabinetInfo) {
            if (!ExpressMapFragmentWithWeb.this.isAdded()) {
                return;
            }
            if (ExpressMapFragmentWithWeb.this.aK != null) {
                ExpressMapFragmentWithWeb.this.aK.z(cabinetInfo);
            }
            if (cabinetInfo != null && cabinetInfo.result != null) {
                if (cabinetInfo.result.status == 1 || cabinetInfo.result.status == 2 || cabinetInfo.result.status == 3) {
                    ExpressMapFragmentWithWeb.this.v().pageElSn(43369).impr().track();
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            if (ExpressMapFragmentWithWeb.this.aK != null) {
                ExpressMapFragmentWithWeb.this.aK.z(null);
            }
            PLog.logE("ExpressMapFragmentWithWeb", exc.toString(), "0");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            super.onResponseError(i, httpError);
            if (ExpressMapFragmentWithWeb.this.aK != null) {
                ExpressMapFragmentWithWeb.this.aK.z(null);
            }
            if (httpError != null && httpError.getError_msg() != null) {
                PLog.logE("ExpressMapFragmentWithWeb", com.pushsdk.a.d + httpError.getError_msg(), "0");
            }
        }
    };
    CMTCallback<AcquireResponse> f = new CMTCallback<AcquireResponse>() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.19
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, AcquireResponse acquireResponse) {
            if (ExpressMapFragmentWithWeb.this.isAdded() && acquireResponse != null && acquireResponse.acquire != null) {
                String str = acquireResponse.acquire.displayMsg;
                if (TextUtils.isEmpty(str)) {
                    str = ImString.get(R.string.app_express_acquire_code_default_msg);
                }
                if (acquireResponse.acquire.acquireStatus == 3) {
                    ExpressMapFragmentWithWeb.this.ce(acquireResponse.acquire.verificationCode);
                    return;
                }
                ToastUtil.showSafeToast(ExpressMapFragmentWithWeb.this.getActivity(), str);
                if (ExpressMapFragmentWithWeb.this.aK != null && acquireResponse.acquire.acquireStatus == 1) {
                    ExpressMapFragmentWithWeb.this.aK.y();
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            ToastUtil.showSafeToast(ExpressMapFragmentWithWeb.this.getActivity(), ImString.get(R.string.app_express_acquire_code_default_msg));
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            super.onResponseError(i, httpError);
            ToastUtil.showSafeToast(ExpressMapFragmentWithWeb.this.getActivity(), ImString.get(R.string.app_express_acquire_code_default_msg));
        }
    };
    View.OnClickListener g = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ExpressMapFragmentWithWeb.this.aK != null) {
                ExpressMapFragmentWithWeb.this.aK.G(ExpressMapFragmentWithWeb.this.mEntrySource);
            }
        }
    };
    View.OnClickListener h = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.express.a

        /* renamed from: a  reason: collision with root package name */
        private final ExpressMapFragmentWithWeb f14707a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f14707a.H(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f14707a = this;
        }
    };
    private IDialog.OnClickListener bJ = new IDialog.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.express.b

        /* renamed from: a  reason: collision with root package name */
        private final ExpressMapFragmentWithWeb f14726a;

        @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
        public void onClick(IDialog iDialog, View view) {
            this.f14726a.G(iDialog, view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f14726a = this;
        }
    };
    private final ProductListView.c bK = new ProductListView.c(this);
    private BaseCallback bM = new CMTCallback<ExternalShareTokenEntity>() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.7
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, ExternalShareTokenEntity externalShareTokenEntity) {
            ExternalShareTokenEntity.TokenResponse result;
            if (externalShareTokenEntity == null || !ExpressMapFragmentWithWeb.this.isAdded() || !externalShareTokenEntity.isSuccess() || (result = externalShareTokenEntity.getResult()) == null) {
                return;
            }
            HashMap hashMap = new HashMap(8);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "title", result.getCardTitle());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "thumbUrl", result.getImage());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "desc", result.getTraceDesc());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "shareUrl", result.getJump2ThisUrl());
            com.xunmeng.pinduoduo.express.util.l.a(ExpressMapFragmentWithWeb.this.getContext(), hashMap, false);
        }
    };
    private BaseCallback bN = new CMTCallback<ShareTokenEntity>() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.8
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, ShareTokenEntity shareTokenEntity) {
            ShareTokenEntity.TokenResponse result;
            if (shareTokenEntity == null || !ExpressMapFragmentWithWeb.this.isAdded() || !shareTokenEntity.isSuccess() || (result = shareTokenEntity.getResult()) == null) {
                return;
            }
            String token = result.getToken();
            if (TextUtils.isEmpty(token)) {
                return;
            }
            HashMap hashMap = new HashMap(8);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "query_source", "2");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", ExpressMapFragmentWithWeb.this.goodsId);
            if (TextUtils.isEmpty(ExpressMapFragmentWithWeb.this.aM) && ExpressMapFragmentWithWeb.this.bw != null && com.xunmeng.pinduoduo.express.util.a.p()) {
                ExpressMapFragmentWithWeb expressMapFragmentWithWeb = ExpressMapFragmentWithWeb.this;
                expressMapFragmentWithWeb.aM = expressMapFragmentWithWeb.bw.thumbUrl;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "thumb_url", ExpressMapFragmentWithWeb.this.aM);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "order_sn", ExpressMapFragmentWithWeb.this.orderSn);
            try {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "share_token", r.d(token, "UTF-8"));
                String str = ShareService.getInstance().getShareDomain() + "/psnl_goods_express_share.html?" + aq.a(hashMap);
                String str2 = ExpressMapFragmentWithWeb.this.aM;
                if (!TextUtils.isEmpty(ExpressMapFragmentWithWeb.this.aM) && r.a(ExpressMapFragmentWithWeb.this.aM).getEncodedQuery() == null) {
                    str2 = ExpressMapFragmentWithWeb.this.aM + "?imageMogr2/thumbnail/200x200";
                }
                HashMap hashMap2 = new HashMap(8);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "thumbUrl", str2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "title", result.getShareTitle());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "desc", result.getShareContent());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "shareUrl", str);
                com.xunmeng.pinduoduo.express.util.l.a(ExpressMapFragmentWithWeb.this.getContext(), hashMap2, true);
            } catch (UnsupportedEncodingException e) {
                ThrowableExtension.printStackTrace(e);
                PLog.logE("ExpressMapFragmentWithWeb", "mShareParamCallBack-onResponseSuccess " + token, "0");
            }
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 extends CMTCallback<QueryExtendReceiptResponse> {
        AnonymousClass5() {
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, QueryExtendReceiptResponse queryExtendReceiptResponse) {
            IDialog.OnClickListener onClickListener;
            IDialog.OnClickListener onClickListener2;
            IDialog.OnClickListener onClickListener3;
            IDialog.OnClickListener onClickListener4;
            String str;
            if (queryExtendReceiptResponse != null) {
                QueryExtendReceiptResponse.PopUpVo popUpContent = queryExtendReceiptResponse.getPopUpContent();
                if (queryExtendReceiptResponse.getType() == 11) {
                    QueryExtendReceiptResponse.Value typeValue = queryExtendReceiptResponse.getTypeValue();
                    if (typeValue != null) {
                        if (!TextUtils.isEmpty(typeValue.getMsg())) {
                            str = typeValue.getMsg();
                        } else {
                            str = ImString.get(R.string.app_express_extend_receipt_toast_default);
                        }
                    } else {
                        str = ImString.get(R.string.app_express_extend_receipt_toast_default);
                    }
                    ToastUtil.showCustomToast(str);
                    return;
                } else if (queryExtendReceiptResponse.getType() == 6 && popUpContent == null) {
                    DialogHelper.showContentWithBottomTwoBtn(ExpressMapFragmentWithWeb.this.getActivity(), true, ImString.get(R.string.order_make_sure_to_extend), ImString.get(R.string.app_express_dialog_cancel), j.f14807a, ImString.get(R.string.app_express_dialog_confirm_default), ExpressMapFragmentWithWeb.this.bJ, null, null);
                    return;
                } else if (queryExtendReceiptResponse.getType() == 6 && popUpContent != null) {
                    String title = popUpContent.getTitle();
                    String prompt = popUpContent.getPrompt();
                    QueryExtendReceiptResponse.LeftButton leftButton = popUpContent.getLeftButton();
                    QueryExtendReceiptResponse.RightButton rightButton = popUpContent.getRightButton();
                    if (leftButton != null && rightButton != null) {
                        if (!TextUtils.isEmpty(title) && !TextUtils.isEmpty(prompt)) {
                            FragmentActivity activity = ExpressMapFragmentWithWeb.this.getActivity();
                            String buttonContent = leftButton.getButtonContent();
                            IDialog.OnClickListener onClickListener5 = k.f14808a;
                            String buttonContent2 = rightButton.getButtonContent();
                            if (rightButton.getType() == 1) {
                                onClickListener4 = ExpressMapFragmentWithWeb.this.bJ;
                            } else {
                                onClickListener4 = null;
                            }
                            DialogHelper.showTitleContentWithBottomTwoBtn(activity, true, title, prompt, buttonContent, onClickListener5, buttonContent2, onClickListener4, null, null);
                            return;
                        } else if (TextUtils.isEmpty(prompt) && !TextUtils.isEmpty(title)) {
                            FragmentActivity activity2 = ExpressMapFragmentWithWeb.this.getActivity();
                            String buttonContent3 = leftButton.getButtonContent();
                            IDialog.OnClickListener onClickListener6 = l.f14809a;
                            String buttonContent4 = rightButton.getButtonContent();
                            if (rightButton.getType() == 1) {
                                onClickListener3 = ExpressMapFragmentWithWeb.this.bJ;
                            } else {
                                onClickListener3 = null;
                            }
                            DialogHelper.showContentWithBottomTwoBtn(activity2, true, title, buttonContent3, onClickListener6, buttonContent4, onClickListener3, null, null);
                            return;
                        } else {
                            return;
                        }
                    } else if (leftButton == null && rightButton != null) {
                        if (!TextUtils.isEmpty(title) && !TextUtils.isEmpty(prompt)) {
                            FragmentActivity activity3 = ExpressMapFragmentWithWeb.this.getActivity();
                            String buttonContent5 = rightButton.getButtonContent();
                            if (rightButton.getType() == 1) {
                                onClickListener2 = ExpressMapFragmentWithWeb.this.bJ;
                            } else {
                                onClickListener2 = null;
                            }
                            DialogHelper.showTitleContentWithBottomBtn(activity3, true, title, prompt, buttonContent5, onClickListener2, null, null);
                            return;
                        } else if (TextUtils.isEmpty(prompt) && !TextUtils.isEmpty(title)) {
                            FragmentActivity activity4 = ExpressMapFragmentWithWeb.this.getActivity();
                            String buttonContent6 = rightButton.getButtonContent();
                            if (rightButton.getType() == 1) {
                                onClickListener = ExpressMapFragmentWithWeb.this.bJ;
                            } else {
                                onClickListener = null;
                            }
                            DialogHelper.showContentWithBottomBtn(activity4, true, title, buttonContent6, onClickListener, null, null);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            ToastUtil.showCustomToast(ImString.get(R.string.network_error));
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                ToastUtil.showCustomToast(httpError.getError_msg());
            } else {
                ToastUtil.showCustomToast(ImString.get(R.string.network_error));
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            ToastUtil.showCustomToast(ImString.get(R.string.network_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void b(boolean z);
    }

    private void bQ(final a aVar) {
        this.aS = false;
        ThreadPool.getInstance().computeTask(ThreadBiz.Order, "ExpressMapFragmentWithWeb#tryLoadLibraryNew", new Runnable() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.14
            @Override // java.lang.Runnable
            public void run() {
                aVar.b(MapFragment.s(ExpressMapFragmentWithWeb.this.getContext()));
            }
        });
    }

    private void bV(final NewShipping newShipping) {
        View view;
        if (newShipping != null && !com.xunmeng.pinduoduo.express.util.c.d(newShipping.shippingStatus) && com.xunmeng.pinduoduo.express.util.a.x() && (view = this.aA) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            this.aA.setOnClickListener(this.g);
            EventTrackSafetyUtils.with(getContext()).pageElSn(94603).impr().track();
        } else if (newShipping != null && newShipping.showLogisticsUserFeedbackEntry && com.xunmeng.pinduoduo.express.util.a.o()) {
            View view2 = this.aA;
            if (view2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
                this.aA.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.17
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        String str = newShipping.logisticsUserFeedbackUrl;
                        if (str != null) {
                            RouterService.getInstance().go(ExpressMapFragmentWithWeb.this.getContext(), str, null);
                            EventTrackSafetyUtils.with(ExpressMapFragmentWithWeb.this.getContext()).pageElSn(7752120).click().track();
                        }
                    }
                });
            }
            EventTrackSafetyUtils.with(getContext()).pageElSn(7752120).impr().track();
        } else {
            View view3 = this.aA;
            if (view3 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
            }
        }
    }

    private void ca(List<OrderButton> list) {
        TextView cb;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            LinearLayout linearLayout = this.au;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                OrderButton orderButton = (OrderButton) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (orderButton != null && ((orderButton.getType() == 1 || orderButton.getType() == 2 || orderButton.getType() == 10000) && (cb = cb(i)) != null)) {
                    PLog.logI("ExpressMapFragmentWithWeb", "add bottom button:" + orderButton.getButtonText() + ", type:" + orderButton.getType(), "0");
                    cc(cb, orderButton);
                    cb.setVisibility(0);
                    ConstraintLayout constraintLayout = this.av;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    bZ(false);
                    if (orderButton.getType() == 1) {
                        EventTrackSafetyUtils.with(this).pageElSn(99664).impr().track();
                    } else if (orderButton.getType() == 2) {
                        EventTrackSafetyUtils.with(this).pageElSn(99666).impr().track();
                    } else if (orderButton.getType() == 10000) {
                        EventTrackSafetyUtils.with(this).pageElSn(94603).impr().track();
                    }
                }
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.av;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        bZ(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01c0 A[Catch: JSONException -> 0x01dc, TryCatch #0 {JSONException -> 0x01dc, blocks: (B:14:0x0126, B:16:0x012a, B:17:0x0157, B:19:0x016d, B:21:0x0179, B:23:0x017f, B:25:0x018c, B:27:0x0194, B:29:0x019b, B:32:0x01a3, B:35:0x01ae, B:37:0x01b9, B:39:0x01c0, B:40:0x01d2), top: B:45:0x0126 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void cg(android.view.View r15, com.xunmeng.pinduoduo.express.entry.NewShipping r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.cg(android.view.View, com.xunmeng.pinduoduo.express.entry.NewShipping, java.lang.String):void");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        this.aI = 0;
        this.aL = true;
        this.aP = false;
        TabLayout tabLayout = this.ay;
        if (tabLayout != null) {
            tabLayout.removeAllTabs();
        }
        if (this.bs.containsKey(bv)) {
            this.bs.remove(bv);
        }
        bY(true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        this.aI = 0;
        this.aL = true;
        this.aP = false;
        TabLayout tabLayout = this.ay;
        if (tabLayout != null) {
            tabLayout.removeAllTabs();
        }
        bY(false);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb$11  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass11 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14688a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f14688a = iArr;
            try {
                iArr[PopupState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14688a[PopupState.IMPRN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14688a[PopupState.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void bO() {
        com.xunmeng.pinduoduo.popup.highlayer.a aVar;
        com.xunmeng.pinduoduo.popup.highlayer.a aVar2;
        boolean z = this.bB;
        if (z && (aVar2 = this.bC) != null) {
            aVar2.dismiss();
        } else if (z && (aVar = this.bE) != null) {
            aVar.dismiss();
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bT(boolean z) {
        if (this.d == 2) {
            boolean z2 = this.bi;
            if ((z2 && !this.bj) || (!z2 && this.bj)) {
                com.xunmeng.pinduoduo.express.d.c cVar = this.bf;
                if (cVar != null) {
                    cVar.b(z, this.aX);
                }
                RelativeLayout relativeLayout = this.aD;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                cj(z);
            }
        } else {
            com.xunmeng.pinduoduo.express.d.c cVar2 = this.bf;
            if (cVar2 != null) {
                cVar2.b(z, this.aX);
            }
            RelativeLayout relativeLayout2 = this.aD;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            cj(z);
        }
        com.xunmeng.pinduoduo.express.a.b bVar = this.aK;
        if (bVar != null) {
            bVar.s(z);
        }
    }

    private void bW(NewShipping newShipping) {
        if (newShipping == null) {
            View view = this.az;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                return;
            }
            return;
        }
        View view2 = this.az;
        if (view2 != null) {
            view2.setOnClickListener(this);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.az, 0);
            this.bw = newShipping;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(320442).impr().track();
    }

    private void bY(boolean z) {
        i("request");
        generateListId();
        if (!this.ar && TextUtils.isEmpty(this.orderSn)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073kN", "0");
            return;
        }
        com.xunmeng.pinduoduo.express.d.b bVar = this.aH;
        if (bVar != null) {
            bVar.d(this, this.as, z, this, 0, 0, this.orderSn, com.pushsdk.a.d, 0);
        }
        if (!this.ar) {
            com.xunmeng.pinduoduo.express.b.b.d(this.orderSn, requestTag(), this.e);
        }
        com.xunmeng.pinduoduo.express.a.b bVar2 = this.aK;
        if (bVar2 != null && bVar2.n != null) {
            this.aK.n.refresh();
        }
    }

    private void bZ(boolean z) {
        float f;
        ProductListView productListView = this.as;
        if (productListView == null) {
            return;
        }
        int i = 0;
        if (this.aS) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) productListView.getLayoutParams();
            int i2 = com.xunmeng.pinduoduo.express.d.a.A + this.aX;
            if (!z) {
                i = com.xunmeng.pinduoduo.express.d.a.A;
            }
            marginLayoutParams.bottomMargin = i2 + i;
            this.as.setLayoutParams(marginLayoutParams);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) productListView.getLayoutParams();
            if (!z) {
                i = ScreenUtil.dip2px(46.0f);
            }
            marginLayoutParams2.bottomMargin = i;
            this.as.setLayoutParams(marginLayoutParams2);
        }
        View view = this.at;
        if (view != null) {
            if (z) {
                f = ScreenUtil.dip2px(46.0f);
            } else {
                f = 0.0f;
            }
            view.setTranslationY(f);
        }
    }

    private TextView cb(int i) {
        LinearLayout linearLayout = this.au;
        if (linearLayout != null) {
            if (i >= linearLayout.getChildCount()) {
                TextView textView = (TextView) getLayoutInflater().inflate(R.layout.pdd_res_0x7f0c01cf, (ViewGroup) this.au, false);
                this.au.addView(textView, -1);
                return textView;
            }
            return (TextView) this.au.getChildAt(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cd(QueryReceiptResponse.CommonPop commonPop) {
        final String optString;
        if (!AbTest.instance().isFlowControl("ab_express_disable_confirm_received_error_6370", false) && isAdded() && commonPop != null && commonPop.typeValue != null && !TextUtils.isEmpty(commonPop.typeValue.msg)) {
            final FragmentActivity activity = getActivity();
            if (com.xunmeng.pinduoduo.util.a.d(activity)) {
                return false;
            }
            String str = commonPop.typeValue.msg;
            final String str2 = com.pushsdk.a.d;
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            if (commonPop.type == 11) {
                ActivityToastUtil.showActivityToast(activity, str);
                PLog.logI("ExpressMapFragmentWithWeb", "[showCantReceiptMsg] show toast:" + str, "0");
                return true;
            } else if (commonPop.type == 25) {
                try {
                    JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
                    if (a2.length() <= 0) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00073lV", "0");
                        return false;
                    }
                    String optString2 = a2.optString("title", com.pushsdk.a.d);
                    if (TextUtils.isEmpty(optString2)) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00073ml", "0");
                        return false;
                    }
                    final JSONObject optJSONObject = a2.optJSONObject("leftButton");
                    final JSONObject optJSONObject2 = a2.optJSONObject("rightButton");
                    if (optJSONObject == null) {
                        optString = com.pushsdk.a.d;
                    } else {
                        optString = optJSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d);
                    }
                    if (optJSONObject2 != null) {
                        str2 = optJSONObject2.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d);
                    }
                    String str3 = ImString.get(R.string.app_express_dialog_cancel);
                    String str4 = ImString.get(R.string.app_express_dialog_confirm);
                    if (optJSONObject != null) {
                        str3 = optJSONObject.optString("buttonPrompt", str3);
                    }
                    if (optJSONObject2 != null) {
                        str4 = optJSONObject2.optString("buttonPrompt", str4);
                    }
                    DialogHelper.showContentWithBottomTwoBtn(activity, true, optString2, str3, new IDialog.OnClickListener(this, optJSONObject, optString, activity) { // from class: com.xunmeng.pinduoduo.express.d

                        /* renamed from: a  reason: collision with root package name */
                        private final ExpressMapFragmentWithWeb f14786a;
                        private final JSONObject b;
                        private final String c;
                        private final FragmentActivity d;

                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                        public void onClick(IDialog iDialog, View view) {
                            this.f14786a.J(this.b, this.c, this.d, iDialog, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f14786a = this;
                            this.b = optJSONObject;
                            this.c = optString;
                            this.d = activity;
                        }
                    }, str4, new IDialog.OnClickListener(this, optJSONObject2, str2, activity) { // from class: com.xunmeng.pinduoduo.express.e

                        /* renamed from: a  reason: collision with root package name */
                        private final ExpressMapFragmentWithWeb f14790a;
                        private final JSONObject b;
                        private final String c;
                        private final FragmentActivity d;

                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                        public void onClick(IDialog iDialog, View view) {
                            this.f14790a.I(this.b, this.c, this.d, iDialog, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f14790a = this;
                            this.b = optJSONObject2;
                            this.c = str2;
                            this.d = activity;
                        }
                    }, null, null);
                    com.xunmeng.pinduoduo.express.util.e.i(this, a2, false);
                    PLog.logI("ExpressMapFragmentWithWeb", "[showCantReceiptMsg] show dialog, content:" + optString2, "0");
                    return true;
                } catch (JSONException e) {
                    Logger.i("ExpressMapFragmentWithWeb", e);
                }
            }
        }
        return false;
    }

    private void cf(View view) {
        int i;
        ProductListView productListView;
        ProductListView productListView2;
        if (view == null) {
            return;
        }
        if (this.aS) {
            i = R.id.pdd_res_0x7f09122f;
        } else {
            i = R.id.pdd_res_0x7f091230;
        }
        this.as = (ProductListView) view.findViewById(i);
        if (this.aS) {
            if (view.findViewById(R.id.pdd_res_0x7f091230) != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view.findViewById(R.id.pdd_res_0x7f091230), 8);
            }
        } else if (com.xunmeng.pinduoduo.express.util.a.d() && (productListView = this.as) != null) {
            productListView.setBackgroundColor(-1);
        }
        ProductListView productListView3 = this.as;
        if (productListView3 != null) {
            productListView3.setVisibility(0);
        }
        SlidingUpPanelLayout slidingUpPanelLayout = this.ba;
        if (slidingUpPanelLayout != null) {
            slidingUpPanelLayout.setScrollableView(this.as);
        }
        if (!this.aS && (productListView2 = this.as) != null) {
            productListView2.setPadding(0, this.aX + com.xunmeng.pinduoduo.express.d.a.A, 0, 0);
            this.as.setPullRefreshEnabled(true);
        }
        ProductListView productListView4 = this.as;
        if (productListView4 != null && productListView4.getAdapter() == null) {
            this.as.setAdapter(this.aK);
            ProductListView productListView5 = this.as;
            if (productListView5 instanceof ParentProductListView) {
                ParentProductListView parentProductListView = (ParentProductListView) productListView5;
                com.xunmeng.pinduoduo.express.a.b bVar = this.aK;
                if (bVar != null) {
                    bVar.N(productListView5);
                }
                parentProductListView.initLayoutManager(getContext());
                this.aK.t();
            }
        }
        if (this.as != null) {
            if (AbTest.instance().isFlowControl("ab_express_fragment_fix_refresh_listener_leak_6360", true)) {
                this.as.setOnRefreshListener(this.bK);
            } else {
                this.as.setOnRefreshListener(this);
            }
            this.as.setItemAnimator(null);
        }
        ProductListView productListView6 = this.as;
        com.xunmeng.pinduoduo.express.a.b bVar2 = this.aK;
        ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(productListView6, bVar2, bVar2));
        this.aN = impressionTracker;
        impressionTracker.startTracking();
    }

    private void ch(NewShipping newShipping) {
        String str;
        int i;
        i("initMap");
        boolean k = com.xunmeng.pinduoduo.express.util.c.k(newShipping);
        if (this.aS && k) {
            if (this.aQ != null && newShipping.gisTrace != null) {
                PLog.logE("ExpressMapFragmentWithWeb", "MapData OK, " + newShipping.gisTrace.toString(), "0");
                SlidingUpPanelLayout slidingUpPanelLayout = this.ba;
                if (slidingUpPanelLayout != null) {
                    slidingUpPanelLayout.setVisibility(0);
                }
                this.aS = true;
                this.bj = false;
                com.xunmeng.pinduoduo.express.a.b bVar = this.aK;
                if (bVar != null) {
                    bVar.p = true;
                }
                try {
                    bU(newShipping.timeForecast);
                    bT(true);
                    MapFragment mapFragment = this.aQ;
                    GisTrace gisTrace = newShipping.gisTrace;
                    if (newShipping.timeForecast != null) {
                        str = newShipping.timeForecast.getTimeForecastDesc();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    mapFragment.p(gisTrace, str);
                    this.aQ.o(this.orderSn);
                    int i2 = 100;
                    if (!this.aL) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073mW", "0");
                        this.aQ.n(true);
                        MapFragment mapFragment2 = this.aQ;
                        int i3 = this.aY;
                        int px2dip = ScreenUtil.px2dip(this.aV);
                        if (this.by) {
                            i = 100;
                        } else {
                            i = 0;
                        }
                        mapFragment2.m(i3, px2dip - i, false);
                    }
                    if (com.xunmeng.pinduoduo.express.util.a.d() && this.bk) {
                        this.aQ.n(true);
                        MapFragment mapFragment3 = this.aQ;
                        int i4 = this.aY;
                        int px2dip2 = ScreenUtil.px2dip(this.aV);
                        if (!this.by) {
                            i2 = 0;
                        }
                        mapFragment3.m(i4, px2dip2 - i2, false);
                        this.bk = false;
                    }
                } catch (Exception e) {
                    PLog.e("ExpressMapFragmentWithWeb", "mapFragment.setDeliveryLayer error", e);
                    ToastUtil.showSafeToast(getActivity(), ImString.get(R.string.app_express_map_fragment_load_error));
                }
                cf(this.rootView);
                this.bi = false;
                return;
            } else if (this.aQ == null && this.bb && newShipping.gisTrace != null) {
                PLog.logE("ExpressMapFragmentWithWeb", "WebMap show, " + newShipping.gisTrace.toString(), "0");
                SlidingUpPanelLayout slidingUpPanelLayout2 = this.ba;
                if (slidingUpPanelLayout2 != null) {
                    slidingUpPanelLayout2.setVisibility(0);
                }
                this.aS = true;
                this.bj = false;
                com.xunmeng.pinduoduo.express.a.b bVar2 = this.aK;
                if (bVar2 != null) {
                    bVar2.p = true;
                }
                try {
                    bT(true);
                } catch (Exception e2) {
                    PLog.e("ExpressMapFragmentWithWeb", "mapFragment.setDeliveryLayer error", e2);
                    ToastUtil.showSafeToast(getActivity(), ImString.get(R.string.app_express_map_fragment_load_error));
                }
                cf(this.rootView);
                this.bi = false;
                cg(this.rootView, newShipping, this.orderSn);
                return;
            } else {
                return;
            }
        }
        PLog.logE("ExpressMapFragmentWithWeb", "Don't init map, isMap:" + this.aS + ", dataLegal:" + k, "0");
        Map<String, String> map = this.bs;
        String str2 = bv;
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, str2, "dataLegal:" + String.valueOf(k) + " isMap:" + this.aS);
        this.aS = false;
        this.bj = true;
        com.xunmeng.pinduoduo.express.a.b bVar3 = this.aK;
        if (bVar3 != null) {
            bVar3.p = false;
        }
        ci(this.rootView);
        if (newShipping == null && this.as != null && getContext() != null && getContext().getResources() != null) {
            this.as.setBackgroundColor(getContext().getResources().getColor(R.color.pdd_res_0x7f060074));
        }
        this.bi = true;
    }

    private void ci(View view) {
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073ng", "0");
        if (view.findViewById(R.id.pdd_res_0x7f091cc7) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view.findViewById(R.id.pdd_res_0x7f091cc7), 8);
        }
        bT(false);
        SlidingUpPanelLayout slidingUpPanelLayout = this.ba;
        if (slidingUpPanelLayout != null) {
            slidingUpPanelLayout.setVisibility(8);
        }
        cf(view);
    }

    private void cj(boolean z) {
        BaseActivity baseActivity;
        int i;
        if (this.aT && (getActivity() instanceof BaseActivity) && (baseActivity = (BaseActivity) getActivity()) != null) {
            Resources resources = getResources();
            if (z) {
                i = R.color.pdd_res_0x7f060089;
            } else {
                i = R.color.pdd_res_0x7f060086;
            }
            baseActivity.changeStatusBarColor(resources.getColor(i), true);
        }
    }

    private void ck(NewExpressEntity newExpressEntity) {
        ParentProductListView parentProductListView;
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        final RecyclerView.LayoutManager layoutManager;
        com.xunmeng.pinduoduo.express.a.b bVar;
        ProductListView productListView = this.as;
        if ((productListView instanceof ParentProductListView) && (findNestedScrollingChildRecyclerView = (parentProductListView = (ParentProductListView) productListView).findNestedScrollingChildRecyclerView()) != null && (layoutManager = findNestedScrollingChildRecyclerView.getLayoutManager()) != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073og", "0");
            final Parcelable onSaveInstanceState = layoutManager.onSaveInstanceState();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                View childAt = parentProductListView.getChildAt(0);
                int i = -2;
                if (childAt != null) {
                    i = staggeredGridLayoutManager.getItemViewType(childAt);
                }
                layoutManager.onRestoreInstanceState(onSaveInstanceState);
                ThreadPool.getInstance().postTaskWithView(parentProductListView, ThreadBiz.Search, "RecyclerView#onRestoreInstanceState", new Runnable(layoutManager, onSaveInstanceState) { // from class: com.xunmeng.pinduoduo.express.i

                    /* renamed from: a  reason: collision with root package name */
                    private final RecyclerView.LayoutManager f14806a;
                    private final Parcelable b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f14806a.onRestoreInstanceState(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14806a = layoutManager;
                        this.b = onSaveInstanceState;
                    }
                });
                if (i == 20) {
                    RecyclerView.LayoutManager layoutManager2 = parentProductListView.getLayoutManager();
                    if (newExpressEntity != null && newExpressEntity.shipping != null && newExpressEntity.shipping.getBottomRecHeadTitleInfo() != null && (layoutManager2 instanceof StaggeredGridLayoutManager) && com.xunmeng.android_ui.util.a.ae()) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) parentProductListView.getLayoutManager();
                        if (staggeredGridLayoutManager2 != null && (bVar = this.aK) != null) {
                            staggeredGridLayoutManager2.C(bVar.getItemCount() - 1, -ScreenUtil.dip2px(26.0f));
                            return;
                        }
                        return;
                    }
                    com.xunmeng.pinduoduo.express.a.b bVar2 = this.aK;
                    if (bVar2 != null) {
                        parentProductListView.notifyScrollToPosition(bVar2.getItemCount() - 1);
                    }
                }
            }
        }
    }

    private void cl() {
        if (this.bl == null) {
            this.bl = (ILocationService) Router.build("ILocationService").getModuleService(ILocationService.class);
        }
        if (this.bm == null) {
            this.bm = e.a.c().i("logistics").g(5000L).h(1.0d).f(false).j(new com.xunmeng.pinduoduo.location_api.d() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.9
                @Override // com.xunmeng.pinduoduo.location_api.d
                public void c(HttpError httpError, LIdData lIdData) {
                    if (lIdData != null) {
                        PLog.logI("ExpressMapFragmentWithWeb", "location：" + lIdData.getEncodeLocation(), "0");
                        EventTrackSafetyUtils.with(ExpressMapFragmentWithWeb.this.getContext()).appendSafely("order_sn", ExpressMapFragmentWithWeb.this.orderSn).appendSafely("qr_lgst", lIdData.getEncodeLocation()).appendSafely("qr_lgst_tmp", lIdData.getEncodeLocationX()).op(EventStat.Op.EVENT).subOp("qr_scan_result").track();
                    }
                }

                @Override // com.xunmeng.pinduoduo.location_api.d
                public void b(Exception exc) {
                    super.b(exc);
                }

                @Override // com.xunmeng.pinduoduo.location_api.d
                public void g(int i) {
                    super.g(i);
                }

                @Override // com.xunmeng.pinduoduo.location_api.d
                public void h(int i) {
                    super.h(i);
                }

                @Override // com.xunmeng.pinduoduo.location_api.d
                public void d() {
                    super.d();
                }

                @Override // com.xunmeng.pinduoduo.location_api.d
                public void f() {
                    super.f();
                }

                @Override // com.xunmeng.pinduoduo.location_api.d
                public void e(int i, HttpError httpError) {
                    super.e(i, httpError);
                }
            }).k();
        }
        this.bl.getEncodeLocation(this.bm, "com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb");
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.c
    public void B(String str) {
        ConstraintLayout constraintLayout = this.bF;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        GlideUtils.with(getContext()).load(str).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.bH);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(IDialog iDialog, View view) {
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073qy", "0");
        com.xunmeng.pinduoduo.express.b.b.i(this.orderSn, "APP_EXPRESS_DETAIL", getTag(), new CMTCallback<Object>() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.6
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                    ToastUtil.showCustomToast(httpError.getError_msg());
                } else {
                    ToastUtil.showCustomToast(ImString.get(R.string.lang_extend_reception_fail));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            public void onResponseSuccess(int i, Object obj) {
                if (obj != null && ExpressMapFragmentWithWeb.this.isAdded()) {
                    ToastUtil.showCustomToast(ImString.get(R.string.lang_extend_reception_success));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ToastUtil.showCustomToast(ImString.get(R.string.lang_extend_reception_fail));
            }
        });
        iDialog.dismiss();
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void goTopViewVisible(boolean z) {
        int i;
        View view = this.at;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        i("initView");
        boolean z = false;
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c01d3, viewGroup, false);
        FragmentActivity activity = getActivity();
        if (activity != null && BarUtils.n(activity.getWindow(), 0)) {
            z = true;
        }
        this.aT = z;
        bR();
        bS(inflate);
        return inflate;
    }

    public void n() {
        ProductListView productListView = this.as;
        if (productListView != null) {
            productListView.stopRefresh();
        }
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.c
    public void o() {
        ProductListView productListView = this.as;
        if (productListView != null) {
            productListView.smoothScrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.xunmeng.pinduoduo.popup.highlayer.a aVar;
        com.xunmeng.pinduoduo.popup.highlayer.a aVar2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ky", "0");
        MessageCenter.getInstance().send(new Message0("express_back_message"));
        boolean z = this.bB;
        if (z && (aVar2 = this.bC) != null) {
            aVar2.dismiss();
            return true;
        } else if (z && (aVar = this.bE) != null) {
            aVar.dismiss();
            return true;
        } else {
            ConstraintLayout constraintLayout = this.bF;
            if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
                this.bF.setVisibility(8);
                return true;
            }
            return super.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        if (adapter instanceof com.xunmeng.pinduoduo.express.a.b) {
            if (((com.xunmeng.pinduoduo.express.a.b) adapter).x(i) > 10) {
                View view = this.at;
                if (view != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
                    return;
                }
                return;
            }
            View view2 = this.at;
            if (view2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 17) {
            this.aZ = ScreenUtil.getFullScreenHeight(getActivity());
        } else {
            this.aZ = ScreenUtil.getDisplayHeight(getActivity());
        }
        j();
        Bundle arguments = getArguments();
        if (arguments == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073kM", "0");
            bO();
            return;
        }
        if (this.bb && Build.VERSION.SDK_INT >= 21) {
            z = true;
        } else {
            z = false;
        }
        this.bb = z;
        ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                this.goodsId = jSONObject.optString("goods_id");
                this.orderSn = jSONObject.optString("order_sn");
                this.aF = jSONObject.optString("tracking_number");
                this.aG = jSONObject.optString("shipping_id", "0");
                this.aM = jSONObject.optString("thumb_url");
                if (jSONObject.optInt("external", 0) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.ar = z2;
                this.mEntrySource = jSONObject.optString("entry_source");
                this.mReferScene = jSONObject.optString("refer_scene");
                this.external = jSONObject.optInt("external", 0);
            } catch (Exception e) {
                PLog.logE("ExpressMapFragmentWithWeb", e.toString(), "0");
            }
            if (this.aH == null) {
                this.aH = new com.xunmeng.pinduoduo.express.d.b(this);
            }
            if (!this.ar && TextUtils.isEmpty(this.orderSn)) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073kN", "0");
                finish();
                return;
            }
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073lc", "0");
            finish();
        }
        if (com.xunmeng.pinduoduo.express.util.a.v()) {
            bQ(new a() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.12
                @Override // com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.a
                public void b(boolean z3) {
                    Logger.logI("ExpressMapFragmentWithWeb", "onLoadLibraryResult: " + z3, "0");
                    ExpressMapFragmentWithWeb.this.aS = z3;
                    if (!z3) {
                        com.xunmeng.pinduoduo.map.base.utils.a.c();
                    }
                }
            });
        } else if (!MapFragment.s(getContext())) {
            this.aS = false;
            com.xunmeng.pinduoduo.map.base.utils.a.c();
        }
        registerEvent("PDDQRScanScenceDidFinishScanNotification", BotMessageConstants.LOGIN_CANCEL, BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.AFTER_SALES_STATUS_CHANGED_NOTIFICATION);
        if (com.xunmeng.pinduoduo.express.util.a.u()) {
            this.bx.a(getContext());
        }
        bP();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        com.xunmeng.pinduoduo.express.a.b bVar = this.aK;
        if (bVar != null) {
            bVar.O();
        }
        super.onDestroy();
        MessageCenter.getInstance().unregister(this.bI);
    }

    public void r() {
        if (!TextUtils.isEmpty(this.orderSn)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073oD", "0");
            com.xunmeng.pinduoduo.express.d.b bVar = this.aH;
            if (bVar != null) {
                bVar.c(this, this, 0, 0, this.orderSn, com.pushsdk.a.d, 2);
            }
            if (!this.ar) {
                com.xunmeng.pinduoduo.express.b.b.d(this.orderSn, requestTag(), this.e);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073pb", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        int i;
        MapFragment mapFragment = this.aQ;
        if (mapFragment != null) {
            mapFragment.n(true);
            MapFragment mapFragment2 = this.aQ;
            int i2 = this.aY;
            int px2dip = ScreenUtil.px2dip(this.aV);
            if (this.by) {
                i = 100;
            } else {
                i = 0;
            }
            mapFragment2.m(i2, px2dip - i, false);
        }
        SlidingUpPanelLayout slidingUpPanelLayout = this.ba;
        if (slidingUpPanelLayout != null) {
            slidingUpPanelLayout.setAnchorPoint(this.aW);
            this.ba.setPanelState(SlidingUpPanelLayout.PanelState.ANCHORED);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void E(String str, IDialog iDialog, View view) {
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0916a9);
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_express_acquire_dialog_title));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f0916a8);
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, str);
        }
    }

    private void bP() {
        if (com.xunmeng.pinduoduo.express.util.a.A()) {
            com.xunmeng.pinduoduo.express.b.b.k(this.orderSn, getTag(), new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.13
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    final JSONObject optJSONObject;
                    Logger.logI("ExpressMapFragmentWithWeb", "requestPushCoupon:" + jSONObject, "0");
                    if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)) != null && optJSONObject.optBoolean("has_qualification")) {
                        HandlerBuilder.getMainHandler(ThreadBiz.Order).postDelayed("ExpressMapFragmentWithWeb#requestPushCoupon", new Runnable() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.13.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (ExpressMapFragmentWithWeb.this.l() && com.xunmeng.pinduoduo.express.util.a.B()) {
                                    ExpressMapFragmentWithWeb.this.bz = com.xunmeng.pinduoduo.express.util.d.d(ExpressMapFragmentWithWeb.this.getContext(), com.xunmeng.pinduoduo.express.util.d.c, optJSONObject.toString(), "express_push_coupon", "express_push_coupon", true, null);
                                }
                            }
                        }, 2000L);
                    }
                }
            });
        }
    }

    private void bR() {
        float f;
        Context context = getContext();
        if (this.aT && context != null) {
            this.aX = ScreenUtil.getStatusBarHeight(context);
            if (Build.VERSION.SDK_INT >= 17) {
                this.aZ = ScreenUtil.getFullScreenHeight(getActivity());
            } else {
                this.aZ = (int) ScreenUtil.getScreenHeight();
            }
        } else {
            this.aZ = (int) ScreenUtil.getScreenHeight();
        }
        if (this.by) {
            f = 0.15f;
        } else {
            f = 0.35f;
        }
        this.bD = f;
        this.aY = ScreenUtil.px2dip(this.aX) + 46 + 10;
        int i = this.aZ;
        double d = i;
        Double.isNaN(d);
        this.aU = (int) (d * 0.4d);
        float f2 = this.bD;
        this.aV = (int) (i * (1.0f - f2));
        double dip2px = (((i * f2) - ScreenUtil.dip2px(42.0f)) - this.aX) - com.xunmeng.pinduoduo.express.d.a.e;
        double d2 = this.aZ;
        Double.isNaN(d2);
        double dip2px2 = ScreenUtil.dip2px(42.0f);
        Double.isNaN(dip2px2);
        double d3 = (d2 * 0.6d) - dip2px2;
        double d4 = this.aX;
        Double.isNaN(d4);
        Double.isNaN(dip2px);
        float f3 = (float) (dip2px / (d3 - d4));
        this.aW = f3;
        this.aW = 1.0f - f3;
        PLog.logI("ExpressMapFragmentWithWeb", "bottomHeight:" + this.aU + ", normalHeight:" + this.aV + ", anchor:" + this.aW + ", statusH:" + this.aX, "0");
    }

    private void bS(View view) {
        RelativeLayout relativeLayout;
        this.bF = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0907f0);
        this.bG = view.findViewById(R.id.pdd_res_0x7f090339);
        this.bH = (ImageView) view.findViewById(R.id.pdd_res_0x7f09033a);
        View view2 = this.bG;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.15
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    if (ExpressMapFragmentWithWeb.this.bF != null) {
                        ExpressMapFragmentWithWeb.this.bF.setVisibility(8);
                    }
                }
            });
        }
        SlidingUpPanelLayout slidingUpPanelLayout = (SlidingUpPanelLayout) view.findViewById(R.id.pdd_res_0x7f091cc7);
        this.ba = slidingUpPanelLayout;
        if (slidingUpPanelLayout != null) {
            slidingUpPanelLayout.setVisibility(4);
            this.ba.setPanelState(SlidingUpPanelLayout.PanelState.ANCHORED);
            this.ba.setPanelHeight(this.aU);
            this.ba.setAnchorPoint(this.aW);
            this.ba.setSlideViewTopMargin(ScreenUtil.dip2px(42.0f) + this.aX);
            this.ba.c(new SlidingUpPanelLayout.PanelSlideListener() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.16
                @Override // com.xunmeng.pinduoduo.express.view.bottomsheet.SlidingUpPanelLayout.PanelSlideListener
                public void onPanelSlide(View view3, float f) {
                    if (ExpressMapFragmentWithWeb.this.ba != null) {
                        if (f >= ExpressMapFragmentWithWeb.this.aW && ExpressMapFragmentWithWeb.this.bf != null && ExpressMapFragmentWithWeb.this.bg) {
                            double d = f - ExpressMapFragmentWithWeb.this.aW;
                            Double.isNaN(d);
                            float f2 = (float) (d / 0.5d);
                            PLog.logI("ExpressMapFragmentWithWeb", String.valueOf(f2), "0");
                            if (f2 > 1.0f) {
                                f2 = 1.0f;
                            }
                            ExpressMapFragmentWithWeb.this.bf.c(f2);
                        } else if (ExpressMapFragmentWithWeb.this.bf != null) {
                            ExpressMapFragmentWithWeb.this.bf.d();
                        }
                        if (f < 1.0f && ExpressMapFragmentWithWeb.this.aK != null) {
                            ExpressMapFragmentWithWeb.this.aK.s(true);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.express.view.bottomsheet.SlidingUpPanelLayout.PanelSlideListener
                public void onPanelStateChanged(View view3, SlidingUpPanelLayout.PanelState panelState, SlidingUpPanelLayout.PanelState panelState2) {
                    if (!ExpressMapFragmentWithWeb.this.isAdded()) {
                        return;
                    }
                    int i = 0;
                    if (panelState2 == SlidingUpPanelLayout.PanelState.EXPANDED) {
                        ExpressMapFragmentWithWeb.this.bT(false);
                    } else if (panelState2 == SlidingUpPanelLayout.PanelState.COLLAPSED) {
                        ExpressMapFragmentWithWeb.this.bT(true);
                        if (ExpressMapFragmentWithWeb.this.aQ != null) {
                            ExpressMapFragmentWithWeb.this.aQ.n(false);
                            ExpressMapFragmentWithWeb.this.aQ.m(ExpressMapFragmentWithWeb.this.aY, ScreenUtil.px2dip(ExpressMapFragmentWithWeb.this.aU + 50), true);
                        } else if (ExpressMapFragmentWithWeb.this.bb && ExpressMapFragmentWithWeb.this.aQ == null && ExpressMapFragmentWithWeb.this.bc != null) {
                            try {
                                AMNotification aMNotification = AMNotification.get();
                                StringBuilder sb = new StringBuilder();
                                sb.append("{x:0,y:");
                                double dip2px = ScreenUtil.dip2px((ScreenUtil.px2dip(ExpressMapFragmentWithWeb.this.aX) * 2) + 56);
                                Double.isNaN(dip2px);
                                double d = dip2px * 1.0d;
                                double height = ExpressMapFragmentWithWeb.this.bc.getHeight();
                                Double.isNaN(height);
                                sb.append(d / height);
                                sb.append(",width:1,height:");
                                double dip2px2 = ScreenUtil.dip2px((ScreenUtil.px2dip(ExpressMapFragmentWithWeb.this.aX) * 2) + 56) + ExpressMapFragmentWithWeb.this.aU + 50;
                                Double.isNaN(dip2px2);
                                double d2 = dip2px2 * 1.0d;
                                double height2 = ExpressMapFragmentWithWeb.this.bc.getHeight();
                                Double.isNaN(height2);
                                sb.append(1.0d - (d2 / height2));
                                sb.append("} ");
                                aMNotification.broadcast("PDDMapSetDisplayArea", com.xunmeng.pinduoduo.aop_defensor.k.a(sb.toString()));
                            } catch (JSONException e) {
                                ThrowableExtension.printStackTrace(e);
                            }
                        }
                        if (!ExpressMapFragmentWithWeb.this.bh) {
                            NewEventTrackerUtils.with(ExpressMapFragmentWithWeb.this.getContext()).pageElSn(4599377).append("order_sn", ExpressMapFragmentWithWeb.this.orderSn).op(EventStat.Op.DOWN_SLIDE).track();
                            ExpressMapFragmentWithWeb.this.bh = true;
                        }
                    } else if (panelState2 == SlidingUpPanelLayout.PanelState.ANCHORED) {
                        ExpressMapFragmentWithWeb.this.bT(true);
                        if (ExpressMapFragmentWithWeb.this.aQ != null) {
                            ExpressMapFragmentWithWeb.this.aQ.n(true);
                            MapFragment mapFragment = ExpressMapFragmentWithWeb.this.aQ;
                            int i2 = ExpressMapFragmentWithWeb.this.aY;
                            int px2dip = ScreenUtil.px2dip(ExpressMapFragmentWithWeb.this.aV);
                            if (ExpressMapFragmentWithWeb.this.by) {
                                i = 100;
                            }
                            mapFragment.m(i2, px2dip - i, true);
                        } else if (ExpressMapFragmentWithWeb.this.bb && ExpressMapFragmentWithWeb.this.aQ == null && ExpressMapFragmentWithWeb.this.bc != null) {
                            try {
                                AMNotification aMNotification2 = AMNotification.get();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("{x:0,y:");
                                double dip2px3 = ScreenUtil.dip2px((ScreenUtil.px2dip(ExpressMapFragmentWithWeb.this.aX) * 2) + 56);
                                Double.isNaN(dip2px3);
                                double d3 = dip2px3 * 1.0d;
                                double height3 = ExpressMapFragmentWithWeb.this.bc.getHeight();
                                Double.isNaN(height3);
                                sb2.append(d3 / height3);
                                sb2.append(",width:1,height:");
                                double dip2px4 = ScreenUtil.dip2px((ScreenUtil.px2dip(ExpressMapFragmentWithWeb.this.aX) * 2) + 56) + ExpressMapFragmentWithWeb.this.aV;
                                Double.isNaN(dip2px4);
                                double d4 = dip2px4 * 1.0d;
                                double height4 = ExpressMapFragmentWithWeb.this.bc.getHeight();
                                Double.isNaN(height4);
                                sb2.append(1.0d - (d4 / height4));
                                sb2.append("} ");
                                aMNotification2.broadcast("PDDMapSetDisplayArea", com.xunmeng.pinduoduo.aop_defensor.k.a(sb2.toString()));
                            } catch (JSONException e2) {
                                ThrowableExtension.printStackTrace(e2);
                            }
                        }
                    }
                }
            });
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091d4b);
        this.aD = relativeLayout2;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        if (view.findViewById(R.id.pdd_res_0x7f090dd7) != null) {
            view.findViewById(R.id.pdd_res_0x7f090dd7).setOnClickListener(this);
        }
        this.az = view.findViewById(R.id.pdd_res_0x7f090f41);
        this.aA = view.findViewById(R.id.pdd_res_0x7f090dec);
        this.aC = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091414);
        this.aB = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c48);
        if (this.f14685a) {
            bX();
        } else {
            RelativeLayout relativeLayout3 = this.aC;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
        }
        if (getActivity() != null && (relativeLayout = this.aD) != null) {
            this.bf = new com.xunmeng.pinduoduo.express.d.c(view, relativeLayout, getActivity(), this.bg);
        }
        this.ax = (TextView) view.findViewById(R.id.tv_title);
        com.xunmeng.pinduoduo.express.a.b bVar = new com.xunmeng.pinduoduo.express.a.b(this.mReferScene, this.ar, this, this.aG, this.bg);
        this.aK = bVar;
        bVar.c = this.bf;
        this.aK.setPreLoading(true);
        this.aK.e = this.aM;
        this.aK.m = this.aF;
        this.aK.k = this.orderSn;
        this.aK.l = this.external;
        this.aK.setOnBindListener(this);
        this.aK.setOnLoadMoreListener(this);
        this.aK.i = this.goodsId;
        this.aK.j = this.by;
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090856);
        this.at = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.express.c

                /* renamed from: a  reason: collision with root package name */
                private final ExpressMapFragmentWithWeb f14727a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    this.f14727a.K(view3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14727a = this;
                }
            });
        }
        this.au = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09045a);
        this.av = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09045b);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f091cc9);
        this.aw = findViewById2;
        if (findViewById2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 8);
        }
        this.aE = view.findViewById(R.id.pdd_res_0x7f091d4c);
        this.bc = (ExpressMapWebView) view.findViewById(R.id.pdd_res_0x7f09010d);
        Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag("web");
        PLog.logI("ExpressMapFragmentWithWeb", "last pid webFragment=" + findFragmentByTag, "0");
        if (findFragmentByTag != null && (findFragmentByTag instanceof WebFragment)) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.remove((WebFragment) findFragmentByTag);
            beginTransaction.commit();
        }
        if (this.aS && this.be) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073lo", "0");
            ExpressMapWebView expressMapWebView = this.bc;
            if (expressMapWebView != null) {
                expressMapWebView.setVisibility(8);
            }
            this.aQ = new MapFragment();
            getChildFragmentManager().beginTransaction().add(R.id.pdd_res_0x7f091060, this.aQ).commit();
        } else if (this.bb) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073lp", "0");
            this.aS = true;
            ExpressMapWebView expressMapWebView2 = this.bc;
            if (expressMapWebView2 != null) {
                expressMapWebView2.setVisibility(0);
            }
        } else {
            this.aS = false;
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.bs, bt, bu);
            ExpressMapWebView expressMapWebView3 = this.bc;
            if (expressMapWebView3 != null) {
                expressMapWebView3.setVisibility(8);
            }
            ci(view);
        }
        bT(this.aS);
    }

    private void bU(TimeForecast timeForecast) {
        String traceStatusDesc;
        String str = com.pushsdk.a.d;
        if (timeForecast == null) {
            com.xunmeng.pinduoduo.express.d.c cVar = this.bf;
            if (cVar != null) {
                cVar.a(ImString.get(R.string.app_express_find_shipping));
            }
            MapFragment mapFragment = this.aQ;
            if (mapFragment != null) {
                mapFragment.t(com.pushsdk.a.d);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(timeForecast.getTraceStatusDesc())) {
            str = timeForecast.getTraceStatusDesc();
        }
        this.traceStatus = str;
        com.xunmeng.pinduoduo.express.d.c cVar2 = this.bf;
        if (cVar2 != null) {
            if (TextUtils.isEmpty(timeForecast.getTraceStatusDesc())) {
                traceStatusDesc = ImString.get(R.string.app_express_find_shipping);
            } else {
                traceStatusDesc = timeForecast.getTraceStatusDesc();
            }
            cVar2.a(traceStatusDesc);
        }
        if (this.aQ != null && !TextUtils.equals(ImString.getString((int) R.string.app_express_transporting), this.traceStatus)) {
            this.aQ.t(timeForecast.getTraceStatusDesc());
        }
    }

    private void cc(TextView textView, OrderButton orderButton) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, orderButton.getButtonText());
        OrderButton.Style style = orderButton.getStyle();
        if (style != null && getContext() != null) {
            if (style.getColor() == 1) {
                textView.setBackgroundResource(R.drawable.pdd_res_0x7f0704e8);
                textView.setTextColor(ap.a(getContext(), R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602b3, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602c2));
            } else {
                textView.setBackgroundResource(R.drawable.pdd_res_0x7f0704e3);
                textView.setTextColor(ap.a(getContext(), R.color.pdd_res_0x7f0602a4, R.color.pdd_res_0x7f0602a3, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602a2));
            }
        } else if (getContext() != null) {
            textView.setBackgroundResource(R.drawable.pdd_res_0x7f0704e3);
            textView.setTextColor(ap.a(getContext(), R.color.pdd_res_0x7f0602a4, R.color.pdd_res_0x7f0602a3, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602a2));
        }
        int type = orderButton.getType();
        if (type != 1) {
            if (type != 2) {
                if (type == 10000) {
                    textView.setOnClickListener(this.g);
                    return;
                }
                return;
            }
            textView.setOnClickListener(this.h);
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ExpressMapFragmentWithWeb.this.m("APP_EXPRESS_DETAIL", -1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce(final String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073mA", "0");
            return;
        }
        DialogHelper.showCustomContentWithBottomRedBtn((FragmentActivity) getContext(), R.layout.pdd_res_0x7f0c01d1, ImString.getString((int) R.string.app_express_dialog_confirm), f.f14803a, new IDialog.OnCreateViewListener(str) { // from class: com.xunmeng.pinduoduo.express.g

            /* renamed from: a  reason: collision with root package name */
            private final String f14804a;

            @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
            public void onCreateView(IDialog iDialog, View view) {
                ExpressMapFragmentWithWeb.E(this.f14804a, iDialog, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14804a = str;
            }

            @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
            public void onCloseBtnClick(IDialog iDialog, View view) {
                com.xunmeng.android_ui.dialog.f.a(this, iDialog, view);
            }
        }, h.f14805a);
        NewEventTrackerUtils.with(this).pageElSn(1032704).append("order_sn", this.orderSn).impr().track();
    }

    protected static void i(String str) {
        PLog.logD("ExpressMapFragmentWithWeb", ImString.format(R.string.app_express_map_fragment_time_log, Long.valueOf(System.currentTimeMillis() - c), Long.valueOf(System.currentTimeMillis() - b), str), "0");
        b = System.currentTimeMillis();
    }

    protected static void j() {
        b = System.currentTimeMillis();
        c = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(View view) {
        EventTrackSafetyUtils.with(this).pageElSn(99666).click().track();
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073qW", "0");
        com.xunmeng.pinduoduo.express.b.b.h(this.orderSn, "APP_EXPRESS_DETAIL", getTag(), new AnonymousClass5());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(JSONObject jSONObject, String str, FragmentActivity fragmentActivity, IDialog iDialog, View view) {
        if (!aa.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073rg", "0");
            Map<String, String> i = com.xunmeng.pinduoduo.express.util.e.i(this, jSONObject, true);
            if (TextUtils.isEmpty(str)) {
                iDialog.dismiss();
            } else {
                RouterService.getInstance().go(fragmentActivity, str, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(JSONObject jSONObject, String str, FragmentActivity fragmentActivity, IDialog iDialog, View view) {
        if (!aa.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073rh", "0");
            Map<String, String> i = com.xunmeng.pinduoduo.express.util.e.i(this, jSONObject, true);
            if (TextUtils.isEmpty(str)) {
                iDialog.dismiss();
            } else {
                RouterService.getInstance().go(fragmentActivity, str, i);
            }
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public JSONObject getExtraHttpParams() {
        return com.xunmeng.android_ui.smart_list.interfacecs.c.d(this);
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.c
    public void k(NewShipping.PostmanReward postmanReward) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setUrl(postmanReward.postmanRewardUrl);
        highLayerData.setDisplayType(1);
        highLayerData.setBlockLoading(1);
        highLayerData.setRenderId(10);
        com.xunmeng.pinduoduo.popup.highlayer.a C = com.xunmeng.pinduoduo.popup.j.C(activity, highLayerData);
        this.bC = C;
        if (C != null) {
            C.addHighLayerListener(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.1
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void c(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str) {
                    super.c(aVar, i, str);
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00073k3", "0");
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                    super.e(aVar, popupState, popupState2);
                    int i = AnonymousClass11.f14688a[popupState2.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ExpressMapFragmentWithWeb.this.bB = false;
                                return;
                            }
                            return;
                        }
                        ExpressMapFragmentWithWeb.this.hideLoading();
                        ExpressMapFragmentWithWeb.this.bB = true;
                        return;
                    }
                    ExpressMapFragmentWithWeb.this.showLoading(com.pushsdk.a.d, true, new String[0]);
                }
            });
        }
    }

    public boolean l() {
        com.xunmeng.pinduoduo.popup.container.c K;
        FragmentActivity activity = getActivity();
        if (activity == null || this.bA || (K = com.xunmeng.pinduoduo.popup.j.K(activity)) == null || !K.getAllPopLayers().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.c
    public void m(final String str, final int i) {
        if (aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(this).pageElSn(99664).click().track();
        com.xunmeng.pinduoduo.express.b.b.j(this.orderSn, str, getTag(), new CMTCallback<QueryReceiptResponse>() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, QueryReceiptResponse queryReceiptResponse) {
                if (!ExpressMapFragmentWithWeb.this.isAdded()) {
                    return;
                }
                if (queryReceiptResponse == null) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00073k2", "0");
                } else if (ExpressMapFragmentWithWeb.this.cd(queryReceiptResponse.commonPop)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073kD", "0");
                } else {
                    PLog.logD(com.pushsdk.a.d, "\u0005\u00073kE", "0");
                    if (ExpressMapFragmentWithWeb.this.bI == null) {
                        ExpressMapFragmentWithWeb.this.bI = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.4.1
                            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
                            public void onReceive(Message0 message0) {
                                String str2;
                                try {
                                    str2 = message0.payload.optString("order_sn");
                                } catch (Exception e) {
                                    Logger.e("ExpressMapFragmentWithWeb", e);
                                    str2 = null;
                                }
                                if (!TextUtils.isEmpty(str2) && com.xunmeng.pinduoduo.aop_defensor.l.R(ExpressMapFragmentWithWeb.this.orderSn, str2)) {
                                    ExpressMapFragmentWithWeb.this.onPullRefresh();
                                }
                            }
                        };
                    }
                    MessageCenter.getInstance().register(ExpressMapFragmentWithWeb.this.bI, BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(queryReceiptResponse));
                        jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "order_list");
                        jSONObject.put("goods_id", ExpressMapFragmentWithWeb.this.goodsId);
                        jSONObject.put("thumb_url", ExpressMapFragmentWithWeb.this.aM);
                        jSONObject.put("order_sn", ExpressMapFragmentWithWeb.this.orderSn);
                        jSONObject.put(Consts.PAGE_SOURCE, str);
                        jSONObject.put("page_sn", ExpressMapFragmentWithWeb.this.pageSn);
                    } catch (JSONException e) {
                        Logger.e("ExpressMapFragmentWithWeb", e);
                    }
                    final Context context = ExpressMapFragmentWithWeb.this.getContext();
                    if (!(context instanceof Activity)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073kF", "0");
                        return;
                    }
                    String format = ImString.format(R.string.app_order_url_confirm_order, "5.75.0", "v8", 1);
                    Logger.logI("ExpressMapFragmentWithWeb", "order receive highLayer url:" + format, "0");
                    com.xunmeng.pinduoduo.popup.j.w().b(format).c("confirm_ship").d(jSONObject.toString()).k(true).i().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.4.2
                        @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                        public void a(JSONObject jSONObject2) {
                            if (jSONObject2 == null) {
                                return;
                            }
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073k1\u0005\u0007%s", "0", jSONObject2.toString());
                            if (jSONObject2.optInt("type", -1) != 0) {
                                return;
                            }
                            Activity activity = (Activity) context;
                            if (activity.isFinishing()) {
                                return;
                            }
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("goods_id", ExpressMapFragmentWithWeb.this.goodsId);
                                jSONObject3.put("page_sn", ExpressMapFragmentWithWeb.this.pageSn);
                                jSONObject3.put(Consts.PAGE_SOURCE, "1");
                                jSONObject3.put("order_sn", ExpressMapFragmentWithWeb.this.orderSn);
                                jSONObject3.put("star", i);
                            } catch (JSONException e2) {
                                Logger.i("ExpressMapFragmentWithWeb", e2);
                            }
                            com.xunmeng.pinduoduo.popup.j.w().b(jSONObject2.optString(BaseFragment.EXTRA_KEY_PUSH_URL)).c("pdd_quick_comment").d(jSONObject3.toString()).i().A(activity);
                        }
                    }).A((Activity) context);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                    ToastUtil.showCustomToast(httpError.getError_msg());
                } else {
                    ToastUtil.showCustomToast(ImString.get(R.string.network_error));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ToastUtil.showCustomToast(ImString.get(R.string.network_error));
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        i("onActivityCreated");
        showLoading(com.pushsdk.a.d, new String[0]);
        if (com.aimi.android.common.auth.b.K()) {
            if (this.aH != null) {
                bY(false);
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(activity);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        com.xunmeng.pinduoduo.express.a.b bVar;
        super.onBecomeVisible(z);
        if (z && (bVar = this.aK) != null && bVar.r) {
            this.aK.A();
        }
        if (z) {
            ImpressionTracker impressionTracker = this.aN;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
                return;
            }
            return;
        }
        ImpressionTracker impressionTracker2 = this.aN;
        if (impressionTracker2 != null) {
            impressionTracker2.stopTracking();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        if (view.getId() == R.id.pdd_res_0x7f0918a6) {
            com.xunmeng.pinduoduo.express.b.b.c(this.orderSn, requestTag(), this.f);
            v().pageElSn(43368).click().track();
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073pA", "0");
        } else if (view.getId() == R.id.pdd_res_0x7f090dd7) {
            if (isAdded()) {
                bO();
            }
        } else if (view.getId() == R.id.pdd_res_0x7f090f41) {
            if (this.ar) {
                com.xunmeng.pinduoduo.express.b.b.b(this.aF, this.aG, this.mEntrySource, this.bM);
                EventTrackSafetyUtils.with(getContext()).pageElSn(320442).click().track();
            } else {
                com.xunmeng.pinduoduo.express.b.b.a(this.aF, this.aG, this.orderSn, this.bN);
                EventTrackSafetyUtils.with(getContext()).pageElSn(320442).click().track();
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073qe", "0");
        } else if (view.getId() == R.id.pdd_res_0x7f0904c1) {
            com.xunmeng.pinduoduo.express.util.e.g(getContext(), true);
            CommonListIdProvider commonListIdProvider = new CommonListIdProvider();
            commonListIdProvider.generateListId();
            this.aR = commonListIdProvider.getListId();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("order_sn", this.orderSn);
                RouterService.getInstance().go(getContext(), new Uri.Builder().path("qr_scan.html").appendQueryParameter("scene_data", jSONObject.toString()).appendQueryParameter("session_id", this.aR).appendQueryParameter("front_end_scene", "LOGISTICS_DETAILS_PAGE").build().toString(), null);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.RequestCallback
    public void onFailure(Exception exc) {
        if (!isAdded()) {
            return;
        }
        PLog.e("ExpressMapFragmentWithWeb", "requestFailed", exc);
        if (this.aO && com.xunmeng.pinduoduo.express.util.a.d()) {
            if (this.as == null) {
                this.as = (ProductListView) this.rootView.findViewById(R.id.pdd_res_0x7f091230);
            }
            this.bk = true;
            ProductListView productListView = this.as;
            if (productListView != null) {
                productListView.setBackgroundColor(0);
            }
            ErrorStateView errorStateView = getErrorStateView();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) errorStateView.getLayoutParams();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            RelativeLayout relativeLayout = this.aD;
            if (relativeLayout != null) {
                relativeLayout.measure(makeMeasureSpec, makeMeasureSpec2);
            }
            layoutParams.topMargin = this.aD.getMeasuredHeight() + BarUtils.l(getContext());
            errorStateView.setLayoutParams(layoutParams);
            showErrorStateView(-1);
            RelativeLayout relativeLayout2 = this.aD;
            if (relativeLayout2 != null) {
                if (relativeLayout2.findViewById(R.id.pdd_res_0x7f090f41) != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.aD.findViewById(R.id.pdd_res_0x7f090f41), 8);
                }
                if (this.aD.findViewById(R.id.pdd_res_0x7f091df3) != null) {
                    this.aD.findViewById(R.id.pdd_res_0x7f091df3).setBackgroundColor(0);
                }
                if (this.aD.findViewById(R.id.pdd_res_0x7f090afc) != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.aD.findViewById(R.id.pdd_res_0x7f090afc), 0);
                }
                if (this.aD.findViewById(R.id.pdd_res_0x7f090b01) != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.aD.findViewById(R.id.pdd_res_0x7f090b01), 8);
                }
            }
        }
        if (this.aL) {
            n();
            this.aL = false;
        } else {
            com.xunmeng.pinduoduo.express.a.b bVar = this.aK;
            if (bVar != null) {
                bVar.stopLoadingMore(false);
            }
        }
        hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (!isAdded()) {
            return;
        }
        String str = message0.name;
        char c2 = 65535;
        boolean z = false;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -630930416:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_CANCEL)) {
                    c2 = 1;
                    break;
                }
                break;
            case 649076125:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.AFTER_SALES_STATUS_CHANGED_NOTIFICATION)) {
                    c2 = 2;
                    break;
                }
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c2 = 0;
                    break;
                }
                break;
            case 1316736593:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDQRScanScenceDidFinishScanNotification")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2) {
                    if (c2 == 3) {
                        String str2 = this.aR;
                        if (str2 != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str2, message0.payload.optString("session_id"))) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073k8", "0");
                            cl();
                            ToastUtil.showSafeToast(getActivity(), ImString.get(R.string.app_express_scan_code));
                            onPullRefresh();
                            return;
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073k9", "0");
                        return;
                    }
                    return;
                }
                onPullRefresh();
                return;
            }
            bO();
            return;
        }
        if (message0.payload.optInt("type") == 0) {
            z = true;
        }
        if (z) {
            onPullRefresh();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        i("onResume");
        this.bA = false;
        View view = this.aw;
        if (view != null && view.getVisibility() != 8) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aw, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.bq && this.bn != -1) {
            long currentTimeMillis = System.currentTimeMillis();
            this.bo = currentTimeMillis;
            this.bp = currentTimeMillis - this.bn;
            if (!TextUtils.isEmpty(this.br) && this.bp > com.xunmeng.pinduoduo.aop_defensor.h.d(this.br)) {
                r();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        com.xunmeng.pinduoduo.popup.highlayer.a aVar;
        super.onStop();
        this.bq = true;
        this.bA = true;
        this.bn = System.currentTimeMillis();
        if (com.xunmeng.pinduoduo.express.util.a.B() && (aVar = this.bz) != null) {
            aVar.dismiss();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
        if (r13 != 2) goto L90;
     */
    @Override // com.xunmeng.pinduoduo.interfaces.RequestCallback
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void requestSuccess(int r13, com.xunmeng.pinduoduo.express.entry.NewExpressEntity r14) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.requestSuccess(int, com.xunmeng.pinduoduo.express.entry.NewExpressEntity):void");
    }

    @Override // com.xunmeng.pinduoduo.interfaces.RequestCallback
    public void requestError(int i, HttpError httpError) {
        if (!isAdded()) {
            return;
        }
        PLog.logE("ExpressMapFragmentWithWeb", "requestError, " + httpError.toString(), "0");
        if (i == 0) {
            this.aO = false;
            com.xunmeng.pinduoduo.express.a.b bVar = this.aK;
            if (bVar != null) {
                bVar.h = true;
            }
        }
        if (this.aL) {
            n();
            this.aL = false;
        }
        hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.c
    public void u(String str) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setUrl(str);
        highLayerData.setDisplayType(1);
        highLayerData.setBlockLoading(1);
        highLayerData.setRenderId(10);
        com.xunmeng.pinduoduo.popup.highlayer.a C = com.xunmeng.pinduoduo.popup.j.C(activity, highLayerData);
        this.bE = C;
        if (C != null) {
            C.addHighLayerListener(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb.10
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void c(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str2) {
                    super.c(aVar, i, str2);
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00073k3", "0");
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                    super.e(aVar, popupState, popupState2);
                    int i = AnonymousClass11.f14688a[popupState2.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ExpressMapFragmentWithWeb.this.bB = false;
                                return;
                            }
                            return;
                        }
                        ExpressMapFragmentWithWeb.this.hideLoading();
                        ExpressMapFragmentWithWeb.this.bB = true;
                        return;
                    }
                    ExpressMapFragmentWithWeb.this.showLoading(com.pushsdk.a.d, true, new String[0]);
                }
            });
        }
    }

    public EventTrackSafetyUtils.Builder v() {
        return EventTrackSafetyUtils.with(this).append("order_sn", this.orderSn).append("goodsId", this.goodsId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void D(DialogInterface dialogInterface) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(View view) {
        o();
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void onLoadMoreState(boolean z) {
        com.xunmeng.android_ui.smart_list.interfacecs.c.a(this, z);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void onRefreshState(boolean z) {
        com.xunmeng.android_ui.smart_list.interfacecs.c.b(this, z);
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.a
    public void p(boolean z) {
        this.aP = z;
    }

    public void s(boolean z) {
        this.aO = z;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    private void bX() {
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.d
    public String A() {
        return this.mReferScene;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.RequestCallback
    public void beforeRequest() {
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.c
    public boolean t() {
        return this.aS;
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.d
    public String w() {
        return this.aG;
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.d
    public String x() {
        return this.aF;
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.d
    public String y() {
        return this.mEntrySource;
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.d
    public boolean z() {
        return this.ar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        super.onBecomeVisible(z, visibleType);
    }
}
