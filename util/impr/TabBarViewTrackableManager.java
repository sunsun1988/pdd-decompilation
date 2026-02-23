package com.xunmeng.pinduoduo.util.impr;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TabBarViewTrackableManager implements TrackableManager, com.xunmeng.pinduoduo.widget.nested.a.c {
    private static final String TAG = "TabBarViewTrackableManager";
    private final Context context;
    private final LinearLayout dataContainer;
    private long lastChangeTime;
    protected final ITrack mTrack;
    private OnTrackableChangeListener onTrackableChangeListener;
    private final com.xunmeng.android_ui.tablayout.e tabLayout;

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public List<Trackable> getTrackables() {
        List<Integer> visiblePositions;
        try {
            if (isViewVisibleOnScreen() && (visiblePositions = getVisiblePositions()) != null && visiblePositions.size() != 0) {
                return this.mTrack.findTrackables(visiblePositions);
            }
            return null;
        } catch (Exception e) {
            PLog.e(TAG, e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public List<Trackable> getVisibleTrackable() {
        try {
            if (isViewVisibleOnScreen()) {
                return this.mTrack.findTrackables(new ArrayList(getVisiblePositions()));
            }
            return null;
        } catch (Exception e) {
            EventTrackSafetyUtils.trackError(this.context, 10100, com.aimi.android.common.stat.b.c(e));
            return null;
        }
    }

    private List<Integer> getVisiblePositions() {
        int childCount = this.dataContainer.getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            if (isChildItemOnScreen(this.dataContainer.getChildAt(i), this.tabLayout)) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    private void init() {
        this.tabLayout.setOnScrollChangeListener(this);
        this.tabLayout.setOnTabBarDataChangeListener(new com.xunmeng.pinduoduo.app_base_ui.b.a(this) { // from class: com.xunmeng.pinduoduo.util.impr.c
            private final TabBarViewTrackableManager b;

            @Override // com.xunmeng.pinduoduo.app_base_ui.b.a
            public void a() {
                this.b.bridge$lambda$0$TabBarViewTrackableManager();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private boolean isViewVisibleOnScreen() {
        if (this.tabLayout.getVisibility() == 0 && this.dataContainer.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$checkOnListDataChange$0$TabBarViewTrackableManager() {
        OnTrackableChangeListener onTrackableChangeListener;
        if (this.tabLayout != null && this.dataContainer != null && isViewVisibleOnScreen() && (onTrackableChangeListener = this.onTrackableChangeListener) != null) {
            onTrackableChangeListener.onTrackableChange();
        }
    }

    public void onScrollChanged(int i, int i2, int i3, int i4) {
        OnTrackableChangeListener onTrackableChangeListener;
        if (i == i3 && i2 == i4) {
            return;
        }
        long j = this.lastChangeTime;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.lastChangeTime = uptimeMillis;
        if (uptimeMillis - j >= 100 && isViewVisibleOnScreen() && (onTrackableChangeListener = this.onTrackableChangeListener) != null) {
            onTrackableChangeListener.onTrackableChange();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public void track(List<Trackable> list) {
        try {
            this.mTrack.track(list);
        } catch (Exception e) {
            EventTrackSafetyUtils.trackError(this.context, 10100, com.aimi.android.common.stat.b.c(e));
        }
    }

    public TabBarViewTrackableManager(Context context, com.xunmeng.android_ui.tablayout.e eVar, ITrack iTrack) {
        this.context = context;
        this.tabLayout = eVar;
        this.dataContainer = eVar.getTitleContainer();
        this.mTrack = iTrack;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: checkOnListDataChange */
    public void bridge$lambda$0$TabBarViewTrackableManager() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.PddUI).postDelayed("TabBarViewTrackableManager#checkOnListDataChange", new Runnable(this) { // from class: com.xunmeng.pinduoduo.util.impr.d

            /* renamed from: a  reason: collision with root package name */
            private final TabBarViewTrackableManager f25203a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25203a.lambda$checkOnListDataChange$0$TabBarViewTrackableManager();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25203a = this;
            }
        }, 50L);
    }

    private boolean isChildItemOnScreen(View view, com.xunmeng.android_ui.tablayout.e eVar) {
        int scrollX = eVar.getScrollX();
        int left = view.getLeft();
        if (view.getWidth() > 0 && view.getHeight() > 0 && left >= scrollX && left + view.getWidth() <= scrollX + eVar.getWidth()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public boolean trackEndEnabled() {
        return e.a(this);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public void setOnTrackableChangeListener(OnTrackableChangeListener onTrackableChangeListener) {
        this.onTrackableChangeListener = onTrackableChangeListener;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public void trackEnd(List list) {
        e.b(this, list);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public boolean isIdle() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TrackableManager
    public void release() {
        e.c(this);
    }
}
