package com.xunmeng.pinduoduo.friend.adapter;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.adapter.ar;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendsInfoTrackable;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver;
import com.xunmeng.pinduoduo.timeline.a.c;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ar extends BaseLoadingListAdapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public final List<FriendInfo> f15342a = new ArrayList();
    public boolean b;
    public boolean c;
    public com.xunmeng.pinduoduo.friend.listener.d d;
    private Context n;
    private com.xunmeng.pinduoduo.friend.j.aq o;
    private a p;
    private boolean q;
    private ItemFlex r;
    private b s;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void b();

        void c();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public FlexibleTextView f15346a;

        public static c b(ViewGroup viewGroup) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0278, viewGroup, false));
        }

        private c(View view) {
            super(view);
            this.f15346a = (FlexibleTextView) view.findViewById(R.id.tv_title);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return com.xunmeng.pinduoduo.friend.j.ar.c(viewGroup);
        }
        if (i == 5) {
            return c.b(viewGroup);
        }
        if (i == 2) {
            com.xunmeng.pinduoduo.friend.j.al e = com.xunmeng.pinduoduo.friend.j.al.e(viewGroup);
            com.xunmeng.pinduoduo.aop_defensor.l.O(e.f15476a, ImString.get(R.string.im_msg_empty_recommend));
            e.f15476a.setTextColor(-10987173);
            e.f15476a.setTextSize(1, 16.0f);
            IconView iconView = e.b;
            if (iconView != null) {
                iconView.setTextSize(1, 80.0f);
                iconView.setText(R.string.app_recommend_friend_empty_icon);
            }
            e.f();
            e.c.setPadding(0, 0, 0, ScreenUtil.dip2px(30.0f));
            return e;
        } else if (i == 3) {
            com.xunmeng.pinduoduo.friend.j.aq b2 = com.xunmeng.pinduoduo.friend.j.aq.b(viewGroup, new com.xunmeng.pinduoduo.friend.listener.b(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.au
                private final ar b;

                @Override // com.xunmeng.pinduoduo.friend.listener.b
                public void a() {
                    this.b.l();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            this.o = b2;
            return b2;
        } else if (i == 4) {
            a a2 = a.a(viewGroup, this.s);
            this.p = a2;
            return a2;
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ViewHolder {
        a(View view, final b bVar) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09196e);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_friend_recommentation_contact_guide_text));
            com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.tv_title), ImString.get(R.string.app_friend_recommentation_contact_friend_guide_title));
            ((ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090473)).setOnClickListener(new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.friend.adapter.ax

                /* renamed from: a  reason: collision with root package name */
                private final ar.b f15348a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15348a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15348a = bVar;
                }
            });
            textView.setOnClickListener(new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.friend.adapter.ay

                /* renamed from: a  reason: collision with root package name */
                private final ar.b f15349a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15349a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15349a = bVar;
                }
            });
            ((TextView) view.findViewById(R.id.pdd_res_0x7f091909)).setOnClickListener(new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.friend.adapter.az

                /* renamed from: a  reason: collision with root package name */
                private final ar.b f15350a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15350a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15350a = bVar;
                }
            });
            ViewGroup.LayoutParams layoutParams = ((RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913c9)).getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = ScreenUtil.dip2px(56.0f);
            layoutParams.height = ScreenUtil.dip2px(56.0f);
        }

        public static a a(ViewGroup viewGroup, b bVar) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0277, viewGroup, false), bVar);
        }
    }

    private void v() {
        com.xunmeng.pinduoduo.timeline.a.c cVar = new com.xunmeng.pinduoduo.timeline.a.c(this.n);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.b_0");
        cVar.f22910a = new c.a(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.av
            private final ar b;

            @Override // com.xunmeng.pinduoduo.timeline.a.c.a
            public void a() {
                this.b.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        cVar.show();
    }

    private void w() {
        com.xunmeng.pinduoduo.social.common.util.o.a(new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.aw
            private final ar c;

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                this.c.i(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = this;
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        });
    }

    /* renamed from: e */
    public int m() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f15342a);
    }

    public void f(List<FriendInfo> list, boolean z) {
        if (z) {
            this.f15342a.clear();
        }
        if (list != null) {
            this.f15342a.addAll(list);
        }
        CollectionUtils.removeDuplicate(this.f15342a);
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int positionStart;
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b2) == 1 && (positionStart = b2 - this.r.getPositionStart(1)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f15342a)) {
                    arrayList.add(new RecommendFriendsInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f15342a, positionStart)));
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.r.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.r.getItemViewType(i);
    }

    public void h() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putBoolean("is_recommend_card_open_contact_permission" + com.aimi.android.common.auth.b.g(), true);
        this.c = false;
        this.p = null;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(boolean z) {
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wL", "0");
            h();
            com.xunmeng.pinduoduo.social.common.b.a(this.n, 10102);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wM", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j() {
        if (com.xunmeng.pinduoduo.util.x.a(this.n)) {
            w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_friend").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putBoolean("recommend_tip_cell_never_close" + com.aimi.android.common.auth.b.g(), false);
        this.b = false;
        this.o = null;
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        a aVar;
        com.xunmeng.pinduoduo.friend.j.aq aqVar;
        if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.ar) {
            com.xunmeng.pinduoduo.friend.j.ar arVar = (com.xunmeng.pinduoduo.friend.j.ar) viewHolder;
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f15342a, i - this.r.getPositionStart(1));
            if (friendInfo != null) {
                arVar.d(friendInfo);
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.al) {
            if (viewHolder.itemView.getContext() == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073vQ", "0");
                return;
            }
            com.xunmeng.pinduoduo.friend.j.al alVar = (com.xunmeng.pinduoduo.friend.j.al) viewHolder;
            int displayHeight = ScreenUtil.getDisplayHeight(viewHolder.itemView.getContext()) - ((int) viewHolder.itemView.getContext().getResources().getDimension(R.dimen.pdd_res_0x7f0800e5));
            if (this.b && (aqVar = this.o) != null) {
                displayHeight -= aqVar.itemView.getMeasuredHeight();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073vR\u0005\u0007%s", "0", Integer.valueOf(this.o.itemView.getMeasuredHeight()));
            }
            if (this.c && (aVar = this.p) != null) {
                displayHeight -= aVar.itemView.getMeasuredHeight();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073wc\u0005\u0007%s", "0", Integer.valueOf(this.p.itemView.getMeasuredHeight()));
            }
            alVar.itemView.getLayoutParams().height = displayHeight;
        } else if (viewHolder instanceof c) {
            FlexibleTextView flexibleTextView = ((c) viewHolder).f15346a;
            if (this.q) {
                i2 = R.string.app_friend_recommentation_guide_has_contact_text;
            } else {
                i2 = R.string.app_friend_recommentation_guide_no_contact_text;
            }
            flexibleTextView.setText(ImString.get(i2));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof RecommendFriendsInfoTrackable) {
                    FriendInfo friendInfo = (FriendInfo) ((RecommendFriendsInfoTrackable) trackable).t;
                    EventTrackSafetyUtils.with(this.n).pageElSn(521113).append("p_rec", friendInfo.getpRec().toString()).append("rec_data_id", friendInfo.getRecDataId()).append("pmkt", friendInfo.getPmkt()).append("scid", friendInfo.getScid()).impr().track();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00fa, code lost:
        if (com.xunmeng.pinduoduo.social.common.util.y.f() != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ar(android.content.Context r5, com.xunmeng.pinduoduo.friend.listener.d r6, android.arch.lifecycle.LifecycleOwner r7) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.friend.adapter.ar.<init>(android.content.Context, com.xunmeng.pinduoduo.friend.listener.d, android.arch.lifecycle.LifecycleOwner):void");
    }

    private void t(LifecycleOwner lifecycleOwner) {
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.friend.adapter.RecommendationAdapter$3
            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                FriendInfo friendInfo = (FriendInfo) JSONFormatUtils.fromJson(bVar.b, FriendInfo.class);
                if (!com.xunmeng.pinduoduo.friend.i.f.h(friendInfo) && ar.this.f15342a.contains(friendInfo)) {
                    FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(ar.this.f15342a, ar.this.f15342a.indexOf(friendInfo));
                    int d = bVar.d();
                    if (d != 1) {
                        if (d != 2) {
                            if (d != 6) {
                                if (d != 9) {
                                    return;
                                }
                            } else {
                                ar.this.f15342a.remove(friendInfo);
                                ar.this.notifyDataSetChanged();
                                if (com.xunmeng.pinduoduo.aop_defensor.l.u(ar.this.f15342a) < 10 && ar.this.d != null) {
                                    ar.this.d.t(ar.this.f15342a.isEmpty());
                                    return;
                                }
                                return;
                            }
                        } else {
                            friendInfo2.setPass(true);
                            ar.this.notifyDataSetChanged();
                            return;
                        }
                    }
                    friendInfo2.setSent(friendInfo.isSent());
                    if (AbTest.instance().isFlowControl("ab_friend_enable_setPass_6180", true)) {
                        friendInfo2.setPass(friendInfo.isPass());
                    }
                    ar.this.notifyDataSetChanged();
                }
            }
        });
    }

    private boolean u() {
        return com.xunmeng.pinduoduo.social.common.util.o.c();
    }

    public void g() {
        if (u()) {
            v();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wn", "0");
        h();
        com.xunmeng.pinduoduo.social.common.b.a(this.n, 10102);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k() {
        if (m() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.f15342a) > 0) {
            loadingFooterHolder.setNoMoreViewText(ImString.get(R.string.app_friend_application_no_more));
        } else {
            loadingFooterHolder.setNoMoreViewText(com.pushsdk.a.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
