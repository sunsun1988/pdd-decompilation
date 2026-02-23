package com.xunmeng.pinduoduo.friend.adapter;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.ApplicationFragment;
import com.xunmeng.pinduoduo.friend.entity.ApplicationFriendInfoTrackable;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends a {
    private int C;
    private Context D;
    private ap E;
    private aq F;
    private ApplicationFragment.a G;
    private boolean H;
    private ItemFlex I;
    public List<FriendInfo> p;
    public List<FriendInfo> q;

    public g(Context context, aq aqVar, ap apVar, ApplicationFragment.a aVar, boolean z, LifecycleOwner lifecycleOwner) {
        super(context, apVar, aVar, z, lifecycleOwner);
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.C = 0;
        ItemFlex itemFlex = new ItemFlex();
        this.I = itemFlex;
        itemFlex.add(9999).add(1, this.p).add(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.h

            /* renamed from: a  reason: collision with root package name */
            private final g f15356a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15356a.B();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15356a = this;
            }
        }).add(3, this.q).add(9998).build();
        this.F = aqVar;
        this.G = aVar;
        this.D = context;
        this.E = apVar;
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 3 && i != 1) {
            if (i == 2) {
                return com.xunmeng.pinduoduo.friend.j.h.a(viewGroup);
            }
            return null;
        }
        return com.xunmeng.pinduoduo.friend.j.g.g(viewGroup);
    }

    public void r() {
        this.H = true;
        J();
    }

    public void s() {
        this.H = false;
        J();
    }

    public void t(List<FriendInfo> list, List<FriendInfo> list2, int i) {
        this.H = false;
        this.p.clear();
        this.q.clear();
        this.p.addAll(list);
        this.q.addAll(list2);
        this.C = i;
        K();
        notifyDataSetChanged();
    }

    public void u(List<FriendInfo> list, int i) {
        this.H = false;
        CollectionUtils.removeDuplicate(this.p, list);
        this.p.addAll(list);
        this.C = i;
        K();
        notifyDataSetChanged();
    }

    private void J() {
        int positionStart = this.I.getPositionStart(2);
        if (positionStart >= 0 && positionStart < this.I.getCount()) {
            notifyItemChanged(positionStart);
        }
    }

    private void K() {
        boolean z;
        ApplicationFragment.a aVar = this.G;
        if (aVar != null) {
            if (e() == 0) {
                z = true;
            } else {
                z = false;
            }
            aVar.b(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(FriendInfo friendInfo, View view) {
        ap apVar = this.E;
        if (apVar != null) {
            apVar.c(friendInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean B() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.p) <= 0 && this.C <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a
    public int e() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) + com.xunmeng.pinduoduo.aop_defensor.l.u(this.p);
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a, com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int positionStart;
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == 1) {
                    int positionStart2 = b - this.I.getPositionStart(1);
                    if (positionStart2 >= 0 && positionStart2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.p)) {
                        arrayList.add(new ApplicationFriendInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.p, positionStart2), positionStart2));
                    }
                } else if (itemViewType == 3 && (positionStart = b - this.I.getPositionStart(3)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
                    arrayList.add(new ApplicationFriendInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, positionStart), positionStart));
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a
    public void g(FriendInfo friendInfo) {
        if (friendInfo != null) {
            boolean z = false;
            int indexOf = this.q.indexOf(friendInfo);
            PLog.logI("Pdd.ApplicationNewAdapter", "handleFriendList pos " + indexOf, "0");
            boolean z2 = true;
            if (indexOf >= 0) {
                this.q.remove(friendInfo);
                z = true;
            }
            int indexOf2 = this.p.indexOf(friendInfo);
            PLog.logI("Pdd.ApplicationNewAdapter", "unHandleFriendList pos " + indexOf2, "0");
            if (indexOf2 >= 0) {
                this.p.remove(friendInfo);
            } else {
                z2 = z;
            }
            if (z2) {
                notifyDataSetChanged();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.I.getCount();
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a, android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.I.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.g) {
            final com.xunmeng.pinduoduo.friend.j.g gVar = (com.xunmeng.pinduoduo.friend.j.g) viewHolder;
            final FriendInfo friendInfo = null;
            if (getItemViewType(i) == 3) {
                int positionStart = i - this.I.getPositionStart(3);
                if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
                    FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, positionStart);
                    if (positionStart == 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(this.p) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (positionStart != com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) - 1) {
                        z5 = false;
                    }
                    z3 = z4;
                    friendInfo = friendInfo2;
                }
                z3 = false;
                z5 = false;
            } else {
                int positionStart2 = i - this.I.getPositionStart(1);
                if (positionStart2 >= 0 && positionStart2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.p)) {
                    friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.p, positionStart2);
                    if (positionStart2 != com.xunmeng.pinduoduo.aop_defensor.l.u(this.p) - 1) {
                        z5 = false;
                    }
                    z3 = false;
                }
                z3 = false;
                z5 = false;
            }
            if (friendInfo != null) {
                viewHolder.itemView.setTag(friendInfo);
                gVar.i(z5, friendInfo, false);
                if (z3) {
                    gVar.h();
                }
                gVar.c.setOnClickListener(new View.OnClickListener(this, friendInfo) { // from class: com.xunmeng.pinduoduo.friend.adapter.i

                    /* renamed from: a  reason: collision with root package name */
                    private final g f15357a;
                    private final FriendInfo b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f15357a.A(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15357a = this;
                        this.b = friendInfo;
                    }
                });
                gVar.e.setOnClickListener(new View.OnClickListener(friendInfo, gVar) { // from class: com.xunmeng.pinduoduo.friend.adapter.j

                    /* renamed from: a  reason: collision with root package name */
                    private final FriendInfo f15358a;
                    private final com.xunmeng.pinduoduo.friend.j.g b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.social.common.b.f(view.getContext(), com.xunmeng.pinduoduo.friend.i.f.f(r0, this.b.k(this.f15358a)));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15358a = friendInfo;
                        this.b = gVar;
                    }
                });
                gVar.f.setOnClickListener(new View.OnClickListener(this, friendInfo) { // from class: com.xunmeng.pinduoduo.friend.adapter.k

                    /* renamed from: a  reason: collision with root package name */
                    private final g f15359a;
                    private final FriendInfo b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f15359a.y(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15359a = this;
                        this.b = friendInfo;
                    }
                });
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.h) {
            com.xunmeng.pinduoduo.friend.j.h hVar = (com.xunmeng.pinduoduo.friend.j.h) viewHolder;
            aq aqVar = this.F;
            int i2 = this.C;
            boolean z6 = this.H;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.p) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            hVar.b(aqVar, i2, z6, z, z2);
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a, com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof ApplicationFriendInfoTrackable) {
                    ApplicationFriendInfoTrackable applicationFriendInfoTrackable = (ApplicationFriendInfoTrackable) trackable;
                    FriendInfo friendInfo = (FriendInfo) applicationFriendInfoTrackable.t;
                    EventTrackSafetyUtils.with(this.D).pageElSn(2206701).append("item_status", friendInfo.getFriendShipStatus()).append("scid", friendInfo.getScid()).append("item_index", applicationFriendInfoTrackable.idx).impr().track();
                }
            }
        }
    }

    public void v(List<FriendInfo> list) {
        CollectionUtils.removeDuplicate(this.p, list);
        CollectionUtils.removeDuplicate(this.q, list);
        this.q.addAll(list);
        K();
        notifyDataSetChanged();
    }

    public boolean w(FriendInfo friendInfo) {
        if (!this.p.contains(friendInfo) && !this.q.contains(friendInfo)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(FriendInfo friendInfo, View view) {
        ap apVar = this.E;
        if (apVar != null) {
            apVar.b(friendInfo);
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a
    public void h(String str, String str2) {
        boolean z;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            boolean z2 = false;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.p);
            while (true) {
                z = true;
                if (!V.hasNext()) {
                    break;
                }
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (TextUtils.equals(str, friendInfo.getScid())) {
                    friendInfo.setDisplayName(str2);
                    z2 = true;
                    break;
                }
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.q);
            while (true) {
                if (V2.hasNext()) {
                    FriendInfo friendInfo2 = (FriendInfo) V2.next();
                    if (TextUtils.equals(str, friendInfo2.getScid())) {
                        friendInfo2.setDisplayName(str2);
                        break;
                    }
                } else {
                    z = z2;
                    break;
                }
            }
            if (z) {
                notifyDataSetChanged();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a
    protected void i(LifecycleOwner lifecycleOwner) {
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.friend.adapter.ApplicationNewAdapter$1
            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                FriendInfo friendInfo = (FriendInfo) JSONFormatUtils.fromJson(bVar.b, FriendInfo.class);
                if (!com.xunmeng.pinduoduo.friend.i.f.h(friendInfo) && g.this.w(friendInfo)) {
                    int d = bVar.d();
                    if (d == 2 || d == 3 || d == 4 || d == 8) {
                        int indexOf = g.this.p.indexOf(friendInfo);
                        if (indexOf >= 0) {
                            g.this.x((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(g.this.p, indexOf), friendInfo);
                        }
                        int indexOf2 = g.this.q.indexOf(friendInfo);
                        if (indexOf2 >= 0) {
                            g.this.x((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(g.this.q, indexOf2), friendInfo);
                        }
                        g.this.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073vH", "0");
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
        if (e() > 0) {
            loadingFooterHolder.setNoMoreViewText(ImString.get(R.string.app_friend_application_no_more));
        } else {
            loadingFooterHolder.setNoMoreViewText(com.pushsdk.a.d);
        }
    }

    public void x(FriendInfo friendInfo, FriendInfo friendInfo2) {
        friendInfo.setSent(friendInfo2.isSent());
        friendInfo.setFriendInfoState(friendInfo2.getFriendInfoState());
        friendInfo.setFriendShipStatus(friendInfo2.getFriendShipStatus());
        friendInfo.setFriendShipStatusDesc(friendInfo2.getFriendShipStatusDesc());
    }
}
