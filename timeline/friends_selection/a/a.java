package com.xunmeng.pinduoduo.timeline.friends_selection.a;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.search.SelectorExtraUserInfo;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import com.xunmeng.pinduoduo.social.common.util.bv;
import com.xunmeng.pinduoduo.timeline.entity.FriendInfoTrackable;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import com.xunmeng.pinduoduo.timeline.friends_selection.Consts;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.social.common.c implements ITrack {
    private boolean E;
    private boolean F;
    private boolean G;
    private List<FriendInfo> H;
    private List<FriendInfo> I;
    private List<FriendInfo> J;
    private List<FriendInfo> K;
    private List<FriendInfo> L;
    private FriendsSelectorViewModel M;
    private final com.xunmeng.pinduoduo.timeline.friends_selection.f.a N;
    private final List<com.xunmeng.pinduoduo.timeline.friends_selection.c.a> O;
    private final SideBarIndex.DrawableBarIndex P;
    private final View.OnClickListener Q;

    private boolean X(int i) {
        return i != 3 && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M).h(h.f23149a).h(i.f23150a).h(j.f23151a).j(false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(com.xunmeng.pinduoduo.timeline.friends_selection.c.a aVar, View view) {
        aVar.f = false;
        n(this.b);
        notifyDataSetChanged();
    }

    public void u() {
        this.F = true;
    }

    private void R(com.xunmeng.pinduoduo.social.common.i.a aVar) {
        aVar.k.setVisibility(0);
        W(true, aVar.j);
        com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.l, 0);
        aVar.j.setTextColor(450899492);
    }

    private void S(com.xunmeng.pinduoduo.social.common.i.a aVar, SelectorExtraUserInfo selectorExtraUserInfo) {
        aVar.k.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.l, 0);
        if (!TextUtils.isEmpty(selectorExtraUserInfo.getNotSelectReason())) {
            aVar.m.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.m, selectorExtraUserInfo.getNotSelectReason());
        }
        aVar.j.setText(ImString.get(R.string.app_timeline_icon_unable_selected));
        aVar.j.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#e0e0e0"));
    }

    private void T() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bV", "0");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            FriendInfo friendInfo = (FriendInfo) V.next();
            TimelineFriend.PinyinEntity pinyinEntity = null;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(friendInfo.getDisplayNamePinyin()) > 0) {
                pinyinEntity = (TimelineFriend.PinyinEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(friendInfo.getDisplayNamePinyin(), 0);
            }
            char c = '#';
            if (pinyinEntity != null && com.xunmeng.pinduoduo.aop_defensor.l.u(pinyinEntity.getPinyin()) > 0 && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(pinyinEntity.getPinyin(), 0))) {
                c = ((String) com.xunmeng.pinduoduo.aop_defensor.l.y(pinyinEntity.getPinyin(), 0)).charAt(0);
            }
            if (bv.b(c)) {
                friendInfo.setPinyin(String.valueOf(c).toUpperCase());
            } else {
                friendInfo.setPinyin("#");
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) > 0) {
            Collections.sort(this.b, g.f23148a);
        }
        PLog.logI("Pdd.FriendsSelectorAdapter", "sort cost: " + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
    }

    private boolean U(List<FriendInfo> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bY", "0");
        this.E = true;
        if (list != null && !this.b.equals(list)) {
            t(list);
            this.b.clear();
            this.b.addAll(list);
            T();
            return true;
        }
        return false;
    }

    private void V() {
        FriendsSelectorViewModel friendsSelectorViewModel = this.M;
        if (friendsSelectorViewModel != null) {
            friendsSelectorViewModel.C();
        }
    }

    private void W(boolean z, TextView textView) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_icon_selected));
            textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24"));
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_icon_not_selected));
        textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E0E0E0"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(View view) {
        String i = this.M.i();
        Intent intent = new Intent("android.intent.action.SENDTO", com.xunmeng.pinduoduo.aop_defensor.r.a("smsto:"));
        if (i == null) {
            i = com.pushsdk.a.d;
        }
        intent.putExtra("sms_body", i);
        com.xunmeng.pinduoduo.sa.aop.b.a(this.f21779a, intent, "com.xunmeng.pinduoduo.timeline.friends_selection.a.a_5#lambda$makeCustomItemStyle$2$a_5");
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int positionStart;
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == 50) {
                    int o = o(b);
                    if (o >= 0 && o < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                        arrayList.add(new FriendInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, o)));
                    }
                } else if (itemViewType == 10 && (positionStart = b - this.e.getPositionStart(10)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.K)) {
                    arrayList.add(new FriendInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.K, positionStart)));
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.social.common.c
    protected void g(com.xunmeng.pinduoduo.social.common.i.a aVar, FriendInfo friendInfo) {
        float f;
        boolean z = false;
        if (this.M.b().getValue() == Consts.SelectStatus.SINGLE) {
            aVar.j.setVisibility(8);
        } else {
            aVar.j.setVisibility(0);
        }
        aVar.s();
        SelectorExtraUserInfo selectorExtraUserInfo = (SelectorExtraUserInfo) com.xunmeng.pinduoduo.aop_defensor.l.L(this.M.m(), friendInfo.getScid());
        if (this.M.q().contains(friendInfo.getScid())) {
            R(aVar);
        } else if (selectorExtraUserInfo != null && selectorExtraUserInfo.isUnSelectGrayStyle()) {
            S(aVar, selectorExtraUserInfo);
        } else if (this.M.n().contains(friendInfo)) {
            R(aVar);
        } else {
            W(this.L.contains(friendInfo), aVar.j);
            aVar.d.setOnClickListener(this.Q);
        }
        if (friendInfo.isUnmatched()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.n, 0);
            if (ScreenUtil.getDisplayWidth(this.f21779a) < ScreenUtil.dip2px(360.0f)) {
                z = true;
            }
            TextView textView = aVar.o;
            if (z) {
                f = 11.0f;
            } else {
                f = 13.0f;
            }
            textView.setTextSize(1, f);
            aVar.n.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.c
                private final a b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.B(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.n, 8);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c
    protected RecyclerView.ViewHolder h(ViewGroup viewGroup, int i) {
        if (i != 10 && i != 13 && i != 14) {
            return null;
        }
        return com.xunmeng.pinduoduo.social.common.i.a.r(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0194  */
    @Override // com.xunmeng.pinduoduo.social.common.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void i(android.support.v7.widget.RecyclerView.ViewHolder r17, int r18) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.friends_selection.a.a.i(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // com.xunmeng.pinduoduo.social.common.c
    protected int k() {
        return this.e.getPositionStart(13);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c
    protected void l() {
        boolean z;
        this.d.addAll(this.N.b(this.e.getPositionStart(13)));
        int positionStart = this.e.getPositionStart(10);
        if (this.e.getPositionEnd(10) - positionStart > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.P.setFirstPos(positionStart);
            this.d.add(this.P);
        }
    }

    public boolean r() {
        if (this.K.isEmpty() && this.b.isEmpty()) {
            return false;
        }
        return true;
    }

    public void s(FriendsSelectorViewModel friendsSelectorViewModel) {
        this.M = friendsSelectorViewModel;
        if (friendsSelectorViewModel != null) {
            this.I = friendsSelectorViewModel.u();
            this.L = friendsSelectorViewModel.g();
        }
        ItemFlex add = this.e.add(14, this.J);
        com.xunmeng.pinduoduo.timeline.friends_selection.f.a aVar = this.N;
        aVar.getClass();
        add.add(13, e.b(aVar)).add(10, this.K).add(50, this.b).add(51, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.f

            /* renamed from: a  reason: collision with root package name */
            private final a f23147a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23147a.z();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23147a = this;
            }
        }).addOrType(9998, 51).build();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof FriendInfoTrackable) {
                    EventTrackSafetyUtils.with(this.f21779a).pageElSn(2489439).append("scid", ((FriendInfo) ((FriendInfoTrackable) trackable).t).getScid()).append("friends_type", 1).impr().track();
                }
            }
        }
    }

    public void v(List<FriendInfo> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bX", "0");
        if (this.F) {
            this.H = list;
            this.G = true;
            return;
        }
        if (U(list)) {
            n(this.b);
        }
        notifyDataSetChanged();
    }

    public void w(List<FriendInfo> list, List<FriendInfo> list2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cu", "0");
        this.F = false;
        if (this.G) {
            U(this.H);
            this.G = false;
            this.H = null;
        }
        this.K.clear();
        this.J.clear();
        this.I.clear();
        this.K.addAll(list);
        this.J.addAll(list2);
        this.I.addAll(list);
        this.I.addAll(list2);
        n(this.b);
        V();
        notifyDataSetChanged();
    }

    public void x(List<com.xunmeng.pinduoduo.timeline.friends_selection.c.a> list) {
        FriendsSelectorViewModel friendsSelectorViewModel = this.M;
        if (friendsSelectorViewModel != null) {
            friendsSelectorViewModel.t(list);
        }
        this.O.clear();
        this.O.addAll(list);
    }

    public void y(FriendInfo friendInfo) {
        int indexOf = this.b.indexOf(friendInfo);
        int positionStart = this.e.getPositionStart(50);
        if (indexOf != -1 && positionStart >= 0) {
            notifyItemChanged(positionStart + indexOf);
        }
        int indexOf2 = this.K.indexOf(friendInfo);
        int positionStart2 = this.e.getPositionStart(10);
        if (indexOf2 != -1 && positionStart2 >= 0) {
            notifyItemChanged(positionStart2 + indexOf2);
        }
        int indexOf3 = this.J.indexOf(friendInfo);
        int positionStart3 = this.e.getPositionStart(14);
        if (indexOf3 != -1 && positionStart3 >= 0) {
            notifyItemChanged(positionStart3 + indexOf3);
        }
        List<Integer> d = this.N.d(friendInfo);
        int positionStart4 = this.e.getPositionStart(13);
        if (positionStart4 >= 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
            while (V.hasNext()) {
                notifyItemChanged(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next()) + positionStart4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean z() {
        if (this.b.isEmpty() && this.E && this.K.isEmpty() && this.J.isEmpty()) {
            return true;
        }
        return false;
    }

    public a(Context context) {
        super(context);
        this.E = false;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.O = arrayList;
        this.P = new SideBarIndex.DrawableBarIndex(R.drawable.pdd_res_0x7f07045e, ImString.getString((int) R.string.app_timeline_moment_chat_forward_index_title_v2));
        this.Q = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f23146a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23146a.C(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23146a = this;
            }
        };
        this.N = new com.xunmeng.pinduoduo.timeline.friends_selection.f.a(arrayList);
    }

    public static void t(List<FriendInfo> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            FriendInfo friendInfo = (FriendInfo) V.next();
            if (friendInfo == null || TextUtils.isEmpty(friendInfo.getScid()) || TextUtils.isEmpty(friendInfo.getAvatar()) || TextUtils.isEmpty(friendInfo.getDisplayName())) {
                V.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view) {
        if (view.getTag() instanceof FriendInfo) {
            final FriendInfo friendInfo = (FriendInfo) view.getTag();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(friendInfo) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.k
                private final FriendInfo b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((FriendsSelectorViewModel) obj).c().setValue(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = friendInfo;
                }
            });
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2489439).append("scid", friendInfo.getScid()).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.c
    protected void j(com.xunmeng.pinduoduo.social.common.i.b bVar) {
        super.j(bVar);
        String j = this.M.j();
        if (TextUtils.isEmpty(j)) {
            j = ImString.getString((int) R.string.app_timeline_friend_selector_empty_data_hint_default);
        }
        bVar.c(j);
    }

    @Override // com.xunmeng.pinduoduo.social.common.c, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) super.onCreateLoadingFooter(viewGroup);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) loadingFooterHolder.itemView.getLayoutParams();
        marginLayoutParams.height = ScreenUtil.dip2px(30.0f);
        marginLayoutParams.topMargin = 0;
        loadingFooterHolder.footerLinearLayout.setLayoutParams(marginLayoutParams);
        loadingFooterHolder.setNoMoreViewText(" ");
        return loadingFooterHolder;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
