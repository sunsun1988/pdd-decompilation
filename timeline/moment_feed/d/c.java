package com.xunmeng.pinduoduo.timeline.moment_feed.d;

import android.support.v7.widget.RecyclerView;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.ai;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.moment_feed.entity.SoldOutRecGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.moment_feed.entity.a;
import com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsGoodsSoldOutFragment;
import com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment;
import com.xunmeng.pinduoduo.timeline.service.df;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends a {
    public static com.android.efix.a j;
    private int A;
    public com.xunmeng.pinduoduo.timeline.moment_feed.entity.a k;
    private SoldOutRecGoodsListResponse v;
    private boolean w;
    private Integer x;
    private Integer y;
    private final int z;

    private void B() {
        if (com.android.efix.d.c(new Object[0], this, j, false, 16597).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gU", "0");
        p(false, new com.xunmeng.pinduoduo.timeline.moment_feed.g.a(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.d.f
            private final c b;

            @Override // com.xunmeng.pinduoduo.timeline.moment_feed.g.a
            public void a(int i, Object obj) {
                this.b.r(i, (com.xunmeng.pinduoduo.timeline.moment_feed.entity.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void C(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, j, false, 16598).f1422a) {
            return;
        }
        Iterator V = l.V(this.b.ai());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if (aVar instanceof com.xunmeng.pinduoduo.timeline.moment_feed.h.a) {
                Iterator V2 = l.V(aVar.f());
                while (V2.hasNext()) {
                    ab abVar = (ab) V2.next();
                    if (abVar instanceof com.xunmeng.pinduoduo.timeline.moment_feed.b.b) {
                        com.xunmeng.pinduoduo.timeline.moment_feed.b.b bVar = (com.xunmeng.pinduoduo.timeline.moment_feed.b.b) abVar;
                        bVar.f23694a = false;
                        bVar.b = z;
                    }
                }
            }
        }
    }

    private void D() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, j, false, 16602).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("handleRecTlData: everFetchRecGoodsList = ");
        sb.append(this.w);
        sb.append(", recTlListResp = ");
        if (this.k != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        PLog.logI("MomentsGoodsSoldOutController", sb.toString(), "0");
        if (this.w && this.k != null) {
            g().ax = true;
            g().au(true, this.k.c());
            g().setHasMorePage(this.k.f23703a != null);
            g().stopLoadingMore(true);
        }
    }

    private boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 16605);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.f23699a.i();
    }

    private int G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 16606);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.x == null) {
            this.x = Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.first_page_rec_goods_cnt", "4"), 4));
        }
        return p.b(this.x);
    }

    private int H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 16607);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.y == null) {
            this.y = Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.rec_goods_load_more_cnt", GalerieService.APPID_OTHERS), 10));
        }
        return p.b(this.y);
    }

    private void I(com.xunmeng.pinduoduo.timeline.moment_feed.entity.a aVar) {
        List<a.C0906a> b;
        Moment moment;
        if (com.android.efix.d.c(new Object[]{aVar}, this, j, false, 16608).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ht", "0");
        if (aVar != null && (b = aVar.b()) != null && !com.xunmeng.pinduoduo.social.common.util.a.c(b)) {
            ArrayList arrayList = new ArrayList(l.u(b));
            Iterator V = l.V(b);
            while (V.hasNext()) {
                a.C0906a c0906a = (a.C0906a) V.next();
                if (c0906a != null && (moment = c0906a.f23704a) != null) {
                    moment.setIRec(c0906a.b);
                    arrayList.add(moment);
                }
            }
            PLog.logI("MomentsGoodsSoldOutController", "handleRecTimelineListResp: momentList = " + l.u(arrayList), "0");
            aVar.d(arrayList);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_feed.d.a
    public com.xunmeng.pinduoduo.timeline.moment_feed.a.b e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 16590);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.moment_feed.a.b) c.b;
        }
        return new com.xunmeng.pinduoduo.timeline.moment_feed.a.a(this.f23699a);
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_feed.d.b
    public void f(int i) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, j, false, 16586).f1422a) {
            return;
        }
        PLog.logI("MomentsGoodsSoldOutController", "fetchData: loadType = " + i, "0");
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z) {
            n();
        } else {
            B();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_feed.d.b
    public RecyclerView.ItemDecoration h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 16593);
        if (c.f1422a) {
            return (RecyclerView.ItemDecoration) c.b;
        }
        return new com.xunmeng.pinduoduo.timeline.moment_feed.e.a();
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_feed.d.b
    public String i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 16594);
        if (c.f1422a) {
            return (String) c.b;
        }
        return ImString.getString((int) R.string.app_timeline_sold_out_title);
    }

    public void n() {
        if (com.android.efix.d.c(new Object[0], this, j, false, 16595).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gv", "0");
        this.w = false;
        E(new com.xunmeng.pinduoduo.timeline.moment_feed.g.a(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.d.d
            private final c b;

            @Override // com.xunmeng.pinduoduo.timeline.moment_feed.g.a
            public void a(int i, Object obj) {
                this.b.t(i, (SoldOutRecGoodsListResponse) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        p(true, new com.xunmeng.pinduoduo.timeline.moment_feed.g.a(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.d.e
            private final c b;

            @Override // com.xunmeng.pinduoduo.timeline.moment_feed.g.a
            public void a(int i, Object obj) {
                this.b.s(i, (com.xunmeng.pinduoduo.timeline.moment_feed.entity.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void o() {
        List<CommonGoodsEntity> commonGoodsEntityList;
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, j, false, 16596).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gT", "0");
        SoldOutRecGoodsListResponse soldOutRecGoodsListResponse = this.v;
        if (soldOutRecGoodsListResponse != null && (commonGoodsEntityList = soldOutRecGoodsListResponse.getCommonGoodsEntityList()) != null && !com.xunmeng.pinduoduo.social.common.util.a.c(commonGoodsEntityList)) {
            Iterator V = l.V(commonGoodsEntityList);
            ArrayList arrayList = new ArrayList(H());
            int i = 0;
            while (V.hasNext() && i < H()) {
                CommonGoodsEntity commonGoodsEntity = (CommonGoodsEntity) V.next();
                V.remove();
                if (commonGoodsEntity != null) {
                    i++;
                    arrayList.add(commonGoodsEntity);
                }
            }
            if (l.u(commonGoodsEntityList) > 0) {
                z = true;
            } else {
                z = false;
            }
            C(z);
            g().at(false, arrayList, z);
        }
    }

    public void p(boolean z, final com.xunmeng.pinduoduo.timeline.moment_feed.g.a<com.xunmeng.pinduoduo.timeline.moment_feed.entity.a> aVar) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, j, false, 16604).f1422a) {
            return;
        }
        PLog.logI("MomentsGoodsSoldOutController", "fetchSoldOutRecTimelineList: first = " + z, "0");
        JsonObject jsonObject = new JsonObject();
        if (!z) {
            com.xunmeng.pinduoduo.timeline.moment_feed.entity.a aVar2 = this.k;
            if (aVar2 != null && aVar2.f23703a != null) {
                try {
                    jsonObject.add("last_cursor", this.k.f23703a);
                } catch (Exception e) {
                    PLog.e("MomentsGoodsSoldOutController", "fetchSoldOutRecTimelineList", e);
                }
            } else {
                aVar.a(2, null);
                return;
            }
        }
        df.a().url(com.xunmeng.pinduoduo.timeline.constant.b.bb()).params(jsonObject.toString()).tag(this.f23699a.requestTag()).callback(new CMTCallback<com.xunmeng.pinduoduo.timeline.moment_feed.entity.a>() { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.d.c.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23701a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.timeline.moment_feed.entity.a aVar3) {
                Object obj;
                if (com.android.efix.d.c(new Object[]{new Integer(i), aVar3}, this, f23701a, false, 16577).f1422a) {
                    return;
                }
                String l = c.this.l();
                StringBuilder sb = new StringBuilder();
                sb.append("fetchSoldOutRecTimelineList: code = ");
                sb.append(i);
                sb.append(", response = ");
                if (aVar3 != null) {
                    obj = aVar3.f23703a;
                } else {
                    obj = com.pushsdk.a.d;
                }
                sb.append(obj);
                PLog.logI(l, sb.toString(), "0");
                if (aVar3 != null && aVar3.f23703a != null && com.xunmeng.pinduoduo.social.common.util.a.c(aVar3.b()) && c.u(c.this) > 0) {
                    PLog.logI(c.this.l(), "\u0005\u00075gu", "0");
                    c.this.k = aVar3;
                    c.this.p(false, aVar);
                    return;
                }
                c.this.q();
                aVar.a(aVar3 != null ? 1 : 2, aVar3);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f23701a, false, 16583).f1422a) {
                    return;
                }
                String l = c.this.l();
                PLog.logI(l, "fetchSoldOutRecTimelineList: code = " + i + ", httpError = " + httpError, "0");
                c.this.q();
                aVar.a(2, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f23701a, false, 16581).f1422a) {
                    return;
                }
                PLog.e(c.this.l(), "fetchSoldOutRecTimelineList: onFailure ", exc);
                c.this.q();
                aVar.a(2, null);
            }
        }).build().execute();
    }

    private void E(final com.xunmeng.pinduoduo.timeline.moment_feed.g.a<SoldOutRecGoodsListResponse> aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, j, false, 16603).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075h5", "0");
        JSONObject jSONObject = new JSONObject();
        if (this.c != null) {
            try {
                jSONObject.put("goods_id", this.c.optString("goods_id", com.pushsdk.a.d));
            } catch (Exception e) {
                PLog.e("MomentsGoodsSoldOutController", "fetchSoldOutRecGoodsList", e);
            }
        }
        df.a().url(com.xunmeng.pinduoduo.timeline.constant.b.ba()).params(jSONObject.toString()).tag(this.f23699a.requestTag()).callback(new CMTCallback<SoldOutRecGoodsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.d.c.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23700a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, SoldOutRecGoodsListResponse soldOutRecGoodsListResponse) {
                Object obj;
                if (com.android.efix.d.c(new Object[]{new Integer(i), soldOutRecGoodsListResponse}, this, f23700a, false, 16576).f1422a) {
                    return;
                }
                String l = c.this.l();
                StringBuilder sb = new StringBuilder();
                sb.append("fetchSoldOutRecGoodsList: code = ");
                sb.append(i);
                sb.append(", response = ");
                if (soldOutRecGoodsListResponse != null) {
                    obj = Boolean.valueOf(soldOutRecGoodsListResponse.isHasMore());
                } else {
                    obj = com.pushsdk.a.d;
                }
                sb.append(obj);
                PLog.logI(l, sb.toString(), "0");
                aVar.a(soldOutRecGoodsListResponse != null ? 1 : 2, soldOutRecGoodsListResponse);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f23700a, false, 16582).f1422a) {
                    return;
                }
                String l = c.this.l();
                PLog.logI(l, "fetchSoldOutRecGoodsList: code = " + i + ", httpError = " + httpError, "0");
                aVar.a(2, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f23700a, false, 16580).f1422a) {
                    return;
                }
                PLog.e(c.this.l(), "fetchSoldOutRecGoodsList: onFailure ", exc);
                aVar.a(2, null);
            }
        }).build().execute();
    }

    static /* synthetic */ int u(c cVar) {
        int i = cVar.A;
        cVar.A = i - 1;
        return i;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_feed.d.b
    /* renamed from: m */
    public com.xunmeng.pinduoduo.timeline.moment_feed.a.a g() {
        return (com.xunmeng.pinduoduo.timeline.moment_feed.a.a) this.b;
    }

    public void q() {
        this.A = this.z;
    }

    public c(MomentsRecFeedsFragment momentsRecFeedsFragment) {
        super(momentsRecFeedsFragment);
        this.w = false;
        this.x = null;
        this.y = null;
        int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.sold_out_page_auto_load_cnt", GalerieService.APPID_OTHERS), 10);
        this.z = e;
        this.A = e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(int i, com.xunmeng.pinduoduo.timeline.moment_feed.entity.a aVar) {
        boolean z;
        boolean z2;
        if (F()) {
            com.xunmeng.pinduoduo.timeline.moment_feed.a.a g = g();
            if ((aVar != null && aVar.f23703a != null) || i == 2) {
                z = true;
            } else {
                z = false;
            }
            g.setHasMorePage(z);
            com.xunmeng.pinduoduo.timeline.moment_feed.a.a g2 = g();
            if (i == 1 && aVar != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            g2.stopLoadingMore(z2);
            if (i == 1 && aVar != null) {
                I(aVar);
                this.k = aVar;
                I(aVar);
                if (!com.xunmeng.pinduoduo.social.common.util.a.c(aVar.c())) {
                    ai.a(aVar.c(), 38);
                }
                g().au(false, aVar.c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(int i, com.xunmeng.pinduoduo.timeline.moment_feed.entity.a aVar) {
        if (F() && i == 1 && aVar != null) {
            I(aVar);
            this.k = aVar;
            if (!com.xunmeng.pinduoduo.social.common.util.a.c(aVar.c())) {
                ai.a(aVar.c(), 38);
            }
            D();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(int i, SoldOutRecGoodsListResponse soldOutRecGoodsListResponse) {
        if (F()) {
            if (i == 1 && soldOutRecGoodsListResponse != null) {
                this.w = true;
                this.f23699a.K();
                this.v = soldOutRecGoodsListResponse;
                List<CommonGoodsEntity> commonGoodsEntityList = soldOutRecGoodsListResponse.getCommonGoodsEntityList();
                if (commonGoodsEntityList != null && !com.xunmeng.pinduoduo.social.common.util.a.c(commonGoodsEntityList)) {
                    Iterator V = l.V(commonGoodsEntityList);
                    ArrayList arrayList = new ArrayList(G());
                    boolean z = false;
                    int i2 = 0;
                    while (V.hasNext() && i2 < G()) {
                        CommonGoodsEntity commonGoodsEntity = (CommonGoodsEntity) V.next();
                        V.remove();
                        if (commonGoodsEntity != null) {
                            i2++;
                            arrayList.add(commonGoodsEntity);
                        }
                    }
                    if (this.f23699a instanceof MomentsGoodsSoldOutFragment) {
                        ((MomentsGoodsSoldOutFragment) this.f23699a).w();
                    }
                    com.xunmeng.pinduoduo.timeline.moment_feed.a.a g = g();
                    if (l.u(commonGoodsEntityList) > 0) {
                        z = true;
                    }
                    g.at(true, arrayList, z);
                }
                D();
                return;
            }
            this.f23699a.J();
        }
    }

    public String l() {
        return "MomentsGoodsSoldOutController";
    }
}
