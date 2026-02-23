package com.xunmeng.pinduoduo.friend.adapter;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.ContactFriendsFragment;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendsInfoTrackable;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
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
public class n extends BaseLoadingListAdapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public b f15363a;
    public boolean b;
    public boolean c;
    public boolean d;
    private final List<FriendInfo> l;
    private OnFriendsItemClickListener<FriendInfo> m;
    private final List<SideBarIndex.IBarIndex> n;
    private Context o;
    private Fragment p;
    private String q;
    private String r;
    private ContactFriendsFragment.a s;
    private final ItemFlex t;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ViewHolder {
        public static a a(ViewGroup viewGroup, int i) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0264, viewGroup, false), i);
        }

        private a(View view, int i) {
            super(view);
            ((FlexibleTextView) view.findViewById(R.id.tv_title)).setText(ImString.getString(R.string.app_friend_contact_first_time_tip_text, Integer.valueOf(i)));
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(List<SideBarIndex.IBarIndex> list);
    }

    private void u() {
        this.n.clear();
        int positionStart = this.t.getPositionStart(3);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.l); i++) {
            SideBarIndex.CharBarIndex charBarIndex = new SideBarIndex.CharBarIndex(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i)).getPinyin());
            if (!this.n.contains(charBarIndex)) {
                charBarIndex.setFirstPos(positionStart + i);
                this.n.add(charBarIndex);
            }
        }
        b bVar = this.f15363a;
        if (bVar != null) {
            bVar.a(this.n);
        }
    }

    public void e(boolean z, String str, String str2) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        this.q = str;
        this.r = str2;
        u();
        notifyDataSetChanged();
    }

    public int f() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.l);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int positionStart;
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b2) == 3 && (positionStart = b2 - this.t.getPositionStart(3)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.l)) {
                    arrayList.add(new RecommendFriendsInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, positionStart)));
                }
            }
        }
        return arrayList;
    }

    public void g(List<FriendInfo> list, boolean z) {
        this.d = z;
        this.l.clear();
        this.l.addAll(list);
        h();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.t.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int i2;
        int positionStart = this.t.getPositionStart(3);
        if (this.t.getItemViewType(i) == 3 && (i2 = i - positionStart) >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.l)) {
            if (TextUtils.isEmpty(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, i2)).getScid())) {
                return 5;
            }
            return 4;
        }
        return this.t.getItemViewType(i);
    }

    public SideBarIndex.IBarIndex i(int i) {
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.n) - 1; u >= 0; u--) {
            SideBarIndex.IBarIndex iBarIndex = (SideBarIndex.IBarIndex) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, u);
            if (i >= iBarIndex.getFirstPos()) {
                return iBarIndex;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_friend").f();
        f.putBoolean("contact_tip_cell_never_close" + com.aimi.android.common.auth.b.g(), false);
        this.c = false;
        u();
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        boolean z;
        boolean z2;
        int positionStart = i - this.t.getPositionStart(3);
        if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.k) {
            com.xunmeng.pinduoduo.friend.j.k kVar = (com.xunmeng.pinduoduo.friend.j.k) viewHolder;
            SideBarIndex.IBarIndex i3 = i(i);
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, positionStart);
            if (!v(i + 1) && positionStart != f() - 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            kVar.d(friendInfo, z2, v(i), i3, this.m);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.l) {
            com.xunmeng.pinduoduo.friend.j.l lVar = (com.xunmeng.pinduoduo.friend.j.l) viewHolder;
            SideBarIndex.IBarIndex i4 = i(i);
            FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, positionStart);
            if (!v(i + 1) && positionStart != f() - 1) {
                z = false;
            } else {
                z = true;
            }
            lVar.e(friendInfo2, z, v(i), i4, this.m);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.aq) {
            TextView textView = ((com.xunmeng.pinduoduo.friend.j.aq) viewHolder).f15478a;
            if (this.l.isEmpty()) {
                i2 = R.string.app_friend_contact_empty_permission_tip_text;
            } else {
                i2 = R.string.app_friend_contact_permission_tip_text_v2;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i2));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof RecommendFriendsInfoTrackable) {
                    EventTrackSafetyUtils.with(this.o).pageElSn(2256424).append("scid", ((FriendInfo) ((RecommendFriendsInfoTrackable) trackable).t).getScid()).impr().track();
                }
            }
        }
    }

    public n(Fragment fragment, OnFriendsItemClickListener<FriendInfo> onFriendsItemClickListener, ContactFriendsFragment.a aVar) {
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        this.n = new ArrayList();
        ItemFlex itemFlex = new ItemFlex();
        this.t = itemFlex;
        itemFlex.add(9999).add(6, new ICondition() { // from class: com.xunmeng.pinduoduo.friend.adapter.n.3
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return n.this.c;
            }
        }).add(8, new ICondition() { // from class: com.xunmeng.pinduoduo.friend.adapter.n.2
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (n.this.b && !n.this.c) {
                    return true;
                }
                return false;
            }
        }).add(7, new ICondition() { // from class: com.xunmeng.pinduoduo.friend.adapter.n.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (n.this.d && n.this.f() > 0) {
                    return true;
                }
                return false;
            }
        }).add(3, arrayList).add(9998).build();
        this.o = fragment.getContext();
        this.p = fragment;
        this.m = onFriendsItemClickListener;
        this.s = aVar;
    }

    private boolean v(int i) {
        SideBarIndex.IBarIndex i2 = i(i);
        if (i2 != null && i2.getFirstPos() == i) {
            return true;
        }
        return false;
    }

    public void h() {
        u();
        if (this.m != null) {
            this.s.b(this.l.isEmpty());
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        String str;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0917a5) {
            com.xunmeng.pinduoduo.friend.i.g.a(true);
            this.b = false;
            u();
            notifyDataSetChanged();
        } else if (id == R.id.pdd_res_0x7f091bab) {
            RouterService routerService = RouterService.getInstance();
            Context context = view.getContext();
            if (TextUtils.isEmpty(this.q)) {
                str = com.xunmeng.pinduoduo.friend.constant.a.x();
            } else {
                str = this.q;
            }
            routerService.builder(context, str).x(1234, this.p).r();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
        if (f() > 0) {
            loadingFooterHolder.setNoMoreViewText(ImString.get(R.string.app_friend_application_no_more));
        } else {
            loadingFooterHolder.setNoMoreViewText(com.pushsdk.a.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        switch (i) {
            case 4:
                return com.xunmeng.pinduoduo.friend.j.k.b(viewGroup);
            case 5:
                return com.xunmeng.pinduoduo.friend.j.l.c(viewGroup);
            case 6:
                return com.xunmeng.pinduoduo.friend.j.aq.b(viewGroup, new com.xunmeng.pinduoduo.friend.listener.b(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.o
                    private final n b;

                    @Override // com.xunmeng.pinduoduo.friend.listener.b
                    public void a() {
                        this.b.k();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            case 7:
                return a.a(viewGroup, f());
            case 8:
                com.xunmeng.pinduoduo.friend.j.j b2 = com.xunmeng.pinduoduo.friend.j.j.b(viewGroup, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.p

                    /* renamed from: a  reason: collision with root package name */
                    private final n f15367a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f15367a.j(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15367a = this;
                    }
                });
                if (!TextUtils.isEmpty(this.r)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(b2.f15488a, this.r);
                }
                return b2;
            default:
                return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
