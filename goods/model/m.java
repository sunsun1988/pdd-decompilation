package com.xunmeng.pinduoduo.goods.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsPopupDto;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRecommend;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.entity.RecommendContentInfo;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentResponse;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentResponseWrapper;
import com.xunmeng.pinduoduo.goods.entity.comment.MallReviewEntranceInfo;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallOnlineStatus;
import com.xunmeng.pinduoduo.goods.util.aq;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m implements aa {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16069a;
    public boolean D;
    public boolean E;
    public String I;
    public String J;
    public RecommendContentInfo K;
    public ad M;
    public boolean N;
    public a O;
    public ag P;
    public final e Q;
    public boolean R;
    public com.xunmeng.pinduoduo.goods.entity.section.a.c S;
    private List<Goods> aC;
    private com.xunmeng.pinduoduo.goods.k.a aE;
    private final String aF;
    private ae aG;
    private af aH;
    private Map<String, GoodsDynamicSection> aI;
    private Map<Integer, GoodsDynamicSection> aJ;
    private final GoodsResponse ap;
    private GroupEntity as;
    private GroupEntity at;
    private List<com.xunmeng.pinduoduo.goods.entity.l> au;
    public String b;
    public GoodsMallEntity c;
    public PostcardExt f;
    public GoodsCommentResponse x;
    public MallReviewEntranceInfo y;
    public aq z;
    private boolean aq = false;
    private boolean ar = false;
    private boolean av = false;
    private boolean aw = false;
    private boolean ax = false;
    private boolean ay = false;
    private boolean az = false;
    private boolean aA = false;
    private int aB = -1;
    public int A = -1;
    public boolean B = false;
    public boolean C = false;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    private Integer aD = null;
    public final l L = new l();

    public void U() {
        if (com.android.efix.d.c(new Object[0], this, f16069a, false, 7799).f1422a) {
            return;
        }
        this.aI = new HashMap();
    }

    public GroupEntity V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7804);
        if (c.f1422a) {
            return (GroupEntity) c.b;
        }
        GoodsResponse goodsResponse = this.ap;
        if (goodsResponse == null) {
            return null;
        }
        if (this.as == null) {
            this.as = com.xunmeng.pinduoduo.goods.util.ag.d(goodsResponse.getGroup(), true);
        }
        return this.as;
    }

    public GroupEntity W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7807);
        if (c.f1422a) {
            return (GroupEntity) c.b;
        }
        GoodsResponse goodsResponse = this.ap;
        if (goodsResponse == null) {
            return null;
        }
        if (this.at == null) {
            this.at = com.xunmeng.pinduoduo.goods.util.ag.d(goodsResponse.getGroup(), false);
        }
        return this.at;
    }

    public boolean X() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7814);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (this.ap == null || e() || com.xunmeng.pinduoduo.goods.util.ag.b(this.ap) || this.ap.getIs_onsale() == 0) ? false : true;
    }

    public boolean Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7819);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.ap == null) {
            return false;
        }
        if (!this.ay) {
            boolean e = e();
            this.ax = e;
            if (!e && com.xunmeng.pinduoduo.goods.util.ag.b(this.ap)) {
                this.ax = h() == 1;
            }
            this.ay = true;
        }
        return this.ax;
    }

    public void Z(Object obj, Object obj2) {
        if (com.android.efix.d.c(new Object[]{obj, obj2}, this, f16069a, false, 7825).f1422a) {
            return;
        }
        this.Q.f(obj, obj2);
    }

    public String aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7839);
        if (c.f1422a) {
            return (String) c.b;
        }
        PostcardExt postcardExt = this.f;
        if (postcardExt == null) {
            return null;
        }
        return postcardExt.getOcValue("_oc_duoduo_type");
    }

    public boolean ab() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7841);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.aA) {
            return this.az;
        }
        this.aA = true;
        boolean isEmpty = true ^ TextUtils.isEmpty(aa());
        this.az = isEmpty;
        return isEmpty;
    }

    public Map<String, Object> ac() {
        IntegrationRenderResponse renderResponse;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7852);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = null;
        GoodsResponse goodsResponse = this.ap;
        if (goodsResponse != null && (renderResponse = goodsResponse.getRenderResponse()) != null) {
            List<GoodsPopupDto> popup = renderResponse.getPopup();
            CollectionUtils.removeNull(popup);
            if (popup != null && !popup.isEmpty()) {
                hashMap = new HashMap(com.xunmeng.pinduoduo.aop_defensor.l.u(popup) + 2);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(popup);
                while (V.hasNext()) {
                    GoodsPopupDto goodsPopupDto = (GoodsPopupDto) V.next();
                    if (goodsPopupDto != null && !TextUtils.isEmpty(goodsPopupDto.getName())) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, goodsPopupDto.getName(), goodsPopupDto.getPayloadString());
                    }
                }
            }
        }
        if (hashMap != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "server_time", String.valueOf(TimeStamp.getRealLocalTime()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", u());
            GoodsMallEntity goodsMallEntity = this.c;
            if (goodsMallEntity != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", goodsMallEntity.getMallId());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_sn", this.c.getGlobalMallSn());
            }
            PostcardExt postcardExt = this.f;
            if (postcardExt != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "oc_source", postcardExt.getOcValue("_oc_source"));
            }
        }
        return hashMap;
    }

    public void ae(GoodsCommentResponse goodsCommentResponse) {
        GoodsResponse goodsResponse;
        IntegrationRenderResponse renderResponse;
        GoodsCommentResponseWrapper review;
        if (com.android.efix.d.c(new Object[]{goodsCommentResponse}, this, f16069a, false, 7857).f1422a) {
            return;
        }
        this.x = goodsCommentResponse;
        if (!com.xunmeng.pinduoduo.goods.a.b.j() || (goodsResponse = this.ap) == null || (renderResponse = goodsResponse.getRenderResponse()) == null || (review = renderResponse.getReview()) == null) {
            return;
        }
        this.au = review.getReviewSellPoint();
    }

    public void ah() {
        com.xunmeng.pinduoduo.goods.k.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, f16069a, false, 7864).f1422a && (aVar = this.aE) != null) {
            aVar.i();
            this.aE = null;
        }
    }

    public com.xunmeng.pinduoduo.goods.k.a aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7866);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.k.a) c.b;
        }
        if (this.aE == null) {
            this.aE = new com.xunmeng.pinduoduo.goods.k.a();
        }
        return this.aE;
    }

    public ae ak() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7868);
        if (c.f1422a) {
            return (ae) c.b;
        }
        if (this.aG == null) {
            this.aG = new ae(this);
        }
        return this.aG;
    }

    public void al(String str, IntegrationRecommend.IntegrationRecommendData integrationRecommendData) {
        if (com.android.efix.d.c(new Object[]{str, integrationRecommendData}, this, f16069a, false, 7872).f1422a) {
            return;
        }
        ak().w(str, integrationRecommendData);
    }

    public void am(GoodsMallOnlineStatus goodsMallOnlineStatus) {
        if (com.android.efix.d.c(new Object[]{goodsMallOnlineStatus}, this, f16069a, false, 7873).f1422a) {
            return;
        }
        ak().y(goodsMallOnlineStatus);
    }

    public void an(int i, GoodsDynamicSection goodsDynamicSection) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), goodsDynamicSection}, this, f16069a, false, 7877).f1422a) {
            return;
        }
        if (this.aJ == null) {
            this.aJ = new HashMap(32);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.aJ, Integer.valueOf(i), goodsDynamicSection);
    }

    public GoodsDynamicSection ao(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f16069a, false, 7879);
        if (c.f1422a) {
            return (GoodsDynamicSection) c.b;
        }
        Map<Integer, GoodsDynamicSection> map = this.aJ;
        if (map == null) {
            return null;
        }
        return (GoodsDynamicSection) com.xunmeng.pinduoduo.aop_defensor.l.h(map, Integer.valueOf(i));
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7813);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        GoodsResponse goodsResponse = this.ap;
        if (goodsResponse == null) {
            return false;
        }
        if (!this.aw) {
            this.av = com.xunmeng.pinduoduo.goods.util.ag.g(goodsResponse);
            this.aw = true;
        }
        return this.av;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public Object g(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, f16069a, false, 7829);
        if (c.f1422a) {
            return c.b;
        }
        return this.Q.g(obj);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7816);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.aB == -1) {
            this.aB = com.xunmeng.pinduoduo.goods.util.ag.j(this.ap);
        }
        return this.aB;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7802);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        GoodsResponse goodsResponse = this.ap;
        if (goodsResponse == null) {
            return false;
        }
        if (!this.ar) {
            this.aq = com.xunmeng.pinduoduo.goods.util.ag.h(goodsResponse);
            this.ar = true;
        }
        return this.aq;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public GroupEntity j(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f16069a, false, 7809);
        if (c.f1422a) {
            return (GroupEntity) c.b;
        }
        if (z) {
            return V();
        }
        return W();
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public void l(Map<String, SkuItem> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, f16069a, false, 7845).f1422a) {
            return;
        }
        this.Q.l(map);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public LinkedList<Pair<String, String>> m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7847);
        if (c.f1422a) {
            return (LinkedList) c.b;
        }
        return this.Q.m();
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public Map<String, String> n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7824);
        if (c.f1422a) {
            return (Map) c.b;
        }
        aq aqVar = this.z;
        if (aqVar != null && aqVar.j()) {
            return this.z.k();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public void o() {
        if (com.android.efix.d.c(new Object[0], this, f16069a, false, 7884).f1422a) {
            return;
        }
        ab.f(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7876);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.Q.p();
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7875);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.Q.q();
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7883);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ab.e(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public GoodsUIResponse t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7882);
        if (c.f1422a) {
            return (GoodsUIResponse) c.b;
        }
        return ab.a(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public String u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7850);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse goodsResponse = this.ap;
        if (goodsResponse != null) {
            return goodsResponse.getGoods_id();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public com.xunmeng.pinduoduo.sku_service.entity.c v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16069a, false, 7881);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_service.entity.c) c.b;
        }
        GoodsResponse goodsResponse = this.ap;
        if (goodsResponse != null && goodsResponse.getRenderResponse() != null) {
            return this.ap.getRenderResponse().getSkuCrossEntity();
        }
        return null;
    }

    public m(GoodsResponse goodsResponse, m mVar, String str, Context context, e eVar) {
        this.D = false;
        this.E = false;
        this.aI = new HashMap();
        this.ap = goodsResponse;
        this.Q = eVar;
        if (mVar != null) {
            this.c = mVar.c;
            ag(mVar.af());
            this.K = mVar.K;
            this.z = mVar.z;
            this.aE = mVar.aj();
            this.O = mVar.O;
            ag agVar = mVar.P;
            this.P = agVar;
            if (agVar != null) {
                agVar.p(this);
            }
            ae aeVar = mVar.aG;
            this.aG = aeVar;
            if (aeVar != null) {
                aeVar.v(this);
            }
            this.R = mVar.R;
            this.S = mVar.S;
            Map<Integer, GoodsDynamicSection> map = mVar.aJ;
            this.aJ = map;
            if (map != null) {
                map.clear();
            }
            this.aH = mVar.aH;
            this.aI = mVar.aI;
            this.D = mVar.D;
            this.E = mVar.E;
        }
        if (this.O == null) {
            this.O = new a(context);
        }
        if (this.P == null) {
            this.P = new ag(context, this);
        }
        this.aF = str;
    }

    public void ag(List<Goods> list) {
        this.aC = list;
    }

    public Map<String, GoodsDynamicSection> T() {
        return this.aI;
    }

    public List<com.xunmeng.pinduoduo.goods.entity.l> ad() {
        return this.au;
    }

    public List<Goods> af() {
        return this.aC;
    }

    public boolean ai() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public final GoodsResponse d() {
        return this.ap;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public String k() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public /* bridge */ /* synthetic */ Postcard s() {
        return this.f;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public String w() {
        return this.aF;
    }
}
