package com.xunmeng.pinduoduo.mall;

import android.animation.ValueAnimator;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.interfaces.GoodsListContract;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.b;
import com.xunmeng.pinduoduo.mall.holder.new_star_head.CustomNestedScrollContainer;
import com.xunmeng.pinduoduo.mall.red_envelop.BrowseRedPacketView;
import com.xunmeng.pinduoduo.mall.view.MallDefaultSortPageView;
import com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowViewV2;
import com.xunmeng.pinduoduo.mall.view.MallExpandPageView;
import com.xunmeng.pinduoduo.mall.view.MallProductPageView;
import com.xunmeng.pinduoduo.mall.widget.MallDisableSlideViewPage;
import com.xunmeng.pinduoduo.mall.widget.MallTouchLinearLayout;
import com.xunmeng.pinduoduo.mall.widget.SizeChangeLinearLayout;
import com.xunmeng.pinduoduo.mall.widget.StickyTabLayout;
import in.srain.cube.views.ptr.PtrFrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class MallBaseFragment extends PDDFragment implements GoodsListContract.GoodsListView<MallPageGoods> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17295a;
    protected MallExpandPageView A;
    protected View B;
    public CustomNestedScrollContainer C;
    protected SizeChangeLinearLayout D;
    protected int E;
    protected int F;
    protected int G;
    protected ImageView H;
    protected View I;
    protected View J;
    protected View K;
    protected boolean L;
    protected String N;
    protected String O;
    protected String P;
    public com.xunmeng.pinduoduo.mall.widget.i R;
    protected int S;
    protected List<MallPageGoods.MallPrioritySortInfo> T;
    protected MallDiscountCountDownYellowViewV2 U;
    public MallCombinedOrderView V;
    protected BrowseRedPacketView W;
    protected FrameLayout X;
    protected com.xunmeng.pinduoduo.app_dynamic_view.f.b Y;
    protected String aA;
    protected String aB;
    protected String aC;
    protected String aD;
    protected String aF;
    protected String aG;
    protected String aH;
    protected String aI;
    protected String aJ;
    protected String aK;
    protected long aM;
    protected String aX;
    protected String ac;
    protected View ai;
    protected LinearLayout aj;
    public StickyTabLayout ak;
    public StickyTabLayout al;
    protected View am;
    protected ImageView an;
    protected List<GoodsCategoryEntity> ao;
    protected PtrFrameLayout ap;
    protected int aq;
    protected String ar;
    protected boolean as;
    protected com.xunmeng.pinduoduo.mall.view.aj at;
    protected View au;
    protected ImageView av;
    protected View aw;
    protected String ax;
    protected String ay;
    protected String az;
    protected MallCombinationInfo.b bO;
    protected com.xunmeng.pinduoduo.mall.c.l bf;
    public com.xunmeng.pinduoduo.mall.c.t bg;
    protected String bh;
    protected String bi;
    protected com.xunmeng.pinduoduo.app_bubble.x bu;
    protected ValueAnimator bv;
    protected ValueAnimator bw;
    protected CombinedOrderModel bx;
    public FavoriteService d;
    protected String e;
    protected boolean g;
    protected CustomMallInfo h;
    protected com.xunmeng.pinduoduo.mall.l.b i;
    protected MallTouchLinearLayout j;
    protected View k;
    protected boolean l;
    protected GoodsCategoryEntity m;
    public com.xunmeng.pinduoduo.mall.holder.at n;
    protected com.xunmeng.pinduoduo.mall.recommend.c o;
    protected com.xunmeng.pinduoduo.mall.h.b p;
    protected RecyclerView s;
    protected com.xunmeng.pinduoduo.mall.b.au t;
    protected MallDisableSlideViewPage u;
    protected ViewGroup v;
    protected int w;
    public com.xunmeng.pinduoduo.mall.b.x x;
    protected MallProductPageView y;
    protected MallDefaultSortPageView z;
    protected String f = "default";
    protected boolean q = false;
    protected int r = -1;
    protected boolean M = false;
    protected boolean Z = false;
    String aa = com.pushsdk.a.d;
    protected boolean ab = false;
    protected long ad = -1;
    protected boolean ae = false;
    protected boolean af = false;
    protected int ag = 0;
    protected int ah = 0;
    protected com.xunmeng.pinduoduo.mall.l.e aE = new com.xunmeng.pinduoduo.mall.l.e();
    protected int aL = 0;
    protected boolean aN = false;
    protected boolean aO = com.xunmeng.pinduoduo.mall.c.s.e();
    protected boolean aP = false;
    protected boolean aQ = false;
    protected boolean aR = false;
    protected boolean aS = false;
    protected boolean aT = false;
    protected boolean aU = false;
    protected boolean aV = false;
    protected boolean aW = false;
    protected boolean aY = false;
    protected boolean aZ = false;
    protected boolean ba = false;
    protected boolean bb = false;
    protected boolean bc = false;
    protected boolean bd = true;
    protected boolean be = true;
    protected int bj = 0;
    protected boolean bk = false;
    protected final List<Integer> bl = new ArrayList();
    protected boolean bm = false;
    protected boolean bn = false;
    protected boolean bo = false;
    protected boolean bp = false;
    protected boolean bq = false;
    protected boolean br = false;
    protected List<com.xunmeng.pinduoduo.mall.combiner_order.aa> bs = new ArrayList();
    protected String bt = "TYPE_PRODUCT_NORMAL";
    protected boolean by = false;
    protected boolean bz = false;
    protected boolean bA = false;
    protected boolean bB = false;
    protected boolean bC = false;
    protected boolean bD = false;
    protected Map<String, b.C0724b> bE = new HashMap();
    protected HashMap<String, Boolean> bF = new HashMap<>();
    protected boolean bG = false;
    protected boolean bH = com.xunmeng.pinduoduo.mall.c.s.n();
    protected boolean bI = com.xunmeng.pinduoduo.mall.c.s.j();
    protected boolean bJ = false;
    protected boolean bK = false;
    protected final boolean bL = true;
    protected HashMap<String, b.a> bM = new HashMap<>();
    protected HashMap<String, List<b.j>> bN = new HashMap<>();
    protected String bP = com.pushsdk.a.d;
    public String bQ = com.pushsdk.a.d;
    public String bR = com.pushsdk.a.d;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17295a, false, 8911).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, f17295a, false, 8912).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17295a, false, 8910).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void onGo2Top(int i) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }
}
