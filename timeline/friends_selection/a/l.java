package com.xunmeng.pinduoduo.timeline.friends_selection.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.search.SelectorExtraUserInfo;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import com.xunmeng.pinduoduo.timeline.friends_selection.Consts;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l extends BaseLoadingListAdapter {

    /* renamed from: a  reason: collision with root package name */
    protected List<SideBarIndex.IBarIndex> f23152a;
    public boolean b;
    protected ItemFlex c;
    private final List<FriendInfo> p;
    private final List<FriendInfo> q;
    private final List<FriendInfo> r;
    private final List<FriendInfo> s;
    private final List<FriendInfo> t;
    private boolean u;
    private String v;
    private FriendsSelectorViewModel w;
    private final View.OnClickListener x;
    private final ITimelineFriendsInternalService y;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class a extends SimpleHolder<Boolean> {
        private TextView c;
        private TextView d;

        public static a a(ViewGroup viewGroup) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0697, viewGroup, false));
        }

        a(View view) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0909be);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091b20);
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: b */
        public void bindData(Boolean bool) {
            super.bindData(bool);
            if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                this.c.setRotation(-90.0f);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, ImString.getString((int) R.string.app_timeline_selector_search_result_less));
                return;
            }
            this.c.setRotation(90.0f);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, ImString.getString((int) R.string.app_timeline_selector_search_result_more));
        }
    }

    private int D(boolean z, boolean z2) {
        if (z && z2) {
            return 0;
        }
        if (z) {
            return -1;
        }
        return z2 ? 1 : 0;
    }

    private void E(com.xunmeng.pinduoduo.social.common.i.a aVar, FriendInfo friendInfo, String str, int i, boolean z) {
        String str2;
        if (i == 0 && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.g, str);
            aVar.f.setVisibility(0);
        } else {
            aVar.f.setVisibility(8);
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.e, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.e, 0);
        }
        if (this.w.b().getValue() == Consts.SelectStatus.SINGLE) {
            aVar.j.setVisibility(8);
        } else {
            aVar.j.setVisibility(0);
        }
        aVar.t(friendInfo);
        if (friendInfo.getChatType() == 4) {
            str2 = ImString.getString((int) R.string.app_social_common_official_tag);
        } else {
            str2 = null;
        }
        aVar.u(str2, friendInfo.getUserTag());
        aVar.s();
        if (friendInfo.isStickTop()) {
            aVar.d.getRender().as().f(-526345).o();
        }
        SelectorExtraUserInfo selectorExtraUserInfo = (SelectorExtraUserInfo) com.xunmeng.pinduoduo.aop_defensor.l.L(this.w.m(), friendInfo.getScid());
        if (this.w.q().contains(friendInfo.getScid())) {
            H(aVar);
        } else if (selectorExtraUserInfo != null && selectorExtraUserInfo.isUnSelectGrayStyle()) {
            G(aVar, selectorExtraUserInfo);
        } else if (this.w.n().contains(friendInfo)) {
            H(aVar);
        } else {
            I(this.w.g().contains(friendInfo), aVar.j);
            aVar.d.setOnClickListener(this.x);
        }
        F(aVar.b, com.pushsdk.a.d, friendInfo.getDisplayName(), friendInfo.getMatchedWord().getMatchedDisplayWord());
        if (!TextUtils.equals(friendInfo.getNickname(), friendInfo.getDisplayName())) {
            F(aVar.i, ImString.getString((int) R.string.app_timeline_moment_chat_nick_name_text), friendInfo.getNickname(), friendInfo.getMatchedWord().getMatchedNicknameWord());
        }
    }

    public void f(String str, List<FriendInfo> list) {
        this.u = false;
        this.v = str;
        this.r.clear();
        this.s.clear();
        this.p.clear();
        this.q.clear();
        this.t.clear();
        if (list == null) {
            notifyDataSetChanged();
            return;
        }
        CollectionUtils.removeDuplicate(list);
        if (this.b) {
            this.t.addAll(list);
            B(this.t);
        } else {
            a.b.h(list).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.q
                private final l b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.j((FriendInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            if (z()) {
                this.u = true;
            }
            B(this.r);
            B(this.s);
            B(this.q);
        }
        g();
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public int o() {
        if (this.u) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.r);
        }
        return Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(this.r), 5);
    }

    private void G(com.xunmeng.pinduoduo.social.common.i.a aVar, SelectorExtraUserInfo selectorExtraUserInfo) {
        aVar.k.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.l, 0);
        if (!TextUtils.isEmpty(selectorExtraUserInfo.getNotSelectReason())) {
            aVar.m.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.m, selectorExtraUserInfo.getNotSelectReason());
        }
        aVar.j.setText(ImString.get(R.string.app_timeline_icon_unable_selected));
        aVar.j.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#e0e0e0"));
    }

    private void H(com.xunmeng.pinduoduo.social.common.i.a aVar) {
        aVar.k.setVisibility(0);
        I(true, aVar.j);
        com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.l, 0);
        aVar.j.setTextColor(450899492);
    }

    private void I(boolean z, TextView textView) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_icon_selected));
            textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24"));
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_icon_not_selected));
        textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E0E0E0"));
    }

    private boolean z() {
        if (this.q.isEmpty() && this.s.isEmpty() && this.p.isEmpty()) {
            return true;
        }
        return false;
    }

    public SideBarIndex.IBarIndex d(int i) {
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.f23152a) - 1; u >= 0; u--) {
            SideBarIndex.IBarIndex iBarIndex = (SideBarIndex.IBarIndex) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f23152a, u);
            if (i >= iBarIndex.getFirstPos()) {
                return iBarIndex;
            }
        }
        return null;
    }

    public void e(FriendInfo friendInfo) {
        int indexOf = this.r.indexOf(friendInfo);
        int positionStart = this.c.getPositionStart(10);
        if (indexOf != -1 && indexOf < o() && positionStart >= 0) {
            notifyItemChanged(indexOf + positionStart);
            return;
        }
        int indexOf2 = this.s.indexOf(friendInfo);
        int positionStart2 = this.c.getPositionStart(16);
        if (indexOf2 != -1 && positionStart2 >= 0) {
            notifyItemChanged(indexOf2 + positionStart2);
            return;
        }
        int indexOf3 = this.p.indexOf(friendInfo);
        int positionStart3 = this.c.getPositionStart(17);
        if (indexOf3 != -1 && positionStart3 >= 0) {
            notifyItemChanged(indexOf3 + positionStart3);
            return;
        }
        int indexOf4 = this.q.indexOf(friendInfo);
        int positionStart4 = this.c.getPositionStart(11);
        if (indexOf4 != -1 && positionStart4 >= 0) {
            notifyItemChanged(indexOf4 + positionStart4);
            return;
        }
        int indexOf5 = this.t.indexOf(friendInfo);
        int positionStart5 = this.c.getPositionStart(15);
        if (indexOf5 != -1 && positionStart5 >= 0) {
            notifyItemChanged(indexOf5 + positionStart5);
        }
    }

    public void g() {
        this.f23152a.clear();
        if (!this.r.isEmpty()) {
            SideBarIndex.CharBarIndex charBarIndex = new SideBarIndex.CharBarIndex(ImString.getString((int) R.string.app_timeline_selector_search_result_index_v1));
            charBarIndex.setFirstPos(this.c.getPositionStart(10));
            this.f23152a.add(charBarIndex);
        }
        if (!this.s.isEmpty()) {
            SideBarIndex.CharBarIndex charBarIndex2 = new SideBarIndex.CharBarIndex(ImString.getString((int) R.string.app_timeline_selector_search_result_index_v4));
            charBarIndex2.setFirstPos(this.c.getPositionStart(16));
            this.f23152a.add(charBarIndex2);
        }
        if (!this.q.isEmpty()) {
            SideBarIndex.CharBarIndex charBarIndex3 = new SideBarIndex.CharBarIndex(ImString.getString((int) R.string.app_timeline_selector_search_result_index_v3));
            charBarIndex3.setFirstPos(this.c.getPositionStart(11));
            this.f23152a.add(charBarIndex3);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.c.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.c.getItemViewType(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(FriendInfo friendInfo) {
        if (this.y.getAllFriends().contains(friendInfo)) {
            this.r.add(friendInfo);
        } else if (friendInfo.getChatType() == 3) {
            this.s.add(friendInfo);
        } else if (friendInfo.getChatType() != 4 && friendInfo.getChatType() != 5) {
            this.q.add(friendInfo);
        } else {
            this.p.add(friendInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean m() {
        if (this.q.isEmpty() && this.r.isEmpty() && this.s.isEmpty() && this.p.isEmpty() && this.t.isEmpty() && !TextUtils.isEmpty(this.v)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean n() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) > 5 && !z() && !this.u) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
        if (r12 == (com.xunmeng.pinduoduo.aop_defensor.l.u(r10.s) - 1)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
        if (r12 == (com.xunmeng.pinduoduo.aop_defensor.l.u(r10.p) - 1)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a2, code lost:
        if (r12 == (com.xunmeng.pinduoduo.aop_defensor.l.u(r10.q) - 1)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
        if (r12 == (com.xunmeng.pinduoduo.aop_defensor.l.u(r10.t) - 1)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(r10.r) <= 5) goto L9;
     */
    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindHolder(android.support.v7.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.friends_selection.a.l.onBindHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 10 && i != 11 && i != 15 && i != 16 && i != 17) {
            if (i == 14) {
                return com.xunmeng.pinduoduo.timeline.friends_selection.d.a.a(viewGroup);
            }
            if (i == 13) {
                return a.a(viewGroup);
            }
            return null;
        }
        return com.xunmeng.pinduoduo.social.common.i.a.r(viewGroup);
    }

    public l(FriendsSelectorViewModel friendsSelectorViewModel) {
        ArrayList arrayList = new ArrayList();
        this.p = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.q = arrayList2;
        this.r = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.s = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.t = arrayList4;
        this.f23152a = new ArrayList();
        ItemFlex itemFlex = new ItemFlex();
        this.c = itemFlex;
        itemFlex.add(17, arrayList).add(10, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.m
            private final l b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(13, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.n

            /* renamed from: a  reason: collision with root package name */
            private final l f23153a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23153a.n();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23153a = this;
            }
        }).add(16, arrayList3).add(11, arrayList2).add(15, arrayList4).add(14, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.o

            /* renamed from: a  reason: collision with root package name */
            private final l f23154a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23154a.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23154a = this;
            }
        }).build();
        this.x = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.p

            /* renamed from: a  reason: collision with root package name */
            private final l f23155a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23155a.k(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23155a = this;
            }
        };
        this.y = (ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class);
        this.w = friendsSelectorViewModel;
    }

    private void B(List<FriendInfo> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Collections.sort(list, new Comparator(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.r

                /* renamed from: a  reason: collision with root package name */
                private final l f23156a;

                @Override // java.util.Comparator
                public int compare(Object obj, Object obj2) {
                    return this.f23156a.i((FriendInfo) obj, (FriendInfo) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23156a = this;
                }
            });
        }
    }

    private int C(String str, String str2) {
        if (TextUtils.isEmpty(str) == TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        return -1;
    }

    private void F(TextView textView, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
            int indexOf = str2.toLowerCase().indexOf(str3);
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str3) + indexOf;
            if (indexOf >= 0 && m <= com.xunmeng.pinduoduo.aop_defensor.l.m(str2)) {
                textView.setVisibility(0);
                com.xunmeng.pinduoduo.rich.g.a(str + str2).f(indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m(str), m + com.xunmeng.pinduoduo.aop_defensor.l.m(str), -2085340).q(textView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        this.u = !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) view.getTag());
        g();
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int i(FriendInfo friendInfo, FriendInfo friendInfo2) {
        FriendInfo.MatchedWord matchedWord = friendInfo.getMatchedWord();
        FriendInfo.MatchedWord matchedWord2 = friendInfo2.getMatchedWord();
        int D = D(friendInfo.isStickTop(), friendInfo2.isStickTop());
        if (D != 0) {
            return D;
        }
        int C = C(matchedWord.getMatchedDisplayWord(), matchedWord2.getMatchedDisplayWord());
        if (C != 0) {
            return C;
        }
        return C(matchedWord.getMatchedNicknameWord(), matchedWord2.getMatchedNicknameWord());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        if (view.getTag() instanceof FriendInfo) {
            final FriendInfo friendInfo = (FriendInfo) view.getTag();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.w).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(friendInfo) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.a.t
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
}
