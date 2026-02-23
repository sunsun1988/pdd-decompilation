package com.xunmeng.pinduoduo.goods;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.cmt.CmtProperty;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter;
import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.apm.caton.FpsAndDropFrameInfo;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.BottomRecStaggerGridLayoutManager;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BubbleSection;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.CommentStatus;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.entity.LeibnizResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.entity.RulerTag;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentResponse;
import com.xunmeng.pinduoduo.goods.entity.comment.MallReviewEntranceInfo;
import com.xunmeng.pinduoduo.goods.entity.e;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.entity.section.sub.DiscountPopSection;
import com.xunmeng.pinduoduo.goods.model.GoodsDetailSkuDataProvider;
import com.xunmeng.pinduoduo.goods.model.ac;
import com.xunmeng.pinduoduo.goods.model.ad;
import com.xunmeng.pinduoduo.goods.model.ae;
import com.xunmeng.pinduoduo.goods.model.ag;
import com.xunmeng.pinduoduo.goods.navigation.NavigationView;
import com.xunmeng.pinduoduo.goods.service.IGoodsLiveWindowService;
import com.xunmeng.pinduoduo.goods.service.video.IGoodsBannerVideoService;
import com.xunmeng.pinduoduo.goods.titan.price.PriceTitanPushHandler;
import com.xunmeng.pinduoduo.goods.util.am;
import com.xunmeng.pinduoduo.goods.util.aq;
import com.xunmeng.pinduoduo.goods.util.as;
import com.xunmeng.pinduoduo.goods.util.au;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.GoodsDetailBulletChat;
import com.xunmeng.pinduoduo.goods.widget.al;
import com.xunmeng.pinduoduo.goods.widget.aw;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.af;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@CmtProperty(pageSn = 10014, periodNum = 3)
@ManualPV
/* loaded from: classes4.dex */
public class ProductDetailFragment extends PDDFragment implements IDataLoaderStateListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.app_swipe.a.a, ab, com.xunmeng.pinduoduo.goods.card.d, ac, com.xunmeng.pinduoduo.goods.model.z, as, com.xunmeng.pinduoduo.goods.w.a, com.xunmeng.pinduoduo.popup.page.a {
    public static com.android.efix.a b;
    private String bN;
    private String bO;
    private String bP;
    private Map<String, String> bQ;
    private ImpressionTracker bR;
    private ProductListView bS;
    private NavigationView bT;
    private View bU;
    private GoodsDetailBulletChat bV;
    private FrameLayout bW;
    private FrameLayout bY;
    private FrameLayout bZ;
    com.xunmeng.pinduoduo.popup.highlayer.a c;
    private int cD;
    private PostcardExt cE;
    private PostcardExt cF;
    private String cG;
    private int cX;
    private FrameLayout ca;
    private TextView cb;

    /* renamed from: cc  reason: collision with root package name */
    private ConstraintLayout f15613cc;
    private IconSVGView cd;
    private TextView cf;
    private ViewSwitcher cg;
    private ViewStub ch;
    private View ci;
    private RelativeLayout cj;
    private com.xunmeng.pinduoduo.goods.y.g ck;
    private View cl;
    private ViewStub cm;
    private ViewStub cn;
    private ViewStub co;
    private com.xunmeng.pinduoduo.goods.b.h cp;
    private com.xunmeng.pinduoduo.goods.navigation.b cq;
    private com.xunmeng.pinduoduo.app_bubble.s cr;
    private IScreenShotService cs;
    private com.xunmeng.pinduoduo.goods.model.e cv;
    private com.xunmeng.pinduoduo.goods.y.a.d cw;
    private com.xunmeng.pinduoduo.goods.y.d cx;
    private GoodsViewModel cy;
    int d;
    private com.xunmeng.pinduoduo.goods.f.b dA;
    private com.xunmeng.pinduoduo.goods.w.b dB;
    private boolean dC;
    private com.xunmeng.pinduoduo.goods.card.a dD;
    private float dE;
    private com.xunmeng.pinduoduo.goods.bottom.c dF;
    private FrameLayout dG;
    private com.xunmeng.pinduoduo.apm.b.c dI;
    private com.xunmeng.pinduoduo.apm.b.a dJ;
    private com.xunmeng.pinduoduo.apm.caton.a.c dK;
    private IGoodsLiveWindowService dL;
    private int dN;
    private com.xunmeng.pinduoduo.goods.model.w dO;
    private com.xunmeng.pinduoduo.goods.m.b dQ;
    private com.xunmeng.pinduoduo.goods.request.a dR;
    private com.xunmeng.pinduoduo.goods.u.a dS;
    private Runnable dc;
    private boolean dd;
    private long de;
    private com.xunmeng.pinduoduo.goods.service.b df;
    private ForwardProps dg;
    private boolean dh;
    private boolean di;
    private com.xunmeng.pinduoduo.goods.r.a dj;
    private StaggeredGridLayoutManager dm;
    private boolean dn;

    /* renamed from: do  reason: not valid java name */
    private int f7do;
    private int dp;
    private String dq;
    private boolean dr;
    private String ds;
    private String dt;
    private JSONArray du;
    private com.xunmeng.pinduoduo.goods.r.c dv;
    private com.xunmeng.basiccomponent.titan.push.b dx;
    private com.xunmeng.pinduoduo.goods.titan.price.a dy;
    private long dz;
    public com.xunmeng.pinduoduo.goods.model.m e;
    ICommentTrack f;
    @EventTrackInfo(key = "goods_id")
    private String goodsId;
    @EventTrackInfo(key = "goods_status")
    private int goodsStatus;
    @EventTrackInfo(key = "inner_page")
    private int innerPage;
    @EventTrackInfo(key = "page_name", value = "goods_detail")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10014")
    private String pageSN;
    private final String bM = "GoodsDetail.ProductDetailFragment@" + hashCode();
    private boolean bX = false;
    private int ce = com.xunmeng.pinduoduo.goods.utils.a.O;
    private final a ct = new a(0, this);
    private final GoodsDetailSkuDataProvider cu = new GoodsDetailSkuDataProvider(this);
    private boolean cH = false;
    private boolean[] cI = {true, true};
    private boolean cJ = false;
    private boolean cK = false;
    private boolean cL = false;
    private String cM = null;
    private boolean cN = false;
    private boolean cO = false;
    private boolean cP = false;
    private String cQ = null;
    private boolean cR = false;
    private boolean cS = false;
    private boolean cT = false;
    private boolean cU = false;
    private boolean cV = false;
    private boolean cW = false;
    private long cY = 0;
    private int cZ = 0;
    private int da = 0;
    private int db = 0;
    private boolean dk = false;
    private boolean dl = false;
    private boolean dw = true;
    private boolean dH = false;
    private boolean dM = false;
    private final com.xunmeng.pinduoduo.goods.w.b.a dP = new AnonymousClass4();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.ProductDetailFragment$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements com.xunmeng.pinduoduo.goods.w.b.a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15621a;

        @Override // com.xunmeng.pinduoduo.goods.w.b.a
        public void c(final com.xunmeng.pinduoduo.goods.w.d dVar) {
            if (com.android.efix.d.c(new Object[]{dVar}, this, f15621a, false, 7036).f1422a) {
                return;
            }
            if (dVar != null) {
                ProductDetailFragment.this.eI(true);
                if (com.xunmeng.pinduoduo.goods.util.j.cd() && ProductDetailFragment.this.e.t().getPullDownTitleSection() != null) {
                    return;
                }
                HandlerBuilder.getMainHandler(ThreadBiz.Goods).post("OnStackChangedListener#onStackChanged", new Runnable(this, dVar) { // from class: com.xunmeng.pinduoduo.goods.aa

                    /* renamed from: a  reason: collision with root package name */
                    private final ProductDetailFragment.AnonymousClass4 f15630a;
                    private final com.xunmeng.pinduoduo.goods.w.d b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15630a.d(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15630a = this;
                        this.b = dVar;
                    }
                });
                return;
            }
            ProductDetailFragment.this.cf.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.O(ProductDetailFragment.this.cf, ImString.getString((int) R.string.goods_detail_comment_title_new));
            com.xunmeng.pinduoduo.goods.utils.b.j(ProductDetailFragment.this.bS, 0);
            ProductDetailFragment.this.cg.setVisibility(0);
            if (ProductDetailFragment.this.cw != null) {
                ProductDetailFragment.this.cw.f();
            }
            ProductDetailFragment.this.eI(false);
            if (ProductDetailFragment.this.cU) {
                ProductDetailFragment.this.cU = false;
                if (ProductDetailFragment.this.ck != null) {
                    ProductDetailFragment.this.ck.y(0.0f);
                }
            }
        }

        AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(com.xunmeng.pinduoduo.goods.w.d dVar) {
            com.xunmeng.pinduoduo.goods.w.a.a e = dVar.e();
            ProductDetailFragment.this.eH(e.d, e.e, !e.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a extends BaseCallback<GoodsResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15626a;
        private int e;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, GoodsResponse goodsResponse) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), goodsResponse}, this, f15626a, false, 7075).f1422a) {
                return;
            }
            d(goodsResponse, null);
        }

        public void d(GoodsResponse goodsResponse, IntegrationRenderResponse integrationRenderResponse) {
            boolean z = false;
            if (com.android.efix.d.c(new Object[]{goodsResponse, integrationRenderResponse}, this, f15626a, false, 7076).f1422a) {
                return;
            }
            ProductDetailFragment.this.ai().z("oak_response_begin");
            Logger.logI(ProductDetailFragment.this.bM, "\u0005\u00073z6", "0");
            ProductDetailFragment.this.cJ = true;
            boolean c = com.xunmeng.pinduoduo.util.x.c(ProductDetailFragment.this);
            if (goodsResponse != null && c) {
                ProductDetailFragment.this.goodsStatus = goodsResponse.getStatus();
                String a2 = com.xunmeng.pinduoduo.goods.util.q.a(goodsResponse);
                if (!TextUtils.isEmpty(a2) && !TextUtils.equals(ProductDetailFragment.this.goodsId, a2) && this.e > 0) {
                    Logger.logI(ProductDetailFragment.this.bM, "\u0005\u00073z8\u0005\u0007%s", "0", a2);
                    this.e--;
                    if (ProductDetailFragment.this.cE != null) {
                        ProductDetailFragment.this.cE.setGoods_id(a2);
                    }
                    ProductDetailFragment.this.goodsId = a2;
                    ProductDetailFragment.this.cI[0] = true;
                    ProductDetailFragment.this.ep(false);
                    return;
                }
                ProductDetailFragment.this.ai().z("oak_skip_end");
                onRes();
                com.xunmeng.pinduoduo.aop_defensor.l.I(ProductDetailFragment.this.pageContext, "event_type", String.valueOf(goodsResponse.getEvent_type()));
                ProductDetailFragment.this.cO = false;
                ProductDetailFragment.this.eO();
                ProductDetailFragment.this.ai().z("oak_pv_end");
                ProductDetailFragment.this.eG(goodsResponse);
                ProductDetailFragment.this.dismissErrorStateView();
                ProductDetailFragment.this.ai().z("oak_check_data_end");
                ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                productDetailFragment.e = new com.xunmeng.pinduoduo.goods.model.m(goodsResponse, productDetailFragment.e, ProductDetailFragment.this.dq, ProductDetailFragment.this.getContext(), ProductDetailFragment.this.eU());
                ProductDetailFragment.this.e.N = true;
                ProductDetailFragment.this.e.f = ProductDetailFragment.this.cE;
                ProductDetailFragment.this.e.A = ProductDetailFragment.this.cu.key;
                ProductDetailFragment.this.e.J = ProductDetailFragment.this.bP;
                ProductDetailFragment.this.ai().z("oak_goods_model_end");
                ProductDetailFragment productDetailFragment2 = ProductDetailFragment.this;
                productDetailFragment2.ex(productDetailFragment2.e, goodsResponse);
                ProductDetailFragment.this.ai().z("oak_parse_image_end");
                ProductDetailFragment productDetailFragment3 = ProductDetailFragment.this;
                productDetailFragment3.eM(productDetailFragment3.e);
                ProductDetailFragment productDetailFragment4 = ProductDetailFragment.this;
                productDetailFragment4.es(productDetailFragment4.e, goodsResponse);
                ProductDetailFragment productDetailFragment5 = ProductDetailFragment.this;
                productDetailFragment5.eo(productDetailFragment5.e);
                ProductDetailFragment productDetailFragment6 = ProductDetailFragment.this;
                productDetailFragment6.ev(productDetailFragment6.e);
                if (ProductDetailFragment.this.e != null) {
                    ProductDetailFragment productDetailFragment7 = ProductDetailFragment.this;
                    productDetailFragment7.eu(productDetailFragment7.e);
                }
                DiscountPopSection n = com.xunmeng.pinduoduo.goods.model.n.n(ProductDetailFragment.this.e);
                if (n != null) {
                    com.xunmeng.pinduoduo.goods.dynamic.b.b.c(n.getTemplate(), ProductDetailFragment.this.dq);
                }
                com.xunmeng.pinduoduo.goods.model.n.A(com.xunmeng.pinduoduo.goods.model.n.q(ProductDetailFragment.this.e), ProductDetailFragment.this.dq);
                ProductDetailFragment.this.ai().z("oak_parse_data_end");
                com.xunmeng.pinduoduo.goods.model.y.a(ProductDetailFragment.this.getActivity(), integrationRenderResponse);
                ProductDetailFragment.this.eU().c(ProductDetailFragment.this.e);
                com.xunmeng.pinduoduo.goods.service.a.a().g(ProductDetailFragment.this.eU());
                if (ProductDetailFragment.this.dB != null && !ProductDetailFragment.this.cU && ProductDetailFragment.this.cV) {
                    ProductDetailFragment.this.cV = false;
                    ProductDetailFragment.this.cU = true;
                    try {
                        ProductDetailFragment.this.dB.g(ProductDetailFragment.this.e);
                    } catch (Throwable th) {
                        com.xunmeng.pinduoduo.goods.w.b.c.c("startPending#", th.toString());
                        ProductDetailFragment.this.dB.j();
                        ProductDetailFragment.this.cU = false;
                    }
                }
                ProductDetailFragment.this.ai().z("oak_turn_message_end");
                if (ProductDetailFragment.this.cq != null) {
                    com.xunmeng.pinduoduo.goods.navigation.b bVar = ProductDetailFragment.this.cq;
                    ProductDetailFragment productDetailFragment8 = ProductDetailFragment.this;
                    bVar.e(productDetailFragment8, productDetailFragment8.e);
                    ProductDetailFragment.this.cq.f();
                }
                ProductDetailFragment.this.ai().z("oak_navigation_end");
                if (ProductDetailFragment.this.cp != null) {
                    ProductDetailFragment.this.cp.m(ProductDetailFragment.this.e);
                }
                if (ProductDetailFragment.this.e != null && !ProductDetailFragment.this.P()) {
                    ProductDetailFragment.this.cp.s();
                }
                ProductDetailFragment.this.ai().z("oak_start_render_end");
                ProductDetailFragment.this.t();
                ProductDetailFragment.this.ai().z("oak_show_bottom_end");
                if (com.xunmeng.pinduoduo.goods.util.j.bZ() || !ProductDetailFragment.this.dC) {
                    ProductDetailFragment.this.dn = true;
                    boolean z2 = (ProductDetailFragment.this.dD == null ? 5 : ProductDetailFragment.this.dD.d) == 3;
                    ProductDetailFragment productDetailFragment9 = ProductDetailFragment.this;
                    com.xunmeng.pinduoduo.goods.model.m mVar = productDetailFragment9.e;
                    Context context = ProductDetailFragment.this.getContext();
                    com.xunmeng.pinduoduo.goods.m.b ai = ProductDetailFragment.this.ai();
                    if (ProductDetailFragment.this.dC && !z2) {
                        z = true;
                    }
                    productDetailFragment9.f7do = com.xunmeng.pinduoduo.goods.model.g.a(mVar, context, ai, z);
                }
                ProductDetailFragment productDetailFragment10 = ProductDetailFragment.this;
                productDetailFragment10.er(productDetailFragment10.e);
                ProductDetailFragment.this.eP();
                if (ProductDetailFragment.this.dj == null) {
                    ProductDetailFragment productDetailFragment11 = ProductDetailFragment.this;
                    productDetailFragment11.dj = new com.xunmeng.pinduoduo.goods.r.a(productDetailFragment11);
                }
                if (!ProductDetailFragment.this.dk) {
                    ProductDetailFragment.this.ai().z("delay_end_render01");
                }
                ProductDetailFragment.this.dj.a();
            } else if (com.xunmeng.pinduoduo.goods.util.j.ab()) {
                Logger.logE(ProductDetailFragment.this.bM, "onResponseSuccess(), response = " + goodsResponse + ", isFragmentValid = " + c, "0");
                HashMap hashMap = new HashMap(4);
                StringBuilder sb = new StringBuilder();
                sb.append(com.pushsdk.a.d);
                sb.append(goodsResponse);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_response", sb.toString());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_fragment_valid", com.pushsdk.a.d + c);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", ProductDetailFragment.this.goodsId);
                com.xunmeng.pinduoduo.goods.m.a.c.c(51703, "fragment_invalid", hashMap);
            }
        }

        @Override // com.xunmeng.pinduoduo.goods.BaseCallback, com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f15626a, false, 7079).f1422a) {
                return;
            }
            String str = ProductDetailFragment.this.bM;
            Logger.logI(str, "onFailure: " + exc, "0");
            ProductDetailFragment.this.hideLoading();
            onRes();
            ProductDetailFragment.this.eO();
            if (ProductDetailFragment.this.e == null) {
                ProductDetailFragment.this.showErrorStateView(-1);
                if (com.xunmeng.pinduoduo.goods.util.j.ab()) {
                    HashMap hashMap = new HashMap(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_error_code", String.valueOf(-1));
                    com.xunmeng.pinduoduo.goods.m.a.c.c(57401, "show_error_state_view", hashMap);
                }
            } else if (com.xunmeng.pinduoduo.goods.util.j.ab()) {
                HashMap hashMap2 = new HashMap(2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "http_error_code", String.valueOf(-1));
                com.xunmeng.pinduoduo.goods.m.a.c.c(57402, "show_last_page_view", hashMap2);
            }
        }

        @Override // com.xunmeng.pinduoduo.goods.BaseCallback
        public void onRes() {
            if (com.android.efix.d.c(new Object[0], this, f15626a, false, 7084).f1422a) {
                return;
            }
            super.onRes();
            ProductDetailFragment.this.cJ = true;
        }

        @Override // com.xunmeng.pinduoduo.goods.BaseCallback, com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            String str;
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15626a, false, 7081).f1422a) {
                return;
            }
            Logger.logI(ProductDetailFragment.this.bM, "\u0005\u00073zB\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), String.valueOf(httpError));
            ProductDetailFragment.this.hideLoading();
            onRes();
            ProductDetailFragment.this.eO();
            if (ProductDetailFragment.this.e == null && httpError != null) {
                if (httpError.getError_code() == 49001) {
                    com.xunmeng.pinduoduo.goods.m.a.c.a(57400, "empty_state_page_attached", com.pushsdk.a.d);
                    if (ProductDetailFragment.this.ch != null && ProductDetailFragment.this.ci == null) {
                        ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                        productDetailFragment.ci = productDetailFragment.ch.inflate();
                        ViewGroup.LayoutParams layoutParams = ProductDetailFragment.this.ci.findViewById(R.id.pdd_res_0x7f091e20).getLayoutParams();
                        if (Build.VERSION.SDK_INT >= 21) {
                            layoutParams.height = ScreenUtil.getStatusBarHeight(ProductDetailFragment.this.getContext());
                        }
                        ((PddTitleBar) ProductDetailFragment.this.ci.findViewById(R.id.title)).setOnTitleBarListener(new PddTitleBar.OnTitleBarListener() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.a.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f15627a;

                            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
                            public void onBack(View view) {
                                if (com.android.efix.d.c(new Object[]{view}, this, f15627a, false, 7053).f1422a) {
                                    return;
                                }
                                ProductDetailFragment.this.v();
                            }

                            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
                            public void onClickRightIcon(View view) {
                            }

                            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
                            public void onClickTitle(View view) {
                            }

                            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
                            public void onShare(View view) {
                            }
                        });
                        return;
                    }
                    return;
                }
                ProductDetailFragment.this.showErrorStateView(httpError.getError_code());
                if (com.xunmeng.pinduoduo.goods.util.j.ab()) {
                    HashMap hashMap = new HashMap(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_error_code", String.valueOf(httpError.getError_code()));
                    com.xunmeng.pinduoduo.goods.m.a.c.c(57401, "show_error_state_view", hashMap);
                    return;
                }
                return;
            }
            ProductDetailFragment productDetailFragment2 = ProductDetailFragment.this;
            if (httpError != null) {
                str = httpError.getError_msg();
            } else {
                str = null;
            }
            productDetailFragment2.ew(str);
            if (com.xunmeng.pinduoduo.goods.util.j.ab()) {
                HashMap hashMap2 = new HashMap(2);
                if (httpError != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "http_error_code", String.valueOf(httpError.getError_code()));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "http_error_msg", String.valueOf(httpError.getError_msg()));
                }
                com.xunmeng.pinduoduo.goods.m.a.c.c(57402, "show_last_page_view", hashMap2);
            }
        }

        a(int i, ac acVar) {
            super(i, acVar);
            this.e = 1;
        }
    }

    private void dT(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, b, false, 7256).f1422a && !TextUtils.isEmpty(str2) && TextUtils.equals(str, this.goodsId) && TextUtils.equals(str2, "click_forward_mall_chat")) {
            com.xunmeng.pinduoduo.goods.util.o.a(getContext(), this.e);
        }
    }

    private void dU(Activity activity) {
        Intent intent;
        if (!com.android.efix.d.c(new Object[]{activity}, this, b, false, 7260).f1422a && (intent = activity.getIntent()) != null) {
            intent.putExtra("enable_dark_mode", false);
        }
    }

    private void dV() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7261).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.crash.core.a.l().J(dX());
        com.xunmeng.pinduoduo.apm.crash.core.a.l().H(dY());
        if (com.xunmeng.pinduoduo.goods.util.j.ag() && Build.VERSION.SDK_INT >= 16) {
            String str = this.bM;
            Logger.logI(str, "registerReportLive(), isH5PrerenderSwitcherLab = " + com.xunmeng.pinduoduo.goods.util.j.ae(), "0");
            com.xunmeng.pinduoduo.apm.caton.c.e(dZ());
        }
    }

    private void dW() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7262).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.crash.core.a.l().K(dX());
        com.xunmeng.pinduoduo.apm.crash.core.a.l().I(dY());
        if (com.xunmeng.pinduoduo.goods.util.j.ag() && Build.VERSION.SDK_INT >= 16) {
            String str = this.bM;
            Logger.logI(str, "registerReportLive(), isH5PrerenderSwitcherLab = " + com.xunmeng.pinduoduo.goods.util.j.ae(), "0");
            com.xunmeng.pinduoduo.apm.caton.c.f(dZ());
        }
    }

    private com.xunmeng.pinduoduo.apm.b.c dX() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7263);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.b.c) c.b;
        }
        if (this.dI == null) {
            this.dI = new com.xunmeng.pinduoduo.apm.b.c() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.1
                public static com.android.efix.a e;

                @Override // com.xunmeng.pinduoduo.apm.b.c
                public void a(ExceptionBean exceptionBean) {
                    if (com.android.efix.d.c(new Object[]{exceptionBean}, this, e, false, 7032).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.b.d.b(this, exceptionBean);
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map<String, String> b() {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, e, false, 7030);
                    if (!c2.f1422a) {
                        return ProductDetailFragment.this.ea();
                    }
                    return (Map) c2.b;
                }

                @Override // com.xunmeng.pinduoduo.apm.b.c
                public void c() {
                    if (com.android.efix.d.c(new Object[0], this, e, false, 7031).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.b.d.a(this);
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map d(Throwable th) {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[]{th}, this, e, false, 7033);
                    if (c2.f1422a) {
                        return (Map) c2.b;
                    }
                    return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
                }
            };
        }
        return this.dI;
    }

    private com.xunmeng.pinduoduo.apm.b.a dY() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7264);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.b.a) c.b;
        }
        if (this.dJ == null) {
            this.dJ = new com.xunmeng.pinduoduo.apm.b.a() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.7

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15624a;

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map<String, String> b() {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f15624a, false, 7037);
                    if (!c2.f1422a) {
                        return ProductDetailFragment.this.ea();
                    }
                    return (Map) c2.b;
                }

                @Override // com.xunmeng.pinduoduo.apm.b.a
                public void c(com.xunmeng.pinduoduo.apm.anr.a aVar) {
                    if (com.android.efix.d.c(new Object[]{aVar}, this, f15624a, false, 7040).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.b.b.a(this, aVar);
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map d(Throwable th) {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[]{th}, this, f15624a, false, 7045);
                    if (c2.f1422a) {
                        return (Map) c2.b;
                    }
                    return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
                }

                @Override // com.xunmeng.pinduoduo.apm.b.a
                public void e() {
                    if (com.android.efix.d.c(new Object[0], this, f15624a, false, 7043).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.b.b.b(this);
                }
            };
        }
        return this.dJ;
    }

    private com.xunmeng.pinduoduo.apm.caton.a.c dZ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7265);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.caton.a.c) c.b;
        }
        if (this.dK == null) {
            this.dK = new com.xunmeng.pinduoduo.apm.caton.a.c() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.8
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.apm.caton.a.c
                public void a(FpsAndDropFrameInfo fpsAndDropFrameInfo) {
                    if (com.android.efix.d.c(new Object[]{fpsAndDropFrameInfo}, this, c, false, 7046).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.caton.a.d.a(this, fpsAndDropFrameInfo);
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map<String, String> b() {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 7042);
                    if (!c2.f1422a) {
                        return ProductDetailFragment.this.ea();
                    }
                    return (Map) c2.b;
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map d(Throwable th) {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[]{th}, this, c, false, 7048);
                    if (c2.f1422a) {
                        return (Map) c2.b;
                    }
                    return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
                }
            };
        }
        return this.dK;
    }

    private void eA(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 7385).f1422a) {
            return;
        }
        this.cM = null;
        com.xunmeng.pinduoduo.goods.service.b bVar = this.df;
        if (bVar != null) {
            bVar.f16159a = str;
        }
        if (this.e != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.cp).h(k.f15996a).f(l.b);
        }
        PostcardExt postcardExt = this.cE;
        if (postcardExt != null && postcardExt.getShow_sku_selector() == 1) {
            this.cE.setShow_sku_selector(0);
        }
    }

    private boolean eB() {
        com.xunmeng.pinduoduo.goods.model.m mVar;
        GoodsControl v;
        ag agVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7403);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.aimi.android.common.auth.b.K() || (mVar = this.e) == null || (v = com.xunmeng.pinduoduo.goods.util.ab.v(mVar)) == null || v.banBackKeepDialog() || (agVar = mVar.P) == null) {
            return false;
        }
        long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        if (com.xunmeng.pinduoduo.goods.helper.c.e().o() + com.xunmeng.pinduoduo.goods.util.m.g() > c2) {
            return false;
        }
        com.xunmeng.pinduoduo.goods.helper.c.e().n(c2);
        agVar.j(ag.b.k(6).m(mVar.f).q(v.getBackKeepDefaultSkuId()));
        return true;
    }

    private List<e.a> eC(com.xunmeng.pinduoduo.goods.model.m mVar) {
        com.xunmeng.pinduoduo.goods.entity.e carouselSection;
        List<e.a> c;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{mVar}, this, b, false, 7427);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        if (mVar == null || mVar.t() == null || (carouselSection = mVar.t().getCarouselSection()) == null || carouselSection.c() == null || (c = carouselSection.c()) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(c) <= 2) {
            return null;
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eD() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7429).f1422a && this.bW != null && this.cp != null) {
            List<e.a> eC = eC(this.e);
            if (eC != null && com.xunmeng.pinduoduo.aop_defensor.l.u(eC) > 2) {
                if (this.bV == null) {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "ProductDetailFragment#onResponseSuccess", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.n

                        /* renamed from: a  reason: collision with root package name */
                        private final ProductDetailFragment f16087a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f16087a.an();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16087a = this;
                        }
                    });
                    return;
                }
                this.bW.setVisibility(0);
                this.bV.setData(eC);
                int h = com.xunmeng.pinduoduo.goods.util.q.h(Y());
                int g = com.xunmeng.pinduoduo.goods.util.q.g(Y());
                if (this.cp.p(h) && this.cp.p(g)) {
                    this.bV.setVisibility(0);
                    this.bV.c(0, VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);
                    this.bV.b();
                    return;
                }
                this.bV.setVisibility(8);
                this.bV.d();
                return;
            }
            this.bW.setVisibility(8);
            GoodsDetailBulletChat goodsDetailBulletChat = this.bV;
            if (goodsDetailBulletChat != null) {
                goodsDetailBulletChat.setVisibility(8);
                this.bV.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eE() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7432).f1422a) {
            return;
        }
        int y = y();
        if (y != -1) {
            int g = com.xunmeng.pinduoduo.goods.util.q.g(Y());
            r0 = g >= y;
            if (g > 0 && g % 5 == 0) {
                String str = this.bM;
                Logger.logI(str, "onBind, threshold = " + y + ", lastVisibleItemPosition = " + g, "0");
            }
        }
        eF(r0);
    }

    private void eF(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7441).f1422a) {
            return;
        }
        if (z) {
            View view = this.bU;
            if (view != null && view.getVisibility() != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.bU, 0);
                if (!this.bX) {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).o().b(8004848).p();
                    this.bX = true;
                    return;
                }
                return;
            }
            return;
        }
        View view2 = this.bU;
        if (view2 != null && view2.getVisibility() != 8) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.bU, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eG(GoodsEntity goodsEntity) {
        if (com.android.efix.d.c(new Object[]{goodsEntity}, this, b, false, 7447).f1422a) {
            return;
        }
        this.goodsId = goodsEntity.getGoods_id();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eH(final String str, String str2, boolean z) {
        boolean z2;
        boolean z3 = true;
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7455).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        com.xunmeng.pinduoduo.app_bubble.s sVar = this.cr;
        if (sVar != null && sVar.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        com.xunmeng.pinduoduo.goods.y.a.d dVar = this.cw;
        if (!(z2 | ((dVar == null || !dVar.d()) ? false : false)) || z) {
            this.cg.setVisibility(8);
            com.xunmeng.pinduoduo.goods.y.a.d dVar2 = this.cw;
            if (dVar2 != null) {
                dVar2.e();
            }
            if (!TextUtils.isEmpty(str2)) {
                final int dip2px = ScreenUtil.dip2px(24.0f);
                GlideUtils.with(this).load(str2).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(new EmptyTarget<Drawable>(dip2px, dip2px) { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.6

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f15623a;

                    @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                    /* renamed from: e */
                    public void onResourceReady(Drawable drawable) {
                        if (com.android.efix.d.c(new Object[]{drawable}, this, f15623a, false, 7039).f1422a) {
                            return;
                        }
                        int i = dip2px;
                        drawable.setBounds(0, 0, i, i);
                        ImageSpan imageSpan = new ImageSpan(drawable);
                        SpannableString spannableString = new SpannableString("  " + str);
                        spannableString.setSpan(imageSpan, 0, 1, 33);
                        ProductDetailFragment.this.cf.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(ProductDetailFragment.this.cf, spannableString);
                        ProductDetailFragment.this.cf.requestLayout();
                    }

                    @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                    public void onLoadFailed(Drawable drawable) {
                        if (com.android.efix.d.c(new Object[]{drawable}, this, f15623a, false, 7044).f1422a) {
                            return;
                        }
                        super.onLoadFailed(drawable);
                        ProductDetailFragment.this.cf.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(ProductDetailFragment.this.cf, str);
                    }
                });
                return;
            }
            this.cf.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.cf, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eI(boolean z) {
        IScreenShotService iScreenShotService;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7466).f1422a) {
            return;
        }
        this.innerPage = F();
        if (com.xunmeng.pinduoduo.goods.bottom.a.h(this.e)) {
            aj().w(this.innerPage);
        }
        if (z) {
            GoodsViewModel goodsViewModel = this.cy;
            if (goodsViewModel != null) {
                goodsViewModel.onSceneEvent(6);
            }
            com.xunmeng.pinduoduo.goods.y.g gVar = this.ck;
            if (gVar != null) {
                gVar.F(true);
            }
            if (this.dM) {
                this.cj.setVisibility(8);
            }
            if (!isHidden() && this.epvTracker != null) {
                this.epvTracker.d(false);
            }
            aa();
            registerEvent("msg_goods_detail_inner");
            return;
        }
        if (this.dM) {
            this.cj.setVisibility(0);
        }
        GoodsViewModel goodsViewModel2 = this.cy;
        if (goodsViewModel2 != null) {
            goodsViewModel2.onSceneEvent(7);
        }
        com.xunmeng.pinduoduo.goods.y.g gVar2 = this.ck;
        if (gVar2 != null) {
            gVar2.F(false);
        }
        if (!isHidden() && this.epvTracker != null) {
            this.epvTracker.g();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.G() && (iScreenShotService = this.cs) != null && !iScreenShotService.isStarted()) {
            this.cs.start();
        }
        unRegisterEvent("msg_goods_detail_inner");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eJ() {
        int i;
        com.xunmeng.pinduoduo.goods.y.g gVar;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7495).f1422a) {
            return;
        }
        FrameLayout frameLayout = this.bY;
        if (frameLayout != null && (gVar = this.ck) != null) {
            frameLayout.setPadding(0, gVar.l, 0, 0);
        }
        com.xunmeng.pinduoduo.goods.y.g gVar2 = this.ck;
        if (gVar2 == null) {
            i = 0;
        } else {
            i = gVar2.l;
        }
        int dimensionPixelSize = i + getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08017e) + this.ce;
        ConstraintLayout constraintLayout = this.f15613cc;
        if (constraintLayout != null && (constraintLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) this.f15613cc.getLayoutParams()).setMargins(0, dimensionPixelSize, 0, 0);
        }
    }

    private void eK(com.xunmeng.pinduoduo.goods.entity.section.sub.a aVar) {
        int i;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{aVar}, this, b, false, 7504).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073EG", "0");
        if (!isResumed()) {
            Logger.logI(this.bM, "\u0005\u00073EH", "0");
            Context context = getContext();
            com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "fragment is not resumed, do not show highLayer", "goods_id = " + this.goodsId);
            return;
        }
        String str = aVar.f15840a;
        String str2 = aVar.b;
        String b2 = com.xunmeng.pinduoduo.goods.util.h.b(aVar.c);
        if (aVar.d != null) {
            i = aVar.d.b;
            if (aVar.d.f15841a == 1) {
                z = true;
            }
        } else {
            i = 1;
        }
        if (!TextUtils.isEmpty(str2) && b2 != null && getActivity() != null) {
            Logger.logI(this.bM, "\u0005\u00073F4", "0");
            com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
            if (mVar != null) {
                mVar.D = true;
            }
            this.c = com.xunmeng.pinduoduo.goods.j.b.b().c((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(str).j("banner_popup_section")).b(str2).d(b2).i(i).h(z).n(getActivity());
        }
    }

    private void eL() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7505).f1422a && com.xunmeng.pinduoduo.goods.bottom.a.h(this.e)) {
            aj().u(this.dG);
            aj().v(this.dE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eM(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, b, false, 7506).f1422a) {
            return;
        }
        aq aqVar = new aq();
        mVar.z = aqVar;
        GoodsResponse a2 = com.xunmeng.pinduoduo.goods.util.ab.a(mVar);
        aqVar.h(com.xunmeng.pinduoduo.goods.model.n.u(mVar));
        aqVar.f = mVar.u();
        if (a2 == null || a2.getSkuOutShow() == 0 || com.xunmeng.pinduoduo.goods.util.ab.h(mVar) == null) {
            return;
        }
        List<SkuEntity> list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(q.f16125a).h(r.f16137a).j(null);
        if (list != null && !list.isEmpty()) {
            aqVar.i(list, mVar.u(), a2.getSkuShowTitle());
        }
        al.n(this, mVar, aqVar);
    }

    private void eN(GoodsResponse goodsResponse, com.xunmeng.pinduoduo.goods.l.c cVar) {
        boolean z;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{goodsResponse, cVar}, this, b, false, 7507).f1422a || this.ck == null) {
            return;
        }
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        if (mVar != null && mVar.X()) {
            z = true;
        } else {
            z = false;
        }
        boolean x = com.xunmeng.pinduoduo.goods.util.ag.x(goodsResponse);
        if (x) {
            this.ck.C(4);
            final String abnormalSearchUrl = goodsResponse.getAbnormalSearchUrl();
            if (!TextUtils.isEmpty(abnormalSearchUrl)) {
                if (!this.cL) {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).b(3467716).o().p();
                    this.cL = true;
                }
                this.ck.w(new View.OnClickListener(abnormalSearchUrl) { // from class: com.xunmeng.pinduoduo.goods.s

                    /* renamed from: a  reason: collision with root package name */
                    private final String f16147a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ProductDetailFragment.am(this.f16147a, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16147a = abnormalSearchUrl;
                    }
                });
                this.ck.D(0);
            }
        } else {
            this.ck.C(0);
            this.ck.D(8);
        }
        if (!z && !x && !com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            com.xunmeng.pinduoduo.goods.y.g gVar = this.ck;
            if (!com.xunmeng.pinduoduo.goods.l.c.h()) {
                i = 8;
            }
            gVar.E(i);
            if (com.xunmeng.pinduoduo.goods.util.j.cd() && this.ck.c) {
                this.ck.E(8);
            }
            cVar.i();
        } else {
            this.ck.E(8);
            String str = this.bM;
            Logger.logI(str, "processTitleBar(), isSoldOut = " + z + ", isAbnormalStatus = " + x, "0");
        }
        this.ck.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eO() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7511).f1422a && !this.cN) {
            this.cN = true;
            statPV(this.bQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eP() {
        GoodsResponse d;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7516).f1422a || this.cK || this.e == null || isDetached() || !U() || (d = this.e.d()) == null) {
            return;
        }
        int event_type = d.getEvent_type();
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("main", null);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "98855");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "goods_id", this.goodsId);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "event_type", String.valueOf(event_type));
        com.xunmeng.pinduoduo.goods.utils.track.b.a(getContext(), EventStat.Event.GOODS_MAIN_IMPR, pageMap);
        if (this.e.ab()) {
            com.xunmeng.pinduoduo.goods.utils.track.b.c(this).b(65339).o().p();
        }
        this.cK = true;
    }

    private void eQ() {
        Map<String, Object> map;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7525).f1422a || !cz()) {
            return;
        }
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        if (mVar != null) {
            map = mVar.ac();
        } else {
            map = null;
        }
        requestPopupAndShow(map, null);
        this.cS = true;
    }

    private void eR() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7533).f1422a && this.cW) {
            x();
            this.cW = false;
        }
    }

    private void eS(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsViewModel goodsViewModel) {
        if (com.android.efix.d.c(new Object[]{mVar, goodsViewModel}, this, b, false, 7538).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.model.w.o(this, mVar, goodsViewModel);
    }

    private com.xunmeng.pinduoduo.goods.titan.price.a eT() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7556);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.titan.price.a) c.b;
        }
        if (this.dy == null) {
            this.dy = new com.xunmeng.pinduoduo.goods.titan.price.a();
        }
        return this.dy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.xunmeng.pinduoduo.goods.model.e eU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7560);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.model.e) c.b;
        }
        if (this.cv == null) {
            this.cv = new com.xunmeng.pinduoduo.goods.model.e(this);
        }
        return this.cv;
    }

    private com.xunmeng.pinduoduo.goods.u.a eV() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7572);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.u.a) c.b;
        }
        if (this.dS == null) {
            this.dS = new com.xunmeng.pinduoduo.goods.u.a(this);
        }
        return this.dS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> ea() {
        Object obj;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7266);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_live_data_type", String.valueOf(this.f7do));
        if (eb().isWindowShowing()) {
            obj = "1";
        } else {
            obj = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_live_show", obj);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_h5_preload", String.valueOf(this.dp));
        if (this.dC) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "card_style", "1");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "card_scene", L());
        }
        String str = this.bM;
        Logger.logI(str, "extraInfo = " + hashMap, "0");
        return hashMap;
    }

    private IGoodsLiveWindowService eb() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7267);
        if (c.f1422a) {
            return (IGoodsLiveWindowService) c.b;
        }
        if (this.dL == null) {
            this.dL = (IGoodsLiveWindowService) Router.build("IGoodsLiveWindowService").getModuleService(IGoodsLiveWindowService.class);
        }
        return this.dL;
    }

    private void ec() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7268).f1422a) {
            return;
        }
        ed("pid");
        ed("cps_sign");
        ed("duoduo_type");
    }

    private void ed(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, b, false, 7269).f1422a && this.cE != null && this.pageContext != null) {
            PostcardExt postcardExt = this.cE;
            if (!TextUtils.isEmpty(postcardExt.getOcValue("_oc_" + str))) {
                Map<String, String> map = this.pageContext;
                PostcardExt postcardExt2 = this.cE;
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, postcardExt2.getOcValue("_oc_" + str));
            }
        }
    }

    private void ee() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7272).f1422a) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                FragmentActivity activity = getActivity();
                ai().z("remove_background_begin");
                if (activity instanceof BaseActivity) {
                    BaseActivity baseActivity = (BaseActivity) activity;
                    View rootView = baseActivity.getRootView();
                    if (rootView != null) {
                        rootView.setBackground(new ColorDrawable(0));
                    }
                    View decorView = baseActivity.getWindow().getDecorView();
                    if (Build.VERSION.SDK_INT > 33 && !this.dC && com.xunmeng.pinduoduo.goods.util.j.bY()) {
                        decorView.setBackground(new ColorDrawable(-1));
                    } else {
                        decorView.setBackground(new ColorDrawable(0));
                    }
                }
                Logger.logI(this.bM, "\u0005\u00073Bq", "0");
                ai().z("remove_background_end");
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.g(getContext(), "ProductDetailFragment#removeDecorViewBackground", e);
        }
    }

    private void ef(View view) {
        int i;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 7274).f1422a) {
            return;
        }
        this.f = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        this.dG = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906a4);
        this.bS = (ProductListView) this.rootView.findViewById(R.id.pdd_res_0x7f091231);
        com.xunmeng.pinduoduo.goods.y.g gVar = new com.xunmeng.pinduoduo.goods.y.g(this, this.rootView, (!com.xunmeng.pinduoduo.goods.l.c.h() || com.xunmeng.pinduoduo.goods.service.a.a.f16158a) ? false : false);
        this.ck = gVar;
        gVar.n(this);
        this.ck.u(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.9

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15625a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f15625a, false, 7047).f1422a) {
                    return;
                }
                Logger.logI(ProductDetailFragment.this.bM, "\u0005\u00073yE", "0");
                ProductDetailFragment.this.v();
            }
        });
        this.ck.v(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15614a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f15614a, false, 7049).f1422a) {
                    return;
                }
                Logger.logI(ProductDetailFragment.this.bM, "\u0005\u00073yC", "0");
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                if (ProductDetailFragment.this.cy != null) {
                    ProductDetailFragment.this.cy.onSceneEvent(10);
                }
                ProductDetailFragment.this.x();
                com.xunmeng.pinduoduo.goods.utils.track.b.b(ProductDetailFragment.this.getContext()).n().b(386488).p();
            }
        });
        this.bU = this.rootView.findViewById(R.id.pdd_res_0x7f090856);
        this.bW = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091c82);
        this.bU.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.11

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15615a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f15615a, false, 7050).f1422a) {
                    return;
                }
                Logger.logI(ProductDetailFragment.this.bM, "\u0005\u00073z7", "0");
                ProductDetailFragment.this.w();
            }
        });
        eg();
        FrameLayout frameLayout = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0906af);
        this.bY = frameLayout;
        if (frameLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this.bY.getLayoutParams()).setMargins(0, getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08017e), 0, ScreenUtil.dip2px(54.0f));
        }
        this.bY.setPadding(0, this.ck.l, 0, 0);
        this.cf = (TextView) this.rootView.findViewById(R.id.tv_title);
        this.cg = (ViewSwitcher) this.rootView.findViewById(R.id.pdd_res_0x7f0915f6);
        this.ch = (ViewStub) this.rootView.findViewById(R.id.pdd_res_0x7f091e9e);
        this.cj = (RelativeLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091422);
        NavigationView navigationView = (NavigationView) this.rootView.findViewById(R.id.pdd_res_0x7f090e39);
        this.bT = navigationView;
        navigationView.initViews();
        if (af.i(getContext())) {
            i = 5;
        } else {
            i = 4;
        }
        this.bT.setViewStyle(i);
        this.cq = new com.xunmeng.pinduoduo.goods.navigation.b(this.bT, this);
        this.cs = com.xunmeng.pinduoduo.goods.util.q.v(getActivity(), this.rootView, this, this.bM);
        this.cl = view.findViewById(R.id.pdd_res_0x7f09053d);
        this.cm = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ebb);
        this.cn = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091eab);
        this.co = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e68);
    }

    private void eg() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7276).f1422a) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0906b4);
        this.bZ = frameLayout;
        if (frameLayout == null) {
            return;
        }
        this.ca = (FrameLayout) frameLayout.findViewById(R.id.pdd_res_0x7f0906b6);
        this.cb = (TextView) this.bZ.findViewById(R.id.pdd_res_0x7f090508);
        this.cd = (IconSVGView) this.bZ.findViewById(R.id.pdd_res_0x7f090505);
        this.f15613cc = (ConstraintLayout) this.bZ.findViewById(R.id.pdd_res_0x7f090506);
        com.xunmeng.pinduoduo.goods.y.g ae = ae();
        double displayHeight = ScreenUtil.getDisplayHeight();
        Double.isNaN(displayHeight);
        int i2 = (int) (displayHeight * 0.1d);
        if (i2 <= 0) {
            if (ae == null) {
                i = 0;
            } else {
                i = ae.l;
            }
            i2 = this.ce + i + getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08017e);
        }
        ConstraintLayout constraintLayout = this.f15613cc;
        if (constraintLayout != null && (constraintLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) this.f15613cc.getLayoutParams()).setMargins(0, i2, 0, 0);
        }
        IconSVGView iconSVGView = this.cd;
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.t

                /* renamed from: a  reason: collision with root package name */
                private final ProductDetailFragment f16188a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16188a.aw(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16188a = this;
                }
            });
        }
        this.bZ.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.u

            /* renamed from: a  reason: collision with root package name */
            private final ProductDetailFragment f16194a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16194a.av(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16194a = this;
            }
        });
        this.f15613cc.setOnClickListener(v.f16224a);
    }

    private void eh() {
        com.xunmeng.pinduoduo.goods.b.h hVar;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7280).f1422a) {
            return;
        }
        BottomRecStaggerGridLayoutManager bottomRecStaggerGridLayoutManager = new BottomRecStaggerGridLayoutManager((ParentProductListView) this.bS, 2, 1);
        this.dm = bottomRecStaggerGridLayoutManager;
        bottomRecStaggerGridLayoutManager.setItemPrefetchEnabled(true);
        ProductListView productListView = this.bS;
        if (productListView != null) {
            productListView.setLayoutManager(this.dm);
            this.bS.setItemAnimator(null);
        }
        if (this.cp == null) {
            this.cp = new com.xunmeng.pinduoduo.goods.b.h(this);
        }
        ProductListView productListView2 = this.bS;
        if (productListView2 != null) {
            productListView2.setChildDrawingOrderCallback(new com.xunmeng.pinduoduo.goods.widget.t(productListView2));
        }
        this.cp.setOnBindListener(this);
        this.cp.setPreLoading(true);
        this.cp.setHasMorePage(true);
        this.cp.setOnLoadMoreListener(this);
        ProductListView productListView3 = this.bS;
        if (productListView3 != null && (hVar = this.cp) != null) {
            RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(productListView3, hVar, hVar);
            recyclerViewTrackableManager.setOnScreenCalculator(new com.xunmeng.pinduoduo.goods.z.g());
            this.bR = new ImpressionTracker(recyclerViewTrackableManager);
        }
        ProductListView productListView4 = this.bS;
        if (productListView4 != null) {
            productListView4.setAdapter(this.cp);
            this.bS.addItemDecoration(new aw(this.cp));
            this.bS.setOnRefreshListener(this);
            this.bS.setThresholdScale(5.0f);
            this.bS.setItemAnimator(null);
        }
        this.cj.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.x

            /* renamed from: a  reason: collision with root package name */
            private final ProductDetailFragment f16304a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16304a.at(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16304a = this;
            }
        });
        ProductListView productListView5 = this.bS;
        if (productListView5 != null) {
            productListView5.setOnRefreshHeightChangeListener(this.ck);
            this.bS.addOnScrollListener(new com.xunmeng.pinduoduo.goods.y.f(this, this.ck, this.cy));
            this.bS.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.12

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15616a;

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    if (!com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, f15616a, false, 7056).f1422a && i == 0) {
                        ProductDetailFragment.this.eE();
                        if (com.xunmeng.pinduoduo.goods.util.j.bC()) {
                            ProductDetailFragment.this.eD();
                        }
                    }
                }

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f15616a, false, 7052).f1422a) {
                        return;
                    }
                    super.onScrolled(recyclerView, i, i2);
                    ProductDetailFragment.aB(ProductDetailFragment.this, i2);
                    if (Math.abs(ProductDetailFragment.this.cZ) > ProductDetailFragment.this.da) {
                        ProductDetailFragment productDetailFragment = ProductDetailFragment.this;
                        productDetailFragment.da = Math.abs(productDetailFragment.cZ);
                    }
                    if (ProductDetailFragment.this.da > 0) {
                        int g = com.xunmeng.pinduoduo.goods.util.q.g(ProductDetailFragment.this.Y());
                        ProductDetailFragment productDetailFragment2 = ProductDetailFragment.this;
                        productDetailFragment2.db = Math.max(productDetailFragment2.db, g);
                    }
                }
            });
        }
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.getBannerHeightData().a(new com.xunmeng.pinduoduo.goods.o.b(this) { // from class: com.xunmeng.pinduoduo.goods.y

                /* renamed from: a  reason: collision with root package name */
                private final ProductDetailFragment f16307a;

                @Override // com.xunmeng.pinduoduo.goods.o.b
                public void update(Object obj) {
                    this.f16307a.as((Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16307a = this;
                }
            });
            this.cy.getCommentStatusData().a(new com.xunmeng.pinduoduo.goods.o.b(this) { // from class: com.xunmeng.pinduoduo.goods.z

                /* renamed from: a  reason: collision with root package name */
                private final ProductDetailFragment f16321a;

                @Override // com.xunmeng.pinduoduo.goods.o.b
                public void update(Object obj) {
                    this.f16321a.ar((CommentStatus) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16321a = this;
                }
            });
        }
    }

    private void ei() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7293).f1422a) {
            return;
        }
        PostcardExt postcardExt = this.cE;
        if (postcardExt != null && com.xunmeng.pinduoduo.aop_defensor.l.R("1", postcardExt.getAd())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ad_goods_id", this.goodsId);
                jSONObject.put("ad_scene_id", 20);
                jSONObject.put("page_view_distance", ScreenUtil.dip2px(this.da));
                long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
                jSONObject.put("load_time", this.cY);
                jSONObject.put("left_time", c);
                jSONObject.put("page_stay_time", c - this.cY);
                JSONArray jSONArray = new JSONArray();
                if (this.db == 0) {
                    this.db = com.xunmeng.pinduoduo.goods.util.q.g(Y());
                }
                if (this.cy != null && this.cp != null) {
                    List asList = Arrays.asList(16452096, 16453888, 16454400);
                    for (int i = 0; i <= this.db; i++) {
                        int itemViewType = this.cp.getItemViewType(i);
                        int indexOf = asList.indexOf(Integer.valueOf(itemViewType));
                        if (indexOf >= 0 && this.cy.isBound(itemViewType)) {
                            jSONArray.put(indexOf + 1);
                        }
                    }
                }
                jSONObject.put("title_expose", jSONArray);
                jSONObject.put("data_version", "1.0.0");
                jSONObject.put("ext", new JSONObject());
            } catch (JSONException e) {
                com.xunmeng.pinduoduo.goods.m.a.c.g(getContext(), "ProductDetailFragment#reportGoodsView", e);
            }
            String jSONObject2 = jSONObject.toString();
            String str = this.bM;
            Logger.logD(str, "report: " + jSONObject2, "0");
            com.xunmeng.pinduoduo.secure_interface.c a2 = com.xunmeng.pinduoduo.secure_interface.d.a();
            if (a2 != null) {
                String n = a2.n(jSONObject2);
                if (!TextUtils.isEmpty(n)) {
                    HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.goods.util.p.b()).params(n).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.13
                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                        /* renamed from: b */
                        public void onResponseSuccess(int i2, String str2) {
                        }
                    }).build().execute();
                }
            }
        }
        this.cY = 0L;
        this.cZ = 0;
        this.da = 0;
        this.db = 0;
    }

    private void ej() {
        com.xunmeng.pinduoduo.goods.model.m mVar;
        GoodsUIResponse t;
        int i;
        com.xunmeng.pinduoduo.goods.y.g gVar;
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7312).f1422a || (mVar = this.e) == null || (t = mVar.t()) == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cc() && (gVar = this.ck) != null) {
            if (t.getPullDownTitleSection() != null) {
                z = true;
            } else {
                z = false;
            }
            gVar.b = z;
        }
        BubbleSection bubbleSection = t.getBubbleSection();
        if (bubbleSection == null) {
            return;
        }
        if (!TextUtils.equals(this.bO, this.goodsId) && this.bubbleEnabled) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("black_brand", bubbleSection.getType()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(RulerTag.RANK, bubbleSection.getType())) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.cl, 0);
            } else {
                if (this.cw == null) {
                    com.xunmeng.pinduoduo.goods.y.a.d dVar = new com.xunmeng.pinduoduo.goods.y.a.d(this.cm, bubbleSection);
                    this.cw = dVar;
                    com.xunmeng.pinduoduo.goods.y.g gVar2 = this.ck;
                    if (gVar2 != null) {
                        gVar2.i = dVar;
                    }
                    this.cw.b();
                    if (this.cU) {
                        this.cw.e();
                    }
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.cl, 8);
            }
            com.xunmeng.pinduoduo.goods.y.a.d dVar2 = this.cw;
            if (dVar2 != null) {
                dVar2.a(bubbleSection);
            }
        } else if (this.bubbleEnabled) {
        } else {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("black_brand", bubbleSection.getType()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(RulerTag.RANK, bubbleSection.getType())) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.cl, 0);
            } else {
                if (this.cw == null) {
                    com.xunmeng.pinduoduo.goods.y.a.d dVar3 = new com.xunmeng.pinduoduo.goods.y.a.d(this.cm, bubbleSection);
                    this.cw = dVar3;
                    dVar3.b();
                    if (this.cU) {
                        this.cw.e();
                    }
                    if (!this.cw.d()) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.cl, 0);
                    }
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.cl, 8);
            }
            boolean z2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(d.f15720a).h(e.f15778a).h(f.f15843a).h(g.f15853a).j(0)) == 1;
            if (bubbleSection.getShowBubble() == 1) {
                this.bubbleEnabled = true;
                if (this.rootView instanceof FrameLayout) {
                    com.xunmeng.pinduoduo.goods.y.g gVar3 = this.ck;
                    if (gVar3 == null) {
                        i = BarUtils.l(getContext());
                    } else {
                        i = gVar3.l;
                    }
                    int dip2px = ScreenUtil.dip2px(60.0f) + i;
                    HashMap hashMap = new HashMap(1);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", this.goodsId);
                    com.xunmeng.pinduoduo.app_bubble.g gVar4 = new com.xunmeng.pinduoduo.app_bubble.g(getContext(), this.cG, "10014", hashMap);
                    if (z2 && com.xunmeng.pinduoduo.goods.util.j.aC()) {
                        this.cr = new com.xunmeng.pinduoduo.goods.y.e(this, (FrameLayout) this.rootView, this.cg, ScreenUtil.px2dip(dip2px), gVar4);
                    } else {
                        this.cr = new com.xunmeng.pinduoduo.app_bubble.k(this, (FrameLayout) this.rootView, this.cg, ScreenUtil.px2dip(dip2px), gVar4);
                    }
                    ((com.xunmeng.pinduoduo.app_bubble.k) this.cr).f7063a = h.b;
                    if (hasBecomeVisible()) {
                        gVar4.S(true, null);
                    }
                    com.xunmeng.pinduoduo.goods.y.g gVar5 = this.ck;
                    if (gVar5 != null) {
                        gVar5.h = this.cr;
                        this.ck.i = this.cw;
                    }
                }
            }
        }
    }

    private void ek() {
        ViewSwitcher viewSwitcher;
        Animation outAnimation;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7316).f1422a && (viewSwitcher = this.cg) != null && (outAnimation = viewSwitcher.getOutAnimation()) != null) {
            outAnimation.setAnimationListener(null);
        }
    }

    private void el() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7318).f1422a) {
            return;
        }
        em();
        if (com.aimi.android.common.auth.b.K()) {
            ((IRegionService) Router.build("region_service").getGlobalService(IRegionService.class)).readAddressCacheModel(this.df);
        }
        ep(false);
    }

    private void em() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7319).f1422a) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.de;
        long j = 500;
        if (elapsedRealtime > j) {
            showLoading(com.pushsdk.a.d, new String[0]);
            return;
        }
        this.dc = new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.i

            /* renamed from: a  reason: collision with root package name */
            private final ProductDetailFragment f15969a;

            @Override // java.lang.Runnable
            public void run() {
                this.f15969a.ao();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15969a = this;
            }
        };
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Goods, "ProductDetailFragment#checkAndShowEnterLoading#LoadingAction", this.dc, j - elapsedRealtime);
    }

    private void en() {
        String str;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7324).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.b.h hVar = this.cp;
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        if (mVar == null && this.dv != null) {
            if (TextUtils.equals(this.cQ, "null")) {
                Logger.logI(this.bM, "\u0005\u00073CS", "0");
                if (com.xunmeng.pinduoduo.goods.util.j.bT()) {
                    Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(getReferPageContext(), "refer_page_sn");
                    if (h instanceof String) {
                        str = (String) h;
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    com.xunmeng.pinduoduo.goods.m.a.c.a(67000, "msg_error_goods_detail_banner_glide_exception", "preloadUrl is null, referPageSn: " + str);
                }
            } else {
                this.dv.a(this.cQ);
            }
        }
        if (hVar != null && mVar == null && V()) {
            Logger.logI(this.bM, "\u0005\u00073CZ", "0");
            hVar.s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eo(com.xunmeng.pinduoduo.goods.model.m mVar) {
        com.xunmeng.pinduoduo.goods.navigation.b bVar;
        if (com.android.efix.d.c(new Object[]{mVar}, this, b, false, 7325).f1422a) {
            return;
        }
        GoodsMallEntity p = com.xunmeng.pinduoduo.goods.util.ab.p(mVar);
        mVar.c = p;
        if (p == null && (bVar = this.cq) != null) {
            bVar.c();
        }
        mVar.ak().v(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ep(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7326).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(this.goodsId)) {
            boolean[] zArr = this.cI;
            if (zArr[0]) {
                zArr[0] = false;
                com.xunmeng.pinduoduo.goods.model.w.i(this, z, this.df, new ICommonCallBack<com.xunmeng.pinduoduo.goods.model.w>() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f15619a;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    /* renamed from: c */
                    public void invoke(int i, com.xunmeng.pinduoduo.goods.model.w wVar) {
                        IntegrationRenderResponse integrationRenderResponse;
                        GoodsResponse goodsResponse;
                        if (com.android.efix.d.c(new Object[]{new Integer(i), wVar}, this, f15619a, false, 7035).f1422a) {
                            return;
                        }
                        ProductDetailFragment.this.ai().z("oak_invoke_begin");
                        ProductDetailFragment.this.dO = wVar;
                        if (wVar != null && wVar.b != null) {
                            integrationRenderResponse = wVar.b;
                            if (integrationRenderResponse != null) {
                                if (ProductDetailFragment.this.eq(integrationRenderResponse)) {
                                    return;
                                }
                                goodsResponse = integrationRenderResponse.getGoods();
                            } else {
                                goodsResponse = null;
                            }
                        } else {
                            integrationRenderResponse = null;
                            goodsResponse = null;
                        }
                        if (wVar != null) {
                            if (i == 0 && goodsResponse != null) {
                                ProductDetailFragment.this.ct.d(goodsResponse, integrationRenderResponse);
                            } else if (wVar.d == -1) {
                                ProductDetailFragment.this.ct.onFailure(null);
                            } else {
                                ProductDetailFragment.this.ct.onResponseError(wVar.d, wVar.c);
                            }
                        }
                    }
                }, this.dz);
                return;
            }
        }
        this.ct.onFailure(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean eq(IntegrationRenderResponse integrationRenderResponse) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{integrationRenderResponse}, this, b, false, 7328);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(integrationRenderResponse.getRedirectUrl()) || this.cE == null) {
            return false;
        }
        if (this.dC) {
            G().q(3);
        }
        if (com.xunmeng.pinduoduo.goods.util.j.ad()) {
            RouterService.getInstance().go(getContext(), integrationRenderResponse.getRedirectUrl(), null);
        } else {
            com.xunmeng.pinduoduo.router.e.a(getContext(), com.xunmeng.pinduoduo.router.e.C(com.xunmeng.pinduoduo.goods.util.ag.v(integrationRenderResponse.getRedirectUrl(), this.cE)), null);
        }
        finish();
        Logger.logI(this.bM, "\u0005\u00073Dq\u0005\u0007%s", "0", integrationRenderResponse.getRedirectUrl());
        if (com.xunmeng.pinduoduo.goods.util.j.ac()) {
            com.xunmeng.pinduoduo.goods.m.a.b.g("oak_redirect", com.pushsdk.a.d + this.goodsId);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d7, code lost:
        if (r4.getShow_sku_selector() == 1) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void er(com.xunmeng.pinduoduo.goods.model.m r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.ProductDetailFragment.er(com.xunmeng.pinduoduo.goods.model.m):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void es(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsResponse goodsResponse) {
        if (com.android.efix.d.c(new Object[]{mVar, goodsResponse}, this, b, false, 7342).f1422a || !com.xunmeng.pinduoduo.goods.util.q.b(goodsResponse, mVar)) {
            return;
        }
        LeibnizResponse q = com.xunmeng.pinduoduo.goods.util.ab.q(mVar);
        PostcardExt postcardExt = this.cE;
        if (postcardExt != null) {
            postcardExt.setGroup_order_id(null);
        }
        if (q != null && q.getCombineGroup() != null) {
            Logger.logI(this.bM, "\u0005\u00073DZ", "0");
            ad adVar = new ad();
            adVar.d(q);
            mVar.M = adVar;
            CombineGroup combineGroup = adVar.f16048a;
            if (this.cE != null && combineGroup != null) {
                Logger.logI(this.bM, "\u0005\u00073Ea\u0005\u0007%s", "0", combineGroup.getGroupOrderId());
                this.cE.setGroup_order_id(combineGroup.getGroupOrderId());
            }
        }
    }

    private void et(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, b, false, 7347).f1422a || mVar == null || mVar.d() == null || TextUtils.isEmpty(this.goodsId) || !mVar.e() || !com.xunmeng.pinduoduo.goods.util.ag.c(mVar.d(), 17) || !com.aimi.android.common.auth.b.K()) {
            return;
        }
        HttpCall.get().method("get").tag(requestTag()).url(com.xunmeng.pinduoduo.t.a.x()).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15620a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f15620a, false, 7034).f1422a && ProductDetailFragment.this.e != null && jSONObject != null) {
                    ProductDetailFragment.this.e.Z("is_new_app_user", Boolean.valueOf(jSONObject.optBoolean("is_new_app_user", false)));
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eu(com.xunmeng.pinduoduo.goods.model.m mVar) {
        MallReviewEntranceInfo o;
        if (com.android.efix.d.c(new Object[]{mVar}, this, b, false, 7350).f1422a || (o = com.xunmeng.pinduoduo.goods.util.ab.o(mVar)) == null) {
            return;
        }
        mVar.y = o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ev(com.xunmeng.pinduoduo.goods.model.m mVar) {
        GoodsCommentResponse n;
        if (com.android.efix.d.c(new Object[]{mVar}, this, b, false, 7353).f1422a || (n = com.xunmeng.pinduoduo.goods.util.ab.n(mVar)) == null) {
            return;
        }
        ICommentTrack iCommentTrack = this.f;
        if (iCommentTrack != null) {
            iCommentTrack.parseExtraParams(n.getExps());
        }
        mVar.ae(n);
        if (this.cT) {
            A(new com.xunmeng.pinduoduo.goods.w.c.b(mVar, null, com.xunmeng.pinduoduo.goods.holder.f.a(mVar)));
            this.cT = false;
            this.cU = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ew(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 7355).f1422a) {
            return;
        }
        String str2 = this.bM;
        StringBuilder sb = new StringBuilder();
        sb.append("onError: ");
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        Logger.logI(str2, sb.toString(), "0");
        ToastUtil.showCustomToast(ImString.get(R.string.error_network_slow));
    }

    private GoodsEntity.GalleryEntity ey(String str, List<com.xunmeng.pinduoduo.goods.entity.c> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, b, false, 7369);
        if (c.f1422a) {
            return (GoodsEntity.GalleryEntity) c.b;
        }
        if (list != null && str != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.goods.entity.c cVar = (com.xunmeng.pinduoduo.goods.entity.c) V.next();
                if (cVar != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, cVar.getId())) {
                    return cVar;
                }
            }
        }
        return null;
    }

    private void ez() {
        ProductListView productListView;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7378).f1422a) {
            return;
        }
        boolean z = true;
        for (boolean z2 : this.cI) {
            z &= com.xunmeng.pinduoduo.aop_defensor.p.g(Boolean.valueOf(z2));
        }
        if (z && (productListView = this.bS) != null) {
            productListView.stopRefresh();
        }
    }

    public void A(com.xunmeng.pinduoduo.goods.w.d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, b, false, 7450).f1422a) {
            return;
        }
        if (this.dC) {
            G().q(3);
        }
        if (this.dB == null) {
            com.xunmeng.pinduoduo.goods.w.b bVar = new com.xunmeng.pinduoduo.goods.w.b(this, this);
            this.dB = bVar;
            bVar.b = this.dP;
        }
        try {
            this.dB.h(dVar);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.goods.w.b.c.c("start#", th.toString());
            this.dB.j();
        }
    }

    public void E() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7461).f1422a || this.cb == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.cb, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(o.f16110a).h(p.f16112a).j(null));
    }

    public int F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7463);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.goods.w.b bVar = this.dB;
        if (bVar != null) {
            return bVar.m();
        }
        return 0;
    }

    public com.xunmeng.pinduoduo.goods.card.a G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7470);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.card.a) c.b;
        }
        if (this.dD == null) {
            this.dD = new com.xunmeng.pinduoduo.goods.card.a(this);
        }
        return this.dD;
    }

    @Override // com.xunmeng.pinduoduo.goods.card.d
    public void H() {
        com.xunmeng.pinduoduo.goods.y.g gVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7473).f1422a && (gVar = this.ck) != null) {
            gVar.m = false;
            gVar.s(getActivity());
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.card.d
    public void I() {
        com.xunmeng.pinduoduo.goods.y.g gVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7477).f1422a && (gVar = this.ck) != null) {
            gVar.m = true;
            gVar.r(getActivity(), false, false);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.card.d
    public void J(float f) {
        if (com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 7479).f1422a) {
            return;
        }
        this.dE = f;
        com.xunmeng.pinduoduo.goods.utils.b.e(this.bT, -f);
        com.xunmeng.pinduoduo.goods.bottom.c cVar = this.dF;
        if (cVar != null) {
            cVar.v(f);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.card.d
    public String K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7484);
        if (c.f1422a) {
            return (String) c.b;
        }
        PostcardExt postcardExt = this.cE;
        if (postcardExt != null) {
            return postcardExt.getVideoPageId();
        }
        return null;
    }

    public String L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7487);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = null;
        PostcardExt postcardExt = this.cE;
        if (postcardExt != null) {
            str = postcardExt.getGoodsCardScene();
        }
        return StringUtil.opt(str, "unknown");
    }

    @Override // com.xunmeng.pinduoduo.goods.card.d
    public int M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7492);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        PostcardExt postcardExt = this.cE;
        if (postcardExt != null) {
            return postcardExt.getCardAnim();
        }
        return 0;
    }

    public void O() {
        GoodsResponse goodsResponse;
        com.xunmeng.pinduoduo.goods.b.h hVar;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7499).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        String str = null;
        if (mVar != null) {
            goodsResponse = mVar.d();
        } else {
            goodsResponse = null;
        }
        if (goodsResponse == null) {
            return;
        }
        this.dk = true;
        ej();
        if (this.di && this.cE != null) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Goods, "ProductDetailFragment#renderEndProcess#AutoScroll", new com.xunmeng.pinduoduo.goods.x.a(Y(), this.cp, this.cE.getScrollToSection()), 100L);
            this.di = false;
        }
        eN(goodsResponse, new com.xunmeng.pinduoduo.goods.l.c(getContext(), this.ck, this.e));
        eR();
        if (com.xunmeng.pinduoduo.goods.request.a.q(this.e)) {
            al().f();
            if (this.e.ak().B()) {
                registerEvent("chat_mall_online_info_update");
            }
        } else {
            if (P() && (hVar = this.cp) != null) {
                hVar.s();
            }
            if (this.e.ak().B()) {
                com.xunmeng.pinduoduo.goods.model.w.p(this, this.e, this.cy);
                registerEvent("chat_mall_online_info_update");
            }
        }
        if (this.dw) {
            this.dw = false;
            com.xunmeng.pinduoduo.goods.model.w.l(this, goodsResponse, com.xunmeng.pinduoduo.goods.util.ag.z(this.cE, com.xunmeng.pinduoduo.goods.util.m.a()));
        }
        if (this.dx == null) {
            PriceTitanPushHandler priceTitanPushHandler = new PriceTitanPushHandler(this);
            eT().a(priceTitanPushHandler);
            this.dx = priceTitanPushHandler;
        }
        if (!this.cS) {
            eQ();
        }
        et(this.e);
        com.xunmeng.pinduoduo.goods.model.w.n(this.cE);
        eS(this.e, this.cy);
        eL();
        if (com.xunmeng.pinduoduo.goods.bottom.a.h(this.e)) {
            aj().d(this.e);
            com.xunmeng.pinduoduo.goods.k.a.b(this.e, this, this.goodsId);
            this.e.aj().c(this.e);
        }
        if (com.xunmeng.pinduoduo.goods.util.j.af()) {
            Logger.logI(this.bM, "renderEndProcess(), disableH5PreRenderLab true, isH5PrerenderSwitcherLab = " + com.xunmeng.pinduoduo.goods.util.j.ae(), "0");
        } else {
            Logger.logI(this.bM, "renderEndProcess(), disableH5PreRenderLab false, isH5PrerenderSwitcherLab = " + com.xunmeng.pinduoduo.goods.util.j.ae(), "0");
            IntegrationRenderResponse b2 = com.xunmeng.pinduoduo.goods.util.ab.b(this.e);
            if (b2 != null) {
                str = b2.getPreRenderUrl();
            }
            if (!TextUtils.isEmpty(str)) {
                this.dp = 1;
            }
            com.xunmeng.pinduoduo.goods.util.z.a(getActivity(), this.e);
        }
        GoodsControl v = com.xunmeng.pinduoduo.goods.util.ab.v(this.e);
        if (!this.dH && v != null && !TextUtils.isEmpty(v.getDirectToast())) {
            ToastUtil.showCustomToast(v.getDirectToast());
            this.dH = true;
        }
        com.xunmeng.pinduoduo.goods.entity.section.sub.a B = com.xunmeng.pinduoduo.goods.model.n.B(this.e);
        if (B != null && !this.dC && !this.e.D && com.xunmeng.pinduoduo.goods.util.j.aS()) {
            eK(B);
        }
    }

    public boolean P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7508);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.ba()) {
            JSONArray jSONArray = this.du;
            if (jSONArray == null || jSONArray.length() == 0) {
                String y = com.xunmeng.pinduoduo.apollo.a.l().y("goods.wait_secondary_api_refresh_source", "[\"goods_refresh_spike\", \"goods_refresh_group\", \"sku_refresh_coupon\"]");
                if (TextUtils.isEmpty(y)) {
                    return false;
                }
                try {
                    this.du = com.xunmeng.pinduoduo.aop_defensor.k.c(y);
                } catch (JSONException e) {
                    String str = this.bM;
                    Logger.logE(str, "refreshSources json exception: " + e, "0");
                }
            }
            JSONArray jSONArray2 = this.du;
            if (jSONArray2 != null && jSONArray2.length() > 0) {
                for (int i = 0; i < this.du.length(); i++) {
                    String optString = this.du.optString(i);
                    if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, this.dt)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, b, false, 7591).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.b(this, map);
    }

    public void R(String str, String str2, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7509).f1422a) {
            return;
        }
        S(str, str2, z, null);
    }

    public void S(String str, String str2, boolean z, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0), jSONObject}, this, b, false, 7510).f1422a) {
            return;
        }
        eA(str);
        this.dt = str2;
        if (this.df != null && !TextUtils.isEmpty(str2)) {
            this.df.f("refresh_source", str2);
            if (jSONObject != null && com.xunmeng.pinduoduo.goods.util.j.bs()) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String optString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(optString)) {
                        this.df.f(next, optString);
                    }
                }
            }
        }
        ep(z);
    }

    public void T(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 7512).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.e(this.bU, i);
    }

    @Override // com.xunmeng.pinduoduo.goods.ab
    public StaggeredGridLayoutManager Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7517);
        if (c.f1422a) {
            return (StaggeredGridLayoutManager) c.b;
        }
        ProductListView productListView = this.bS;
        if (productListView == null) {
            return null;
        }
        return (StaggeredGridLayoutManager) productListView.getLayoutManager();
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a.a
    public FrameLayout a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7552);
        if (c.f1422a) {
            return (FrameLayout) c.b;
        }
        if (this.dC) {
            return G().o();
        }
        return null;
    }

    public void aa() {
        View view;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7518).f1422a && (view = this.bU) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    public Map<String, String> ab() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7521);
        if (c.f1422a) {
            return (Map) c.b;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof com.xunmeng.pinduoduo.base.activity.b) {
            return ((com.xunmeng.pinduoduo.base.activity.b) activity).getPageSource(false, 0);
        }
        return null;
    }

    public void ag() {
        this.dr = true;
        this.dw = true;
    }

    public com.xunmeng.pinduoduo.goods.m.b ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7564);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.m.b) c.b;
        }
        if (this.dQ == null) {
            this.dQ = new com.xunmeng.pinduoduo.goods.m.b(getActivity());
        }
        return this.dQ;
    }

    public com.xunmeng.pinduoduo.goods.bottom.c aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7567);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.bottom.c) c.b;
        }
        if (this.dF == null) {
            this.dF = new com.xunmeng.pinduoduo.goods.bottom.c(this);
        }
        return this.dF;
    }

    public com.xunmeng.pinduoduo.goods.request.a al() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7569);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.request.a) c.b;
        }
        if (this.dR == null) {
            this.dR = new com.xunmeng.pinduoduo.goods.request.a(this);
        }
        return this.dR;
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7592);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, b, false, 7593).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{popupInfoModel}, this, b, false, 7594);
        if (c.f1422a) {
            return (PopupLoadResult) c.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        com.xunmeng.pinduoduo.goods.model.m mVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7527);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (isHidden() || !this.cI[0] || (mVar = this.e) == null || mVar.ac() == null || com.xunmeng.pinduoduo.aop_defensor.l.M(this.e.ac()) <= 0) ? false : true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvLeaveExtra() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7408);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, String> epvLeaveExtra = super.getEpvLeaveExtra();
        if (epvLeaveExtra == null) {
            epvLeaveExtra = new HashMap<>();
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.goods.util.ab.a(this.e);
        if (a2 != null) {
            com.xunmeng.pinduoduo.goods.util.h.c(epvLeaveExtra, "cat_id_1", a2.getCat_id_1());
            com.xunmeng.pinduoduo.goods.util.h.c(epvLeaveExtra, "cat_id_2", a2.getCat_id_2());
            com.xunmeng.pinduoduo.goods.util.h.c(epvLeaveExtra, "cat_id_3", a2.getCat_id_3());
        }
        com.xunmeng.pinduoduo.goods.util.h.c(epvLeaveExtra, "first_page_id", this.bP);
        String str = this.bM;
        Logger.logI(str, "getEpvLeaveExtra(), epvMap = " + epvLeaveExtra, "0");
        return epvLeaveExtra;
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public JSONObject getExtraHttpParams() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7587);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        return com.xunmeng.android_ui.smart_list.interfacecs.c.d(this);
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void goTopViewVisible(boolean z) {
        View view;
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7519).f1422a && (view = this.bU) != null) {
            if (!z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.util.as
    public void h() {
        this.dl = true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void hideLoading() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7322).f1422a) {
            return;
        }
        super.hideLoading();
        this.dd = true;
        this.dc = null;
        ProductListView productListView = this.bS;
        if (productListView != null) {
            productListView.setLoadingViewShowEnable(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.util.as
    public void i() {
        this.dl = false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, b, false, 7271);
        if (c.f1422a) {
            return (View) c.b;
        }
        Logger.logI(this.bM, "\u0005\u00073Bo", "0");
        ai().f();
        ai().z("initView");
        this.rootView = com.xunmeng.pinduoduo.goods.f.b.a.c(this.dA, layoutInflater, viewGroup, "goods_detail_fragment_product_detail_v2", R.layout.pdd_res_0x7f0c0762);
        ai().z("endLoadXml");
        ef(this.rootView);
        ai().z("endInitViews");
        eh();
        ai().z("initListeners");
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.goods.m

            /* renamed from: a  reason: collision with root package name */
            private final ProductDetailFragment f16039a;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return this.f16039a.ax();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16039a = this;
            }
        });
        ai().g();
        Logger.logI(this.bM, "\u0005\u00073Bp", "0");
        if (this.dC) {
            return G().g(this.rootView);
        }
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.goods.util.as
    public boolean j() {
        com.xunmeng.pinduoduo.goods.model.m mVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7277);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.util.x.c(this) || (mVar = this.e) == null || mVar.d() == null) {
            return false;
        }
        return !this.dl;
    }

    @Override // com.xunmeng.pinduoduo.goods.util.as
    public boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7279);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ag agVar = (ag) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(w.f16228a).j(null);
        return agVar != null && agVar.c;
    }

    public void l(float f) {
        com.xunmeng.pinduoduo.goods.entity.p pullDownTitleSection;
        if (com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 7282).f1422a || !com.xunmeng.pinduoduo.goods.util.j.cd()) {
            return;
        }
        GoodsUIResponse goodsUIResponse = null;
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        if (mVar != null) {
            goodsUIResponse = mVar.t();
        }
        if (goodsUIResponse == null || (pullDownTitleSection = goodsUIResponse.getPullDownTitleSection()) == null) {
            return;
        }
        com.xunmeng.pinduoduo.goods.y.d dVar = this.cx;
        if (dVar != null) {
            dVar.b(f);
        }
        int i = 8;
        if (f == 0.0f) {
            if (this.e.F) {
                com.xunmeng.pinduoduo.goods.y.d dVar2 = this.cx;
                if (dVar2 != null) {
                    dVar2.b(0.0f);
                    this.cx.d();
                }
                com.xunmeng.pinduoduo.goods.y.g gVar = this.ck;
                if (gVar != null) {
                    if (com.xunmeng.pinduoduo.goods.l.c.h()) {
                        i = 0;
                    }
                    gVar.E(i);
                    this.ck.J(false);
                }
                com.xunmeng.pinduoduo.app_bubble.s sVar = this.cr;
                if (sVar != null) {
                    sVar.i(1.0f);
                }
                this.e.F = false;
            }
        } else if (f > 0.0f) {
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (this.cx == null) {
                com.xunmeng.pinduoduo.goods.y.d dVar3 = new com.xunmeng.pinduoduo.goods.y.d(getContext(), this.cn, this.co);
                this.cx = dVar3;
                dVar3.a();
                com.xunmeng.pinduoduo.goods.y.g gVar2 = this.ck;
                if (gVar2 != null) {
                    gVar2.J(!TextUtils.isEmpty(pullDownTitleSection.f15825a));
                    this.ck.E(8);
                    this.ck.p().setPadding(0, 0, 0, 0);
                }
                this.cx.c(pullDownTitleSection);
                this.cx.f();
            }
            com.xunmeng.pinduoduo.goods.model.m mVar2 = this.e;
            if (mVar2 != null && !mVar2.F && this.cx != null) {
                com.xunmeng.pinduoduo.app_bubble.s sVar2 = this.cr;
                if (sVar2 != null) {
                    sVar2.i(0.0f);
                }
                com.xunmeng.pinduoduo.goods.y.g gVar3 = this.ck;
                if (gVar3 != null) {
                    gVar3.J(!TextUtils.isEmpty(pullDownTitleSection.f15825a));
                    this.ck.E(8);
                    this.ck.p().setPadding(0, 0, 0, 0);
                }
                ay.r(this.ck.q(), BarUtils.l(getContext()));
                BarUtils.n(getActivity().getWindow(), 0);
                com.xunmeng.pinduoduo.goods.y.a.d dVar4 = this.cw;
                if (dVar4 != null) {
                    dVar4.c(0.0f);
                }
                View view = this.cl;
                if (view != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                }
                this.cx.c(pullDownTitleSection);
                this.cx.f();
                this.e.F = true;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.ab
    public void n(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7287).f1422a) {
            return;
        }
        final IGoodsBannerVideoService q = q();
        if (z) {
            this.dM = true;
            this.cj.setVisibility(0);
            if (q != null) {
                q.showTinyVideoView(this.cj);
                q.setOnTinyCloseListener(new View.OnClickListener(this, q) { // from class: com.xunmeng.pinduoduo.goods.c

                    /* renamed from: a  reason: collision with root package name */
                    private final ProductDetailFragment f15712a;
                    private final IGoodsBannerVideoService b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f15712a.aq(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15712a = this;
                        this.b = q;
                    }
                });
                return;
            }
            return;
        }
        this.dM = false;
        this.cj.setVisibility(8);
        if (q != null) {
            q.dismissTinyVideoView();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.ab
    public com.xunmeng.pinduoduo.goods.holder.z o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7290);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.holder.z) c.b;
        }
        com.xunmeng.pinduoduo.goods.b.h hVar = this.cp;
        if (hVar == null) {
            return null;
        }
        return hVar.q();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 7307).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073Ct", "0");
        super.onActivityCreated(bundle);
        ai().z("onActivityCreated");
        Map<String, String> referPageContext = getReferPageContext();
        ai().B("refer_page_name", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(referPageContext, "refer_page_name"));
        PostcardExt postcardExt = this.cE;
        if (postcardExt != null) {
            PostcardExt.parseRefer(referPageContext, postcardExt);
        }
        int hashCode = hashCode();
        this.d = hashCode;
        this.cu.key = hashCode;
        com.xunmeng.pinduoduo.goods.sku.a.a().c(hashCode, this.cu);
        com.xunmeng.pinduoduo.goods.service.a.a().c(this.d, eU());
        el();
        if (!TextUtils.isEmpty(this.cG) && !this.cG.startsWith("/")) {
            this.cG = "/" + this.cG;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.E() && com.xunmeng.pinduoduo.goods.w.b.d(bundle)) {
            if (this.dB == null) {
                com.xunmeng.pinduoduo.goods.w.b bVar = new com.xunmeng.pinduoduo.goods.w.b(this, this);
                this.dB = bVar;
                bVar.b = this.dP;
            }
            boolean e = this.dB.e(bundle);
            this.cV = e;
            if (e && this.cT) {
                this.cT = false;
            }
        }
        if (com.xunmeng.pinduoduo.goods.util.j.F() && bundle != null) {
            this.cT = false;
        }
        com.xunmeng.pinduoduo.goods.model.w.m(this.goodsId);
        if (this.dC) {
            com.xunmeng.pinduoduo.goods.card.a G = G();
            G.j();
            G.k();
            ProductListView productListView = this.bS;
            if (productListView != null) {
                productListView.setPullRefreshEnabled(false);
            }
            com.xunmeng.pinduoduo.goods.y.g gVar = this.ck;
            if (gVar != null) {
                gVar.m = true;
                this.ck.r(getActivity(), false, false);
            }
        }
        String str = this.bM;
        Logger.logI(str, "onActivityCreated end, goods_id:" + this.goodsId, "0");
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, b, false, 7419).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = this.bM;
        Logger.logI(str, "onActivityResult requestCode = " + i + ", resultCode = " + i2, "0");
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(new com.xunmeng.pinduoduo.goods.o.a(5, i, i2, intent));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, b, false, 7257).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073Af", "0");
        this.de = SystemClock.elapsedRealtime();
        if (com.xunmeng.pinduoduo.goods.g.a.a() == 2) {
            Logger.logI(this.bM, "\u0005\u00073Ag", "0");
            com.xunmeng.pinduoduo.goods.p.f.a(this);
        } else {
            Logger.logI(this.bM, "\u0005\u00073Ah", "0");
        }
        FragmentActivity activity = getActivity();
        com.xunmeng.pinduoduo.goods.service.a.a.b();
        ai().z("preload_attach_start");
        if (activity != null) {
            this.dz = com.xunmeng.pinduoduo.aop_defensor.j.c(activity.getIntent(), "goods_preload_start", 0L);
            if (com.xunmeng.pinduoduo.goods.g.a.b() != 0) {
                com.xunmeng.pinduoduo.goods.f.b b2 = com.xunmeng.pinduoduo.goods.f.a.b(this.dz);
                this.dA = b2;
                if (b2 != null) {
                    b2.d(context);
                }
            }
        }
        com.xunmeng.pinduoduo.goods.m.b ai = ai();
        ai.b = this.dz;
        ai.z("preload_attach_end");
        ai.B("goods_detail_switcher0", String.valueOf(com.xunmeng.pinduoduo.goods.g.a.a()));
        ai.B("preload_flag", String.valueOf(com.xunmeng.pinduoduo.goods.g.a.b()));
        super.onAttach(context);
        Logger.logI(this.bM, "\u0005\u00073AM", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7398);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(11);
            if (this.cy.getNewLongVideoService().onBackPressed()) {
                return true;
            }
        }
        com.xunmeng.pinduoduo.goods.w.b bVar = this.dB;
        if (bVar != null && bVar.i()) {
            return true;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).b(8095670).n().p();
        if (com.xunmeng.pinduoduo.goods.util.j.m()) {
            if (eV().b()) {
                return true;
            }
        } else if (com.xunmeng.pinduoduo.goods.util.j.I() && eB()) {
            return true;
        }
        if (this.dC) {
            G().l();
            return true;
        }
        if (com.xunmeng.pinduoduo.goods.bottom.a.h(this.e) && this.dG != null && aj().p()) {
            if (com.xunmeng.pinduoduo.goods.utils.b.l(this.bT)) {
                com.xunmeng.pinduoduo.goods.utils.b.m(this.bT);
            }
            FrameLayout frameLayout = this.dG;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getTranslationY(), this.dG.getHeight());
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7444).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.bR;
        if (impressionTracker == null) {
            return;
        }
        if (z) {
            impressionTracker.startTracking();
        } else {
            impressionTracker.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, b, false, 7317).f1422a) {
            return;
        }
        super.onBecomeVisible(z, visibleType);
        com.xunmeng.pinduoduo.app_bubble.s sVar = this.cr;
        if (sVar != null) {
            sVar.m(z, visibleType);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        if (com.android.efix.d.c(new Object[]{adapter, new Integer(i)}, this, b, false, 7423).f1422a) {
            return;
        }
        eE();
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        View findViewById;
        int i;
        if (com.android.efix.d.c(new Object[]{configuration}, this, b, false, 7248).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        Logger.logI(this.bM, "\u0005\u00071Ho", "0");
        if (com.xunmeng.pinduoduo.util.x.c(this) && this.cy != null) {
            this.cy.getDisplayWidthData().c(Integer.valueOf(ScreenUtil.getDisplayWidth(getActivity())));
            ae aeVar = (ae) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(com.xunmeng.pinduoduo.goods.a.f15628a).j(null);
            if (aeVar != null) {
                aeVar.H();
            }
            com.xunmeng.pinduoduo.goods.b.h hVar = this.cp;
            if (hVar != null) {
                hVar.notifyDataSetChanged();
            }
            ag agVar = (ag) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(b.f15652a).j(null);
            if (agVar != null) {
                agVar.j(ag.b.k(1));
            }
        }
        if (com.xunmeng.pinduoduo.goods.util.j.Q()) {
            com.xunmeng.pinduoduo.goods.y.g gVar = this.ck;
            if (gVar != null) {
                gVar.o();
            }
            if (this.cr == null || this.rootView == null || (findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f090cac)) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                com.xunmeng.pinduoduo.goods.y.g gVar2 = this.ck;
                if (gVar2 == null) {
                    i = BarUtils.l(getContext());
                } else {
                    i = gVar2.l;
                }
                marginLayoutParams.topMargin = ScreenUtil.dip2px(65.0f) + i;
                findViewById.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, b, false, 7270);
        if (c.f1422a) {
            return (View) c.b;
        }
        return initView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        SmartListDelegateAdapter smartListDelegateAdapter;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7514).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073Fy", "0");
        com.xunmeng.pinduoduo.goods.c.a.b("app_chat_goods_detail_notify_chat_plugin");
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(4);
        }
        super.onDestroy();
        if (this.dx != null) {
            eT().b();
        }
        unRegisterEvent(BotMessageConstants.LOGIN_STATUS_CHANGED, "chat_mall_online_info_update", "msg_goods_detail_gallery_video_state", "sku_quick_pay_cancel", BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW, "checkout_close_checkout_dialog");
        GlideUtils.clearMemoryGray(getContext());
        com.xunmeng.pinduoduo.goods.sku.a.a().d(this.cu.key);
        com.xunmeng.pinduoduo.goods.holder.a.d.e();
        IScreenShotService iScreenShotService = this.cs;
        if (iScreenShotService != null) {
            iScreenShotService.destroy();
            this.cs = null;
        }
        com.xunmeng.pinduoduo.app_bubble.s sVar = this.cr;
        if (sVar != null) {
            sVar.k();
        }
        ImpressionTracker impressionTracker = this.bR;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        if (mVar != null) {
            mVar.ah();
        }
        ProductListView productListView = this.bS;
        if (productListView != null) {
            productListView.setOnRefreshListener(null);
        }
        String str = this.dq;
        if (str != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.goods.helper.e.d(this.dq).e();
        }
        com.xunmeng.pinduoduo.goods.b.h hVar = this.cp;
        if (hVar != null && (smartListDelegateAdapter = hVar.k) != null) {
            smartListDelegateAdapter.finish();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.am()) {
            au.a();
        }
        com.xunmeng.pinduoduo.goods.f.b bVar = this.dA;
        if (bVar != null) {
            bVar.f();
        }
        dW();
        eU().b = false;
        com.xunmeng.pinduoduo.goods.service.a.a().d();
        com.xunmeng.pinduoduo.goods.service.a.a().e(this.d);
        ek();
        if (this.dF != null && com.xunmeng.pinduoduo.goods.util.j.bH()) {
            this.dF.h();
            this.dF.i();
        }
        Logger.logI(this.bM, "\u0005\u00073FI", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7513).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073Fd", "0");
        super.onDestroyView();
        com.xunmeng.pinduoduo.goods.navigation.b bVar = this.cq;
        if (bVar != null) {
            bVar.d();
        }
        com.xunmeng.pinduoduo.goods.util.q.l("onDestroy");
        com.xunmeng.pinduoduo.util.as.a(this);
        Logger.logI(this.bM, "\u0005\u00073Fe", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDetach() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7258).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073AT", "0");
        super.onDetach();
        Logger.logI(this.bM, "\u0005\u00073AU", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7545).f1422a) {
            return;
        }
        super.onFinished();
        com.xunmeng.pinduoduo.goods.w.b bVar = this.dB;
        if (bVar != null) {
            bVar.k();
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void onLoadMoreState(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7578).f1422a) {
            return;
        }
        com.xunmeng.android_ui.smart_list.interfacecs.c.a(this, z);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 7589).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        com.xunmeng.pinduoduo.goods.y.d dVar;
        GoodsDetailBulletChat goodsDetailBulletChat;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7303).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073Cm", "0");
        super.onPause();
        Message0 message0 = new Message0(BotMessageConstants.GOODS_DETAIL_PAGE_SHOW);
        message0.put("show", false);
        Context context = getContext();
        if (context != null) {
            message0.put("hashcode", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(context)));
        }
        MessageCenter.getInstance().send(message0);
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(3);
        }
        IScreenShotService iScreenShotService = this.cs;
        if (iScreenShotService != null && iScreenShotService.isStarted()) {
            this.cs.stop();
        }
        if (this.c != null) {
            Logger.logI(this.bM, "\u0005\u00073zy", "0");
            this.c.dismiss();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cj() && (goodsDetailBulletChat = this.bV) != null) {
            goodsDetailBulletChat.d();
        }
        com.xunmeng.pinduoduo.goods.p.f.b(this);
        if (com.xunmeng.pinduoduo.goods.util.j.cd() && (dVar = this.cx) != null) {
            dVar.e();
        }
        Logger.logI(this.bM, "\u0005\u00073Cs", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7381).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073Ez", "0");
        hideLoading();
        this.dw = true;
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        if (mVar != null) {
            mVar.U();
        }
        R(com.pushsdk.a.d, com.pushsdk.a.d, false);
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(1);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
        com.xunmeng.pinduoduo.goods.y.g gVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7392).f1422a && (gVar = this.ck) != null) {
            gVar.a(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        ProductListView productListView;
        com.xunmeng.pinduoduo.goods.model.m mVar;
        if (com.android.efix.d.c(new Object[]{message0}, this, b, false, 7252).f1422a || message0 == null || TextUtils.isEmpty(message0.name)) {
            return;
        }
        String str = message0.name;
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -2084549663:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "checkout_close_checkout_dialog")) {
                    c = '\f';
                    break;
                }
                break;
            case -1728725841:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_goods_detail_inner")) {
                    c = 7;
                    break;
                }
                break;
            case -1593208605:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "onGroupOrderExpiredEvent")) {
                    c = 2;
                    break;
                }
                break;
            case -1454858338:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDGoodsDetailNeedRefreshOnDuoDuoCouponNotification")) {
                    c = 1;
                    break;
                }
                break;
            case -1204355847:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_goods_detail_gallery_video_state")) {
                    c = '\t';
                    break;
                }
                break;
            case -415090975:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "onOrderCreatedEvent")) {
                    c = 3;
                    break;
                }
                break;
            case -204844622:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "chat_mall_online_info_update")) {
                    c = '\b';
                    break;
                }
                break;
            case 618799426:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods_preview_goods_selected_changed_v2")) {
                    c = 5;
                    break;
                }
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 0;
                    break;
                }
                break;
            case 1140024202:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mag_goods_detail_show_sku_selector")) {
                    c = '\n';
                    break;
                }
                break;
            case 1243965352:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods_detail_refresh_immediate")) {
                    c = 4;
                    break;
                }
                break;
            case 1465841296:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods_detail_refresh_back")) {
                    c = 6;
                    break;
                }
                break;
            case 1879187535:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW)) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (isAdded()) {
                    R(com.pushsdk.a.d, "goods_refresh_login", true);
                    return;
                }
                return;
            case 1:
                String optString = message0.payload.optString("goods_id");
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(this.goodsId, optString)) {
                    String str2 = this.bM;
                    Logger.logI(str2, "[DUODUO_COUPON_REFRESH_MSG]:" + optString, "0");
                    ep(true);
                    return;
                }
                return;
            case 2:
                String optString2 = message0.payload.optString("goods_id");
                String str3 = this.bM;
                Logger.logI(str3, "[MSG_ORDER_BACK_REFRESH]:" + optString2, "0");
                this.dh = TextUtils.equals(this.goodsId, optString2);
                return;
            case 3:
                String optString3 = message0.payload.optString("goods_id");
                String str4 = this.bM;
                Logger.logI(str4, "[MSG_CHECKOUT_REFRESH_GOODS]:" + optString3, "0");
                this.dh = TextUtils.equals(this.goodsId, optString3);
                return;
            case 4:
                String optString4 = message0.payload.optString("goods_id");
                String optString5 = message0.payload.optString("refresh_source");
                JSONObject optJSONObject = message0.payload.optJSONObject("trans_param");
                Logger.logE(this.bM, "\u0005\u00073z3\u0005\u0007%s\u0005\u0007%s", "0", optString4, optString5);
                if (TextUtils.equals(this.goodsId, optString4) && !TextUtils.isEmpty(optString5)) {
                    S(com.pushsdk.a.d, optString5, true, optJSONObject);
                }
                if (com.xunmeng.pinduoduo.goods.util.j.ct()) {
                    boolean optBoolean = message0.payload.optBoolean("need_show_sku");
                    Logger.logI(this.bM, "\u0005\u00073za\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(optBoolean), optString4, this.goodsId);
                    if (optBoolean && hasBecomeVisible() && TextUtils.equals(optString4, this.goodsId)) {
                        am.f(this.e, message0.payload.optString("sku_id"));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String optString6 = message0.payload.optString("selected_goods_id");
                String optString7 = message0.payload.optString("params");
                String str5 = this.goodsId;
                this.bO = str5;
                this.goodsId = optString6;
                if (!TextUtils.equals(str5, optString6) && (productListView = this.bS) != null) {
                    productListView.smoothScrollToPosition(0);
                    com.xunmeng.pinduoduo.goods.y.a.d dVar = this.cw;
                    if (dVar != null) {
                        dVar.c(0.0f);
                    }
                }
                this.cE = new PostcardExt();
                if (!TextUtils.equals(this.goodsId, this.bN)) {
                    PostcardExt addParamsWithNewPostcard = PostcardExt.addParamsWithNewPostcard(new PostcardExt(), optString7);
                    this.cE = addParamsWithNewPostcard;
                    PostcardExt postcardExt = this.cF;
                    if (postcardExt != null) {
                        addParamsWithNewPostcard.setPage_from(postcardExt.getPage_from());
                        this.cE.putRefer("refer_page_sn", this.cF.getReferValue("refer_page_sn"));
                        this.cE.putRefer("refer_page_el_sn", this.cF.getReferValue("refer_page_el_sn"));
                        this.cE.setVideoPageId(this.cF.getVideoPageId());
                        this.cE.setGoodsCardScene(this.cF.getGoodsCardScene());
                        this.cE.setCardAnim(this.cF.getCardAnim());
                    }
                } else {
                    PostcardExt addParamsWithNewPostcard2 = PostcardExt.addParamsWithNewPostcard(this.cF, optString7);
                    this.cE = addParamsWithNewPostcard2;
                    PostcardExt postcardExt2 = this.cF;
                    if (postcardExt2 != null) {
                        addParamsWithNewPostcard2.setPassMap(postcardExt2.getPassMap());
                    }
                }
                this.cE.setGoods_id(this.goodsId);
                if (com.xunmeng.pinduoduo.goods.a.b.f()) {
                    if (this.cE.getPassMap() == null) {
                        this.cE.setPassMap(new HashMap());
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.cE.getPassMap(), "use_def_sku_type", "1");
                }
                com.xunmeng.pinduoduo.goods.service.b bVar = this.df;
                if (bVar != null) {
                    bVar.b = this.cE;
                    this.df.g(optString7);
                }
                if (this.c != null) {
                    Logger.logI(this.bM, "\u0005\u00073zy", "0");
                    this.c.dismiss();
                }
                GoodsViewModel goodsViewModel = this.cy;
                if (goodsViewModel != null) {
                    goodsViewModel.getImageFoldObservable().c(true);
                }
                ImpressionTracker impressionTracker = this.bR;
                if (impressionTracker != null) {
                    impressionTracker.startTracking(true);
                }
                IGoodsBannerVideoService q = q();
                if (q != null) {
                    q.dismissTinyVideoView();
                    q.pauseVideo();
                }
                showLoading(com.pushsdk.a.d, new String[0]);
                this.cN = false;
                this.pvCount = 0;
                if (!isHidden() && this.epvTracker != null) {
                    handleOnStop();
                }
                com.xunmeng.pinduoduo.goods.model.m mVar2 = this.e;
                if (mVar2 != null) {
                    mVar2.U();
                }
                if (com.xunmeng.pinduoduo.goods.util.j.co()) {
                    this.dw = true;
                }
                R(com.pushsdk.a.d, com.pushsdk.a.d, false);
                return;
            case 6:
                String optString8 = message0.payload.optString("goods_id");
                String optString9 = message0.payload.optString("refresh_source");
                Logger.logI(this.bM, "\u0005\u00073zF\u0005\u0007%s\u0005\u0007%s", "0", optString8, optString9);
                if (!TextUtils.equals(this.goodsId, optString8) || TextUtils.isEmpty(optString9) || this.df == null) {
                    return;
                }
                this.dr = true;
                this.ds = optString9;
                return;
            case 7:
                String optString10 = message0.payload.optString("goods_id");
                String optString11 = message0.payload.optString("type_inner");
                Logger.logI(this.bM, "\u0005\u00073A5\u0005\u0007%s\u0005\u0007%s", "0", optString10, optString11);
                dT(optString10, optString11);
                return;
            case '\b':
                Logger.logI(this.bM, "\u0005\u00073A6", "0");
                if (com.xunmeng.pinduoduo.goods.request.a.q(this.e)) {
                    al().m();
                    return;
                } else {
                    com.xunmeng.pinduoduo.goods.model.w.p(this, this.e, this.cy);
                    return;
                }
            case '\t':
                if (message0.payload.optInt("video_type") != 0 || (mVar = this.e) == null) {
                    return;
                }
                mVar.C = true;
                return;
            case '\n':
                if (hasBecomeVisible()) {
                    String optString12 = message0.payload.optString("goods_id");
                    if (TextUtils.equals(optString12, this.goodsId)) {
                        String str6 = this.bM;
                        Logger.logI(str6, "onReceive: mag_goods_detail_show_sku_selector, goodsId=" + optString12, "0");
                        am.f(this.e, message0.payload.optString("sku_id"));
                        return;
                    }
                    return;
                }
                return;
            case 11:
                if (!com.xunmeng.pinduoduo.goods.util.j.ct() || this.e == null) {
                    return;
                }
                String str7 = this.bM;
                Logger.logI(str7, "GOODS_DETAIL_DIALOG_SHOW message.payload = " + message0.payload, "0");
                if (hasBecomeVisible()) {
                    if (!message0.payload.optBoolean("show")) {
                        this.e.H = true;
                        return;
                    } else if (message0.payload.optBoolean("show")) {
                        this.e.H = false;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case '\f':
                if (com.xunmeng.pinduoduo.goods.util.j.ct()) {
                    String str8 = this.bM;
                    Logger.logI(str8, "receive checkout_close_checkout_dialog message = " + message0.payload, "0");
                    String optString13 = message0.payload.optString("goods_id");
                    if (hasBecomeVisible() && TextUtils.equals(optString13, this.goodsId) && TextUtils.isEmpty(message0.payload.optString("order_sn"))) {
                        com.xunmeng.pinduoduo.goods.model.m mVar3 = this.e;
                        if (mVar3 != null && mVar3.D) {
                            return;
                        }
                        Object opt = message0.payload.opt("current_sku_entity");
                        SkuEntity skuEntity = null;
                        if (opt instanceof SkuEntity) {
                            skuEntity = (SkuEntity) opt;
                        }
                        al().l(this.e, skuEntity, message0.payload.optLong("selected_number"), message0.payload.optLong("merchant_promotion_price"));
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void onRefreshState(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7584).f1422a) {
            return;
        }
        com.xunmeng.android_ui.smart_list.interfacecs.c.b(this, z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        int i;
        boolean z;
        com.xunmeng.pinduoduo.goods.model.m mVar;
        com.xunmeng.pinduoduo.goods.y.g gVar;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7298).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073BW", "0");
        if (com.xunmeng.pinduoduo.goods.util.j.aD() && (gVar = this.ck) != null && gVar.l <= 0 && Build.VERSION.SDK_INT >= 16) {
            ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.14

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15618a;

                @Override // android.view.ViewTreeObserver.OnDrawListener
                public void onDraw() {
                    if (!com.android.efix.d.c(new Object[0], this, f15618a, false, 7051).f1422a && ProductDetailFragment.this.ck.l <= 0) {
                        ProductDetailFragment.this.ck.n(ProductDetailFragment.this);
                        ProductDetailFragment.this.eJ();
                    }
                }
            };
            if (this.rootView != null) {
                this.rootView.getViewTreeObserver().removeOnDrawListener(onDrawListener);
                this.rootView.getViewTreeObserver().addOnDrawListener(onDrawListener);
            }
        }
        ai().j();
        super.onResume();
        Message0 message0 = new Message0(BotMessageConstants.GOODS_DETAIL_PAGE_SHOW);
        message0.put("show", true);
        Context context = getContext();
        if (context != null) {
            message0.put("hashcode", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(context)));
        }
        MessageCenter.getInstance().send(message0);
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(2);
        }
        IScreenShotService iScreenShotService = this.cs;
        if (iScreenShotService != null && !iScreenShotService.isStarted()) {
            this.cs.start();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cj()) {
            eD();
        }
        com.xunmeng.pinduoduo.goods.m.b ai = ai();
        if (this.dC) {
            ai.B("goods_card_style", "1");
            ai.B("goods_card_scene", L());
        } else {
            ai.B("goods_card_style", "0");
        }
        ai.B("goods_detail_switcher2", String.valueOf(com.xunmeng.pinduoduo.goods.util.j.ae()));
        handleOnResume();
        if (this.dr) {
            this.dr = false;
            R(com.pushsdk.a.d, this.ds, true);
        }
        if (this.dC) {
            G().r();
        }
        if ((com.xunmeng.pinduoduo.goods.util.j.bZ() || !this.dC) && !this.dn) {
            com.xunmeng.pinduoduo.goods.card.a aVar = this.dD;
            if (aVar == null) {
                i = 5;
            } else {
                i = aVar.d;
            }
            if (i == 3) {
                z = true;
            } else {
                z = false;
            }
            com.xunmeng.pinduoduo.goods.model.m mVar2 = this.e;
            Context context2 = getContext();
            com.xunmeng.pinduoduo.goods.m.b ai2 = ai();
            if (this.dC && !z) {
                z2 = true;
            }
            com.xunmeng.pinduoduo.goods.model.g.a(mVar2, context2, ai2, z2);
            this.dn = true;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cd() && this.cx != null && (mVar = this.e) != null && this.ck != null && (mVar.F || this.ck.f)) {
            this.cx.f();
            com.xunmeng.pinduoduo.goods.y.g gVar2 = this.ck;
            if (gVar2 != null) {
                gVar2.E(8);
            }
        }
        ai().k();
        Logger.logI(this.bM, "\u0005\u00073Cl", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7390).f1422a) {
            return;
        }
        onPullRefresh();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 7302).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        com.xunmeng.pinduoduo.goods.w.b bVar = this.dB;
        if (bVar != null) {
            bVar.f(bundle);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSlide(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 7549).f1422a) {
            return;
        }
        super.onSlide(i);
        if (this.dC) {
            G().p(i);
        }
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(12);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        String props;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7295).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073BL", "0");
        ai().h();
        super.onStart();
        if (TextUtils.isEmpty(this.goodsId)) {
            HashMap hashMap = new HashMap(2);
            ForwardProps forwardProps = this.dg;
            if (forwardProps == null) {
                props = com.pushsdk.a.d;
            } else {
                props = forwardProps.getProps();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_PROPS, props);
            com.xunmeng.pinduoduo.goods.m.a.c.c(46600, "error_goods_id", hashMap);
        }
        registerEvent(BotMessageConstants.LOGIN_STATUS_CHANGED, "PDDGoodsDetailNeedRefreshOnDuoDuoCouponNotification", "onGroupOrderExpiredEvent", "onOrderCreatedEvent", "goods_detail_refresh_back", "goods_detail_refresh_immediate", "goods_preview_goods_selected_changed_v2", "msg_goods_detail_gallery_video_state", "sku_quick_pay_cancel", BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW, "checkout_close_checkout_dialog");
        com.xunmeng.pinduoduo.goods.model.m mVar = this.e;
        if (mVar != null) {
            if (com.xunmeng.pinduoduo.goods.util.ag.c(mVar.d(), 2)) {
                R(com.pushsdk.a.d, "goods_refresh_spike", true);
            } else {
                PostcardExt postcardExt = this.cE;
                if (postcardExt != null && !TextUtils.isEmpty(postcardExt.getGroup_order_id())) {
                    R(com.pushsdk.a.d, "goods_refresh_group", true);
                } else {
                    PostcardExt postcardExt2 = this.cE;
                    if (postcardExt2 != null && postcardExt2.hasHistoryGroup()) {
                        R(com.pushsdk.a.d, "goods_refresh_group", true);
                    } else if (this.dh) {
                        R(com.pushsdk.a.d, "checkout_refresh", true);
                    }
                }
            }
        }
        if (this.cN && !isHidden()) {
            Logger.logI(this.bM, "\u0005\u00073BS", "0");
            statPV(this.bQ);
        }
        if (!isHidden() && this.epvTracker != null) {
            this.epvTracker.g();
        }
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        this.cY = c;
        ei();
        this.cY = c;
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onStart();
        }
        ai().i();
        Logger.logI(this.bM, "\u0005\u00073BT", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7296).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073BU", "0");
        super.onStop();
        ei();
        if (!isHidden() && this.epvTracker != null) {
            handleOnStop();
        }
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onStop();
        }
        Logger.logI(this.bM, "\u0005\u00073BV", "0");
    }

    @Override // com.xunmeng.pinduoduo.goods.ab
    public IGoodsBannerVideoService q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7291);
        if (c.f1422a) {
            return (IGoodsBannerVideoService) c.b;
        }
        com.xunmeng.pinduoduo.goods.holder.z o = o();
        if (o == null) {
            return null;
        }
        return o.w();
    }

    @Override // com.xunmeng.pinduoduo.goods.w.a
    public com.xunmeng.pinduoduo.goods.w.d r(com.xunmeng.pinduoduo.goods.w.a.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, b, false, 7310);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.w.d) c.b;
        }
        aVar.c = this.goodsId;
        int i = aVar.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return new com.xunmeng.pinduoduo.goods.w.c.d(aVar);
                }
                return new com.xunmeng.pinduoduo.goods.w.c.c(aVar);
            }
            return new com.xunmeng.pinduoduo.goods.w.c.a(aVar);
        }
        return new com.xunmeng.pinduoduo.goods.w.c.b(aVar);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, String... strArr) {
        if (com.android.efix.d.c(new Object[]{str, strArr}, this, b, false, 7321).f1422a) {
            return;
        }
        if (!this.dd && this.dc != null) {
            return;
        }
        this.dc = null;
        this.dd = true;
        if (strArr != null && strArr.length > 0 && com.xunmeng.pinduoduo.aop_defensor.l.R(LoadingType.TRANSPARENT.name, strArr[0])) {
            int dip2px = ScreenUtil.dip2px(34.0f);
            int displayWidth = ScreenUtil.getDisplayWidth(getContext()) >> 1;
            int displayHeight = ScreenUtil.getDisplayHeight(getContext()) >> 1;
            GoodsViewModel goodsViewModel = this.cy;
            if (goodsViewModel != null && goodsViewModel.isShownBanner()) {
                displayHeight += displayWidth;
            }
            super.showLoading(str, false, displayWidth - dip2px, displayHeight - dip2px, strArr);
        } else {
            super.showLoading(str, strArr);
        }
        ai().z("showLoading01");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7590).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, b, false, 7515).f1422a) {
            return;
        }
        super.statPV(map);
        eP();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t() {
        /*
            r4 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.android.efix.a r2 = com.xunmeng.pinduoduo.goods.ProductDetailFragment.b
            r3 = 7330(0x1ca2, float:1.0272E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r4, r2, r0, r3)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L10
            return
        L10:
            com.xunmeng.pinduoduo.goods.b.h r1 = r4.cp
            r2 = 1
            if (r1 == 0) goto L20
            boolean r1 = r1.u()
            if (r1 == 0) goto L20
            r4.hideLoading()
        L1e:
            r1 = 0
            goto L2b
        L20:
            boolean r1 = r4.cT
            if (r1 != 0) goto L2a
            boolean r1 = r4.U()
            if (r1 == 0) goto L1e
        L2a:
            r1 = 1
        L2b:
            if (r1 == 0) goto L45
            com.xunmeng.pinduoduo.goods.navigation.NavigationView r1 = r4.bT
            if (r1 == 0) goto L34
            r1.setVisibility(r0)
        L34:
            com.xunmeng.pinduoduo.goods.navigation.b r0 = r4.cq
            if (r0 == 0) goto L3f
            com.xunmeng.pinduoduo.goods.model.m r1 = r4.e
            com.xunmeng.pinduoduo.goods.entity.PostcardExt r3 = r4.cE
            r0.b(r1, r3)
        L3f:
            r4.cR = r2
            r4.hideLoading()
            goto L4e
        L45:
            com.xunmeng.pinduoduo.goods.navigation.NavigationView r0 = r4.bT
            if (r0 == 0) goto L4e
            r1 = 8
            r0.setVisibility(r1)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.ProductDetailFragment.t():void");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 7588).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.ac
    public void u(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 7374).f1422a) {
            return;
        }
        this.cI[i] = true;
        ez();
    }

    public void v() {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7395).f1422a && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    public void w() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7413).f1422a || this.bS == null) {
            return;
        }
        GoodsViewModel goodsViewModel = this.cy;
        if (goodsViewModel != null) {
            goodsViewModel.onSceneEvent(9);
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cz()) {
            n(false);
        }
        this.bS.scrollToPosition(8);
        this.bS.smoothScrollToPosition(0);
        com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).n().b(8004848).p();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "pop_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_element", "top_btn");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "has_local_group", String.valueOf(getHasLocalGroup()));
        com.xunmeng.pinduoduo.goods.utils.track.b.a(getContext(), EventStat.Event.GOODS_POP_BTN_CLICK, hashMap);
    }

    public void x() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 7418).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.w.b bVar = this.dB;
        if (bVar == null || !bVar.l(this.e, getContext())) {
            com.xunmeng.pinduoduo.goods.share.c.b(this, this.e, new com.xunmeng.pinduoduo.goods.share.o() { // from class: com.xunmeng.pinduoduo.goods.ProductDetailFragment.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15622a;

                @Override // com.xunmeng.pinduoduo.goods.share.o
                public void c() {
                    if (com.android.efix.d.c(new Object[0], this, f15622a, false, 7038).f1422a) {
                        return;
                    }
                    ProductDetailFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                }

                @Override // com.xunmeng.pinduoduo.goods.share.o
                public void d() {
                    if (com.android.efix.d.c(new Object[0], this, f15622a, false, 7041).f1422a) {
                        return;
                    }
                    ProductDetailFragment.this.hideLoading();
                }
            });
        }
    }

    public int y() {
        com.xunmeng.pinduoduo.goods.b.h hVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7437);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!this.dk || (hVar = this.cp) == null) {
            return -1;
        }
        int z = hVar.z(16454400);
        if (z < 20) {
            return 20;
        }
        return z;
    }

    static /* synthetic */ int aB(ProductDetailFragment productDetailFragment, int i) {
        int i2 = productDetailFragment.cZ + i;
        productDetailFragment.cZ = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a3, code lost:
        if (r7.getHeight() > 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b9, code lost:
        if (r7.getHeight() > 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00db, code lost:
        if (r7.getHeight() > 0) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ex(com.xunmeng.pinduoduo.goods.model.m r18, com.xunmeng.pinduoduo.goods.entity.GoodsEntity r19) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.ProductDetailFragment.ex(com.xunmeng.pinduoduo.goods.model.m, com.xunmeng.pinduoduo.goods.entity.GoodsEntity):void");
    }

    public boolean U() {
        boolean z;
        if (this.cJ && !this.cT) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!this.cH) {
                this.cH = true;
            }
            this.cO = false;
        }
        return z;
    }

    public boolean V() {
        if (this.cO && !this.cT && !this.cP && !this.cV) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ao() {
        if (this.dd) {
            return;
        }
        this.dc = null;
        showLoading(com.pushsdk.a.d, new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aq(IGoodsBannerVideoService iGoodsBannerVideoService, View view) {
        Logger.logI(this.bM, "\u0005\u00073G3", "0");
        iGoodsBannerVideoService.pauseVideo();
        iGoodsBannerVideoService.dismissTinyVideoView();
        this.cj.setVisibility(8);
        this.dM = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar(CommentStatus commentStatus) {
        if (commentStatus != null) {
            A(new com.xunmeng.pinduoduo.goods.w.c.b(this.e, commentStatus.getLabelId(), commentStatus.isOuterPositive(), commentStatus.getTopReviewId(), null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void as(Integer num) {
        com.xunmeng.pinduoduo.goods.y.g gVar;
        if (num != null && getActivity() != null) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b(num);
            this.cX = b2;
            this.dN = (b2 - ScreenUtil.getNavBarHeight(getActivity())) - ScreenUtil.getStatusBarHeight(getActivity());
            if (this.cU && (gVar = this.ck) != null) {
                gVar.z(1.0f);
                this.ck.y(1.0f);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        Bundle extras;
        PostcardExt postcardExt;
        String str;
        String str2;
        boolean z;
        boolean z2;
        Intent intent;
        boolean z3 = true;
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 7259).f1422a) {
            return;
        }
        Logger.logI(this.bM, "\u0005\u00073AV", "0");
        FragmentActivity activity = getActivity();
        if (TextUtils.isEmpty(this.bP)) {
            if (com.xunmeng.pinduoduo.goods.util.j.cn() && activity != null && (intent = activity.getIntent()) != null && !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "goods_preload_page_id"))) {
                this.bP = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "goods_preload_page_id");
            }
            if (TextUtils.isEmpty(this.bP)) {
                this.bP = com.xunmeng.pinduoduo.goods.util.q.u();
            }
            HashMap hashMap = new HashMap();
            this.bQ = hashMap;
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "first_page_id", this.bP);
        }
        com.xunmeng.pinduoduo.goods.util.q.l("onCreate");
        ai().d();
        super.onCreate(bundle);
        GoodsViewModel goodsViewModel = (GoodsViewModel) ViewModelProviders.of(this).get(GoodsViewModel.class);
        this.cy = goodsViewModel;
        goodsViewModel.getDisplayWidthData().c(Integer.valueOf(ScreenUtil.getDisplayWidth(getActivity())));
        try {
            Bundle arguments = getArguments();
            if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
                ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
                this.dg = forwardProps;
                PostcardExt u = com.xunmeng.pinduoduo.goods.util.ag.u(forwardProps);
                this.cE = u;
                this.cF = u;
                if (u != null) {
                    boolean isCardStyle = u.isCardStyle();
                    this.dC = isCardStyle;
                    if (isCardStyle && activity != null) {
                        if (com.xunmeng.pinduoduo.goods.util.j.bz()) {
                            dU(activity);
                        }
                        if (M() == 0) {
                            activity.overridePendingTransition(R.anim.pdd_res_0x7f01001c, R.anim.pdd_res_0x7f01001d);
                        }
                    }
                    this.cT = TextUtils.equals(this.cE.getShowComment(), "1");
                    this.cW = TextUtils.equals(this.cE.getShowShareView(), "1");
                    if (!TextUtils.isEmpty(this.cE.getScrollToSection())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.di = z;
                    String goods_id = this.cE.getGoods_id();
                    this.goodsId = goods_id;
                    this.bN = goods_id;
                    String thumb_url = this.cE.getThumb_url();
                    this.cQ = thumb_url;
                    if (!TextUtils.isEmpty(thumb_url)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.cO = z2;
                    if (this.cE.getDisablePreload() != 1) {
                        z3 = false;
                    }
                    this.cP = z3;
                    this.cp = new com.xunmeng.pinduoduo.goods.b.h(this);
                    if (activity != null) {
                        this.dv = new com.xunmeng.pinduoduo.goods.r.c(activity, this.cE, ai());
                        en();
                    }
                }
                boolean containsKey = arguments.containsKey("goods_preload_start");
                if (com.xunmeng.pinduoduo.goods.util.j.by() && !containsKey) {
                    Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(getReferPageContext(), "refer_page_name");
                    boolean z4 = h instanceof String;
                    String str3 = com.pushsdk.a.d;
                    if (z4) {
                        str = (String) h;
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(getReferPageContext(), "refer_page_sn");
                    if (h2 instanceof String) {
                        str2 = (String) h2;
                    } else {
                        str2 = com.pushsdk.a.d;
                    }
                    HashMap hashMap2 = new HashMap(2);
                    ForwardProps forwardProps2 = this.dg;
                    if (forwardProps2 != null) {
                        str3 = forwardProps2.getProps();
                    }
                    hashMap2.put(BaseFragment.EXTRA_KEY_PROPS, str3);
                    hashMap2.put("is_card_style", String.valueOf(this.dC));
                    hashMap2.put("card_scene", L());
                    com.xunmeng.pinduoduo.goods.m.a.c.e(null, 66000, "msg_error_goods_detail_not_preload", hashMap2, str, str2);
                }
                ForwardProps forwardProps3 = this.dg;
                if (forwardProps3 != null) {
                    this.cG = forwardProps3.getUrl();
                }
                if (TextUtils.isEmpty(this.cG) && (postcardExt = this.cE) != null) {
                    this.cG = postcardExt.getUrl();
                }
                if (activity != null && (extras = activity.getIntent().getExtras()) != null) {
                    arguments.putString("route_preload_id", extras.getString("route_preload_id"));
                }
            }
            if (arguments != null) {
                this.dq = arguments.getString("route_preload_session_id");
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.g(getContext(), "GoodsDetail.ProductDetailFragment#onCreate", e);
        }
        this.df = new com.xunmeng.pinduoduo.goods.service.b(this.cE);
        if (com.xunmeng.pinduoduo.goods.util.j.cn()) {
            this.df.d = this.bP;
        }
        ec();
        dV();
        ai().z("register_report_error");
        ai().e();
        com.xunmeng.pinduoduo.goods.c.a.a("app_chat_goods_detail_notify_chat_plugin");
        Logger.logI(this.bM, "\u0005\u00073Bi", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void am(String str, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(view.getContext()).b(3467716).n().p();
        RouterService.getInstance().go(view.getContext(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void an() {
        if (getContext() != null && this.bW != null) {
            this.bV = new GoodsDetailBulletChat(getContext());
            this.bV.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.bV.setExtraSpace(com.xunmeng.pinduoduo.goods.utils.a.V + com.xunmeng.pinduoduo.goods.utils.a.k);
            this.bW.removeAllViews();
            this.bW.addView(this.bV);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void at(View view) {
        com.xunmeng.pinduoduo.goods.holder.z o = o();
        if (o != null) {
            o.x(0, true);
            com.xunmeng.pinduoduo.goods.utils.track.b.b(getContext()).n().b(88119).p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void av(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aw(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ax() {
        ee();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void au(View view) {
    }

    public FrameLayout B() {
        return this.bY;
    }

    public FrameLayout C() {
        return this.bZ;
    }

    public FrameLayout D() {
        return this.ca;
    }

    public boolean N() {
        return this.dk;
    }

    public com.xunmeng.pinduoduo.goods.navigation.b W() {
        return this.cq;
    }

    public PostcardExt X() {
        return this.cE;
    }

    @Override // com.xunmeng.pinduoduo.goods.ab
    public com.xunmeng.pinduoduo.goods.b.h Z() {
        return this.cp;
    }

    public GoodsViewModel ac() {
        return this.cy;
    }

    public ProductListView ad() {
        return this.bS;
    }

    public com.xunmeng.pinduoduo.goods.y.g ae() {
        return this.ck;
    }

    public int af() {
        return this.d;
    }

    public com.xunmeng.pinduoduo.goods.f.b ah() {
        return this.dA;
    }

    public String ak() {
        return this.dq;
    }

    public com.xunmeng.pinduoduo.goods.y.a.d g() {
        return this.cw;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.z
    public int getHasLocalGroup() {
        return this.cD;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pdd_av_foundation.pdd_av_gallery_api.l
    public String getListId() {
        return this.cM;
    }

    @Override // com.xunmeng.pinduoduo.goods.ab
    public int m() {
        return this.dN;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
    }

    @Override // com.xunmeng.pinduoduo.goods.ab
    public boolean p() {
        return this.dM;
    }

    public com.xunmeng.pinduoduo.goods.model.w s() {
        return this.dO;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportPopup() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.goods.util.as
    public com.xunmeng.pinduoduo.goods.model.m z() {
        return this.e;
    }
}
