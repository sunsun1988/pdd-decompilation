package com.xunmeng.pinduoduo.timeline.manager;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.manager.MallLotteryGifManager;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.fo;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.fy;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.service.di;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class MallLotteryGifManager implements android.arch.lifecycle.f {
    private boolean isPageResume = false;
    private final RecyclerView.b mObserver;
    private final RecyclerView.OnScrollListener mOnScrollListener;
    private String nextShowBroadcastSn;
    private RecyclerView recyclerView;
    private final Runnable showGifRunnable;
    private static final boolean isEnableShowLotteryViewGif = ap.aa();
    private static final int SHOW_TIMES_LIMIT = ap.ac();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.manager.MallLotteryGifManager$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends RecyclerView.b {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h() {
            MallLotteryGifManager.this.findCouldShowGifCell();
        }

        @Override // android.support.v7.widget.RecyclerView.b
        public void a() {
            super.a();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075f9", "0");
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MallLotteryManager#onChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.manager.e

                /* renamed from: a  reason: collision with root package name */
                private final MallLotteryGifManager.AnonymousClass1 f23483a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23483a.h();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23483a = this;
                }
            });
        }
    }

    private String getBroadcastSn(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        Moment moment;
        if ((aVar instanceof ai) && (moment = ((ai) aVar).u) != null && !TextUtils.isEmpty(moment.getBroadcastSn())) {
            return moment.getBroadcastSn();
        }
        return null;
    }

    private boolean isGifCouldFind() {
        if (!isEnableShowLotteryViewGif || !this.isPageResume) {
            return false;
        }
        if (DateUtil.isSameDay(di.aG(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime())) && di.aE().size() >= SHOW_TIMES_LIMIT) {
            return false;
        }
        return true;
    }

    private void postShowGif(String str) {
        PLog.logI("MallLotteryGifManager", "postShowGif broadcastSn = " + str, "0");
        this.nextShowBroadcastSn = str;
        HandlerBuilder.getMainHandler(ThreadBiz.PXQ).removeCallbacks(this.showGifRunnable);
        HandlerBuilder.getMainHandler(ThreadBiz.PXQ).postDelayed("MallLotteryManager#postShowGif", this.showGifRunnable, 500L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fk", "0");
        HandlerBuilder.getMainHandler(ThreadBiz.PXQ).removeCallbacks(this.showGifRunnable);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getAdapter() != null) {
                this.recyclerView.getAdapter().unregisterAdapterDataObserver(this.mObserver);
            }
            this.recyclerView.removeOnScrollListener(this.mOnScrollListener);
        }
        lifecycleOwner.getLifecycle().b(this);
        this.recyclerView = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause(LifecycleOwner lifecycleOwner) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fj", "0");
        this.isPageResume = false;
        HandlerBuilder.getMainHandler(ThreadBiz.PXQ).removeCallbacks(this.showGifRunnable);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume(LifecycleOwner lifecycleOwner) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fi", "0");
        this.isPageResume = true;
        findCouldShowGifCell();
    }

    public MallLotteryGifManager(Lifecycle lifecycle, RecyclerView recyclerView) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.mObserver = anonymousClass1;
        RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.timeline.manager.MallLotteryGifManager.2
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                super.onScrollStateChanged(recyclerView2, i);
                if (i == 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075f3", "0");
                    MallLotteryGifManager.this.findCouldShowGifCell();
                }
            }
        };
        this.mOnScrollListener = onScrollListener;
        this.showGifRunnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.manager.d

            /* renamed from: a  reason: collision with root package name */
            private final MallLotteryGifManager f23482a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23482a.bridge$lambda$0$MallLotteryGifManager();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23482a = this;
            }
        };
        if (!isEnableShowLotteryViewGif) {
            return;
        }
        lifecycle.a(this);
        if (recyclerView.getAdapter() != null) {
            recyclerView.getAdapter().registerAdapterDataObserver(anonymousClass1);
        }
        recyclerView.addOnScrollListener(onScrollListener);
        this.recyclerView = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: findAndShowGifCell */
    public void bridge$lambda$0$MallLotteryGifManager() {
        RecyclerView recyclerView;
        if (isGifCouldFind() && (recyclerView = this.recyclerView) != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager) && (this.recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.c.j)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.recyclerView.getLayoutManager();
            com.xunmeng.pinduoduo.timeline.c.j jVar = (com.xunmeng.pinduoduo.timeline.c.j) this.recyclerView.getAdapter();
            int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            for (int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition(); findFirstCompletelyVisibleItemPosition <= findLastCompletelyVisibleItemPosition; findFirstCompletelyVisibleItemPosition++) {
                int itemViewType = jVar.getItemViewType(findFirstCompletelyVisibleItemPosition);
                if (itemViewType == 110037 || itemViewType == 110036) {
                    if (ap.ab()) {
                        String broadcastSn = getBroadcastSn(jVar.aq(findFirstCompletelyVisibleItemPosition));
                        if (!TextUtils.isEmpty(broadcastSn) && TextUtils.equals(broadcastSn, this.nextShowBroadcastSn)) {
                            if (isGifCouldShow(broadcastSn)) {
                                RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(findFirstCompletelyVisibleItemPosition);
                                if (findViewHolderForAdapterPosition instanceof fo) {
                                    ((fo) findViewHolderForAdapterPosition).g();
                                    setShowBroadcastSn(broadcastSn);
                                    return;
                                } else if (findViewHolderForAdapterPosition instanceof fy) {
                                    ((fy) findViewHolderForAdapterPosition).g();
                                    setShowBroadcastSn(broadcastSn);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findCouldShowGifCell() {
        RecyclerView recyclerView;
        if (isGifCouldFind() && (recyclerView = this.recyclerView) != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager) && (this.recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.c.j)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.recyclerView.getLayoutManager();
            com.xunmeng.pinduoduo.timeline.c.j jVar = (com.xunmeng.pinduoduo.timeline.c.j) this.recyclerView.getAdapter();
            int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            for (int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition(); findFirstCompletelyVisibleItemPosition <= findLastCompletelyVisibleItemPosition; findFirstCompletelyVisibleItemPosition++) {
                int itemViewType = jVar.getItemViewType(findFirstCompletelyVisibleItemPosition);
                if (itemViewType == 110037 || itemViewType == 110036) {
                    if (ap.ab()) {
                        String broadcastSn = getBroadcastSn(jVar.aq(findFirstCompletelyVisibleItemPosition));
                        if (isGifCouldShow(broadcastSn)) {
                            postShowGif(broadcastSn);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private boolean isGifCouldShow(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (DateUtil.isSameDay(di.aG(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()))) {
            Set<String> aE = di.aE();
            int size = aE.size();
            int i = SHOW_TIMES_LIMIT;
            if (size >= i) {
                PLog.logI("MallLotteryGifManager", "couldShowGif false, since lastShowSet.size = " + aE.size() + ", SHOW_TIMES_LIMIT = " + i, "0");
                return false;
            } else if (aE.contains(str)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075fm", "0");
                return false;
            } else {
                PLog.logI("MallLotteryGifManager", "couldShowGif true, broadcastSn = " + str, "0");
                return true;
            }
        }
        PLog.logI("MallLotteryGifManager", "couldShowGif true, broadcastSn = " + str, "0");
        return true;
    }

    public void setShowBroadcastSn(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (DateUtil.isSameDay(di.aG(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()))) {
            Set<String> aE = di.aE();
            aE.add(str);
            di.aD(aE);
            return;
        }
        di.aF(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        di.aD(hashSet);
    }
}
