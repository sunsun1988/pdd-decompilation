package com.xunmeng.pinduoduo.timeline.c;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.c.a;
import com.xunmeng.pinduoduo.timeline.entity.trackable.AddFriendItemTrackable;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends RecyclerView.Adapter<b> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23025a;
    private final RecyclerView g;
    private final InterfaceC0903a h;
    private final List<FriendInfo> i = new ArrayList();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0903a {
        void a(AddFriendItemTrackable addFriendItemTrackable);

        void b(int i, FriendInfo friendInfo);

        void c(FriendInfo friendInfo);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f23026a;
        private final ImageView j;
        private final TextView k;
        private final TextView l;
        private final FlexibleTextView m;
        private final FlexibleTextView n;
        private FriendInfo o;
        private Long p;
        private Long q;

        private long r() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f23026a, false, 23442);
            if (c.f1422a) {
                return ((Long) c.b).longValue();
            }
            if (this.p == null) {
                this.p = Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.f(AbTest.getStringValue("ab_timeline_add_friends_add_action_delay_time_7010", "200"), 200L));
            }
            return com.xunmeng.pinduoduo.aop_defensor.p.c(this.p);
        }

        private void s(FriendInfo friendInfo) {
            if (com.android.efix.d.c(new Object[]{friendInfo}, this, f23026a, false, 23446).f1422a) {
                return;
            }
            int friendShipStatus = friendInfo.getFriendShipStatus();
            this.m.setVisibility(8);
            this.n.setVisibility(8);
            if (friendShipStatus != 5 && friendShipStatus != 1) {
                this.m.setVisibility(0);
                if (friendInfo.isSent()) {
                    this.m.setText(ImString.getString((int) R.string.im_btn_add_done));
                    this.m.setClickable(false);
                    this.m.setEnabled(false);
                    return;
                }
                this.m.setEnabled(true);
                this.m.setClickable(true);
                this.m.setText((CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(friendInfo.getFriendShipStatusDesc()).j(ImString.getString((int) R.string.im_btn_add)));
                return;
            }
            this.n.setVisibility(0);
            if (friendInfo.isPass()) {
                this.n.setText(ImString.getString((int) R.string.im_btn_rec_state_be_friend));
                this.n.setClickable(false);
                this.n.setEnabled(false);
                return;
            }
            this.n.setEnabled(true);
            this.n.setClickable(true);
            this.n.setText((CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(friendInfo.getFriendShipStatusDesc()).j(ImString.getString((int) R.string.im_btn_rec_friend_passed)));
        }

        public long b() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f23026a, false, 23444);
            if (c.f1422a) {
                return ((Long) c.b).longValue();
            }
            if (this.q == null) {
                this.q = Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.f(AbTest.getStringValue("ab_timeline_add_friends_pass_action_delay_time_7010", "200"), 200L));
            }
            return com.xunmeng.pinduoduo.aop_defensor.p.c(this.q);
        }

        public void c(FriendInfo friendInfo) {
            if (com.android.efix.d.c(new Object[]{friendInfo}, this, f23026a, false, 23445).f1422a) {
                return;
            }
            this.o = friendInfo;
            if (friendInfo != null) {
                if (friendInfo.getAvatar() != null && !TextUtils.isEmpty(friendInfo.getAvatar())) {
                    com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).diskCacheStrategy(DiskCacheStrategy.SOURCE).load(friendInfo.getAvatar()).centerCrop().into(this.j);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, com.xunmeng.pinduoduo.social.common.util.as.a(friendInfo.getDisplayName(), 4));
                if (!TextUtils.isEmpty(friendInfo.getReason())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, friendInfo.getReason());
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, ImString.get(R.string.im_label_recommend_hint));
                }
                s(friendInfo);
            }
        }

        public void d(final RecyclerView recyclerView, long j) {
            if (com.android.efix.d.c(new Object[]{recyclerView, new Long(j)}, this, f23026a, false, 23448).f1422a) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                int adapterPosition = getAdapterPosition();
                int itemCount = ((LinearLayoutManager) layoutManager).getItemCount();
                final int i = adapterPosition + 1;
                if (i > 0 && i < itemCount) {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "ModuleAddFriendsAdapter#autoScroll", new Runnable(recyclerView, i) { // from class: com.xunmeng.pinduoduo.timeline.c.g

                        /* renamed from: a  reason: collision with root package name */
                        private final RecyclerView f23067a;
                        private final int b;

                        @Override // java.lang.Runnable
                        public void run() {
                            a.b.e(this.f23067a, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f23067a = recyclerView;
                            this.b = i;
                        }
                    }, j);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(final View view, final RecyclerView recyclerView, View view2) {
            if (this.o != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076ij", "0");
                SocialFriendOperatorRecord.a().b(this.o.getScid(), "accept", "opt_tl_mid");
                com.xunmeng.pinduoduo.social.common.util.bk.b(100, 1);
                ((IMService) Router.build("route_app_im_service").getModuleService(IMService.class)).acceptFriend(view.getContext(), this.o.getScid(), this.o.getAvatar(), this.o.getNickname(), this.o.getDisplayName(), "ADD_FRIEND_OPTIMIZE_TL_MID", new ModuleServiceCallback<Pair<Boolean, String>>() { // from class: com.xunmeng.pinduoduo.timeline.c.a.b.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f23027a;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    /* renamed from: e */
                    public void onAction(Pair<Boolean, String> pair) {
                        if (!com.android.efix.d.c(new Object[]{pair}, this, f23027a, false, 23443).f1422a && pair != null) {
                            PLog.logI("ModuleAddFriendsAdapter", "tvPass success = " + pair.first, "0");
                            com.xunmeng.pinduoduo.app_toast.utils.a.showActivityToast(com.xunmeng.pinduoduo.social.common.util.au.a(view.getContext()), (String) pair.second);
                            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00076ik", "0");
                                b bVar = b.this;
                                bVar.d(recyclerView, bVar.b());
                            }
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f23027a, false, 23447).f1422a) {
                            return;
                        }
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str, String str2) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2}, this, f23027a, false, 23458).f1422a) {
                            return;
                        }
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(InterfaceC0903a interfaceC0903a, final View view, final RecyclerView recyclerView, View view2) {
            if (this.o != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076il", "0");
                interfaceC0903a.c(this.o);
                com.xunmeng.pinduoduo.social.common.util.bk.b(100, 1);
                String scid = this.o.getScid();
                SocialFriendOperatorRecord.a().b(scid, "add", "opt_tl_mid");
                ((IMService) Router.build("route_app_im_service").getModuleService(IMService.class)).showAddFriendDialog(view.getContext(), scid, com.pushsdk.a.d, "ADD_FRIEND_OPTIMIZE_TL_MID", com.pushsdk.a.d, new ModuleServiceCallback(this, view, recyclerView) { // from class: com.xunmeng.pinduoduo.timeline.c.h

                    /* renamed from: a  reason: collision with root package name */
                    private final a.b f23068a;
                    private final View b;
                    private final RecyclerView c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f23068a.h(this.b, this.c, (Pair) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23068a = this;
                        this.b = view;
                        this.c = recyclerView;
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str, String str2) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(View view, RecyclerView recyclerView, Pair pair) {
            if (pair != null) {
                PLog.logI("ModuleAddFriendsAdapter", "tvAddClick: success = " + pair.first, "0");
                com.xunmeng.pinduoduo.app_toast.utils.a.showActivityToast(com.xunmeng.pinduoduo.social.common.util.au.a(view.getContext()), (String) pair.second);
                if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                    d(recyclerView, r());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i(InterfaceC0903a interfaceC0903a, View view) {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).h(i.f23069a).j(com.pushsdk.a.d);
            if (this.o != null && str != null && !TextUtils.isEmpty(str)) {
                interfaceC0903a.b(getAdapterPosition(), this.o);
                com.xunmeng.pinduoduo.social.common.util.bk.b(100, 1);
                com.xunmeng.pinduoduo.social.common.b.e(view.getContext(), str, this.o.getDisplayName(), this.o.getAvatar());
            }
        }

        public b(final View view, final RecyclerView recyclerView, final InterfaceC0903a interfaceC0903a) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bbe);
            this.j = imageView;
            this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f091ab4);
            this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f091ab6);
            FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab3);
            this.m = flexibleTextView;
            FlexibleTextView flexibleTextView2 = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091ab5);
            this.n = flexibleTextView2;
            imageView.setOnClickListener(new View.OnClickListener(this, interfaceC0903a) { // from class: com.xunmeng.pinduoduo.timeline.c.d

                /* renamed from: a  reason: collision with root package name */
                private final a.b f23064a;
                private final a.InterfaceC0903a b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f23064a.i(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23064a = this;
                    this.b = interfaceC0903a;
                }
            });
            flexibleTextView.setOnClickListener(new View.OnClickListener(this, interfaceC0903a, view, recyclerView) { // from class: com.xunmeng.pinduoduo.timeline.c.e

                /* renamed from: a  reason: collision with root package name */
                private final a.b f23065a;
                private final a.InterfaceC0903a b;
                private final View c;
                private final RecyclerView d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f23065a.g(this.b, this.c, this.d, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23065a = this;
                    this.b = interfaceC0903a;
                    this.c = view;
                    this.d = recyclerView;
                }
            });
            flexibleTextView2.setOnClickListener(new View.OnClickListener(this, view, recyclerView) { // from class: com.xunmeng.pinduoduo.timeline.c.f

                /* renamed from: a  reason: collision with root package name */
                private final a.b f23066a;
                private final View b;
                private final RecyclerView c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f23066a.f(this.b, this.c, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23066a = this;
                    this.b = view;
                    this.c = recyclerView;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void e(RecyclerView recyclerView, int i) {
            if (com.xunmeng.pinduoduo.util.x.a(recyclerView.getContext())) {
                recyclerView.smoothScrollToPosition(i);
            }
        }
    }

    public void b(List<FriendInfo> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f23025a, false, 23438).f1422a) {
            return;
        }
        this.i.clear();
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            this.i.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f23025a, false, 23441);
        if (c.f1422a) {
            return (b) c.b;
        }
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05cf, viewGroup, false), this.g, this.h);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public void onBindViewHolder(b bVar, final int i) {
        if (com.android.efix.d.c(new Object[]{bVar, new Integer(i)}, this, f23025a, false, 23449).f1422a) {
            return;
        }
        bVar.c((FriendInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.i).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(i) { // from class: com.xunmeng.pinduoduo.timeline.c.b

            /* renamed from: a  reason: collision with root package name */
            private final int f23049a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return a.f(this.f23049a, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23049a = i;
            }
        }).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.timeline.c.c

            /* renamed from: a  reason: collision with root package name */
            private final int f23055a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return a.e(this.f23055a, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23055a = i;
            }
        }).j(null));
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f23025a, false, 23450);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Integer num = (Integer) V.next();
            if (num != null) {
                arrayList.add(new AddFriendItemTrackable((FriendInfo) com.xunmeng.pinduoduo.social.common.util.a.h(this.i, com.xunmeng.pinduoduo.aop_defensor.p.b(num)), com.xunmeng.pinduoduo.aop_defensor.p.b(num)));
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f23025a, false, 15974);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f23025a, false, 23451).f1422a && !com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof AddFriendItemTrackable) {
                    this.h.a((AddFriendItemTrackable) trackable);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f23025a, false, 23453).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean f(int i, List list) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return true;
        }
        return false;
    }

    public a(RecyclerView recyclerView, InterfaceC0903a interfaceC0903a) {
        this.g = recyclerView;
        this.h = interfaceC0903a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ FriendInfo e(int i, List list) {
        return (FriendInfo) com.xunmeng.pinduoduo.social.common.util.a.h(list, i);
    }
}
