package com.xunmeng.pinduoduo.util.impr;

import android.os.Message;
import android.os.SystemClock;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ImpressionTracker implements OnTrackableChangeListener {
    private static final int EMPTY_LIMIT = 2;
    private static final int MSG_START_TRACKING = 0;
    private static final int MSG_TRACKABLE_CHANGED = 1;
    private static final int START_DELAY = 100;
    private static final String TAG = "ImpressionTracker";
    private TrackableManager mTrackableManager;
    private boolean started;
    private Map<Trackable, Trackable> mTrackingList = new HashMap();
    private Map<Trackable, Trackable> mTrackedList = new HashMap();
    private int mEmptyCount = 0;
    private a mHandlerTimer = new a(300) { // from class: com.xunmeng.pinduoduo.util.impr.ImpressionTracker.1
        @Override // com.xunmeng.pinduoduo.util.impr.a
        public void b() {
            ImpressionTracker.this.update();
        }
    };
    private PddHandler.b mPddCallback = new PddHandler.b() { // from class: com.xunmeng.pinduoduo.util.impr.ImpressionTracker.2
        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 0) {
                if (i == 1) {
                    ImpressionTracker.this.onTrackableChangeInternal();
                    return;
                }
                return;
            }
            ImpressionTracker.this.startTrackingInternal();
        }
    };
    private PddHandler mainHandler = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, this.mPddCallback);

    /* JADX INFO: Access modifiers changed from: private */
    public void startTrackingInternal() {
        this.mEmptyCount = 0;
        this.mHandlerTimer.c();
        List<Trackable> trackables = this.mTrackableManager.getTrackables();
        if (trackables != null && l.u(trackables) > 0) {
            this.mTrackingList.clear();
            Iterator V = l.V(trackables);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                l.I(this.mTrackingList, trackable, trackable);
            }
        }
        this.started = true;
    }

    public void startTracking() {
        startTracking(false);
    }

    private void impr(List<Trackable> list) {
        if (l.M(this.mTrackingList) == 0) {
            return;
        }
        boolean z = true;
        Iterator<Trackable> it = this.mTrackingList.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!this.mTrackedList.containsKey(it.next())) {
                z = false;
                break;
            }
        }
        if (z && this.mTrackableManager.isIdle()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075wB", "0");
            this.mHandlerTimer.d();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (this.mTrackingList.containsKey(trackable) && !this.mTrackedList.containsKey(trackable)) {
                if (trackable.time - ((Trackable) l.h(this.mTrackingList, trackable)).time >= 300) {
                    if (NewAppConfig.debuggable()) {
                        PLog.logD(TAG, "impr on " + trackable, "0");
                    }
                    arrayList.add(trackable);
                    l.I(this.mTrackedList, trackable, trackable);
                }
            }
        }
        if (l.u(arrayList) > 0) {
            try {
                this.mTrackableManager.track(arrayList);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10100, com.aimi.android.common.stat.b.c(e));
            }
        }
    }

    private void imprEnd(List<Trackable> list) {
        Trackable trackable;
        if (!this.mTrackableManager.trackEndEnabled()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        long uptimeMillis = SystemClock.uptimeMillis();
        for (Trackable trackable2 : this.mTrackingList.keySet()) {
            if (!list.contains(trackable2) && (trackable = (Trackable) l.h(this.mTrackedList, trackable2)) != null) {
                long j = 0;
                if (trackable.elaspedTime == 0) {
                    long j2 = uptimeMillis - trackable.time;
                    if (j2 > 0) {
                        j = j2;
                    }
                    trackable.elaspedTime = j;
                    arrayList.add(trackable);
                }
            }
        }
        callbackImprEnd(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTrackableChangeInternal() {
        if (!this.started) {
            return;
        }
        this.mEmptyCount = 0;
        List<Trackable> trackables = this.mTrackableManager.getTrackables();
        if (trackables != null && l.u(trackables) != 0) {
            Iterator V = l.V(trackables);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (!this.mTrackingList.containsKey(trackable)) {
                    l.I(this.mTrackingList, trackable, trackable);
                }
            }
            this.mHandlerTimer.e();
            return;
        }
        this.mHandlerTimer.e();
    }

    private void removeOffScreenTrackables(List<Trackable> list) {
        Iterator<Map.Entry<Trackable, Trackable>> it = this.mTrackingList.entrySet().iterator();
        while (it.hasNext()) {
            if (!list.contains(it.next().getKey())) {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void update() {
        List<Trackable> trackables = this.mTrackableManager.getTrackables();
        if (trackables != null && l.u(trackables) != 0) {
            this.mEmptyCount = 0;
            impr(trackables);
            imprEnd(trackables);
            removeOffScreenTrackables(trackables);
            Iterator V = l.V(trackables);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (!this.mTrackingList.containsKey(trackable)) {
                    l.I(this.mTrackingList, trackable, trackable);
                }
            }
            return;
        }
        int i = this.mEmptyCount + 1;
        this.mEmptyCount = i;
        if (i >= 2) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075wy", "0");
            this.mHandlerTimer.d();
            this.mEmptyCount = 0;
        }
    }

    public void finish() {
        this.mHandlerTimer.d();
        this.mTrackingList.clear();
        this.mTrackedList.clear();
        this.mTrackableManager.release();
    }

    public void forceTrackEnd() {
        if (!this.mTrackableManager.trackEndEnabled()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Trackable trackable : this.mTrackedList.keySet()) {
            long j = 0;
            if (trackable.elaspedTime == 0) {
                long j2 = uptimeMillis - trackable.time;
                if (j2 > 0) {
                    j = j2;
                }
                trackable.elaspedTime = j;
                arrayList.add(trackable);
            }
        }
        callbackImprEnd(arrayList);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.OnTrackableChangeListener
    public void onTrackableChange() {
        if (this.mainHandler.hasMessages(1)) {
            this.mainHandler.removeMessages(1);
        }
        this.mainHandler.sendEmptyMessageDelayed("ImpressionTracker#onTrackableChange", 1, 100L);
    }

    public void startOrContinueTracking() {
        if (!this.started) {
            startTracking(false);
            return;
        }
        this.mEmptyCount = 0;
        onTrackableChange();
    }

    public void startTracking(boolean z) {
        if (z) {
            this.mTrackedList.clear();
        }
        if (this.mainHandler.hasMessages(0)) {
            this.mainHandler.removeMessages(0);
        }
        this.mainHandler.sendEmptyMessageDelayed("ImpressionTracker#startTracking", 0, 100L);
    }

    public ImpressionTracker(TrackableManager trackableManager) {
        this.mTrackableManager = trackableManager;
        trackableManager.setOnTrackableChangeListener(this);
    }

    private void callbackImprEnd(List<Trackable> list) {
        if (l.u(list) == 0) {
            return;
        }
        try {
            this.mTrackableManager.trackEnd(list);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10100, com.aimi.android.common.stat.b.c(e));
        }
    }

    public void stopTracking() {
        forceTrackEnd();
        if (this.mainHandler.hasMessages(0)) {
            this.mainHandler.removeMessages(0);
        }
        this.mHandlerTimer.d();
        update();
        this.mTrackingList.clear();
        this.started = false;
    }

    public boolean isStarted() {
        return this.started;
    }
}
