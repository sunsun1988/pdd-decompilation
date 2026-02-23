package com.xunmeng.pinduoduo.timeline.moment_list.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.entity.MallMomentTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentInteractionActionTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentTrackable;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment;
import com.xunmeng.pinduoduo.timeline.new_moments.a.az;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.new_moments.section.MomentDetailSection;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends az implements a {
    public static com.android.efix.a ar;
    private final boolean aC;
    protected boolean as;
    protected final BaseMomentListChildFragment at;

    private void aD(String str, List<com.xunmeng.pinduoduo.social.new_moments.b.a> list) {
        Moment moment;
        boolean z;
        if (com.android.efix.d.c(new Object[]{str, list}, this, ar, false, 16678).f1422a) {
            return;
        }
        PLog.logI("MomentListOnlyAdapter", "deleteMoment: broadcastSn = " + str, "0");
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

    private void aE(String str) {
        User user;
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16679).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hw", "0");
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && (user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((ai) aVar).u).h(j.f23715a).j(null)) != null && TextUtils.equals(str, user.getScid())) {
                V.remove();
            }
        }
        cQ();
    }

    private void aF() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16680).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hx", "0");
        a();
        int d = com.xunmeng.pinduoduo.social.common.e.a.b.d();
        if (l.u(this.o) == d - 1 || l.u(this.o) == d - 2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hy", "0");
            BaseMomentListChildFragment baseMomentListChildFragment = this.at;
            if (baseMomentListChildFragment != null) {
                baseMomentListChildFragment.onLoadMore();
            }
        }
    }

    private void aG() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16681).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hz", "0");
        cQ();
        aH();
    }

    private void aH() {
        boolean z;
        BaseMomentListChildFragment baseMomentListChildFragment;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16682).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(this.o) && (l.u(this.o) != 1 || !(l.y(this.o, 0) instanceof com.xunmeng.pinduoduo.timeline.moment_list.c.a))) {
            z = false;
        } else {
            z = true;
        }
        if (ap.aK()) {
            if (z && (baseMomentListChildFragment = this.at) != null) {
                baseMomentListChildFragment.onPullRefresh();
                return;
            }
            return;
        }
        if (z && ap.aJ()) {
            z2 = true;
        }
        PLog.logI("MomentListOnlyAdapter", "loadMoreAction: hasMorePage = " + this.hasMorePage + ", canAutoLoad = " + z2, "0");
        if (z2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hB", "0");
            BaseMomentListChildFragment baseMomentListChildFragment2 = this.at;
            if (baseMomentListChildFragment2 != null) {
                baseMomentListChildFragment2.onLoadMore();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16672).f1422a) {
            return;
        }
        notifyDataSetChanged();
    }

    public int au() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16671);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        BaseMomentListChildFragment baseMomentListChildFragment = this.at;
        if (baseMomentListChildFragment != null) {
            return baseMomentListChildFragment.Q();
        }
        return 0;
    }

    public void av(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16674).f1422a) {
            return;
        }
        aD(str, this.o);
        aG();
    }

    public void aw(long j) {
        MallUpdateInfo mallUpdateInfo;
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, ar, false, 16675).f1422a) {
            return;
        }
        PLog.logI("MomentListOnlyAdapter", "shieldSingleMall: mallId = " + j, "0");
        if (-1 == j) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gW", "0");
            return;
        }
        PLog.logI("MomentListOnlyAdapter", "shieldSingleMall: before sectionModels = " + l.u(this.o), "0");
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && (mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((ai) aVar).u).h(h.f23713a).j(null)) != null && j == mallUpdateInfo.getMallId()) {
                V.remove();
            }
        }
        PLog.logI("MomentListOnlyAdapter", "shieldSingleMall: after sectionModels = " + l.u(this.o), "0");
        cQ();
        aH();
    }

    public void ax() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16676).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gY", "0");
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && ((MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((ai) aVar).u).h(i.f23714a).j(null)) != null) {
                V.remove();
            }
        }
        cQ();
        aH();
    }

    public void az(String str, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), new Integer(i2)}, this, ar, false, 16677).f1422a) {
            return;
        }
        PLog.logI("MomentListOnlyAdapter", "shieldUser: scid = " + str + ", type = " + i + ", status = " + i2, "0");
        if (str != null && !TextUtils.isEmpty(str) && i == 2 && i2 == 1) {
            aE(str);
            aH();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.a.a
    public boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16661);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l.u(this.o) > 1;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.a.a
    public void d(List<Moment> list, boolean z) {
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16658).f1422a && list != null) {
            this.as = true;
            if (z) {
                cK();
            }
            com.xunmeng.pinduoduo.timeline.moment_list.c.a aVar = (com.xunmeng.pinduoduo.timeline.moment_list.c.a) cG(2, com.xunmeng.pinduoduo.timeline.moment_list.c.a.class);
            if (aVar == null) {
                aVar = new com.xunmeng.pinduoduo.timeline.moment_list.c.a();
                aVar.p = !list.isEmpty();
                cH(aVar);
            }
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Moment moment = (Moment) V.next();
                if (moment != null) {
                    ai aiVar = new ai();
                    aiVar.r(moment);
                    cJ(aiVar, MomentDetailSection.class);
                }
            }
            aVar.p = b();
            if (au() == 9) {
                aVar.q = ImString.getString((int) R.string.app_timeline_moments_rec_history_empty_hint);
            }
            aVar.b();
            a();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j, com.xunmeng.pinduoduo.social.common.g.b
    public void e(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, ar, false, 16673).f1422a) {
            return;
        }
        super.e(moment);
        if (moment != null) {
            aD(moment.getBroadcastSn(), this.o);
            aw.f(moment.getBroadcastSn());
        }
        aF();
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.a.a
    public void f(List<Moment> list, boolean z, boolean z2) {
        boolean z3 = false;
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, ar, false, 16652).f1422a && list != null) {
            this.as = true;
            if (z) {
                cK();
            }
            com.xunmeng.pinduoduo.timeline.moment_list.c.a aVar = (com.xunmeng.pinduoduo.timeline.moment_list.c.a) cG(2, com.xunmeng.pinduoduo.timeline.moment_list.c.a.class);
            if (aVar == null) {
                aVar = new com.xunmeng.pinduoduo.timeline.moment_list.c.a();
                aVar.p = !list.isEmpty();
                cH(aVar);
            }
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Moment moment = (Moment) V.next();
                if (moment != null) {
                    ai aiVar = new ai();
                    aiVar.r(moment);
                    cJ(aiVar, MomentDetailSection.class);
                }
            }
            aVar.p = (b() || z2) ? true : true;
            if (au() == 9) {
                aVar.q = ImString.getString((int) R.string.app_timeline_moments_rec_history_empty_hint);
            }
            aVar.b();
            cQ();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, ar, false, 16666);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = p.b((Integer) V.next());
            int itemViewType = getItemViewType(b);
            int w = this.m.w(b);
            if (w >= 0 && w < l.u(this.o)) {
                if (itemViewType != 110038 && itemViewType != 113000) {
                    if (com.xunmeng.pinduoduo.timeline.d.b.a(itemViewType)) {
                        com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, w);
                        if (this.at != null && (aVar instanceof ai)) {
                            Moment moment = ((ai) aVar).u;
                            int indexOf = this.r.indexOf(aVar);
                            if (moment != null && com.xunmeng.pinduoduo.timeline.d.a.b(moment.getType())) {
                                MallMomentTrackable mallMomentTrackable = new MallMomentTrackable(moment, indexOf, this.at.getListId());
                                if (!arrayList.contains(mallMomentTrackable)) {
                                    arrayList.add(mallMomentTrackable);
                                }
                            }
                        }
                    }
                } else {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar2 = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, w);
                    BaseSocialFragment cc2 = cc();
                    if (cc2 != null && (aVar2 instanceof ai)) {
                        int indexOf2 = this.o.indexOf(aVar2);
                        if (itemViewType == 110038) {
                            MomentTrackable momentTrackable = new MomentTrackable(((ai) aVar2).u, cc2.getListId(), indexOf2);
                            if (!arrayList.contains(momentTrackable)) {
                                arrayList.add(momentTrackable);
                            }
                        } else {
                            MomentInteractionActionTrackable momentInteractionActionTrackable = new MomentInteractionActionTrackable(((ai) aVar2).u, b, cc2.getListId());
                            if (!arrayList.contains(momentInteractionActionTrackable)) {
                                arrayList.add(momentInteractionActionTrackable);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public String g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16670);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at).h(g.f23712a).j(null);
        if (TextUtils.isEmpty(str)) {
            return "-1";
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16667);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.m.w(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16665);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int s = this.m.s(i);
        if (s != 952787) {
            return s;
        }
        return v(i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az, com.xunmeng.pinduoduo.social.common.g.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, ar, false, 16662).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(i);
        com.xunmeng.pinduoduo.timeline.new_moments.base.h<?, ?> d = this.cD.d(itemViewType);
        if (d != null && (viewHolder instanceof com.xunmeng.pinduoduo.timeline.new_moments.base.a)) {
            com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar = (com.xunmeng.pinduoduo.timeline.new_moments.base.a) viewHolder;
            aVar.C(this.t);
            d.a(aVar, ak(i), i);
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075gs\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d, viewHolder, Integer.valueOf(itemViewType));
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        BaseMomentListChildFragment baseMomentListChildFragment;
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, ar, false, 16664).f1422a) {
            return;
        }
        super.onBindLoadingFooter(viewHolder);
        if ((viewHolder instanceof LoadingFooterHolder) && (baseMomentListChildFragment = this.at) != null) {
            baseMomentListChildFragment.U().f((LoadingFooterHolder) viewHolder);
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.xunmeng.pinduoduo.timeline.new_moments.base.a, android.support.v7.widget.RecyclerView$ViewHolder] */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az, com.xunmeng.pinduoduo.social.common.g.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, ar, false, 16663);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.h<?, ?> d = this.cD.d(i);
        if (d != null) {
            return d.onCreateCell(cc(), viewGroup, i);
        }
        return onCreateEmptyHolder(viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Moment moment;
        BaseMomentListChildFragment baseMomentListChildFragment;
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16668).f1422a || list.isEmpty()) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof MomentTrackable) {
                MomentTrackable momentTrackable = (MomentTrackable) trackable;
                Moment moment2 = (Moment) momentTrackable.t;
                int i = momentTrackable.idx;
                if (moment2 != null) {
                    moment2.setIdx(i);
                    String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment2).h(e.f23710a).j(com.pushsdk.a.d);
                    if (!TextUtils.isEmpty(str) && !this.cB.contains(str)) {
                        this.cB.add(str);
                    }
                    Context context = (Context) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at).h(f.f23711a).j(null);
                    EventTrackSafetyUtils.Builder b = com.xunmeng.pinduoduo.social.common.util.h.b(context, moment2, true);
                    if (!TextUtils.isEmpty(moment2.getIRec())) {
                        b.append("i_rec", moment2.getIRec());
                    }
                    b.pageElSn(97522).impr().track();
                    if (context != null) {
                        ac(context, moment2);
                    }
                }
            } else if ((trackable instanceof MomentInteractionActionTrackable) && (moment = ((MomentInteractionActionTrackable) trackable).getMoment()) != null && (baseMomentListChildFragment = this.at) != null) {
                com.xunmeng.pinduoduo.social.common.util.h.a(baseMomentListChildFragment.getContext(), moment).pageElSn(7162525).impr().track();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16669).f1422a) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof MallMomentTrackable) {
                MallMomentTrackable mallMomentTrackable = (MallMomentTrackable) trackable;
                Moment moment = (Moment) mallMomentTrackable.t;
                int i = mallMomentTrackable.idx;
                if (moment != null) {
                    moment.setIdx(i);
                    BaseMomentListChildFragment baseMomentListChildFragment = this.at;
                    if (baseMomentListChildFragment != null) {
                        ad(baseMomentListChildFragment.getContext(), moment, trackable.elaspedTime);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int aB(int i) {
        if (i >= 0 && i < l.u(this.o)) {
            return ((com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, i)).d();
        }
        return 0;
    }

    public b(BaseMomentListChildFragment baseMomentListChildFragment) {
        super(baseMomentListChildFragment);
        boolean q = ci.q();
        this.aC = q;
        this.m.i(9999).g(8, this.o).l(8, 952787, new cf.d(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.a.c
            private final b b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.aB(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.a.d

            /* renamed from: a  reason: collision with root package name */
            private final b f23709a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23709a.aA();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23709a = this;
            }
        }).e(q, this).q();
        this.at = baseMomentListChildFragment;
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.b(this.cD);
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.c(this.cD);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aA() {
        if (au() == 4 || au() == 7 || !this.as || !b()) {
            return false;
        }
        return true;
    }
}
