package com.xunmeng.pinduoduo.timeline.moment_feed.a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.entity.MomentInteractionActionTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentTrackable;
import com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment;
import com.xunmeng.pinduoduo.timeline.new_moments.a.az;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class b extends az implements com.xunmeng.pinduoduo.timeline.moment_feed.a, ITrack {
    public static com.android.efix.a av;
    private Integer ar;
    protected final MomentsRecFeedsFragment aw;
    public boolean ax;

    private int aG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, av, false, 16542);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.ar == null) {
            this.ar = Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.tl_check_auto_load_cnt", "4"), 4));
        }
        return p.b(this.ar);
    }

    private void at(String str, List<com.xunmeng.pinduoduo.social.new_moments.b.a> list) {
        Moment moment;
        boolean z;
        if (com.android.efix.d.c(new Object[]{str, list}, this, av, false, 16537).f1422a) {
            return;
        }
        PLog.logI("MomentsRecFeedsAdapter", "deleteMoment: broadcastSn = " + str, "0");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && (moment = ((ai) aVar).u) != null) {
                if (!TextUtils.isEmpty(str) && TextUtils.equals(str, moment.getBroadcastSn())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    V.remove();
                }
            }
        }
    }

    private void au() {
        if (com.android.efix.d.c(new Object[0], this, av, false, 16541).f1422a || !ap.aU()) {
            return;
        }
        PLog.logI("MomentsRecFeedsAdapter", "loadMoreAction: section size = " + l.u(this.o) + ", hasMorePage = " + this.hasMorePage, "0");
        if (l.u(this.o) < aG()) {
            checkLoading();
        } else if (com.xunmeng.pinduoduo.social.common.util.a.c(this.o)) {
            if (this.hasMorePage) {
                this.aw.onLoadMore();
            } else {
                this.aw.onPullRefresh();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, av, false, 16531).f1422a) {
            return;
        }
        cQ();
    }

    public void aA(long j) {
        MallUpdateInfo mallUpdateInfo;
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, av, false, 16532).f1422a) {
            return;
        }
        PLog.logI("MomentsRecFeedsAdapter", "shieldSingleMall: mallId = " + j, "0");
        if (-1 == j) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gD", "0");
            return;
        }
        PLog.logI("MomentsRecFeedsAdapter", "shieldSingleMall: before sectionModels = " + l.u(this.o), "0");
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && (mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((ai) aVar).u).h(f.f23687a).j(null)) != null && j == mallUpdateInfo.getMallId()) {
                V.remove();
            }
        }
        PLog.logI("MomentsRecFeedsAdapter", "shieldSingleMall: after sectionModels = " + l.u(this.o), "0");
        a();
        au();
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_feed.a
    public void aB() {
        if (com.android.efix.d.c(new Object[0], this, av, false, 16533).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gL", "0");
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && ((MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((ai) aVar).u).h(g.f23688a).j(null)) != null) {
                V.remove();
            }
        }
        a();
        au();
    }

    public void aC(JSONObject jSONObject) {
        User user;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, av, false, 16534).f1422a) {
            return;
        }
        String optString = jSONObject.optString("scid", com.pushsdk.a.d);
        int optInt = jSONObject.optInt("type");
        int optInt2 = jSONObject.optInt("status");
        PLog.logI("MomentsRecFeedsAdapter", "shieldUser: scid = " + optString + ", type = " + optInt + ", status = " + optInt2, "0");
        if (!TextUtils.isEmpty(optString) && optInt == 2 && optInt2 == 1) {
            Iterator V = l.V(this.o);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
                if ((aVar instanceof ai) && (user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((ai) aVar).u).h(h.f23689a).j(null)) != null && TextUtils.equals(optString, user.getScid())) {
                    V.remove();
                }
            }
            a();
            au();
        }
    }

    public void aD(String str) {
        Moment moment;
        boolean z;
        if (com.android.efix.d.c(new Object[]{str}, this, av, false, 16536).f1422a) {
            return;
        }
        PLog.logI("MomentsRecFeedsAdapter", "deleteMoment: broadcastSn = " + str, "0");
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && (moment = ((ai) aVar).u) != null) {
                if (!TextUtils.isEmpty(str) && TextUtils.equals(str, moment.getBroadcastSn())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    V.remove();
                }
            }
        }
        a();
        au();
    }

    public void az() {
        if (com.android.efix.d.c(new Object[0], this, av, false, 16529).f1422a) {
            return;
        }
        this.m.g(8, this.o).l(8, 952787, new cf.d(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.a.c
            private final b b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.aF(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.a.d

            /* renamed from: a  reason: collision with root package name */
            private final b f23685a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23685a.as();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23685a = this;
            }
        }).h(952781, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.a.e

            /* renamed from: a  reason: collision with root package name */
            private final b f23686a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23686a.aE();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23686a = this;
            }
        }).e(this.cA, this).q();
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j, com.xunmeng.pinduoduo.social.common.g.b
    public void e(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, av, false, 16535).f1422a) {
            return;
        }
        super.e(moment);
        if (moment != null) {
            at(moment.getBroadcastSn(), this.o);
            aw.f(moment.getBroadcastSn());
        }
        au();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, av, false, 16538);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = p.b((Integer) V.next());
            int itemViewType = getItemViewType(b);
            if (itemViewType != 110038 && itemViewType != 113000) {
                if (itemViewType == 113010) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, this.m.w(b));
                    if (aVar instanceof com.xunmeng.pinduoduo.timeline.moment_feed.h.b) {
                        com.xunmeng.pinduoduo.timeline.b.d.a(arrayList, new com.xunmeng.pinduoduo.social.common.entity.l(((com.xunmeng.pinduoduo.timeline.moment_feed.h.b) aVar).p));
                    }
                } else if (itemViewType == 113011) {
                    com.xunmeng.pinduoduo.timeline.b.d.a(arrayList, new com.xunmeng.pinduoduo.timeline.moment_feed.i.a(Integer.valueOf(b)));
                }
            } else {
                int w = this.m.w(b);
                if (w >= 0 && w < l.u(this.o)) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar2 = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, w);
                    if (aVar2 instanceof ai) {
                        int indexOf = this.o.indexOf(aVar2);
                        if (itemViewType == 110038) {
                            com.xunmeng.pinduoduo.timeline.b.d.a(arrayList, new MomentTrackable(((ai) aVar2).u, this.aw.getListId(), indexOf));
                        } else {
                            com.xunmeng.pinduoduo.timeline.b.d.a(arrayList, new MomentInteractionActionTrackable(((ai) aVar2).u, b, this.aw.getListId()));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, av, false, 16530);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int s = this.m.s(i);
        if (s != 952787) {
            return s;
        }
        return v(i);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, av, false, 16539).f1422a || com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof MomentTrackable) {
                MomentTrackable momentTrackable = (MomentTrackable) trackable;
                Moment moment = (Moment) momentTrackable.t;
                int i = momentTrackable.idx;
                if (moment != null) {
                    moment.setIdx(i);
                    String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(i.f23690a).j(com.pushsdk.a.d);
                    if (!TextUtils.isEmpty(str) && !this.cB.contains(str)) {
                        this.cB.add(str);
                    }
                    Context context = (Context) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aw).h(j.f23691a).j(null);
                    EventTrackSafetyUtils.Builder b = com.xunmeng.pinduoduo.social.common.util.h.b(context, moment, true);
                    if (!TextUtils.isEmpty(moment.getIRec())) {
                        b.append("i_rec", moment.getIRec());
                    }
                    b.pageElSn(97522).impr().track();
                    if (context != null) {
                        ac(context, moment);
                    }
                }
            } else if (trackable instanceof MomentInteractionActionTrackable) {
                Moment moment2 = ((MomentInteractionActionTrackable) trackable).getMoment();
                if (moment2 != null) {
                    com.xunmeng.pinduoduo.social.common.util.h.a(this.aw.getContext(), moment2).pageElSn(7162525).impr().track();
                }
            } else if (trackable instanceof com.xunmeng.pinduoduo.timeline.moment_feed.i.a) {
                EventTrackSafetyUtils.with(this.aw).pageElSn(8732078).impr().track();
            } else if (trackable instanceof com.xunmeng.pinduoduo.social.common.entity.l) {
                CommonGoodsEntity commonGoodsEntity = (CommonGoodsEntity) ((com.xunmeng.pinduoduo.social.common.entity.l) trackable).t;
                Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonGoodsEntity).h(k.f23692a).j(null);
                if (goods != null && commonGoodsEntity != null) {
                    EventTrackSafetyUtils.with(this.aw).pageElSn(8732076).append("goods_id", goods.getGoodsId()).appendSafely("i_rec", commonGoodsEntity.getpRec()).impr().track();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, av, false, 16540).f1422a) {
            return;
        }
        L(this.aw.getContext(), list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aE() {
        if (this.ax && com.xunmeng.pinduoduo.social.common.util.a.c(this.o)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int aF(int i) {
        if (i >= 0 && i < l.u(this.o)) {
            return ((com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, i)).d();
        }
        return 0;
    }

    public b(MomentsRecFeedsFragment momentsRecFeedsFragment) {
        super(momentsRecFeedsFragment);
        this.ar = null;
        az();
        this.aw = momentsRecFeedsFragment;
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.b(this.cD);
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.g(this.cD);
    }

    public boolean as() {
        return true;
    }
}
