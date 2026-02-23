package com.xunmeng.pinduoduo.friend.adapter;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendResponse;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendsInfoTrackable;
import com.xunmeng.pinduoduo.friend.j.y;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.FriendState;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ai extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15335a;
    public boolean c;
    public com.xunmeng.pinduoduo.friend.listener.d d;
    private Context k;
    private RecyclerView l;
    private LinearLayoutManager m;
    private GridLayoutManager n;
    private final RecyclerView.e o;
    private ItemFlex q;
    private b r;
    public List<FriendInfo> b = new ArrayList();
    private final DefaultItemAnimator p = new DefaultItemAnimator();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.friend.adapter.ai$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15336a;

        @Override // com.xunmeng.pinduoduo.friend.adapter.ai.b
        public void c(FriendInfo friendInfo, y.a aVar) {
            if (com.android.efix.d.c(new Object[]{friendInfo, aVar}, this, f15336a, false, 6941).f1422a) {
                return;
            }
            SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "add", "friend_list_recommend");
            com.xunmeng.pinduoduo.friend.d.a.b().d(aVar.itemView.getContext(), friendInfo, "FRIEND_PAGE_RECOMMEND_LIST");
        }

        @Override // com.xunmeng.pinduoduo.friend.adapter.ai.b
        public void d(FriendInfo friendInfo, y.a aVar) {
            if (com.android.efix.d.c(new Object[]{friendInfo, aVar}, this, f15336a, false, 6942).f1422a) {
                return;
            }
            SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "ignore", "friend_list_recommend");
            com.xunmeng.pinduoduo.friend.d.a.b().j(aVar.itemView.getContext(), friendInfo, "FRIEND_PAGE_RECOMMEND_LIST");
        }

        @Override // com.xunmeng.pinduoduo.friend.adapter.ai.b
        public void e(FriendInfo friendInfo, y.a aVar) {
            if (com.android.efix.d.c(new Object[]{friendInfo, aVar}, this, f15336a, false, 6943).f1422a) {
                return;
            }
            SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "accept", "friend_list_recommend");
            com.xunmeng.pinduoduo.friend.d.a.b().f(aVar.itemView.getContext(), friendInfo, "FRIEND_PAGE_RECOMMEND_LIST", am.f15340a);
        }

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(Pair pair) {
            if (pair != null) {
                ToastUtil.showCustomToast((String) pair.second);
                if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073vU\u0005\u0007%s", "0", pair);
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void c(FriendInfo friendInfo, y.a aVar);

        void d(FriendInfo friendInfo, y.a aVar);

        void e(FriendInfo friendInfo, y.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public int j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15335a, false, 21904);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.c) {
            return Math.min(u(), 20);
        }
        return Math.min(u(), 10);
    }

    private int t(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15335a, false, 21911);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int positionStart = this.q.getPositionStart(1);
        if (positionStart < 0) {
            return 0;
        }
        return i - positionStart;
    }

    private int u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15335a, false, 21918);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.b);
    }

    private void v(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, f15335a, false, 21926).f1422a || lifecycleOwner == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.friend.adapter.FriendRecommendationAdapter$2
            public static com.android.efix.a efixTag;

            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                if (com.android.efix.d.c(new Object[]{bVar}, this, efixTag, false, 6888).f1422a) {
                    return;
                }
                FriendInfo friendInfo = (FriendInfo) JSONFormatUtils.fromJson(bVar.b, FriendInfo.class);
                if (!com.xunmeng.pinduoduo.friend.i.f.h(friendInfo) && ai.this.b.contains(friendInfo)) {
                    int indexOf = ai.this.b.indexOf(friendInfo);
                    FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(ai.this.b, indexOf);
                    friendInfo2.setFriendShipStatus(friendInfo.getFriendShipStatus());
                    friendInfo2.setFriendShipStatusDesc(friendInfo.getFriendShipStatusDesc());
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073vF\u0005\u0007%s", "0", Integer.valueOf(bVar.d()));
                    int d = bVar.d();
                    if (d != 1) {
                        if (d != 2) {
                            if (d != 6) {
                                if (d != 9) {
                                    return;
                                }
                            } else {
                                int f = ai.this.f(indexOf);
                                if (ai.this.c && com.xunmeng.pinduoduo.aop_defensor.l.u(ai.this.b) > 20) {
                                    FriendInfo remove = ai.this.b.remove(20);
                                    friendInfo2.setFriendInfo(remove);
                                    remove.setFriendInfoState(FriendState.REC_IGNORE.value());
                                    ai.this.notifyItemChanged(f);
                                } else {
                                    friendInfo2.setFriendInfoState(FriendState.REC_IGNORE.value());
                                    ai.this.b.remove(friendInfo2);
                                    if (ai.this.b.isEmpty()) {
                                        ai.this.notifyDataSetChanged();
                                    } else {
                                        ai.this.notifyItemRemoved(f);
                                        ai aiVar = ai.this;
                                        aiVar.notifyItemRangeChanged(f, aiVar.getItemCount() - f);
                                    }
                                }
                                ai.this.e();
                                if (ai.this.d != null && com.xunmeng.pinduoduo.aop_defensor.l.u(ai.this.b) < 25) {
                                    ai.this.d.t(ai.this.b.isEmpty());
                                    return;
                                }
                                return;
                            }
                        } else {
                            friendInfo2.setPass(friendInfo.isPass());
                            ai.this.notifyDataSetChanged();
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073vG\u0005\u0007%s", "0", friendInfo);
                            return;
                        }
                    }
                    friendInfo2.setSent(friendInfo.isSent());
                    ai.this.notifyDataSetChanged();
                }
            }
        });
    }

    public boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15335a, false, 21905);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.c && u() >= 20) {
            if (this.n != this.l.getLayoutManager()) {
                this.l.setItemAnimator(this.o);
                this.l.setLayoutManager(this.n);
                notifyDataSetChanged();
                return true;
            }
        } else if (this.m != this.l.getLayoutManager()) {
            this.l.setItemAnimator(this.p);
            this.l.setLayoutManager(this.m);
            notifyDataSetChanged();
            return true;
        }
        return false;
    }

    public int f(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15335a, false, 21912);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int positionStart = this.q.getPositionStart(1);
        if (positionStart < 0) {
            return 0;
        }
        return i + positionStart;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int t;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f15335a, false, 21921);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b2) == 1 && (t = t(b2)) >= 0 && t < j()) {
                    arrayList.add(new RecommendFriendsInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, t)));
                }
            }
        }
        return arrayList;
    }

    public void g(RecommendFriendResponse recommendFriendResponse, boolean z, boolean z2) {
        if (!com.android.efix.d.c(new Object[]{recommendFriendResponse, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f15335a, false, 21919).f1422a && recommendFriendResponse != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073vX\u0005\u0007%s", "0", Boolean.valueOf(z));
            this.b.clear();
            this.b.addAll(recommendFriendResponse.getList());
            this.c = z2;
            if (e()) {
                return;
            }
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15335a, false, 21910);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (u() == 0) {
            return 0;
        }
        return this.q.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15335a, false, 21907);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.q.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f15335a, false, 21908).f1422a && (viewHolder instanceof y.a)) {
            ((y.a) viewHolder).b((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, t(i)));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f15335a, false, 21906);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (2 == i) {
            return a.b(viewGroup);
        }
        return y.a.a(viewGroup, this.r);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f15335a, false, 21925).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof RecommendFriendsInfoTrackable) {
                    FriendInfo friendInfo = (FriendInfo) ((RecommendFriendsInfoTrackable) trackable).t;
                    EventTrackSafetyUtils.with(this.k).pageElSn(586064).append("p_rec", friendInfo.getpRec().toString()).append("rec_data_id", friendInfo.getRecDataId()).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).impr().track();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f15335a, false, 21927).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public ai(Context context, RecyclerView recyclerView, com.xunmeng.pinduoduo.friend.listener.d dVar, LifecycleOwner lifecycleOwner) {
        ItemFlex itemFlex = new ItemFlex();
        this.q = itemFlex;
        itemFlex.add(2).add(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.aj

            /* renamed from: a  reason: collision with root package name */
            private final ai f15338a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15338a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15338a = this;
            }
        }).add(1, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.ak
            private final ai b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(2).add(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.al

            /* renamed from: a  reason: collision with root package name */
            private final ai f15339a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15339a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15339a = this;
            }
        }).build();
        this.r = new AnonymousClass1();
        this.k = context;
        this.l = recyclerView;
        this.d = dVar;
        this.n = new GridLayoutManager(context, 2, 0, false);
        this.m = new LinearLayoutManager(context, 0, false);
        com.xunmeng.pinduoduo.social.common.a.d dVar2 = new com.xunmeng.pinduoduo.social.common.a.d();
        this.o = dVar2;
        dVar2.setChangeDuration(300L);
        v(lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean h() {
        if (j() == 20) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean i() {
        if (j() == 20) {
            return true;
        }
        return false;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15337a;

        public static a b(ViewGroup viewGroup) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, null, f15337a, true, 6944);
            if (c.f1422a) {
                return (a) c.b;
            }
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0284, viewGroup, false));
        }

        a(View view) {
            super(view);
        }
    }
}
