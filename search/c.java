package com.xunmeng.pinduoduo.search;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.net.Uri;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.app_search_common.c.a;
import com.xunmeng.pinduoduo.app_search_common.entity.MidHintEntity;
import com.xunmeng.pinduoduo.app_search_common.price_info.SearchPriceInfo;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.DislikeEntity;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.GoodsSpecialText;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.MallHeaderTagManager;
import com.xunmeng.pinduoduo.search.dislikev2.c;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity;
import com.xunmeng.pinduoduo.search.entity.header.SearchStarMallAds;
import com.xunmeng.pinduoduo.search.entity.r;
import com.xunmeng.pinduoduo.search.fragment.EventTrackInfoModel;
import com.xunmeng.pinduoduo.search.fragment.SearchRequestController;
import com.xunmeng.pinduoduo.search.fragment.be;
import com.xunmeng.pinduoduo.search.fragment.bg;
import com.xunmeng.pinduoduo.search.holder.a;
import com.xunmeng.pinduoduo.search.holder.ab;
import com.xunmeng.pinduoduo.search.holder.ac;
import com.xunmeng.pinduoduo.search.holder.b;
import com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder;
import com.xunmeng.pinduoduo.search.holder.q;
import com.xunmeng.pinduoduo.search.holder.s;
import com.xunmeng.pinduoduo.search.holder.y;
import com.xunmeng.pinduoduo.search.holder.z;
import com.xunmeng.pinduoduo.search.lego.b;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.s.x;
import com.xunmeng.pinduoduo.search.sort.p;
import com.xunmeng.pinduoduo.search.switch_address.SelectAddressFragment;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.widgets.AnchorView;
import com.xunmeng.pinduoduo.search.widgets.SearchTagCoupon;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends BaseLoadingListAdapter implements com.xunmeng.android_ui.b.a, com.xunmeng.android_ui.b.c, BottomRecTitanPushListener, com.xunmeng.pinduoduo.app_search_common.price_info.a, com.xunmeng.pinduoduo.search.k.a {
    public static com.android.efix.a k;
    private int aD;
    private MainSearchViewModel aE;
    private WeakReference<PDDFragment> aF;
    private final List<com.xunmeng.pinduoduo.search.entity.b.a> aM;
    private AnchorView aN;
    private com.xunmeng.pinduoduo.search.sort.k aO;
    private View.OnLayoutChangeListener aP;
    private p aQ;
    private com.xunmeng.pinduoduo.app_search_common.d.g aR;
    private com.xunmeng.pinduoduo.search.c.b aS;
    private a.d aT;
    private com.xunmeng.pinduoduo.search.k.i aU;
    private Runnable aV;
    private a aW;
    private com.xunmeng.pinduoduo.app_search_common.filter.h aX;
    private com.xunmeng.pinduoduo.search.b.b aY;
    private com.xunmeng.pinduoduo.search.k.l aZ;
    private com.xunmeng.pinduoduo.app_search_common.price_info.b bA;
    private final int bB;
    private final int bC;
    private final y bD;
    private InterfaceC0821c bE;
    private b bF;
    private com.xunmeng.pinduoduo.search.k.h ba;
    private ListIdProvider bb;
    private final com.xunmeng.pinduoduo.search.viewmodel.a bc;
    private final SearchRequestController bd;
    private final com.xunmeng.pinduoduo.search.filter.g be;
    private final com.xunmeng.pinduoduo.search.b.c bf;
    private final SearchResultApmViewModel bg;
    private EventTrackInfoModel bh;
    private LayoutInflater bi;
    private com.xunmeng.pinduoduo.search.m.b bj;
    private MallHeaderTagManager bk;
    private SearchRechargeCallsHolder bl;
    private com.xunmeng.pinduoduo.search.recharge.internal.c bm;
    private RecyclerView bn;
    private BottomRecPriceInfoTitan bo;
    private final com.xunmeng.android_ui.c.a.c bp;
    private com.xunmeng.android_ui.a bq;
    private com.xunmeng.pinduoduo.search.sort.a br;
    private com.xunmeng.pinduoduo.search.lego.b bs;
    private bg bt;
    private c.a bu;
    private final z by;
    private SelectAddressFragment.a bz;
    public Context l;
    private long aG = -1;
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a aH = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(40000, 100);
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a aI = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT, 100);
    private boolean aJ = false;
    private boolean aK = true;
    private int aL = 0;
    private int bv = 0;
    private boolean bw = false;
    private View.OnClickListener bx = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.c.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            c.this.m(view);
        }
    };
    private boolean bG = false;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(int[] iArr);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0821c {
        void a(boolean z, boolean z2);
    }

    private Map<String, String> bH(View view, SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.entity.b.a aVar, String str) {
        String str2;
        boolean z;
        Object obj;
        SearchResultEntity.a mallNameTag;
        boolean z2 = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view, searchResultEntity, aVar, str}, this, k, false, 11168);
        if (c.f1422a) {
            return (Map) c.b;
        }
        int P = this.bc.P(aVar);
        final Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(null, "goods");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "goods_id", str);
        if (searchResultEntity.isRec()) {
            str2 = "1141572";
        } else {
            str2 = "99369";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "idx", String.valueOf(P));
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "query", this.bc.E());
        ListIdProvider listIdProvider = this.bb;
        if (listIdProvider != null && listIdProvider.getListId() != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "list_id", this.bb.getListId());
        }
        String str3 = "0";
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "is_preview", "0");
        NewEventTrackerUtils.appendTrans(pageMap, "ad", searchResultEntity.ad);
        NewEventTrackerUtils.appendTrans(pageMap, "p_search", searchResultEntity.p_search);
        NewEventTrackerUtils.appendTrans(pageMap, "p_rec", searchResultEntity.p_rec);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "price_type", searchResultEntity.getPriceType() + com.pushsdk.a.d);
        if (searchResultEntity.getPriceType() == 2 && !TextUtils.isEmpty(searchResultEntity.getPriceInfo())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "price", searchResultEntity.getPriceInfo());
        } else if (searchResultEntity.getPriceType() == 1 && !TextUtils.isEmpty(searchResultEntity.getPriceInfo())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "price", "coming_soon");
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "price", searchResultEntity.price + com.pushsdk.a.d);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "price_src", searchResultEntity.getPriceSrc() + com.pushsdk.a.d);
        RecyclerView.ViewHolder childViewHolder = this.bn.getChildViewHolder(view);
        String b2 = x.b(childViewHolder);
        String a2 = x.a(childViewHolder);
        if (!TextUtils.isEmpty(b2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "tag_track_info", b2);
        }
        if (!TextUtils.isEmpty(a2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "title_impr", a2);
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(x.c(childViewHolder)).h(d.f20111a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(pageMap) { // from class: com.xunmeng.pinduoduo.search.e
            private final Map b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj2) {
                c.aB(this.b, (Set) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = pageMap;
            }
        });
        com.xunmeng.android_ui.util.l.a(searchResultEntity, pageMap);
        com.xunmeng.pinduoduo.search.s.y.d(pageMap, searchResultEntity);
        if (searchResultEntity.isRec()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "rec_list");
            EventTrackSafetyUtils.trackEvent(this.l, EventStat.Event.HOT_GOODS_CLICK, pageMap);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "goods_list");
            GoodsSpecialText goodsSpecialText = searchResultEntity.getGoodsSpecialText();
            if (goodsSpecialText != null && !TextUtils.isEmpty(goodsSpecialText.getContentText())) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (mallNameTag = searchResultEntity.getMallNameTag()) != null && !TextUtils.isEmpty(mallNameTag.f20123a)) {
                z2 = true;
            }
            if (!z2) {
                obj = "0";
            } else {
                obj = "1";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "mall_name_tag", obj);
            String prefixText = searchResultEntity.getPrefixText();
            if (!TextUtils.isEmpty(prefixText)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "price_desc", prefixText);
            }
            if (u.z()) {
                if (SearchTagCoupon.f(searchResultEntity.getCouponInfo())) {
                    str3 = "1";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "business_list_cupon", str3);
            }
            if (com.xunmeng.pinduoduo.util.c.b(searchResultEntity)) {
                EventTrackSafetyUtils.trackEvent(this.l, EventStat.Event.SEARCH_GOODS_CLICK_AD, pageMap);
            } else {
                EventTrackSafetyUtils.trackEvent(this.l, EventStat.Event.SEARCH_GOODS_CLICK, pageMap);
            }
        }
        return pageMap;
    }

    private void bI(int i, RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), viewHolder}, this, k, false, 11206).f1422a) {
            return;
        }
        if (i != 100) {
            if (i != 118) {
                if (i == 133 && (viewHolder instanceof com.xunmeng.pinduoduo.search.n.e)) {
                    com.xunmeng.pinduoduo.search.n.e eVar = (com.xunmeng.pinduoduo.search.n.e) viewHolder;
                    eVar.d(this.aZ);
                    eVar.b(this.bc);
                }
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.search.n.f) {
                com.xunmeng.pinduoduo.search.n.f fVar = (com.xunmeng.pinduoduo.search.n.f) viewHolder;
                fVar.f(this.aZ);
                fVar.bindData(this.bc);
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.search.n.d) {
            ((com.xunmeng.pinduoduo.search.n.d) viewHolder).b(this.aM.isEmpty(), this.bc.x(), this.bc.D(), this.bc.E());
        }
    }

    private void bJ(RecyclerView.ViewHolder viewHolder, int i) {
        SearchResultEntity searchResultEntity;
        boolean ch;
        boolean z = false;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11207).f1422a) {
            return;
        }
        boolean z3 = viewHolder instanceof s;
        if (z3 || (viewHolder instanceof com.xunmeng.android_ui.c)) {
            int dataPosition = getDataPosition(i);
            com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
            if (A != null) {
                searchResultEntity = A.e();
            } else {
                searchResultEntity = null;
            }
            if (z3) {
                this.bD.g((s) viewHolder, searchResultEntity, dataPosition);
            }
            if (this.aE.a()) {
                if (searchResultEntity != null && this.bc.ac() == 2) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(searchResultEntity.getTagList()) != 0) {
                        z = true;
                    }
                    z2 = z;
                }
                if (this.bc.ac() != 2) {
                    if (w(i)) {
                        ch = ch(searchResultEntity, A(i + 1));
                    } else {
                        ch = ch(searchResultEntity, A(i - 1));
                    }
                    z2 = ch;
                }
                com.xunmeng.pinduoduo.search.g.a.c(viewHolder, searchResultEntity, this.bc, i, this.bg, z2);
                return;
            }
            com.xunmeng.pinduoduo.search.g.a.d(viewHolder, dataPosition, this.aM, searchResultEntity, this, this.bc, i, w(i), this.bg);
        }
    }

    private void bK(RecyclerView.ViewHolder viewHolder, int i) {
        SearchResultEntity searchResultEntity;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11209).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.f)) {
            int dataPosition = getDataPosition(i);
            com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
            if (A != null) {
                searchResultEntity = A.e();
            } else {
                searchResultEntity = null;
            }
            com.xunmeng.pinduoduo.search.g.c.c((com.xunmeng.pinduoduo.search.holder.f) viewHolder, dataPosition, this.aM, searchResultEntity, this, this.bc, this.bg, i);
        }
    }

    private void bL(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11211).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.b.a)) {
            ((com.xunmeng.pinduoduo.search.b.a) viewHolder).b(this.bf);
        }
    }

    private void bM(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11213).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.header.c)) {
            ((com.xunmeng.pinduoduo.search.holder.header.c) viewHolder).b(this.bc.v(), cp());
        }
    }

    private void bN(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11214).f1422a && (viewHolder instanceof SimpleHolder)) {
            ((SimpleHolder) viewHolder).bindData(this.bc.t());
        }
    }

    private void bO(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11216).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.header.l)) {
            com.xunmeng.pinduoduo.search.holder.header.l lVar = (com.xunmeng.pinduoduo.search.holder.header.l) viewHolder;
            lVar.j(this.bk, this.bc.p(), this.bc.E());
            lVar.g(this.aV);
        }
    }

    private void bP(RecyclerView.ViewHolder viewHolder, int i) {
        r rVar;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11217).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.sort.k)) {
            com.xunmeng.pinduoduo.search.sort.k kVar = (com.xunmeng.pinduoduo.search.sort.k) viewHolder;
            kVar.c(this.aR);
            kVar.e(this.aF, this.bn);
            kVar.j(i);
            boolean y = this.bc.y();
            SelectAddressFragment.a aVar = this.bz;
            SearchRequestController searchRequestController = this.bd;
            if (searchRequestController != null) {
                rVar = searchRequestController.v();
            } else {
                rVar = null;
            }
            kVar.d(y, aVar, rVar);
        }
    }

    private void bQ(RecyclerView.ViewHolder viewHolder, int i) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11218).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.app_search_common.c.a)) {
            com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
            MidHintEntity midHintEntity = null;
            if (A != null && (A.d() instanceof MidHintEntity)) {
                midHintEntity = (MidHintEntity) A.d();
            }
            if (viewHolder instanceof a.b) {
                ((a.b) viewHolder).J(midHintEntity, at());
            } else {
                ((com.xunmeng.pinduoduo.app_search_common.c.a) viewHolder).k(midHintEntity);
            }
        }
    }

    private void bR(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11219).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.header.f)) {
            com.xunmeng.pinduoduo.search.holder.header.f fVar = (com.xunmeng.pinduoduo.search.holder.header.f) viewHolder;
            SearchDirectMallEntity r = this.bc.r();
            fVar.f(true ^ this.bf.e());
            fVar.e(this.bk, r, this.bc.E());
            fVar.g(this.aV);
        }
    }

    private void bS(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11220).f1422a && (viewHolder instanceof ac)) {
            ac acVar = (ac) viewHolder;
            acVar.d(this.bk, this.bc.r());
            acVar.f(this.aV);
        }
    }

    private void bT(RecyclerView.ViewHolder viewHolder, int i) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11222).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.x)) {
            ((com.xunmeng.pinduoduo.search.holder.x) viewHolder).a(A(i));
        }
    }

    private void bU(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11223).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.app_search_common.filter.a.a)) {
            com.xunmeng.pinduoduo.app_search_common.filter.a.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.a.a) viewHolder;
            aVar.bindData(this.be);
            aVar.f = this.aX;
            if (aVar instanceof com.xunmeng.pinduoduo.search.n.i) {
                ((com.xunmeng.pinduoduo.search.n.i) aVar).m(x(), com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM));
            }
        }
    }

    private void bV(RecyclerView.ViewHolder viewHolder) {
        SearchRechargeCallsHolder searchRechargeCallsHolder;
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11225).f1422a && (viewHolder instanceof SearchRechargeCallsHolder) && (searchRechargeCallsHolder = this.bl) != null) {
            searchRechargeCallsHolder.bindData();
        }
    }

    private void bW(RecyclerView.ViewHolder viewHolder) {
        int I;
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11226).f1422a && (viewHolder instanceof ab)) {
            ab abVar = (ab) viewHolder;
            if (this.bc.aH()) {
                I = s.G(this.l);
            } else {
                I = s.I(this.l);
            }
            abVar.b(I);
        }
    }

    private void bX(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11228).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.header.n)) {
            com.xunmeng.pinduoduo.search.holder.header.n nVar = (com.xunmeng.pinduoduo.search.holder.header.n) viewHolder;
            nVar.j(this.bk, this.bc.p(), this.bc.E(), this.aD);
            nVar.g(this.aV);
        }
    }

    private void bY(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11230).f1422a && (viewHolder instanceof b.a)) {
            ((b.a) viewHolder).bindData(this.bc.am());
        }
    }

    private void bZ(RecyclerView.ViewHolder viewHolder, int i) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11232).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.a)) {
            com.xunmeng.pinduoduo.search.holder.a aVar = (com.xunmeng.pinduoduo.search.holder.a) viewHolder;
            MidHintEntity midHintEntity = (MidHintEntity) com.xunmeng.pinduoduo.search.entity.b.a.j(A(i), MidHintEntity.class);
            aVar.g(this.aT);
            if (aVar instanceof a.C0828a) {
                ((a.C0828a) aVar).i(this.bc.ag(), at(), midHintEntity);
            } else {
                aVar.bindData(midHintEntity);
            }
        }
    }

    private void ca(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11233).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.header.k)) {
            ((com.xunmeng.pinduoduo.search.holder.header.k) viewHolder).b(this.bc, this.bG);
            this.bG = false;
        }
    }

    private void cb(RecyclerView.ViewHolder viewHolder, float f) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Float(f)}, this, k, false, 11234).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.p)) {
            ((com.xunmeng.pinduoduo.search.holder.p) viewHolder).b(ScreenUtil.dip2px(f));
        }
    }

    private int[] cc(DynamicViewEntity dynamicViewEntity, int i, int i2, boolean z) {
        String templateSn;
        int i3;
        int displayWidth;
        int at;
        int dip2px;
        int i4;
        int i5;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dynamicViewEntity, new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11237);
        if (c.f1422a) {
            return (int[]) c.b;
        }
        if (dynamicViewEntity instanceof SearchDynamicViewEntity) {
            templateSn = ((SearchDynamicViewEntity) dynamicViewEntity).getPackageName();
        } else {
            templateSn = dynamicViewEntity.getTemplateSn();
        }
        if (this.bc.aH() && !z) {
            i3 = com.xunmeng.pinduoduo.search.left_brand_bar.c.e();
        } else {
            i3 = 0;
        }
        if (this.bc.ae()) {
            i5 = ScreenUtil.getDisplayWidth(this.l) - i3;
            com.xunmeng.pinduoduo.app_dynamic_view.e.a aVar = new com.xunmeng.pinduoduo.app_dynamic_view.e.a(i5, 0);
            ILegoModuleService.Biz biz = ILegoModuleService.Biz.SEARCH;
            if (templateSn == null) {
                templateSn = com.pushsdk.a.d;
            }
            i4 = com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(dynamicViewEntity, aVar, biz, templateSn).b();
        } else {
            if (i == 2) {
                displayWidth = ScreenUtil.getDisplayWidth(this.l) - i3;
            } else {
                displayWidth = ((ScreenUtil.getDisplayWidth() - i3) - ScreenUtil.dip2px(3.0f)) / 2;
            }
            com.xunmeng.pinduoduo.app_dynamic_view.e.a aVar2 = new com.xunmeng.pinduoduo.app_dynamic_view.e.a(displayWidth, 0);
            ILegoModuleService.Biz biz2 = ILegoModuleService.Biz.SEARCH;
            if (templateSn == null) {
                templateSn = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.app_dynamic_view.e.a g = com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(dynamicViewEntity, aVar2, biz2, templateSn);
            if (g.b() > 0 && (!this.bc.af() || i != 1)) {
                at = g.b();
            } else {
                at = at();
            }
            if (getDataPosition(i2) < 2 && N()) {
                dip2px = 0;
            } else {
                dip2px = ScreenUtil.dip2px(3.0f);
            }
            i4 = at + dip2px;
            i5 = displayWidth;
        }
        return new int[]{i5, i4};
    }

    private void cd(RecyclerView.ViewHolder viewHolder, int i, int i2) {
        com.xunmeng.pinduoduo.search.entity.b.a A;
        DynamicViewEntity dynamicViewEntity;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), new Integer(i2)}, this, k, false, 11239).f1422a || i2 < 40000 || !(viewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) || (A = A(i)) == null || (dynamicViewEntity = (DynamicViewEntity) com.xunmeng.pinduoduo.search.entity.b.a.j(A, DynamicViewEntity.class)) == null) {
            return;
        }
        int[] cc2 = cc(dynamicViewEntity, A.f(), i, false);
        int i3 = A.i();
        if (i3 == 14 || i3 == 8) {
            try {
                dynamicViewEntity.getClientExtraData().put("item_pos", getDataPosition(i));
            } catch (JSONException unused) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074JK", "0");
            }
        }
        ce((com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder, i, dynamicViewEntity, cc2, false);
    }

    private void ce(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, int i, DynamicViewEntity dynamicViewEntity, int[] iArr, boolean z) {
        if (com.android.efix.d.c(new Object[]{bVar, new Integer(i), dynamicViewEntity, iArr, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11243).f1422a) {
            return;
        }
        String cp = cp();
        bVar.u(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1));
        bVar.x(getDataPosition(i));
        if (cp != null) {
            bVar.H("list_id", cp);
        }
        bVar.itemView.setTag(R.id.pdd_res_0x7f090294, Integer.valueOf(i));
        bVar.itemView.setTag(R.id.pdd_res_0x7f090293, Boolean.valueOf(z));
        bVar.bindData(dynamicViewEntity);
    }

    private void cf(RecyclerView.ViewHolder viewHolder, int i) {
        SearchDynamicViewEntity u;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11244).f1422a || !(viewHolder instanceof com.xunmeng.pinduoduo.search.holder.header.p) || (u = this.bc.u(i)) == null) {
            return;
        }
        int[] cc2 = cc(u, 2, i, true);
        try {
            u.getClientExtraData().put("item_pos", i);
        } catch (JSONException unused) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074JK", "0");
        }
        if (i == 0 && this.bw) {
            com.xunmeng.pinduoduo.search.holder.header.p pVar = (com.xunmeng.pinduoduo.search.holder.header.p) viewHolder;
            pVar.g(this.bv);
            pVar.h(this.bF);
        }
        if (i == 0 && u.isLegoFunExprException() && u.E()) {
            cg(viewHolder, true);
            return;
        }
        cg(viewHolder, false);
        ce(((com.xunmeng.pinduoduo.search.holder.header.p) viewHolder).j(), i, u, cc2, true);
        this.bg.c(true);
    }

    private void cg(RecyclerView.ViewHolder viewHolder, boolean z) {
        View view;
        ViewGroup.LayoutParams layoutParams;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11246).f1422a || (layoutParams = (view = viewHolder.itemView).getLayoutParams()) == null) {
            return;
        }
        if (z) {
            layoutParams.height = 0;
        } else {
            layoutParams.height = -2;
        }
        view.setLayoutParams(layoutParams);
    }

    private boolean ch(SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.entity.b.a aVar) {
        SearchResultEntity searchResultEntity2;
        List<Goods.TagEntity> list;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity, aVar}, this, k, false, 11248);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<Goods.TagEntity> list2 = null;
        if (aVar != null) {
            searchResultEntity2 = aVar.e();
        } else {
            searchResultEntity2 = null;
        }
        if (searchResultEntity2 != null) {
            list = searchResultEntity2.getTagList();
        } else {
            list = null;
        }
        if (searchResultEntity != null) {
            list2 = searchResultEntity.getTagList();
        }
        if (list != null && list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 0) {
            return false;
        }
        if (list == null && list2 == null) {
            return false;
        }
        return true;
    }

    private com.xunmeng.pinduoduo.app_dynamic_view.f.b ci(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, k, false, 11257);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.app_dynamic_view.f.b) c.b;
        }
        com.xunmeng.pinduoduo.app_dynamic_view.f.b Z = com.xunmeng.pinduoduo.app_dynamic_view.f.b.Z(this.bi, viewGroup);
        if (this.bs == null) {
            this.bs = new com.xunmeng.pinduoduo.search.lego.b();
        }
        this.bs.a(Z);
        this.bs.b(Z, new b.a(this) { // from class: com.xunmeng.pinduoduo.search.f
            private final c b;

            @Override // com.xunmeng.pinduoduo.search.lego.b.a
            public void a(List list) {
                this.b.aC(list);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bs.d(Z);
        this.bs.c(Z);
        this.bs.f(Z);
        cj(Z);
        return Z;
    }

    private void cj(final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        com.xunmeng.pinduoduo.search.lego.b bVar2;
        if (com.android.efix.d.c(new Object[]{bVar}, this, k, false, 11258).f1422a || (bVar2 = this.bs) == null) {
            return;
        }
        bVar2.e(bVar, new b.a(this, bVar) { // from class: com.xunmeng.pinduoduo.search.g
            private final c b;
            private final com.xunmeng.pinduoduo.app_dynamic_view.f.b c;

            @Override // com.xunmeng.pinduoduo.search.lego.b.a
            public void a(List list) {
                this.b.aA(this.c, list);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ck */
    public void aC(List<Object> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, k, false, 11259).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            if (y instanceof JSONObject) {
                String optString = ((JSONObject) y).optString("sp_card_id");
                if (!TextUtils.isEmpty(optString)) {
                    this.aE.M(optString);
                }
            }
        }
    }

    private void cl(View view, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11263).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(z);
            return;
        }
        StaggeredGridLayoutManager.b bVar = new StaggeredGridLayoutManager.b(layoutParams);
        bVar.c(z);
        view.setLayoutParams(bVar);
    }

    private boolean cm(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, k, false, 11264);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i2 < 0 || i2 >= getItemCount()) {
            return true;
        }
        if (i >= 40000) {
            com.xunmeng.pinduoduo.search.entity.b.a A = A(i2);
            if (A != null && A.f() == 2) {
                return true;
            }
            return this.bc.ae();
        } else if (i >= 30000) {
            return true;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        if (i != 118 && i != 127 && i != 133 && i != 140 && i != 149 && i != 153 && i != 162 && i != 179 && i != 170 && i != 171 && i != 181) {
                            if (i != 182) {
                                if (i != 9997 && i != 9998) {
                                    switch (i) {
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                                        case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                                        case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                                        case 107:
                                            break;
                                        default:
                                            switch (i) {
                                                case 112:
                                                case 113:
                                                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                                                case 116:
                                                    break;
                                                case 115:
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 122:
                                                        case 124:
                                                            break;
                                                        case 123:
                                                            break;
                                                        default:
                                                            if (!NewAppConfig.debuggable()) {
                                                                return true;
                                                            }
                                                            throw new RuntimeException(com.xunmeng.pinduoduo.aop_defensor.h.h("Must set full span config for every adapter view type , current view type = %d", Integer.valueOf(i)));
                                                    }
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }
    }

    private void cn() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, k, false, 11288).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(0);
        this.bw = false;
        this.bv = 0;
        if (itemViewType >= 30000 && itemViewType < 40000) {
            SearchDynamicViewEntity u = this.bc.u(0);
            if (u == null) {
                return;
            }
            try {
                if (u.getData() != null) {
                    JsonObject asJsonObject = u.getData().getAsJsonObject();
                    asJsonObject.addProperty("top_view_height", Integer.valueOf(this.bC));
                    asJsonObject.addProperty("index_in_header_list", (Number) 0);
                    u.setData(asJsonObject);
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject c = com.xunmeng.pinduoduo.search.lego.a.c(u);
                if (c != null && c.length() > 0) {
                    this.bw = c.optBoolean("support_immersion");
                    z = c.optBoolean("immersion_use_dark_style");
                    this.bv = c.optInt("immersion_show_height");
                }
            } catch (Exception unused2) {
                if (u.E()) {
                    u.setLegoFunExprException(true);
                }
            }
        }
        InterfaceC0821c interfaceC0821c = this.bE;
        if (interfaceC0821c != null) {
            interfaceC0821c.a(this.bw, z);
        }
    }

    private void co() {
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11290).f1422a && this.aG > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.aG;
            this.aG = 0L;
            if (currentTimeMillis > 0) {
                EventTrackSafetyUtils.with(this.l).pageElSn(255075).append("spin_time", (Object) Long.valueOf(currentTimeMillis)).impr().track();
            }
        }
    }

    private String cp() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11297);
        if (c.f1422a) {
            return (String) c.b;
        }
        ListIdProvider listIdProvider = this.bb;
        if (listIdProvider != null) {
            return listIdProvider.getListId();
        }
        return null;
    }

    private void cq(Map<String, Integer> map, String str, JsonElement jsonElement) {
        Integer cr;
        if (!com.android.efix.d.c(new Object[]{map, str, jsonElement}, this, k, false, 11301).f1422a && str != null && (cr = cr(jsonElement)) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, cr);
        }
    }

    private Integer cr(JsonElement jsonElement) {
        JsonElement jsonElement2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement}, this, k, false, 11302);
        if (c.f1422a) {
            return (Integer) c.b;
        }
        if (jsonElement != null && jsonElement.isJsonObject() && (jsonElement2 = jsonElement.getAsJsonObject().get("exlowP")) != null && jsonElement2.isJsonPrimitive()) {
            com.google.gson.l asJsonPrimitive = jsonElement2.getAsJsonPrimitive();
            if (asJsonPrimitive.d() || asJsonPrimitive.e()) {
                return Integer.valueOf(asJsonPrimitive.getAsInt());
            }
        }
        return null;
    }

    private void cs(HashSet<String> hashSet, Map<String, Integer> map) {
        if (com.android.efix.d.c(new Object[]{hashSet, map}, this, k, false, 11304).f1422a) {
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM); i++) {
            com.xunmeng.pinduoduo.search.entity.b.a aVar = (com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aM, i);
            if (aVar != null) {
                if (aVar.i() == 14) {
                    ct(aVar, hashSet, map);
                } else {
                    SearchResultEntity e = aVar.e();
                    if (e != null && !e.hasValidSkuFilterInfo()) {
                        hashSet.add(e.getGoods_id());
                        cq(map, e.getGoods_id(), e.p_search);
                    }
                }
            }
        }
    }

    private void ct(com.xunmeng.pinduoduo.search.entity.b.a aVar, HashSet<String> hashSet, Map<String, Integer> map) {
        if (com.android.efix.d.c(new Object[]{aVar, hashSet, map}, this, k, false, 11306).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074KC", "0");
        cu((DynamicViewEntity) com.xunmeng.pinduoduo.search.entity.b.a.j(aVar, DynamicViewEntity.class), hashSet, map);
    }

    private void cu(DynamicViewEntity dynamicViewEntity, HashSet<String> hashSet, Map<String, Integer> map) {
        if (com.android.efix.d.c(new Object[]{dynamicViewEntity, hashSet, map}, this, k, false, 11309).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074KD", "0");
        if (dynamicViewEntity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KS", "0");
            return;
        }
        DynamicTemplateEntity dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity();
        if (dynamicTemplateEntity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KT", "0");
        } else if (com.xunmeng.pinduoduo.search.lego.a.a(dynamicTemplateEntity)) {
            JSONArray d = com.xunmeng.pinduoduo.search.lego.a.d(dynamicViewEntity);
            Logger.logI("Search.SearchResultAdapter", "goodsIdList: " + d, "0");
            if (d != null && d.length() > 0) {
                for (int i = 0; i < d.length(); i++) {
                    try {
                        Object obj = d.get(i);
                        if (obj instanceof Number) {
                            hashSet.add(String.valueOf(obj));
                        } else if (obj instanceof String) {
                            hashSet.add((String) obj);
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
            JSONArray e = com.xunmeng.pinduoduo.search.lego.a.e(dynamicViewEntity);
            Logger.logI("Search.SearchResultAdapter", "getCouponPriceGoodsExtensionList: " + e, "0");
            if (e != null && e.length() > 0) {
                for (int i2 = 0; i2 < e.length(); i2++) {
                    try {
                        Object obj2 = e.get(i2);
                        if (obj2 instanceof JSONObject) {
                            String optString = ((JSONObject) obj2).optString("goods_id");
                            if (!optString.isEmpty()) {
                                int optInt = ((JSONObject) obj2).optInt("floor_price_guide_code");
                                Logger.logI("Search.SearchResultAdapter", "getCouponPriceGoodsExtensionList: goodsId" + optString + ", code: " + optInt, "0");
                                com.xunmeng.pinduoduo.aop_defensor.l.I(map, optString, Integer.valueOf(optInt));
                            }
                        }
                    } catch (JSONException unused2) {
                    }
                }
            }
        }
    }

    private void cv(HashSet<String> hashSet, Map<String, Integer> map) {
        com.xunmeng.pinduoduo.search.entity.header.e w;
        if (com.android.efix.d.c(new Object[]{hashSet, map}, this, k, false, 11312).f1422a) {
            return;
        }
        int aq = this.bc.aq();
        for (int i = 0; i < aq; i++) {
            int av = this.bc.av(i);
            if (av >= 30000) {
                SearchDynamicViewEntity u = this.bc.u(i);
                if (u != null) {
                    cu(u, hashSet, map);
                }
            } else if (av != 102 && av != 116) {
                if (av == 162 && (w = this.bc.w()) != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(w.a());
                    while (V.hasNext()) {
                        com.xunmeng.pinduoduo.search.entity.k kVar = (com.xunmeng.pinduoduo.search.entity.k) V.next();
                        if (kVar.getPriceType() == 2) {
                            hashSet.add(kVar.getGoodsId());
                            cq(map, kVar.getGoodsId(), kVar.p_search);
                        }
                    }
                }
            } else {
                List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bc.p()).h(h.f20269a).j(null);
                if (list != null && !list.isEmpty()) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V2.hasNext()) {
                        Goods goods = (Goods) V2.next();
                        if (goods != null) {
                            hashSet.add(goods.getGoodsId());
                            cq(map, goods.getGoodsId(), goods.p_search);
                        }
                    }
                }
            }
        }
    }

    private void cw(Map<String, PriceInfo> map) {
        com.xunmeng.pinduoduo.search.entity.header.e w;
        PriceInfo priceInfo;
        PriceInfo priceInfo2;
        com.xunmeng.pinduoduo.search.entity.header.e w2;
        PriceInfo priceInfo3;
        PriceInfo priceInfo4;
        if (!com.android.efix.d.c(new Object[]{map}, this, k, false, 11318).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            for (int i = 0; i < getItemCount(); i++) {
                com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
                if (A != null) {
                    if (A.i() == 14) {
                        cx(A, i, map);
                    }
                    SearchResultEntity e = A.e();
                    if (e != null && map.containsKey(e.goods_id) && (priceInfo4 = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, e.goods_id)) != null) {
                        e.setPriceType(priceInfo4.getPriceType());
                        e.setPriceInfo(priceInfo4.getPriceInfo());
                        e.setPriceSrc(1);
                        if (u.z()) {
                            List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(e).h(i.f20326a).h(j.f20333a).j(null);
                            HashSet hashSet = new HashSet();
                            if (priceInfo4.getCouponItems() != null) {
                                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(priceInfo4.getCouponItems());
                                while (V.hasNext()) {
                                    Long l = (Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.c) V.next()).h(k.f20342a).h(l.f20343a).j(null);
                                    if (l != null) {
                                        hashSet.add(String.valueOf(l));
                                    }
                                }
                            }
                            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                                while (true) {
                                    if (V2.hasNext()) {
                                        if (!hashSet.contains((String) V2.next())) {
                                            e.setCouponInfo(null);
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            e.setOnImageBottomViewType(com.xunmeng.pinduoduo.search.entity.i.f20129a);
                        }
                        notifyItemChanged(i);
                    }
                }
                if (i < this.bc.aq()) {
                    int av = this.bc.av(i);
                    if (av >= 30000) {
                        cy(this.bc.u(i), i, map);
                    }
                    if (av != 102 && av != 116) {
                        if (av == 162 && (w2 = this.bc.w()) != null) {
                            Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(w2.a());
                            boolean z = false;
                            while (V3.hasNext()) {
                                Goods goods = (Goods) V3.next();
                                if (goods != null && map.containsKey(goods.getGoodsId()) && (priceInfo3 = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goods.getGoodsId())) != null) {
                                    goods.setPriceType(priceInfo3.getPriceType());
                                    goods.setPriceInfo(priceInfo3.getPriceInfo());
                                    z = true;
                                }
                            }
                            if (z) {
                                this.bG = true;
                                notifyItemChanged(i);
                            }
                        }
                    } else {
                        SearchStarMallAds.MallEntity p = this.bc.p();
                        List list2 = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(p).h(m.f20352a).j(null);
                        if (list2 != null && !list2.isEmpty()) {
                            Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                            boolean z2 = false;
                            while (V4.hasNext()) {
                                Goods goods2 = (Goods) V4.next();
                                if (goods2 != null && map.containsKey(goods2.getGoodsId()) && (priceInfo2 = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goods2.getGoodsId())) != null) {
                                    goods2.setPriceType(priceInfo2.getPriceType());
                                    goods2.setPriceInfo(priceInfo2.getPriceInfo());
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                p.setNeedForceRefresh(true);
                                notifyItemChanged(i);
                            }
                        }
                    }
                } else if (i == this.bc.at() && this.bc.at() != 0 && (w = this.bc.w()) != null) {
                    Iterator V5 = com.xunmeng.pinduoduo.aop_defensor.l.V(w.a());
                    while (V5.hasNext()) {
                        Goods goods3 = (Goods) V5.next();
                        if (map.containsKey(goods3.getGoodsId()) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goods3.getGoodsId())) != null) {
                            goods3.setPriceType(priceInfo.getPriceType());
                            goods3.setPriceInfo(priceInfo.getPriceInfo());
                        }
                    }
                    this.bG = true;
                    notifyItemChanged(i);
                }
            }
        }
    }

    private void cx(com.xunmeng.pinduoduo.search.entity.b.a aVar, int i, Map<String, PriceInfo> map) {
        if (com.android.efix.d.c(new Object[]{aVar, new Integer(i), map}, this, k, false, 11322).f1422a) {
            return;
        }
        Logger.logI("Search.SearchResultAdapter", "notifyLegoCardCouponPrice 1: " + i, "0");
        DynamicViewEntity dynamicViewEntity = (DynamicViewEntity) com.xunmeng.pinduoduo.search.entity.b.a.j(aVar, DynamicViewEntity.class);
        if (dynamicViewEntity == null) {
            return;
        }
        cy(dynamicViewEntity, i, map);
    }

    private void cy(DynamicViewEntity dynamicViewEntity, int i, Map<String, PriceInfo> map) {
        DynamicTemplateEntity dynamicTemplateEntity;
        JSONArray d;
        if (com.android.efix.d.c(new Object[]{dynamicViewEntity, new Integer(i), map}, this, k, false, 11323).f1422a) {
            return;
        }
        Logger.logI("Search.SearchResultAdapter", "notifyLegoCardCouponPrice 2: " + i, "0");
        if (dynamicViewEntity != null && (dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity()) != null && com.xunmeng.pinduoduo.search.lego.a.a(dynamicTemplateEntity) && (d = com.xunmeng.pinduoduo.search.lego.a.d(dynamicViewEntity)) != null && d.length() != 0) {
            HashMap hashMap = new HashMap();
            for (int i2 = 0; i2 < d.length(); i2++) {
                try {
                    Object obj = d.get(i2);
                    String str = null;
                    if (obj instanceof Number) {
                        str = String.valueOf(obj);
                    } else if (obj instanceof String) {
                        str = (String) obj;
                    }
                    if (str != null && !str.isEmpty() && map.containsKey(str)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
                    }
                } catch (JSONException unused) {
                }
            }
            JsonElement f = com.xunmeng.pinduoduo.search.lego.a.f(dynamicViewEntity, (JsonElement) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(hashMap), JsonElement.class));
            if (f != null) {
                dynamicViewEntity.setData(f);
                notifyItemChanged(i);
            }
        }
    }

    public com.xunmeng.pinduoduo.search.entity.b.a A(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11274);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.search.entity.b.a) c.b;
        }
        if (!Q(i)) {
            return null;
        }
        return (com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aM, getDataPosition(i));
    }

    public void B(int i, com.xunmeng.pinduoduo.search.entity.b.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, k, false, 11275).f1422a || !Q(i)) {
            return;
        }
        if (this.bc.af() && w(i)) {
            int dataPosition = getDataPosition(i + 1);
            if (dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM) && ((com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aM, dataPosition)).b() == 4) {
                this.aM.remove(dataPosition);
            }
            this.aM.remove(dataPosition - 1);
        } else {
            this.aM.remove(getDataPosition(i));
        }
        this.bc.aF(aVar);
        this.bc.o(this.aM);
        notifyItemRangeChanged(i, getItemCount() - i);
    }

    public boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11278);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.aM.isEmpty();
    }

    public boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11279);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !this.aM.isEmpty();
    }

    public int E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11280);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM);
    }

    public void G() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11286).f1422a) {
            return;
        }
        try {
            cn();
            aj();
            notifyDataSetChanged();
            ak();
        } catch (Exception unused) {
            PLog.logE("SearchResultAdapter", "query=" + this.bc.E() + ";size=" + com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM) + ";isComputingLayout=" + this.bn.isComputingLayout(), "0");
        }
    }

    public void H() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11289).f1422a) {
            return;
        }
        notifyItemChanged(getItemCount() - 1);
        aj();
        ak();
    }

    public void I(int i, com.xunmeng.pinduoduo.search.entity.b.a aVar) {
        com.xunmeng.pinduoduo.search.k.h hVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, k, false, 11291).f1422a && (hVar = this.ba) != null && hVar.a(i)) {
            this.ba.b(this.bc.P(aVar));
        }
    }

    public void J(int i) {
        com.xunmeng.pinduoduo.search.k.h hVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11292).f1422a && (hVar = this.ba) != null) {
            hVar.c(i);
        }
    }

    public boolean N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11293);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.search.sort.k kVar = this.aO;
        return kVar != null && kVar.f();
    }

    public int O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11294);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.bc.ar();
    }

    public boolean P(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11295);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i >= 0 && i < getItemCount();
    }

    public boolean Q(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11296);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int dataPosition = getDataPosition(i);
        return dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM);
    }

    @Override // com.xunmeng.pinduoduo.search.k.a
    public int Z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11299);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.bc.aq() + 1;
    }

    @Override // com.xunmeng.android_ui.b.a
    public void a(int i, String str, Goods goods) {
        com.xunmeng.pinduoduo.search.entity.b.a A;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), str, goods}, this, k, false, 11339).f1422a && (A = A(i)) != null && goods.equals(A.e())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ln", "0");
            B(i, A);
            ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.l), str);
        }
    }

    public void ac() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11300).f1422a) {
            return;
        }
        ad(false, true);
    }

    public void ad(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, k, false, 22794).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kj", "0");
        PDDFragment pDDFragment = this.aF.get();
        if (pDDFragment != null && pDDFragment.isAdded()) {
            if (pDDFragment instanceof be) {
                be beVar = (be) pDDFragment;
                if (!z && !beVar.R()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kk", "0");
                    return;
                } else if (z2 && beVar.S()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kl", "0");
                    beVar.P();
                    return;
                }
            }
            HashSet<String> hashSet = new HashSet<>();
            HashMap hashMap = new HashMap();
            cs(hashSet, hashMap);
            cv(hashSet, hashMap);
            if (hashSet.size() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("merchant_tag", 41017);
                jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
                jSONObject.put("price_str_support_type", new JSONArray().put(1));
                Set<Map.Entry<String, Integer>> entrySet = hashMap.entrySet();
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<String, Integer> entry : entrySet) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("goods_id", entry.getKey());
                    jSONObject2.put("floor_price_guide_code", entry.getValue());
                    jSONArray.put(jSONObject2);
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("goods_extension_list", jSONArray);
                }
                com.xunmeng.pinduoduo.app_search_common.price_info.b bVar = this.bA;
                if (bVar != null) {
                    bVar.d(pDDFragment.getTag(), jSONObject);
                }
            } catch (Exception e) {
                Logger.logI("Search.SearchResultAdapter", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    public void ae() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11332).f1422a) {
            return;
        }
        this.bA = new com.xunmeng.pinduoduo.app_search_common.price_info.b(this);
    }

    public void af() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11334).f1422a) {
            return;
        }
        ag();
    }

    public void ag() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11336).f1422a && (bottomRecPriceInfoTitan = this.bo) != null) {
            bottomRecPriceInfoTitan.e();
        }
    }

    public void ah() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11338).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.sort.k kVar = this.aO;
        if (kVar != null) {
            notifyItemChanged(kVar.getAdapterPosition());
        }
        aj();
    }

    public void ai() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11347).f1422a) {
            return;
        }
        this.bp.k();
        this.by.h();
        this.bD.f();
        com.xunmeng.pinduoduo.search.sort.k kVar = this.aO;
        if (kVar != null) {
            kVar.h();
        }
    }

    public void aj() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11348).f1422a) {
            return;
        }
        this.bp.i();
    }

    public void ak() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11349).f1422a) {
            return;
        }
        this.by.f();
    }

    public boolean al() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11350);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.by.k();
    }

    public void am(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11351).f1422a) {
            return;
        }
        this.by.i(z, true);
        int childCount = this.bn.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.bn.getChildAt(i);
            if (childAt != null) {
                RecyclerView.ViewHolder childViewHolder = this.bn.getChildViewHolder(childAt);
                if (childViewHolder instanceof com.xunmeng.pinduoduo.search.holder.e) {
                    ((com.xunmeng.pinduoduo.search.holder.e) childViewHolder).a();
                }
            }
        }
        this.bD.d(z);
    }

    public void an() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11352).f1422a) {
            return;
        }
        int childCount = this.bn.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.bn.getChildAt(i);
            if (childAt != null) {
                RecyclerView.ViewHolder childViewHolder = this.bn.getChildViewHolder(childAt);
                if (childViewHolder instanceof com.xunmeng.pinduoduo.search.holder.e) {
                    ((com.xunmeng.pinduoduo.search.holder.e) childViewHolder).b();
                }
            }
        }
    }

    public void ap(int i, int i2) {
        com.xunmeng.pinduoduo.search.sort.k kVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, k, false, 11353).f1422a && (kVar = this.aO) != null) {
            kVar.g(i, i2);
        }
    }

    public void aq() {
        com.xunmeng.pinduoduo.search.sort.k kVar;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11354).f1422a && (kVar = this.aO) != null) {
            kVar.i();
        }
    }

    public boolean ar(int i) {
        return (i >= 30000 && i < 40000) || i == 102 || i == 104 || i == 107 || i == 113 || i == 116 || i == 140 || i == 149 || i == 153 || i == 162 || i == 179;
    }

    public boolean as(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11355);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i != 101) {
            if (i != 118) {
                return ar(i);
            }
            com.xunmeng.pinduoduo.search.entity.g an = this.bc.an();
            return an != null && an.b() == 0;
        }
        return true;
    }

    public int at() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11356);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.bc.aH()) {
            return s.F(this.l);
        }
        return s.H(this.l);
    }

    public void au(JSONArray jSONArray) {
        com.xunmeng.pinduoduo.search.sort.a aVar;
        MainSearchViewModel mainSearchViewModel;
        if (!com.android.efix.d.c(new Object[]{jSONArray}, this, k, false, 11357).f1422a && (aVar = this.br) != null && aVar.O() && (mainSearchViewModel = this.aE) != null) {
            mainSearchViewModel.T(jSONArray);
        }
    }

    public void av(List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> list) {
        com.xunmeng.pinduoduo.search.sort.a aVar;
        if (!com.android.efix.d.c(new Object[]{list}, this, k, false, 11358).f1422a && (aVar = this.br) != null && aVar.O()) {
            this.be.aF(list);
        }
    }

    public void ax(int i, String str, Goods goods) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, goods}, this, k, false, 11365).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = ImString.getString((int) R.string.android_ui_dislike_success_tip);
        }
        a(i, str, goods);
    }

    @Override // com.xunmeng.android_ui.b.a
    public void b(int i, String str, Goods goods) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, goods}, this, k, false, 11341).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lo", "0");
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.l), str);
    }

    @Override // com.xunmeng.android_ui.b.c
    public int c(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11343);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
        if (A == null) {
            return -1;
        }
        return this.bc.P(A);
    }

    @Override // com.xunmeng.android_ui.b.c
    public Goods d(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11345);
        if (c.f1422a) {
            return (Goods) c.b;
        }
        com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
        if (A != null) {
            return A.e();
        }
        return null;
    }

    @Override // com.xunmeng.android_ui.b.c
    public com.xunmeng.android_ui.a e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11346);
        if (c.f1422a) {
            return (com.xunmeng.android_ui.a) c.b;
        }
        if (this.bq == null) {
            if (u.I()) {
                com.xunmeng.pinduoduo.search.dislikev2.c cVar = new com.xunmeng.pinduoduo.search.dislikev2.c(this.bi.inflate(R.layout.pdd_res_0x7f0c04e5, (ViewGroup) null), true, this.bc);
                cVar.M(this.bu);
                this.bq = cVar;
            } else {
                this.bq = new com.xunmeng.pinduoduo.search.e.c(this.bi.inflate(R.layout.pdd_res_0x7f0c04e4, (ViewGroup) null), true, this.bc);
            }
        }
        return this.bq;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11192);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i - this.bc.ar();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11268);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!this.bc.O()) {
            return 1;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM) + this.bc.ar() + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int i2 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11261);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!P(i) && !NewAppConfig.debuggable()) {
            return 9997;
        }
        if (!this.bc.aB()) {
            if (i == 0) {
                return this.bc.aw();
            }
            if (i == 1) {
                return this.bc.ax();
            }
            if (i == 2) {
                com.xunmeng.pinduoduo.search.entity.g an = this.bc.an();
                if (an == null) {
                    return 101;
                }
                if (an.b() != 0) {
                    return 9997;
                }
                return 118;
            } else if (i == 3) {
                if (this.bc.w() != null) {
                    this.bc.au(i);
                    return 162;
                } else if (com.xunmeng.pinduoduo.search.entity.s.i(this.bc.t())) {
                    return 153;
                } else {
                    return 149;
                }
            }
        } else if (i < this.bc.aq()) {
            return this.bc.av(i);
        } else {
            if (i == this.bc.aq()) {
                com.xunmeng.pinduoduo.search.entity.g an2 = this.bc.an();
                if (an2 == null) {
                    return 101;
                }
                if (an2.b() != 0) {
                    return 9997;
                }
                return 118;
            }
        }
        if (i == this.bc.aq() + 1) {
            return 103;
        }
        if (i == this.bc.aq() + 2) {
            com.xunmeng.pinduoduo.search.entity.g an3 = this.bc.an();
            if (an3 != null) {
                if (an3.b() != 1) {
                    return 9997;
                }
                return 118;
            }
            int Z = this.bc.Z();
            if (Z != 1) {
                if (Z == 4) {
                    return 118;
                }
                if (Z != 8) {
                    return 9997;
                }
                return 112;
            } else if (this.bc.aj()) {
                return 133;
            } else {
                return 100;
            }
        } else if (i == getItemCount() - 1) {
            if (this.bc.K()) {
                return 9997;
            }
            return 9998;
        } else {
            com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
            if (A == null) {
                return 9997;
            }
            if (this.bc.y()) {
                if (A.b() == 6) {
                    return 122;
                }
                if (A.b() == 18) {
                    Object d = A.d();
                    if (d instanceof DynamicViewEntity) {
                        return this.aH.b((DynamicViewEntity) d);
                    }
                }
                if (this.bc.ae()) {
                    return ConversationInfo.CONVERSATION_SUB_TYPE_MALL;
                }
                return 1;
            }
            int b2 = A.b();
            if (b2 != 1) {
                if (b2 == 6) {
                    return 122;
                }
                if (b2 != 10) {
                    if (b2 != 18) {
                        if (b2 != 3) {
                            if (b2 != 4) {
                                if (this.bc.ae() || A.k()) {
                                    return ConversationInfo.CONVERSATION_SUB_TYPE_MALL;
                                }
                                return 1;
                            } else if (!this.bc.af()) {
                                return 9997;
                            } else {
                                return 115;
                            }
                        }
                        MidHintEntity midHintEntity = (MidHintEntity) A.d();
                        if (midHintEntity != null) {
                            i2 = midHintEntity.getType();
                        }
                        if (i == this.bc.ar()) {
                            return 127;
                        }
                        if (i2 == 7) {
                            if (this.bc.ae()) {
                                return 124;
                            }
                            return 123;
                        } else if (i2 == 10) {
                            if (this.bc.ae()) {
                                return 181;
                            }
                            return 182;
                        } else if (this.bc.ag()) {
                            return 3;
                        } else {
                            if (!this.bc.af()) {
                                return 2;
                            }
                            return 4;
                        }
                    }
                    return this.aH.b((DynamicViewEntity) A.d());
                }
                return Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS;
            }
            return ConversationInfo.CONVERSATION_SUB_TYPE_BRAND;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getPreLoadingOffset() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11285);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int H = this.bc.H();
        if (getItemCount() <= H) {
            return getItemCount();
        }
        return H;
    }

    @Override // com.xunmeng.android_ui.b.c
    public boolean h(RecyclerView.ViewHolder viewHolder) {
        Activity d;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11359);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (u.H()) {
            final int adapterPosition = viewHolder.getAdapterPosition();
            final int c2 = c(adapterPosition);
            final Goods d2 = d(adapterPosition);
            String b2 = com.xunmeng.pinduoduo.search.s.p.b();
            if (d2 == null || TextUtils.isEmpty(b2) || (d = com.xunmeng.pinduoduo.util.x.d(this.l)) == null) {
                return false;
            }
            EventTrackSafetyUtils.with(d).pageElSn(7048655).appendSafely("goods_id", d2.getGoodsId()).appendSafely("goods_ent_idx", (Object) Integer.valueOf(c2)).click().track();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074LD", "0");
            Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(b2).buildUpon();
            buildUpon.appendQueryParameter("goods_id", d2.goods_id);
            buildUpon.appendQueryParameter("gray_value", "1");
            List<DislikeEntity> a2 = com.xunmeng.pinduoduo.search.s.p.a();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
            while (V.hasNext()) {
                DislikeEntity dislikeEntity = (DislikeEntity) V.next();
                if (dislikeEntity != null && dislikeEntity.getType() == -1000) {
                    V.remove();
                }
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_feedback_list", a2);
            com.xunmeng.pinduoduo.popup.j.w().b(buildUpon.toString()).d(JSONFormatUtils.toJson(hashMap)).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.search.c.2
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 11088).f1422a) {
                        return;
                    }
                    String optString = jSONObject.optString("selected_feedback_item_id", "-1");
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("-1", optString)) {
                        return;
                    }
                    c.this.aw(d2, c2, optString, adapterPosition);
                }
            }).c("Search.SearchResultAdapter").o(500).A(d);
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void i(SearchPriceInfo searchPriceInfo) {
        PDDFragment pDDFragment;
        if (com.android.efix.d.c(new Object[]{searchPriceInfo}, this, k, false, 11317).f1422a || searchPriceInfo == null || (pDDFragment = this.aF.get()) == null || !pDDFragment.isAdded()) {
            return;
        }
        Map<String, PriceInfo> priceInfoMap = searchPriceInfo.getPriceInfoMap();
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(priceInfoMap) > 0) {
            cw(priceInfoMap);
        } else if (pDDFragment instanceof be) {
            ((be) pDDFragment).P();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11282);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM) > 0;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void j(int i) {
        PDDFragment pDDFragment;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11329).f1422a && (pDDFragment = this.aF.get()) != null && pDDFragment.isAdded() && (pDDFragment instanceof be)) {
            ((be) pDDFragment).P();
        }
    }

    public void m(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, k, false, 11165).f1422a) {
            return;
        }
        n(view, view.getId());
    }

    public void n(View view, int i) {
        int b2;
        com.xunmeng.pinduoduo.search.entity.b.a A;
        SearchResultEntity e;
        String str;
        String str2;
        String encode;
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, this, k, false, 11180).f1422a) {
            return;
        }
        Object tag = view.getTag();
        if ((tag instanceof Integer) && (A = A((b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag)))) != null && (e = A.e()) != null) {
            String goods_id = e.getGoods_id();
            if (TextUtils.isEmpty(goods_id)) {
                return;
            }
            this.bc.aN(b2);
            this.bc.aK(goods_id);
            Map<String, String> bH = bH(view, e, A, goods_id);
            Goods.CreativeAdInfo creativeAdInfo = e.getCreativeAdInfo();
            String str3 = null;
            if (creativeAdInfo != null) {
                if (TextUtils.isEmpty(e.getHd_thumb_wm())) {
                    str2 = creativeAdInfo.getImageUrl();
                } else {
                    str2 = null;
                }
                str = creativeAdInfo.getImageId();
            } else {
                str = null;
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = com.xunmeng.pinduoduo.router.e.A(e);
            }
            if (!e.isBrowsed()) {
                e.setBrowsed(true);
                notifyItemRangeChanged(b2, 1, 131072);
            }
            if (this.bc.ae() || !com.xunmeng.pinduoduo.search.g.a.f(this.bc, e)) {
                str3 = str2;
            }
            String link_url = e.getLink_url();
            if (!TextUtils.isEmpty(link_url)) {
                String str4 = "?";
                if (link_url.contains("?")) {
                    str4 = "&";
                }
                String concat = link_url.concat(str4).concat("thumb_url=");
                if (str3 == null) {
                    encode = com.pushsdk.a.d;
                } else {
                    encode = Uri.encode(str3);
                }
                String concat2 = concat.concat(encode).concat("&page_from=").concat("23").concat("&_x_query=").concat(this.bc.E());
                RouterService routerService = RouterService.getInstance();
                Context context = this.l;
                routerService.go(context, concat2, com.xunmeng.pinduoduo.search.s.j.i(context, bH));
            } else {
                Postcard postcard = new Postcard();
                postcard.setPage_from("23").setGoods_id(goods_id).setGallery_id(str);
                if (!TextUtils.isEmpty(str3)) {
                    postcard.setThumb_url(str3);
                }
                com.xunmeng.pinduoduo.search.s.j.e(this.l, goods_id, postcard, bH);
            }
            Runnable runnable = this.aV;
            if (runnable != null) {
                runnable.run();
            }
            com.xunmeng.pinduoduo.search.m.b bVar = this.bj;
            if (bVar != null) {
                bVar.d(e).e(true);
                this.bj.f(b2);
            }
            a aVar = this.aW;
            if (aVar != null) {
                aVar.a(str2);
            }
            com.xunmeng.pinduoduo.search.c.b bVar2 = this.aS;
            if (bVar2 != null) {
                int i2 = this.aL + 1;
                this.aL = i2;
                bVar2.a(0, i2);
            }
            ((BaseActivity) this.l).updatePageStackTitle(ImString.getString((int) R.string.app_search_result_page_stack_title));
            com.xunmeng.pinduoduo.search.c.d.a(e.getGoods_name());
            this.aE.g(goods_id);
            RecyclerView.ViewHolder childViewHolder = this.bn.getChildViewHolder(view);
            if (childViewHolder instanceof s) {
                s sVar = (s) childViewHolder;
                this.by.g(e, sVar, getDataPosition(b2));
                this.bD.e(e, sVar, b2, getDataPosition(b2));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, k, false, 11198).f1422a) {
            return;
        }
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType != 1) {
            if (itemViewType != 2 && itemViewType != 3 && itemViewType != 4) {
                if (itemViewType != 118) {
                    if (itemViewType != 127) {
                        if (itemViewType != 133) {
                            if (itemViewType != 140) {
                                if (itemViewType != 149 && itemViewType != 153) {
                                    if (itemViewType != 162) {
                                        if (itemViewType != 179) {
                                            if (itemViewType != 170) {
                                                if (itemViewType != 171) {
                                                    if (itemViewType != 181 && itemViewType != 182) {
                                                        switch (itemViewType) {
                                                            case 100:
                                                                break;
                                                            case 101:
                                                                bL(viewHolder);
                                                                break;
                                                            case 102:
                                                                bO(viewHolder);
                                                                break;
                                                            case 103:
                                                                bP(viewHolder, i);
                                                                break;
                                                            case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                                                                bR(viewHolder);
                                                                break;
                                                            case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                                                                this.bg.g();
                                                                bK(viewHolder, i);
                                                                this.bg.h();
                                                                break;
                                                            case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                                                                bT(viewHolder, i);
                                                                break;
                                                            case 107:
                                                                if (viewHolder instanceof com.xunmeng.pinduoduo.search.holder.header.e) {
                                                                    com.xunmeng.pinduoduo.search.holder.header.e eVar = (com.xunmeng.pinduoduo.search.holder.header.e) viewHolder;
                                                                    String E = this.bc.E();
                                                                    MallHeaderTagManager mallHeaderTagManager = this.bk;
                                                                    com.xunmeng.pinduoduo.search.entity.header.c s = this.bc.s();
                                                                    if (!this.bc.aB() ? this.bc.aw() != 9997 : i != 0) {
                                                                        z = true;
                                                                    }
                                                                    eVar.c(E, mallHeaderTagManager, s, z);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                switch (itemViewType) {
                                                                    case 112:
                                                                    case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                                                                        bU(viewHolder);
                                                                        break;
                                                                    case 113:
                                                                        bV(viewHolder);
                                                                        break;
                                                                    case 115:
                                                                        bW(viewHolder);
                                                                        break;
                                                                    case 116:
                                                                        bX(viewHolder);
                                                                        break;
                                                                    default:
                                                                        switch (itemViewType) {
                                                                            case 122:
                                                                                bY(viewHolder);
                                                                                break;
                                                                            case 123:
                                                                            case 124:
                                                                                bZ(viewHolder, i);
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                    }
                                                } else {
                                                    cb(viewHolder, 8.0f);
                                                }
                                            } else {
                                                cb(viewHolder, 0.5f);
                                            }
                                        } else {
                                            bM(viewHolder);
                                        }
                                    } else {
                                        ca(viewHolder);
                                    }
                                } else {
                                    bN(viewHolder);
                                }
                            } else {
                                bS(viewHolder);
                            }
                        }
                    }
                }
                bI(itemViewType, viewHolder);
            }
            bQ(viewHolder, i);
        } else {
            this.bg.g();
            bJ(viewHolder, i);
            this.bg.h();
        }
        if (itemViewType >= 40000) {
            cd(viewHolder, i, itemViewType);
        } else if (itemViewType >= 30000) {
            this.bg.e();
            cf(viewHolder, i);
            this.bg.f();
        }
        if (this.hasMorePage && !this.loadingMore && this.aK && getItemCount() - i < getPreLoadingOffset()) {
            this.loadingMore = true;
            if (this.onLoadMoreListener != null) {
                this.onLoadMoreListener.onLoadMore();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11270).f1422a && (viewHolder instanceof q)) {
            q qVar = (q) viewHolder;
            qVar.c();
            if (this.hasMorePage) {
                if (!this.aJ && com.xunmeng.pinduoduo.aop_defensor.l.u(this.aM) > 4) {
                    qVar.noMoreView.setVisibility(8);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(qVar.loadingView, 0);
                    Animation loadAnimation = AnimationUtils.loadAnimation(viewHolder.itemView.getContext(), R.anim.pdd_res_0x7f01002c);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(qVar.loadingImage, 0);
                    qVar.loadingText.setVisibility(0);
                    qVar.loadingImage.startAnimation(loadAnimation);
                    this.aG = System.currentTimeMillis();
                    com.xunmeng.pinduoduo.search.k.i iVar = this.aU;
                    if (iVar != null) {
                        iVar.a(true);
                    }
                }
                if (!this.loadingMore) {
                    this.loadingMore = true;
                    if (this.onLoadMoreListener != null) {
                        this.onLoadMoreListener.onLoadMore();
                        return;
                    }
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(qVar.loadingView, 8);
            if (qVar.loadingImage.getAnimation() != null) {
                qVar.loadingImage.getAnimation().cancel();
            }
            if (this.aM.isEmpty()) {
                qVar.noMoreView.setVisibility(8);
                return;
            }
            qVar.noMoreView.setVisibility(0);
            qVar.setNoMoreViewText(ImString.get(R.string.app_search_result_no_more));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), list}, this, k, false, 11193).f1422a) {
            return;
        }
        ((SearchResultApmViewModel) ViewModelProviders.of((FragmentActivity) this.l).get(SearchResultApmViewModel.class)).l();
        cl(viewHolder.itemView, cm(viewHolder.getItemViewType(), i));
        if (!list.isEmpty()) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            SearchResultEntity z2 = z(i);
            boolean z3 = viewHolder instanceof s;
            if ((z3 || (viewHolder instanceof com.xunmeng.android_ui.p)) && (y instanceof Integer) && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) y) == 131072) {
                if (z3) {
                    s sVar = (s) viewHolder;
                    if (z2 != null && z2.isBrowsed()) {
                        z = true;
                    }
                    sVar.P(z);
                } else {
                    com.xunmeng.android_ui.p pVar = (com.xunmeng.android_ui.p) viewHolder;
                    AppCompatTextView appCompatTextView = pVar.e;
                    if (z2 != null && z2.isBrowsed()) {
                        z = true;
                    }
                    pVar.u(appCompatTextView, z);
                }
                z = true;
            }
        }
        if (!z) {
            super.onBindViewHolder(viewHolder, i, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34 */
    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        bg bgVar;
        bg bgVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, k, false, 11255);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 118) {
                            if (i != 127) {
                                if (i != 133) {
                                    if (i != 140) {
                                        if (i != 149) {
                                            if (i != 153) {
                                                if (i != 162) {
                                                    if (i != 179) {
                                                        if (i != 170 && i != 171) {
                                                            if (i != 181) {
                                                                if (i != 182) {
                                                                    View view = 0;
                                                                    switch (i) {
                                                                        case 100:
                                                                            return com.xunmeng.pinduoduo.search.n.d.a(this.bi, viewGroup);
                                                                        case 101:
                                                                            if (u.w() && (bgVar = this.bt) != null) {
                                                                                com.xunmeng.pinduoduo.search.b.a a2 = bgVar.a();
                                                                                this.bt.b(null);
                                                                                view = a2;
                                                                            }
                                                                            if (view == null) {
                                                                                return com.xunmeng.pinduoduo.search.b.a.a(this.bi, viewGroup, this.aY);
                                                                            }
                                                                            return view;
                                                                        case 102:
                                                                            return com.xunmeng.pinduoduo.search.holder.header.l.f(this.bi, viewGroup);
                                                                        case 103:
                                                                            if (u.w() && (bgVar2 = this.bt) != null) {
                                                                                View c2 = bgVar2.c();
                                                                                this.bt.d(null);
                                                                                view = c2;
                                                                            }
                                                                            if (view == 0) {
                                                                                view = this.bi.inflate(R.layout.pdd_res_0x7f0c04a0, viewGroup, false);
                                                                            }
                                                                            com.xunmeng.pinduoduo.search.sort.k kVar = new com.xunmeng.pinduoduo.search.sort.k(view, this.bc, this.aE);
                                                                            this.aO = kVar;
                                                                            AnchorView b2 = kVar.b();
                                                                            this.aN = b2;
                                                                            com.xunmeng.pinduoduo.search.sort.a aVar = this.br;
                                                                            if (aVar != null) {
                                                                                aVar.Q(b2);
                                                                            }
                                                                            View.OnLayoutChangeListener onLayoutChangeListener = this.aP;
                                                                            if (onLayoutChangeListener != null) {
                                                                                view.addOnLayoutChangeListener(onLayoutChangeListener);
                                                                            }
                                                                            return this.aO;
                                                                        case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                                                                            return com.xunmeng.pinduoduo.search.holder.header.f.d(this.bi, viewGroup);
                                                                        case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                                                                            return com.xunmeng.pinduoduo.search.g.c.b(this.bi, viewGroup, this.bx, this.bt);
                                                                        case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                                                                            return com.xunmeng.pinduoduo.search.holder.x.b(this.bi, viewGroup);
                                                                        case 107:
                                                                            return com.xunmeng.pinduoduo.search.holder.header.e.d(this.bi, viewGroup, this.l);
                                                                        default:
                                                                            switch (i) {
                                                                                case 112:
                                                                                    return com.xunmeng.pinduoduo.search.n.h.j(this.bi, viewGroup);
                                                                                case 113:
                                                                                    SearchRechargeCallsHolder create = SearchRechargeCallsHolder.create(this.bi, viewGroup, this.aF, this.l, this.bm);
                                                                                    this.bl = create;
                                                                                    return create;
                                                                                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                                                                                    return com.xunmeng.pinduoduo.search.n.i.l(this.bi, viewGroup);
                                                                                case 115:
                                                                                    return ab.a(this.bi, viewGroup);
                                                                                case 116:
                                                                                    return com.xunmeng.pinduoduo.search.holder.header.n.f(this.bi, viewGroup);
                                                                                default:
                                                                                    switch (i) {
                                                                                        case 122:
                                                                                            return b.a.b(this.bi, viewGroup);
                                                                                        case 123:
                                                                                            return a.C0828a.h(this.bi, viewGroup);
                                                                                        case 124:
                                                                                            return a.d.h(this.bi, viewGroup);
                                                                                        default:
                                                                                            if (i >= 40000) {
                                                                                                return ci(viewGroup);
                                                                                            }
                                                                                            if (i >= 30000) {
                                                                                                return com.xunmeng.pinduoduo.search.holder.header.p.i(this.bi, ci(viewGroup), this.bB);
                                                                                            }
                                                                                            return onCreateEmptyHolder(viewGroup);
                                                                                    }
                                                                            }
                                                                    }
                                                                }
                                                                return a.C0419a.B(this.bi, viewGroup, this.aT);
                                                            }
                                                            return a.f.D(this.bi, viewGroup, this.aT);
                                                        }
                                                        return com.xunmeng.pinduoduo.search.holder.p.a(this.bi, viewGroup);
                                                    }
                                                    return com.xunmeng.pinduoduo.search.holder.header.c.a(this.bi, viewGroup, this.bn, this.aF.get());
                                                }
                                                return com.xunmeng.pinduoduo.search.holder.header.k.a(this.bi, viewGroup, this.bn, this.aF.get());
                                            }
                                            return com.xunmeng.pinduoduo.search.holder.header.i.a(this.bi, viewGroup);
                                        }
                                        return com.xunmeng.pinduoduo.search.holder.header.g.d(this.bi, viewGroup);
                                    }
                                    return ac.c(this.bi, viewGroup);
                                }
                                return com.xunmeng.pinduoduo.search.n.e.a(this.bi, viewGroup);
                            }
                            return com.xunmeng.pinduoduo.search.holder.aa.D(this.bi, viewGroup, this.aT);
                        }
                        return com.xunmeng.pinduoduo.search.n.f.e(this.bi, viewGroup, this.aY);
                    }
                    return a.b.I(this.bi, viewGroup, this.aT);
                }
                return a.c.K(this.bi, viewGroup, this.aT);
            }
            return a.e.B(this.bi, viewGroup, this.aT);
        }
        return com.xunmeng.pinduoduo.search.g.a.b(this.bi, viewGroup, this.bx, this.aE, this.bt);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, k, false, 11269);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        this.loadingFooterHolder = q.a(this.bi, viewGroup);
        return this.loadingFooterHolder;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11185).f1422a) {
            return;
        }
        super.onViewAttachedToWindow(viewHolder);
        p pVar = this.aQ;
        if (pVar != null && (viewHolder instanceof com.xunmeng.pinduoduo.search.sort.k)) {
            pVar.b(viewHolder.itemView);
        }
        if (viewHolder instanceof com.xunmeng.pinduoduo.app_search_common.filter.a.a) {
            this.be.p((com.xunmeng.pinduoduo.app_search_common.filter.a.a) viewHolder);
        }
        SearchRechargeCallsHolder searchRechargeCallsHolder = this.bl;
        if (searchRechargeCallsHolder != null && (viewHolder instanceof SearchRechargeCallsHolder)) {
            searchRechargeCallsHolder.onViewAttachedToWindow();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, k, false, 11187).f1422a) {
            return;
        }
        super.onViewDetachedFromWindow(viewHolder);
        p pVar = this.aQ;
        if (pVar != null && (viewHolder instanceof com.xunmeng.pinduoduo.search.sort.k)) {
            pVar.c(viewHolder.itemView);
        }
        if (viewHolder instanceof com.xunmeng.pinduoduo.app_search_common.filter.a.a) {
            this.be.q((com.xunmeng.pinduoduo.app_search_common.filter.a.a) viewHolder);
        }
        SearchRechargeCallsHolder searchRechargeCallsHolder = this.bl;
        if (searchRechargeCallsHolder != null && (viewHolder instanceof SearchRechargeCallsHolder)) {
            searchRechargeCallsHolder.onViewDetachedFromWindow();
        }
        if (viewHolder instanceof s) {
            this.by.l(viewHolder);
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11337).f1422a) {
            return;
        }
        ac();
    }

    public void r(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11188).f1422a && (this.loadingFooterHolder instanceof q)) {
            q qVar = (q) this.loadingFooterHolder;
            if (!z && (!this.loadingMore || getItemCount() > 8 || !x())) {
                qVar.d();
            } else {
                qVar.b();
            }
            H();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void stopLoadingMore(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11272).f1422a) {
            return;
        }
        super.stopLoadingMore(z);
        com.xunmeng.pinduoduo.search.k.i iVar = this.aU;
        if (iVar != null) {
            iVar.a(false);
        }
        this.aK = z;
        co();
    }

    public boolean t(boolean z, int i) {
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, k, false, 11252);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (z) {
            i2 = i + 1;
        } else {
            i2 = i - 1;
        }
        if (!P(i2)) {
            return false;
        }
        int itemViewType = getItemViewType(i2);
        if (itemViewType < 40000 && itemViewType != 4 && itemViewType != 123 && itemViewType != 182) {
            return false;
        }
        return true;
    }

    public boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11260);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.bf.e();
    }

    public boolean v(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11262);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return cm(getItemViewType(i), i);
    }

    public boolean w(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11266);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.bc.ae() || v(i)) {
            return true;
        }
        int dataPosition = getDataPosition(i);
        if (!this.bc.L() || dataPosition <= this.bc.M()) {
            return ((i - this.bc.ar()) - this.bc.aC(dataPosition)) % 2 == 0;
        }
        return this.bc.N(dataPosition);
    }

    public boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11267);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.bc.ay();
    }

    public SearchResultEntity z(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11273);
        if (c.f1422a) {
            return (SearchResultEntity) c.b;
        }
        com.xunmeng.pinduoduo.search.entity.b.a A = A(i);
        if (A == null) {
            return null;
        }
        return A.e();
    }

    public void aw(final Goods goods, int i, String str, final int i2) {
        Object obj;
        int i3;
        if (com.android.efix.d.c(new Object[]{goods, new Integer(i), str, new Integer(i2)}, this, k, false, 11361).f1422a || goods == null) {
            return;
        }
        EventTrackSafetyUtils.with(this.l).pageElSn(6099553).appendSafely("dislike_goods_id", goods.goods_id).appendSafely("dislike_idx", (Object) Integer.valueOf(i)).appendSafely("is_ad", (Object) Integer.valueOf(com.xunmeng.pinduoduo.util.c.b(goods) ? 1 : 0)).appendSafely("p_search", (Object) goods.p_search).appendSafely("dislike_type", str).click().track();
        if (!com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(this.l);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Context context = this.l;
            if (context instanceof com.aimi.android.common.interfaces.c) {
                Map<String, String> pageContext = ((com.aimi.android.common.interfaces.c) context).getPageContext();
                jSONObject.put("query", com.xunmeng.pinduoduo.aop_defensor.l.h(pageContext, "query"));
                jSONObject.put(com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts.PAGE_SOURCE, com.xunmeng.pinduoduo.aop_defensor.l.h(pageContext, com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts.PAGE_SOURCE));
            }
            jSONObject.put("dislike_goods_id", goods.goods_id);
            jSONObject.put("dislike_type", str);
            jSONObject.put("dislike_idx", i);
            jSONObject.put("p_search", goods.p_search);
            if (com.xunmeng.pinduoduo.util.c.b(goods)) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("is_ad", i3);
        } catch (JSONException e) {
            Logger.e("Search.SearchResultAdapter", e);
        }
        PDDFragment pDDFragment = this.aF.get();
        if (pDDFragment != null) {
            obj = pDDFragment.requestTag();
        } else {
            obj = null;
        }
        HttpCall.get().method("POST").tag(obj).url(com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_search_result_dislike_feed_back), null)).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.search.c.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20105a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i4, JSONObject jSONObject2) {
                if (com.android.efix.d.c(new Object[]{new Integer(i4), jSONObject2}, this, f20105a, false, 11089).f1422a || !com.xunmeng.pinduoduo.util.x.a(c.this.l)) {
                    return;
                }
                String str2 = null;
                if (jSONObject2 != null) {
                    str2 = jSONObject2.optString(ErrorPayload.STYLE_TOAST);
                }
                c.this.ax(i2, str2, goods);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i4, HttpError httpError, String str2) {
                if (com.android.efix.d.c(new Object[]{new Integer(i4), httpError, str2}, this, f20105a, false, 11091).f1422a || !com.xunmeng.pinduoduo.util.x.a(c.this.l)) {
                    return;
                }
                c.this.ax(i2, com.pushsdk.a.d, goods);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f20105a, false, 11090).f1422a || !com.xunmeng.pinduoduo.util.x.a(c.this.l)) {
                    return;
                }
                c.this.b(i2, ImString.getString((int) R.string.app_base_activity_net_has_problem_check_net), goods);
            }
        }).build().execute();
    }

    public c(Context context, RecyclerView recyclerView, com.xunmeng.pinduoduo.search.viewmodel.a aVar, com.xunmeng.pinduoduo.search.m.b bVar, SearchResultApmViewModel searchResultApmViewModel, PDDFragment pDDFragment, int i, com.xunmeng.pinduoduo.search.recharge.internal.c cVar, SearchRequestController searchRequestController, bg bgVar, c.a aVar2) {
        this.aF = new WeakReference<>(pDDFragment);
        this.l = context;
        int statusBarHeight = ScreenUtil.getStatusBarHeight(context);
        this.bB = statusBarHeight;
        this.bC = ScreenUtil.px2dip(context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080127) + statusBarHeight);
        this.bn = recyclerView;
        this.bc = aVar;
        aVar.k(this.aI);
        this.bg = searchResultApmViewModel;
        this.be = aVar.J();
        this.bf = aVar.I();
        this.aM = aVar.d();
        this.bi = LayoutInflater.from(context);
        this.bj = bVar;
        this.aD = i;
        this.bm = cVar;
        this.bd = searchRequestController;
        FragmentActivity activity = pDDFragment.getActivity();
        if (activity != null) {
            this.bk = (MallHeaderTagManager) ViewModelProviders.of(activity).get(MallHeaderTagManager.class);
            this.bh = (EventTrackInfoModel) ViewModelProviders.of(activity).get(EventTrackInfoModel.class);
        }
        this.aE = (MainSearchViewModel) ViewModelProviders.of((FragmentActivity) context).get(MainSearchViewModel.class);
        com.xunmeng.android_ui.c.a.c cVar2 = new com.xunmeng.android_ui.c.a.c(recyclerView, this, this, this, "search");
        this.bp = cVar2;
        cVar2.h(ConversationInfo.CONVERSATION_SUB_TYPE_MALL);
        cVar2.h(1);
        this.by = new z(context);
        y yVar = new y(context, this);
        this.bD = yVar;
        recyclerView.addOnScrollListener(yVar);
        this.bt = bgVar;
        this.bu = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void aB(Map map, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, (String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aA(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, List list) {
        SearchDynamicViewEntity searchDynamicViewEntity;
        JsonElement data;
        if (!aa.a() && list != null && !list.isEmpty()) {
            boolean z = false;
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            if (!(y instanceof JSONObject)) {
                return;
            }
            Object tag = bVar.itemView.getTag(R.id.pdd_res_0x7f090294);
            if (!(tag instanceof Integer)) {
                return;
            }
            Object tag2 = bVar.itemView.getTag(R.id.pdd_res_0x7f090293);
            if (tag2 instanceof Boolean) {
                z = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) tag2);
            }
            if (z) {
                searchDynamicViewEntity = this.bc.u(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag));
            } else {
                com.xunmeng.pinduoduo.search.entity.b.a A = A(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag));
                if (A == null) {
                    return;
                }
                Object d = A.d();
                if (!(d instanceof SearchDynamicViewEntity)) {
                    return;
                }
                searchDynamicViewEntity = (SearchDynamicViewEntity) d;
            }
            if (searchDynamicViewEntity != null && (data = searchDynamicViewEntity.getData()) != null && data.isJsonObject()) {
                try {
                    com.xunmeng.pinduoduo.search.s.z.l((JSONObject) y, data.getAsJsonObject());
                } catch (Throwable unused) {
                }
                JSONObject jSONObjectData = searchDynamicViewEntity.getJSONObjectData();
                if (jSONObjectData != null) {
                    try {
                        com.xunmeng.pinduoduo.search.s.z.j((JSONObject) y, jSONObjectData);
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    searchDynamicViewEntity.getClientExtraData().put("dynamic_view_size_height", -1);
                } catch (JSONException unused3) {
                }
                notifyItemChanged(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag));
            }
        }
    }

    public void K(Runnable runnable) {
        this.aV = runnable;
    }

    public void L(a aVar) {
        this.aW = aVar;
    }

    public void M(com.xunmeng.pinduoduo.search.k.h hVar) {
        this.ba = hVar;
    }

    public void R(com.xunmeng.pinduoduo.search.c.b bVar) {
        this.aS = bVar;
    }

    public void S(com.xunmeng.pinduoduo.app_search_common.filter.h hVar) {
        this.aX = hVar;
    }

    public void T(com.xunmeng.pinduoduo.search.k.i iVar) {
        this.aU = iVar;
    }

    public void U(a.d dVar) {
        this.aT = dVar;
    }

    public void V(ListIdProvider listIdProvider) {
        this.bb = listIdProvider;
    }

    public void W(com.xunmeng.pinduoduo.app_search_common.d.g gVar) {
        this.aR = gVar;
    }

    public void X(View.OnLayoutChangeListener onLayoutChangeListener) {
        this.aP = onLayoutChangeListener;
    }

    public void Y(p pVar) {
        this.aQ = pVar;
    }

    public void aa(com.xunmeng.pinduoduo.search.k.l lVar) {
        this.aZ = lVar;
    }

    public void ab(SelectAddressFragment.a aVar) {
        this.bz = aVar;
    }

    public void ao(com.xunmeng.pinduoduo.search.sort.a aVar) {
        this.br = aVar;
    }

    @Override // com.xunmeng.android_ui.b.c
    public void g(ViewGroup viewGroup) {
    }

    public void o(InterfaceC0821c interfaceC0821c) {
        this.bE = interfaceC0821c;
    }

    public void p(b bVar) {
        this.bF = bVar;
    }

    public void q(com.xunmeng.pinduoduo.search.b.b bVar) {
        this.aY = bVar;
    }

    public void s(boolean z) {
        this.aJ = z;
    }

    public void y(boolean z) {
        this.loadingMore = z;
    }

    @Override // com.xunmeng.pinduoduo.search.k.a
    public AnchorView F() {
        return this.aN;
    }

    @Override // com.xunmeng.android_ui.b.c
    public boolean f() {
        return true;
    }
}
