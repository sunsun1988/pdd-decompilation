package com.xunmeng.pinduoduo.mall.c;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.DecorationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallBrandAuthInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCertificatedInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.NewMallGroupApi;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.entity.ShareCouponInfo;
import com.xunmeng.pinduoduo.mall.entity.aq;
import com.xunmeng.pinduoduo.mall.entity.at;
import com.xunmeng.pinduoduo.mall.entity.av;
import com.xunmeng.pinduoduo.mall.entity.ax;
import com.xunmeng.pinduoduo.mall.entity.ba;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    public MallCombinationInfo f17450a;
    public com.xunmeng.pinduoduo.mall.entity.q b;
    private com.xunmeng.pinduoduo.mall.entity.ag g;
    private com.xunmeng.pinduoduo.mall.entity.aj h;
    private MallCombinationInfo.c i;
    private MallCombinationInfo.e j;
    private MallCombinationInfo.h k;
    private MallCombinationInfo.f l;
    private MallCombinationInfo.l m;
    private MallBrandAuthInfo n;
    private MallCertificatedInfo o;
    private MallCombinationInfo.m p;
    private MallCombinationInfo.k q;
    private MallCombinationInfo.i r;
    private com.xunmeng.pinduoduo.mall.entity.aa s;
    private List<aq> t;
    private PromotionDialogCouponInfo u;
    private MallCombinationInfo.MallLivePreInfo v;

    public boolean c() {
        MallCombinationInfo.c cVar = this.i;
        if (cVar == null) {
            return false;
        }
        return cVar.j();
    }

    public CustomMallInfo d() {
        ShareCouponInfo shareCouponInfo;
        List<ba> list;
        List<ShareCouponInfo> d;
        if (this.i == null) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00073TM", "0");
            return null;
        }
        MallCombinationInfo.e eVar = this.j;
        if (eVar != null && (d = eVar.d()) != null && !d.isEmpty()) {
            shareCouponInfo = (ShareCouponInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(d, 0);
        } else {
            shareCouponInfo = null;
        }
        CustomMallInfo customMallInfo = new CustomMallInfo();
        String e = this.i.e();
        String f = this.i.f();
        String g = this.i.g();
        String h = this.i.h();
        int i = this.i.i();
        String k = this.i.k();
        boolean m = this.i.m();
        List<ax> n = this.i.n();
        List<ax> o = this.i.o();
        boolean p = this.i.p();
        List<aq> list2 = this.t;
        com.xunmeng.pinduoduo.mall.entity.q qVar = this.b;
        PromotionDialogCouponInfo promotionDialogCouponInfo = this.u;
        boolean j = this.i.j();
        MallCombinationInfo.l lVar = this.m;
        if (lVar != null) {
            list = lVar.a();
        } else {
            list = null;
        }
        customMallInfo.copyMallInfo(e, f, g, h, i, k, m, n, o, p, list2, qVar, promotionDialogCouponInfo, shareCouponInfo, j, list, this.i.r(), this.i.s(), this.i.t(), this.g.p());
        return customMallInfo;
    }

    public av e() {
        at e;
        NewMallGroupApi a2;
        av avVar = new av();
        MallCombinationInfo.h hVar = this.k;
        if (hVar != null && (a2 = hVar.a()) != null) {
            avVar.f17575a = new NewMallGroupApi();
            avVar.f17575a.result = a2.result;
        }
        if (this.l != null) {
            avVar.b = new MallDecorationResponse();
            DecorationInfo decorationInfo = new DecorationInfo();
            DecorationInfo.DecorationContent decorationContent = new DecorationInfo.DecorationContent();
            decorationContent.setBackgroudImage(this.l.a());
            decorationInfo.setDecoration(decorationContent);
            decorationInfo.setDecorated(this.l.b());
            avVar.b.setDecoration(decorationInfo);
            if (this.i != null) {
                avVar.b.setFavorite(this.i.l());
            }
            if (this.h != null) {
                avVar.b.setCategory_list(this.h.a());
                avVar.b.setPicSortType(this.h.b());
            }
        }
        MallCombinationInfo.e eVar = this.j;
        if (eVar != null && (e = eVar.e()) != null) {
            avVar.c = e;
        }
        MallCertificatedInfo mallCertificatedInfo = this.o;
        if (mallCertificatedInfo != null) {
            avVar.e(mallCertificatedInfo);
        }
        MallBrandAuthInfo mallBrandAuthInfo = this.n;
        if (mallBrandAuthInfo != null) {
            avVar.g(mallBrandAuthInfo);
        }
        MallCombinationInfo.m mVar = this.p;
        if (mVar != null) {
            avVar.i(mVar);
        }
        MallCombinationInfo.k kVar = this.q;
        if (kVar != null) {
            avVar.k(kVar);
        }
        MallCombinationInfo.i iVar = this.r;
        if (iVar != null) {
            avVar.l(iVar);
        }
        avVar.m(this.g.p());
        MallCombinationInfo.MallLivePreInfo mallLivePreInfo = this.v;
        if (mallLivePreInfo != null) {
            avVar.q(mallLivePreInfo);
        }
        avVar.n(this.s);
        return avVar;
    }

    public MallDecorationResponse.FavoriteInfo f() {
        MallCombinationInfo.c cVar = this.i;
        if (cVar == null) {
            return null;
        }
        return cVar.l();
    }

    public t(com.xunmeng.pinduoduo.mall.entity.ag agVar) {
        this.g = agVar;
        this.h = agVar.k();
        this.f17450a = agVar.i();
        this.t = agVar.m();
        this.b = agVar.f17561a;
        this.u = agVar.b;
        MallCombinationInfo mallCombinationInfo = this.f17450a;
        if (mallCombinationInfo != null) {
            this.i = mallCombinationInfo.getMallBasicInfo();
            this.j = this.f17450a.getMallCouponInfo();
            this.k = this.f17450a.getMallGroupInfo();
            this.l = this.f17450a.getMallDecorationInfo();
            this.m = this.f17450a.getMallNotificationInfo();
            MallCombinationInfo.c cVar = this.i;
            if (cVar != null) {
                this.n = cVar.q();
            }
            this.o = this.f17450a.getMallLicenceInfo();
            this.q = this.f17450a.getMallHeadVideoInfo();
            this.r = this.f17450a.getMallHeadDiscountInfo();
            this.p = this.f17450a.getMallReviewEntranceInfo();
            this.v = this.f17450a.getMallLivePreInfo();
            this.s = this.f17450a.getSuperStarMallInfo();
        }
    }
}
