package com.xunmeng.pinduoduo.goods;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.ViewModel;
import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.goods.entity.CommentStatus;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallOnlineStatus;
import com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsViewModel extends ViewModel implements android.arch.lifecycle.f {
    private com.xunmeng.pinduoduo.goods.z.j commentLabelList;
    private List<WeakReference<Runnable>> finishTasks;
    private com.xunmeng.pinduoduo.goods.z.m listMallRecommendTracker;
    private ILongVideoManagerService mGoodsLongVideoService;
    private com.xunmeng.pinduoduo.goods.z.j mallCommentLabelList;
    private com.xunmeng.pinduoduo.goods.z.j mallCommentLabelListNew;
    private int[][] previewBitmapBDelta;
    private int[][] previewBitmapGDelta;
    private int[][] previewBitmapRDelta;
    private List<WeakReference<Runnable>> tasks;
    private List<Pair<Long, WeakReference<Runnable>>> tasksExplored;
    private List<Pair<Long, Runnable>> tasksExploredCache;
    private com.xunmeng.pinduoduo.goods.y.g titleBarModel;
    private final com.xunmeng.pinduoduo.goods.o.c<Integer> bannerHeightData = new com.xunmeng.pinduoduo.goods.o.c<>();
    private final com.xunmeng.pinduoduo.goods.o.c<CommentStatus> commentStatusData = new com.xunmeng.pinduoduo.goods.o.c<>();
    private final com.xunmeng.pinduoduo.goods.o.c<com.xunmeng.pinduoduo.goods.o.a> sceneEventData = new com.xunmeng.pinduoduo.goods.o.c<>();
    private final com.xunmeng.pinduoduo.goods.o.c<Boolean> decorationDataObservable = new com.xunmeng.pinduoduo.goods.o.c<>(false);
    private final com.xunmeng.pinduoduo.goods.o.c<Integer> scrollFirstPosObservable = new com.xunmeng.pinduoduo.goods.o.c<>(-1);
    private final com.xunmeng.pinduoduo.goods.o.c<GoodsMallOnlineStatus> mMallOnlineStatusObservable = new com.xunmeng.pinduoduo.goods.o.c<>();
    private final com.xunmeng.pinduoduo.goods.o.c<Boolean> imageFoldObservable = new com.xunmeng.pinduoduo.goods.o.c<>(true);
    private final List<Integer> imageFoldHeightList = new ArrayList();
    public int abovePartMaskPos = -1;
    public float ratio = 0.0f;
    private boolean shownBanner = false;
    private long onStopElapsedRealtime = 0;
    private long onStartElapsedRealtime = 0;
    private long exploredTimeBeforeLastStart = 0;
    private Set<Integer> boundViewTypeSet = null;
    private final com.xunmeng.pinduoduo.goods.o.c<Integer> displayWidthData = new com.xunmeng.pinduoduo.goods.o.c<>();
    private boolean started = false;
    private final com.xunmeng.pinduoduo.goods.o.c<Boolean> mallFavCouponTaken = new com.xunmeng.pinduoduo.goods.o.c<>(false);
    private final com.xunmeng.pinduoduo.goods.o.c<String> mBottomNavigation = new com.xunmeng.pinduoduo.goods.o.c<>();
    private boolean mIsLimitOnPullOnce = false;
    private final com.xunmeng.pinduoduo.goods.o.c<Boolean> mDialogControl = new com.xunmeng.pinduoduo.goods.o.c<>();
    private final List<WeakReference<com.xunmeng.pinduoduo.goods.holder.c.a>> mRecyclerWeakList = new ArrayList();

    public void onShowBannerImage() {
        this.shownBanner = true;
    }

    public void onStart() {
        this.started = true;
        this.onStartElapsedRealtime = SystemClock.elapsedRealtime();
        startAllExploredTaskCache();
    }

    public void onStop() {
        this.started = false;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.onStopElapsedRealtime = elapsedRealtime;
        this.exploredTimeBeforeLastStart += Math.max(0L, elapsedRealtime - this.onStartElapsedRealtime);
        stopAllExploredTask();
    }

    public static GoodsViewModel from(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof BaseActivity) {
            return from(((BaseActivity) lifecycleOwner).currentFragment());
        }
        if (lifecycleOwner instanceof ProductDetailFragment) {
            return ((ProductDetailFragment) lifecycleOwner).ac();
        }
        return null;
    }

    public static GoodsViewModel fromContext(Context context) {
        if (context instanceof LifecycleOwner) {
            return from((LifecycleOwner) context);
        }
        return null;
    }

    private void startAllExploredTaskCache() {
        List<Pair<Long, Runnable>> list = this.tasksExploredCache;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Pair pair = (Pair) V.next();
                registerExploredTime(com.xunmeng.pinduoduo.aop_defensor.p.c((Long) pair.first), (Runnable) pair.second);
            }
            this.tasksExploredCache.clear();
        }
    }

    private void stopAllExploredTask() {
        List<Pair<Long, WeakReference<Runnable>>> list = this.tasksExplored;
        if (list != null && !list.isEmpty()) {
            List<Pair<Long, Runnable>> list2 = this.tasksExploredCache;
            if (list2 != null) {
                list2.clear();
            } else {
                this.tasksExploredCache = new LinkedList();
            }
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.tasksExplored);
            while (V.hasNext()) {
                Pair pair = (Pair) V.next();
                Runnable runnable = (Runnable) ((WeakReference) pair.second).get();
                if (runnable != null) {
                    mainHandler.removeCallbacks(runnable);
                    long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) pair.first) - this.exploredTimeBeforeLastStart;
                    if (c >= 0) {
                        this.tasksExploredCache.add(new Pair<>(Long.valueOf(c), runnable));
                    }
                }
            }
        }
    }

    public boolean getImageFoldValue() {
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.imageFoldObservable.e());
    }

    public ILongVideoManagerService getNewLongVideoService() {
        if (this.mGoodsLongVideoService == null) {
            this.mGoodsLongVideoService = (ILongVideoManagerService) Router.build("ILongVideoManagerService").getModuleService(ILongVideoManagerService.class);
        }
        return this.mGoodsLongVideoService;
    }

    public boolean isBound(int i) {
        Set<Integer> set = this.boundViewTypeSet;
        if (set == null) {
            return false;
        }
        return set.contains(Integer.valueOf(i));
    }

    public void observeSceneEvent(com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> bVar) {
        this.sceneEventData.a(bVar);
    }

    public void onBindViewType(int i) {
        if (this.boundViewTypeSet == null) {
            this.boundViewTypeSet = new HashSet();
        }
        this.boundViewTypeSet.add(Integer.valueOf(i));
    }

    public void onSceneEvent(int i) {
        this.sceneEventData.c(new com.xunmeng.pinduoduo.goods.o.a(i));
    }

    public void onSceneEvent(com.xunmeng.pinduoduo.goods.o.a aVar) {
        this.sceneEventData.c(aVar);
    }

    public boolean postDelayed(long j, Runnable runnable) {
        if (runnable != null && j >= 0) {
            if (this.tasks == null) {
                this.tasks = new LinkedList();
            }
            this.tasks.add(new WeakReference<>(runnable));
            return ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).postDelayed("GoodsViewModel#postDelayed#GoodsMayRecycle", runnable, j);
        }
        return false;
    }

    public boolean postDelayedMustExecute(long j, Runnable runnable) {
        if (runnable != null && j >= 0) {
            if (this.finishTasks == null) {
                this.finishTasks = new LinkedList();
            }
            this.finishTasks.add(new WeakReference<>(runnable));
            return ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).postDelayed("GoodsViewModel#postDelayedMustExecute#GoodsForceExecute", runnable, j);
        }
        return false;
    }

    public void putMessageRecycler(com.xunmeng.pinduoduo.goods.holder.c.a aVar) {
        this.mRecyclerWeakList.add(new WeakReference<>(aVar));
    }

    public void registerExploredTime(long j, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        long exploredTime = getExploredTime();
        if (!this.started) {
            if (this.tasksExploredCache == null) {
                this.tasksExploredCache = new LinkedList();
            }
            this.tasksExploredCache.add(new Pair<>(Long.valueOf(j), runnable));
        } else if (exploredTime >= j) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).post("GoodsViewModel#registerExploredTime#BrowseTimeArrive", runnable);
        } else {
            long j2 = j - exploredTime;
            if (this.tasksExplored == null) {
                this.tasksExplored = new LinkedList();
            }
            this.tasksExplored.add(new Pair<>(Long.valueOf(j2), new WeakReference(runnable)));
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).postDelayed("GoodsViewModel#registerExploredTime#BrowseTimeLeft", runnable, j2);
        }
    }

    public void removeSceneEvent(com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> bVar) {
        this.sceneEventData.b(bVar);
    }

    private long getExploredTime() {
        return (SystemClock.elapsedRealtime() - this.onStartElapsedRealtime) + this.exploredTimeBeforeLastStart;
    }

    public static boolean postDelayed(LifecycleOwner lifecycleOwner, long j, Runnable runnable) {
        GoodsViewModel from = from(lifecycleOwner);
        if (from == null) {
            return false;
        }
        return from.postDelayed(j, runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        com.xunmeng.pinduoduo.goods.holder.c.a aVar;
        Runnable runnable;
        Runnable runnable2;
        super.onCleared();
        PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods);
        List<WeakReference<Runnable>> list = this.tasks;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.tasks);
            while (V.hasNext()) {
                WeakReference weakReference = (WeakReference) V.next();
                if (weakReference != null && (runnable2 = (Runnable) weakReference.get()) != null) {
                    mainHandler.removeCallbacks(runnable2);
                }
            }
        }
        List<Pair<Long, WeakReference<Runnable>>> list2 = this.tasksExplored;
        if (list2 != null) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V2.hasNext()) {
                Runnable runnable3 = (Runnable) ((WeakReference) ((Pair) V2.next()).second).get();
                if (runnable3 != null) {
                    mainHandler.removeCallbacks(runnable3);
                }
            }
        }
        List<Pair<Long, Runnable>> list3 = this.tasksExploredCache;
        if (list3 != null) {
            Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list3);
            while (V3.hasNext()) {
                Runnable runnable4 = (Runnable) ((Pair) V3.next()).second;
                if (runnable4 != null) {
                    mainHandler.removeCallbacks(runnable4);
                }
            }
        }
        List<WeakReference<Runnable>> list4 = this.finishTasks;
        if (list4 != null && !list4.isEmpty()) {
            Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.finishTasks);
            while (V4.hasNext()) {
                WeakReference weakReference2 = (WeakReference) V4.next();
                if (weakReference2 != null && weakReference2.get() != null && (runnable = (Runnable) weakReference2.get()) != null) {
                    mainHandler.removeCallbacks(runnable);
                    runnable.run();
                }
            }
        }
        this.bannerHeightData.d();
        this.sceneEventData.d();
        Iterator V5 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mRecyclerWeakList);
        while (V5.hasNext()) {
            WeakReference weakReference3 = (WeakReference) V5.next();
            if (weakReference3 != null && (aVar = (com.xunmeng.pinduoduo.goods.holder.c.a) weakReference3.get()) != null) {
                aVar.onCleared();
            }
        }
    }

    public void setCommentLabelList(com.xunmeng.pinduoduo.goods.z.j jVar) {
        this.commentLabelList = jVar;
    }

    public void setLimitOnPullOnce(boolean z) {
        this.mIsLimitOnPullOnce = z;
    }

    public void setListMallRecommendTracker(com.xunmeng.pinduoduo.goods.z.m mVar) {
        this.listMallRecommendTracker = mVar;
    }

    public void setMallCommentLabelList(com.xunmeng.pinduoduo.goods.z.j jVar) {
        this.mallCommentLabelList = jVar;
    }

    public void setMallCommentLabelListNew(com.xunmeng.pinduoduo.goods.z.j jVar) {
        this.mallCommentLabelListNew = jVar;
    }

    public void setPreviewBBitmap(int[][] iArr) {
        this.previewBitmapBDelta = iArr;
    }

    public void setPreviewGBitmap(int[][] iArr) {
        this.previewBitmapGDelta = iArr;
    }

    public void setPreviewRBitmap(int[][] iArr) {
        this.previewBitmapRDelta = iArr;
    }

    public void setTitleBarModel(com.xunmeng.pinduoduo.goods.y.g gVar) {
        this.titleBarModel = gVar;
    }

    public com.xunmeng.pinduoduo.goods.o.c<Integer> getBannerHeightData() {
        return this.bannerHeightData;
    }

    public com.xunmeng.pinduoduo.goods.o.c<String> getBottomNavigation() {
        return this.mBottomNavigation;
    }

    public com.xunmeng.pinduoduo.goods.z.j getCommentLabelList() {
        return this.commentLabelList;
    }

    public com.xunmeng.pinduoduo.goods.o.c<CommentStatus> getCommentStatusData() {
        return this.commentStatusData;
    }

    public com.xunmeng.pinduoduo.goods.o.c<Boolean> getDecorationDataObservable() {
        return this.decorationDataObservable;
    }

    public com.xunmeng.pinduoduo.goods.o.c<Boolean> getDialogControl() {
        return this.mDialogControl;
    }

    public com.xunmeng.pinduoduo.goods.o.c<Integer> getDisplayWidthData() {
        return this.displayWidthData;
    }

    public List<Integer> getImageFoldHeightList() {
        return this.imageFoldHeightList;
    }

    public com.xunmeng.pinduoduo.goods.o.c<Boolean> getImageFoldObservable() {
        return this.imageFoldObservable;
    }

    public com.xunmeng.pinduoduo.goods.z.m getListMallRecommendTracker() {
        return this.listMallRecommendTracker;
    }

    public com.xunmeng.pinduoduo.goods.z.j getMallCommentLabelList() {
        return this.mallCommentLabelList;
    }

    public com.xunmeng.pinduoduo.goods.z.j getMallCommentLabelListNew() {
        return this.mallCommentLabelListNew;
    }

    public com.xunmeng.pinduoduo.goods.o.c<Boolean> getMallFavCouponTaken() {
        return this.mallFavCouponTaken;
    }

    public com.xunmeng.pinduoduo.goods.o.c<GoodsMallOnlineStatus> getMallOnlineStatusObservable() {
        return this.mMallOnlineStatusObservable;
    }

    public int[][] getPreviewBBitmap() {
        return this.previewBitmapBDelta;
    }

    public int[][] getPreviewGBitmap() {
        return this.previewBitmapGDelta;
    }

    public int[][] getPreviewRBitmap() {
        return this.previewBitmapRDelta;
    }

    public com.xunmeng.pinduoduo.goods.o.c<Integer> getScrollFirstPosObservable() {
        return this.scrollFirstPosObservable;
    }

    public com.xunmeng.pinduoduo.goods.y.g getTitleBarModel() {
        return this.titleBarModel;
    }

    public boolean isLimitOnPullOnce() {
        return this.mIsLimitOnPullOnce;
    }

    public boolean isShownBanner() {
        return this.shownBanner;
    }
}
