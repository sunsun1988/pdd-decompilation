package com.xunmeng.pinduoduo.friend.j;

import android.arch.lifecycle.LifecycleOwner;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.adapter.ai;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendResponse;
import com.xunmeng.pinduoduo.friend.j.y;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.FriendState;
import com.xunmeng.pinduoduo.social.common.util.bs;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y extends p {
    private com.xunmeng.pinduoduo.friend.adapter.ai d;
    private com.xunmeng.pinduoduo.friend.listener.d e;
    private final View.OnClickListener f;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ViewHolder {
        private ImageView g;
        private TextView h;
        private TextView i;
        private TextView j;
        private TextView k;
        private ai.b l;

        private void m(FriendInfo friendInfo) {
            this.j.setVisibility(4);
            this.k.setVisibility(4);
            if (friendInfo.getFriendShipStatus() != 5 && friendInfo.getFriendShipStatus() != 1) {
                this.j.setVisibility(0);
                if (friendInfo.isSent()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, ImString.get(R.string.im_btn_add_done));
                    this.j.setClickable(false);
                    this.j.setEnabled(false);
                    return;
                }
                this.j.setEnabled(true);
                this.j.setClickable(true);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, (CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(friendInfo.getFriendShipStatusDesc()).j(ImString.get(R.string.im_btn_add)));
                return;
            }
            this.k.setVisibility(0);
            if (friendInfo.isPass()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, ImString.get(R.string.app_friend_rec_state_be_friend));
                this.k.setClickable(false);
                this.k.setEnabled(false);
                return;
            }
            this.k.setEnabled(true);
            this.k.setClickable(true);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, (CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(friendInfo.getFriendShipStatusDesc()).j(ImString.get(R.string.app_friend_rec_friend_passed)));
        }

        public void b(final FriendInfo friendInfo) {
            if (friendInfo == null) {
                return;
            }
            this.itemView.setTag(friendInfo);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, friendInfo.getDisplayName());
            this.g.setOnClickListener(new View.OnClickListener(this, friendInfo) { // from class: com.xunmeng.pinduoduo.friend.j.ae

                /* renamed from: a  reason: collision with root package name */
                private final y.a f15470a;
                private final FriendInfo b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15470a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15470a = this;
                    this.b = friendInfo;
                }
            });
            m(friendInfo);
            String avatar = friendInfo.getAvatar();
            if (avatar == null) {
                avatar = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).transform(new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), 167772160)).load(avatar).build().into(this.g);
            g.l(friendInfo, this.i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(FriendInfo friendInfo, View view) {
            com.xunmeng.pinduoduo.social.common.b.g(view.getContext(), com.xunmeng.pinduoduo.friend.i.f.g(friendInfo, "10102"), EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(1413807).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track());
        }

        public a(final View view, ai.b bVar) {
            super(view);
            View findViewById = view.findViewById(R.id.pdd_res_0x7f091909);
            this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091bcb);
            this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f090141);
            this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f091129);
            this.l = bVar;
            this.j.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.friend.j.ab

                /* renamed from: a  reason: collision with root package name */
                private final y.a f15467a;
                private final View b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15467a.f(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15467a = this;
                    this.b = view;
                }
            });
            this.k.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.friend.j.ac

                /* renamed from: a  reason: collision with root package name */
                private final y.a f15468a;
                private final View b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15468a.e(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15468a = this;
                    this.b = view;
                }
            });
            findViewById.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.friend.j.ad

                /* renamed from: a  reason: collision with root package name */
                private final y.a f15469a;
                private final View b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15469a.d(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15469a = this;
                    this.b = view;
                }
            });
        }

        public static a a(ViewGroup viewGroup, ai.b bVar) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0273, viewGroup, false), bVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(View view, View view2) {
            if (!com.xunmeng.pinduoduo.util.aa.a() && (view.getTag() instanceof FriendInfo)) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                ai.b bVar = this.l;
                if (bVar != null) {
                    bVar.d(friendInfo, this);
                }
                EventTrackSafetyUtils.with(view2.getContext()).pageElSn(94403).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view, View view2) {
            if (!com.xunmeng.pinduoduo.util.aa.a() && (view.getTag() instanceof FriendInfo)) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                ai.b bVar = this.l;
                if (bVar != null) {
                    bVar.e(friendInfo, this);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(View view, View view2) {
            if (!com.xunmeng.pinduoduo.util.aa.a() && (view.getTag() instanceof FriendInfo)) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                ai.b bVar = this.l;
                if (bVar != null) {
                    bVar.c(friendInfo, this);
                }
                EventTrackSafetyUtils.with(view2.getContext()).pageElSn(99795).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
            }
        }
    }

    private void g(List<FriendInfo> list) {
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (friendInfo == null || friendInfo.getFriendInfoState() == FriendState.REC_IGNORE.value()) {
                    V.remove();
                }
            }
        }
    }

    public void b(RecommendFriendResponse recommendFriendResponse, boolean z, boolean z2, com.xunmeng.pinduoduo.friend.listener.a aVar) {
        if (recommendFriendResponse != null) {
            g(recommendFriendResponse.getList());
            this.d.g(recommendFriendResponse, z, z2);
            if (this.d.getItemCount() > 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073wR", "0");
                l(true);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wT", "0");
            l(false);
            aVar.b();
        }
    }

    private y(View view, ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager, com.xunmeng.pinduoduo.friend.listener.d dVar, LifecycleOwner lifecycleOwner) {
        super(view);
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.j.z

            /* renamed from: a  reason: collision with root package name */
            private final y f15505a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15505a.c(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15505a = this;
            }
        };
        this.f = onClickListener;
        this.e = dVar;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09146a);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090f92);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f09192a), ImString.get(R.string.app_friend_label_recommend_friend_v2));
        view.findViewById(R.id.pdd_res_0x7f090f54).setOnClickListener(onClickListener);
        findViewById.setOnClickListener(onClickListener);
        recyclerView.setNestedScrollingEnabled(true);
        com.xunmeng.pinduoduo.friend.adapter.ai aiVar = new com.xunmeng.pinduoduo.friend.adapter.ai(view.getContext(), recyclerView, dVar, lifecycleOwner);
        this.d = aiVar;
        recyclerView.setAdapter(aiVar);
        com.xunmeng.pinduoduo.friend.adapter.ai aiVar2 = this.d;
        ImpressionTracker impressionTracker = new ImpressionTracker(new ChildRecyclerViewTrackableManager(recyclerView, aiVar2, aiVar2));
        if (childRecyclerViewTrackableStateManager != null) {
            childRecyclerViewTrackableStateManager.init(impressionTracker, recyclerView);
        }
        bs.a(view.getContext(), (ImageView) view.findViewById(R.id.pdd_res_0x7f090ad0));
    }

    public static y a(ViewGroup viewGroup, ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager, com.xunmeng.pinduoduo.friend.listener.d dVar, LifecycleOwner lifecycleOwner) {
        return new y(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0276, viewGroup, false), childRecyclerViewTrackableStateManager, dVar, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        com.xunmeng.pinduoduo.social.common.b.i(view.getContext(), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(aa.f15466a).j(com.pushsdk.a.d), NewEventTrackerUtils.with(view.getContext()).click().pageElSn(99794).click().track());
    }
}
