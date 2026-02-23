package com.xunmeng.pinduoduo.friend.adapter;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendResponse;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendsInfoTrackable;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class an extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public List<FriendInfo> f15341a = new ArrayList(0);
    private Context e;
    private com.xunmeng.pinduoduo.friend.listener.d f;
    private ItemFlex g;

    private void h(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.friend.adapter.FriendRecommendationAdapterV2$1
            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                FriendInfo friendInfo = (FriendInfo) JSONFormatUtils.fromJson(bVar.b, FriendInfo.class);
                if (!com.xunmeng.pinduoduo.friend.i.f.h(friendInfo) && an.this.f15341a.contains(friendInfo)) {
                    FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(an.this.f15341a, an.this.f15341a.indexOf(friendInfo));
                    friendInfo2.setFriendShipStatus(friendInfo.getFriendShipStatus());
                    friendInfo2.setFriendShipStatusDesc(friendInfo.getFriendShipStatusDesc());
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073vB\u0005\u0007%s", "0", Integer.valueOf(bVar.d()));
                }
            }
        });
    }

    private int i(int i) {
        int positionStart = this.g.getPositionStart(1);
        if (positionStart >= 0) {
            return i - positionStart;
        }
        return 0;
    }

    public void b(RecommendFriendResponse recommendFriendResponse) {
        List<FriendInfo> list;
        if (recommendFriendResponse != null) {
            this.f15341a.clear();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(recommendFriendResponse.getList()) > 8) {
                list = recommendFriendResponse.getList().subList(0, 8);
            } else {
                list = recommendFriendResponse.getList();
            }
            this.f15341a.addAll(list);
            notifyDataSetChanged();
        }
    }

    public List<FriendInfo> c() {
        ArrayList arrayList = new ArrayList(0);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f15341a);
        while (V.hasNext()) {
            FriendInfo friendInfo = (FriendInfo) V.next();
            if (friendInfo.isSelected()) {
                arrayList.add(friendInfo);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int i;
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b) == 1 && (i = i(b)) >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f15341a)) {
                    arrayList.add(new RecommendFriendsInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f15341a, i)));
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.g.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.g.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        FriendInfo friendInfo;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if ((trackable instanceof RecommendFriendsInfoTrackable) && (friendInfo = (FriendInfo) ((RecommendFriendsInfoTrackable) trackable).t) != null) {
                    EventTrackSafetyUtils.with(this.e).pageElSn(7549715).append("p_rec", friendInfo.getpRec().toString()).append("rec_data_id", friendInfo.getRecDataId()).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).impr().track();
                }
            }
        }
    }

    public an(Context context, RecyclerView recyclerView, com.xunmeng.pinduoduo.friend.listener.d dVar, LifecycleOwner lifecycleOwner) {
        ItemFlex itemFlex = new ItemFlex();
        this.g = itemFlex;
        itemFlex.add(1, this.f15341a).build();
        this.e = context;
        this.f = dVar;
        h(lifecycleOwner);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 1 && (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.u)) {
            int positionStart = i - this.g.getPositionStart(1);
            List<FriendInfo> list = this.f15341a;
            if (list != null && positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                ((com.xunmeng.pinduoduo.friend.j.u) viewHolder).c((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f15341a, positionStart));
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return com.xunmeng.pinduoduo.friend.j.u.b(viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public List<FriendInfo> d() {
        return this.f15341a;
    }
}
