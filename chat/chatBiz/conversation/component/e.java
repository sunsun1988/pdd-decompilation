package com.xunmeng.pinduoduo.chat.chatBiz.conversation.component;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.Lifecycle;
import android.graphics.Rect;
import android.os.Parcelable;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvListProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvPageProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.af;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.ag;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.ad;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.fragment.ConversationPageFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.FoldingConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.a implements b.a {
    public static com.android.efix.a f;
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<String> C;
    private Lifecycle E;
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e F;
    private ConvPageProps w;
    private ConvListProps x;
    private ParentProductListView y;
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f z;
    private List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<Conversation>> v = new ArrayList(0);
    public List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> g = new ArrayList();
    private int A = 0;
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.a B = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.a();
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.g D = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.g();
    private long G = 0;

    private void H(Lifecycle lifecycle) {
        if (com.android.efix.d.c(new Object[]{lifecycle}, this, f, false, 21333).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.b.a(this.D);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.D.d());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e eVar = (com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e) V.next();
            if (lifecycle != null && (eVar instanceof DefaultLifecycleObserver)) {
                lifecycle.a((DefaultLifecycleObserver) eVar);
            }
        }
        HomePageProps homePageProps = new HomePageProps(this.w.getFragment(), this.x.getEventHandler(), this, this.x.getDataLoaderStateListener());
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.D.d());
        while (V2.hasNext()) {
            ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e) V2.next()).a(homePageProps);
        }
    }

    private void I() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21403).f1422a) {
            return;
        }
        this.g.clear();
        this.A = 0;
        int J = J();
        if (this.w.isLogin()) {
            this.g.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(11));
            if (!ad.a()) {
                if (L()) {
                    this.g.add(this.C);
                }
                if (com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b.c().e()) {
                    this.g.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(19));
                }
                if (K()) {
                    this.g.add(this.B.b());
                }
            }
            if (J == 0) {
                this.g.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(4));
            } else {
                this.A = com.xunmeng.pinduoduo.aop_defensor.l.u(this.g);
                this.g.addAll(this.v);
                this.g.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(3));
            }
        } else {
            this.g.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(11));
            this.g.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(6));
        }
        this.g.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(17));
        notifyDataSetChanged();
    }

    private int J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 21437);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.v);
    }

    private boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 21456);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.B.b().b()) > 0;
    }

    private int M(com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e eVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{eVar}, this, f, false, 21458);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.D.b(eVar);
    }

    private void N(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f, false, 21459).f1422a && (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b)) {
            ((StaggeredGridLayoutManager.b) view.getLayoutParams()).c(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.a
    public void b() {
        final RecyclerView.LayoutManager layoutManager;
        if (com.android.efix.d.c(new Object[0], this, f, false, 21401).f1422a) {
            return;
        }
        if (this.y.findNestedScrollingChildRecyclerView() != null && (layoutManager = this.y.findNestedScrollingChildRecyclerView().getLayoutManager()) != null) {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListAdapter", "notifyUpdate has nestedchlidrecyclerview");
            final Parcelable onSaveInstanceState = layoutManager.onSaveInstanceState();
            RecyclerView.LayoutManager layoutManager2 = this.y.getLayoutManager();
            if (layoutManager2 instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager2;
                View childAt = this.y.getChildAt(0);
                int i = -2;
                if (childAt != null) {
                    i = staggeredGridLayoutManager.getItemViewType(childAt);
                }
                I();
                layoutManager.onRestoreInstanceState(onSaveInstanceState);
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "ConversationListAdapter#notifyUpdate", new Runnable(layoutManager, onSaveInstanceState) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.h

                    /* renamed from: a  reason: collision with root package name */
                    private final RecyclerView.LayoutManager f10283a;
                    private final Parcelable b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f10283a.onRestoreInstanceState(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10283a = layoutManager;
                        this.b = onSaveInstanceState;
                    }
                });
                if (i == M(this.D.c(17))) {
                    this.y.notifyScrollToPosition(getItemCount() - 1);
                    return;
                }
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListAdapter", "notifyUpdate not has nestedchlidrecyclerview");
        I();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(final List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f, false, 21451);
        if (c.f1422a) {
            return (List) c.b;
        }
        LinkedList linkedList = new LinkedList();
        if (list == null) {
            return linkedList;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ConversationListAdapter#findTrackables", new NoLogRunnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.i

            /* renamed from: a  reason: collision with root package name */
            private final e f10284a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10284a.q(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10284a = this;
                this.b = list;
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return com.xunmeng.pinduoduo.threadpool.z.a(this);
            }
        });
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            if (b >= 0 && b < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar = (com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, b);
                if (eVar.f10146a == 2) {
                    int n = n(b);
                    if (n >= 0 && n < com.xunmeng.pinduoduo.aop_defensor.l.u(this.v)) {
                        Conversation conversation = (Conversation) ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.v, n)).b();
                        if (conversation instanceof PushConversation) {
                            linkedList.add(new ag((PushConversation) conversation));
                        } else if (conversation instanceof MConversation) {
                            linkedList.add(new af((MConversation) conversation));
                        }
                    }
                } else if (eVar.f10146a == 13) {
                    int n2 = n(b);
                    if (n2 >= 0 && n2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.v)) {
                        linkedList.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.d((Conversation) ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.v, n2)).b()));
                    }
                } else if (eVar.f10146a == 18) {
                    linkedList.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.i(eVar));
                } else if (eVar.f10146a == 21) {
                    linkedList.add(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.e(eVar));
                }
            }
        }
        return linkedList;
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.IFloatListAdapter
    public int getFloatMarkPosition() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 21428);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (J() > 0) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g); i++) {
                if (((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i)).f10146a == 3) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 21380);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.g);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 21342);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
            return 9997;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar = (com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
        if (eVar.f10146a == 11) {
            return 9999;
        }
        if (eVar.f10146a == 12) {
            return 9998;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<?, ?> c2 = this.D.c(eVar.f10146a);
        this.F = c2;
        int M = M(c2);
        if (M == -1) {
            return 9997;
        }
        return M;
    }

    public void h(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f, false, 21335).f1422a || list == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "97212");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "chat_count", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
        EventTrackSafetyUtils.trackEvent(this.w.getFragment(), new EventWrapper(EventStat.Op.IMPR), hashMap);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListAdapter", "size:" + com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        final boolean a2 = ad.a();
        this.v = m.b.i(list).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(a2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.f

            /* renamed from: a  reason: collision with root package name */
            private final boolean f10281a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return e.u(this.f10281a, (Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10281a = a2;
            }
        }).k();
        b();
    }

    public List<Conversation> i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 21340);
        if (c.f1422a) {
            return (List) c.b;
        }
        return m.b.i(this.v).n(g.f10282a).k();
    }

    public RecyclerView.ItemDecoration j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 21341);
        if (c.f1422a) {
            return (RecyclerView.ItemDecoration) c.b;
        }
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.e.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10280a;

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition;
                if (!com.android.efix.d.c(new Object[]{rect, view, recyclerView, state}, this, f10280a, false, 21332).f1422a && (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) >= 0 && childAdapterPosition < e.this.getItemCount()) {
                    int i = ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(e.this.g, childAdapterPosition)).f10146a;
                    if (i != 3) {
                        if (i == 18) {
                            rect.set(0, 0, 0, ScreenUtil.dip2px(8.0f));
                        }
                    } else if (childAdapterPosition == e.this.getItemCount() - 1) {
                        rect.set(0, 0, 0, ScreenUtil.dip2px(48.0f));
                    } else {
                        rect.set(0, 0, 0, ScreenUtil.dip2px(8.0f));
                    }
                }
            }
        };
    }

    public void k() {
        if (!com.android.efix.d.c(new Object[0], this, f, false, 21355).f1422a && am.b().f10110a != null) {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListAdapter", "Cancel Click Id = " + am.b().f10110a);
            am.b().f10110a = null;
            notifyDataSetChanged();
        }
    }

    public void l(String str) {
        List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> c;
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{str}, this, f, false, 21411).f1422a && str != null && (c = c()) != null) {
            while (true) {
                if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(c)) {
                    com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar = (com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(c, i);
                    if (eVar != null && (eVar.b() instanceof Conversation) && TextUtils.equals(((Conversation) eVar.b()).getUid(), str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListAdapter", "Cancel ClickedId:" + str + ",position:" + i);
                notifyItemRangeChanged(i, 1);
            }
        }
    }

    public void m(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<String> eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f, false, 21417).f1422a) {
            return;
        }
        boolean isTrue = AbTest.isTrue("ab_chat_not_show_conv_list_banner_6920", false);
        if (isTrue && Math.abs(this.G - System.currentTimeMillis()) > 300000) {
            this.G = System.currentTimeMillis();
            com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(41).l();
        }
        if (isTrue) {
            return;
        }
        this.C = eVar;
        b();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f, false, 21376).f1422a) {
            return;
        }
        this.F.c(viewHolder, (com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i), i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f, false, 21378);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        RecyclerView.ViewHolder b = this.F.b(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        if (b == null) {
            return null;
        }
        Lifecycle lifecycle = this.E;
        if (lifecycle != null && (b instanceof DefaultLifecycleObserver)) {
            lifecycle.a((DefaultLifecycleObserver) b);
        }
        N(b.itemView);
        return b;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingHeader(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f, false, 21457);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return super.onCreateLoadingHeader(viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b.a
    public void p() {
        if (!com.android.efix.d.c(new Object[0], this, f, false, 21482).f1422a && this.w.isLogin()) {
            b();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f, false, 21454).f1422a || list == null) {
            return;
        }
        ConversationPageFragment fragment = this.w.getFragment();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof ag) {
                ((ag) trackable).a(fragment);
            } else if (trackable instanceof af) {
                ((af) trackable).a(fragment);
            } else if (trackable instanceof com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.d) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.d) trackable).a(fragment);
            } else if (trackable instanceof com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.i) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.i) trackable).a(fragment);
            } else if (trackable instanceof com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.e) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.e) trackable).a(fragment);
            }
        }
    }

    private boolean L() {
        if (this.C != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e u(boolean z, Conversation conversation) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar;
        if (!(conversation instanceof MConversation) && !(conversation instanceof PushConversation)) {
            if (conversation instanceof FoldingConversation) {
                eVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(21);
            } else {
                eVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(13);
            }
        } else if (z) {
            eVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(20);
        } else {
            eVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e(2);
        }
        eVar.c(conversation);
        return eVar;
    }

    public int n(int i) {
        return i - this.A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(final List list) {
        m.b.a(this.x).g(j.f10285a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(list) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.k

            /* renamed from: a  reason: collision with root package name */
            private final List f10286a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.chat.foundation.baseComponent.e) obj).handleEvent(Event.obtain("list_check_fetch_live", this.f10286a)));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10286a = list;
            }
        });
    }

    public e(ConvPageProps convPageProps, ParentProductListView parentProductListView, ConversationListComponent conversationListComponent) {
        this.w = convPageProps;
        this.y = parentProductListView;
        this.x = new ConvListProps(this, conversationListComponent);
        if (convPageProps.getFragment() != null) {
            this.E = convPageProps.getFragment().getLifecycle();
        }
        H(this.E);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Conversation t(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar) {
        return (Conversation) eVar.b();
    }

    public void o(com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f fVar) {
        this.z = fVar;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.a
    public List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> c() {
        return this.g;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.a
    public com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f d() {
        return this.z;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.a
    public RecyclerView e() {
        return this.y;
    }
}
