package com.xunmeng.pinduoduo.global_notification.holder;

import android.app.Activity;
import android.app.PddActivityThread;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.aimi.android.common.stat.EventStat;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationViewHolderService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GlobalNotificationViewHolder implements IGlobalNotificationViewHolderService {
    private static Map<Integer, com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a> mListenerHashMap = new ConcurrentHashMap(6);
    public Activity mActivity;
    private Animation mAppearAnimation;
    public com.xunmeng.pinduoduo.global_notification.b.c mCurrentView;
    private Animation mDisappearAnimation;
    private int mMarginTop;
    public ViewGroup mRootView;
    public a mState;
    public PddHandler mHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
    public long mDuration = 5000;
    private int remainCount = 0;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f15603a;
        public long b;
        public long c;

        public String toString() {
            return "State{showState=" + this.f15603a + ", showTime=" + this.b + ", vibratorTime=" + this.c + '}';
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationViewHolderService
    public synchronized void addNotificationClickListener(int i, com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a aVar) {
        PLog.logI("GlobalNotificationViewHolder", "addNotificationClickListener type: " + i, "0");
        if (aVar == null) {
            return;
        }
        l.I(mListenerHashMap, Integer.valueOf(i), aVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationViewHolderService
    public void hide() {
        this.remainCount = 0;
        if (this.mCurrentView != null) {
            PLog.logI("GlobalNotificationViewHolder", "hide", "0");
            this.mState.f15603a = 3;
            this.mHandler.removeCallbacksAndMessages(null);
            this.mCurrentView.d();
        }
    }

    public synchronized void onNotificationClicked(GlobalEntity globalEntity, Activity activity) {
        PLog.logI("GlobalNotificationViewHolder", "onNotificationClicked mListenerHashMap: " + mListenerHashMap.toString(), "0");
        for (Map.Entry<Integer, com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a> entry : mListenerHashMap.entrySet()) {
            if (p.b(entry.getKey()) == globalEntity.getType()) {
                try {
                    PLog.logI("GlobalNotificationViewHolder", "onNotificationClicked clicked type " + globalEntity.getType(), "0");
                    entry.getValue().a(globalEntity, activity);
                } catch (Exception e) {
                    PLog.logE("GlobalNotificationViewHolder", Log.getStackTraceString(e), "0");
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationViewHolderService
    public synchronized void removeNotificationClickListener(int i) {
        PLog.logI("GlobalNotificationViewHolder", "removeNotificationClickListener type: " + i, "0");
        if (mListenerHashMap.containsKey(Integer.valueOf(i))) {
            mListenerHashMap.remove(Integer.valueOf(i));
        }
    }

    private void appearViewV2(GlobalEntity globalEntity, com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a aVar) {
        int i = this.remainCount;
        long j = i * 2500;
        this.remainCount = i + 1;
        PLog.logI("GlobalNotificationViewHolder", this.mState.toString() + ",remainCount:" + this.remainCount, "0");
        int i2 = this.mState.f15603a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    postShowAnimation(j, globalEntity, aVar);
                    return;
                }
                return;
            }
            long currentTimeMillis = System.currentTimeMillis() - this.mState.b;
            if (currentTimeMillis <= 2500 && currentTimeMillis >= 0) {
                postShowAnimation((j + 2500) - currentTimeMillis, globalEntity, aVar);
                return;
            } else {
                postShowAnimation(j, globalEntity, aVar);
                return;
            }
        }
        postShowAnimation(j + 2500, globalEntity, aVar);
    }

    private void blackListTrack(GlobalEntity globalEntity, ViewGroup viewGroup) {
        JsonObject jsonObject;
        if (viewGroup != null && globalEntity != null && (jsonObject = (JsonObject) m.b.a(globalEntity).g(com.xunmeng.pinduoduo.global_notification.holder.a.f15604a).b()) != null) {
            EventTrackSafetyUtils.with(viewGroup.getContext()).op(EventStat.Op.EVENT).subOp("push_unshow").append("code", 501).append("msg_id", (String) m.b.a(jsonObject.get("msg_id")).g(b.f15605a).c(com.pushsdk.a.d)).append("cid", (String) m.b.a(jsonObject.get("cid")).g(c.f15606a).c(com.pushsdk.a.d)).append("main_process", TextUtils.equals(l.F(viewGroup.getContext()), PddActivityThread.currentProcessName())).track();
        }
    }

    private void postShowAnimation(long j, final GlobalEntity globalEntity, final com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a aVar) {
        this.mHandler.postDelayed("GlobalNotificationViewHolder#postShowAnimation", new Runnable() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.1
            @Override // java.lang.Runnable
            public void run() {
                GlobalNotificationViewHolder.this.showAnimation(globalEntity, aVar);
            }
        }, j);
    }

    private void setGesture(Context context, final View view) {
        final GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.4
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (Math.abs(f2) > Math.abs(f) && f2 > ScreenUtil.dip2px(4.0f)) {
                    PLog.logI("GlobalNotificationViewHolder", GlobalNotificationViewHolder.this.mState.toString(), "0");
                    if (GlobalNotificationViewHolder.this.mState.f15603a == 1) {
                        GlobalNotificationViewHolder.this.mState.f15603a = 2;
                        GlobalNotificationViewHolder.this.mHandler.removeCallbacksAndMessages(null);
                        GlobalNotificationViewHolder.this.disappearAnimation(view);
                    }
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                return false;
            }
        });
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return gestureDetector.onTouchEvent(motionEvent);
            }
        });
    }

    public boolean isValidActivity() {
        if (this.mActivity != null) {
            if (Build.VERSION.SDK_INT < 18) {
                return true;
            }
            return !this.mActivity.isDestroyed();
        }
        return false;
    }

    public void showAnimation(final GlobalEntity globalEntity, final com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a aVar) {
        int i;
        this.remainCount--;
        com.xunmeng.pinduoduo.global_notification.b.c cVar = this.mCurrentView;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073yI", "0");
        com.xunmeng.pinduoduo.global_notification.b.a aVar2 = new com.xunmeng.pinduoduo.global_notification.b.a(this.mRootView, this.mMarginTop);
        this.mCurrentView = aVar2;
        aVar2.e(cVar);
        StringBuilder sb = new StringBuilder();
        sb.append("remainCount:");
        sb.append(this.remainCount);
        sb.append(", currentView hashcode:");
        sb.append(l.q(this.mCurrentView));
        sb.append(", previousView hashcode:");
        if (cVar != null) {
            i = l.q(cVar);
        } else {
            i = 0;
        }
        sb.append(i);
        PLog.logI("GlobalNotificationViewHolder", sb.toString(), "0");
        final com.xunmeng.pinduoduo.global_notification.b.c cVar2 = this.mCurrentView;
        final View b = cVar2.b();
        setGesture(b.getContext(), cVar2.b());
        com.xunmeng.pinduoduo.global_notification.a.a.a();
        this.mAppearAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                l.T(b, 0);
                GlobalNotificationViewHolder.this.mState.f15603a = 1;
                GlobalNotificationViewHolder.this.mState.b = System.currentTimeMillis();
                GlobalNotificationViewHolder.this.mHandler.postDelayed("GlobalNotificationViewHolder#onAnimationEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        GlobalNotificationViewHolder.this.disappearAnimation(b);
                    }
                }, GlobalNotificationViewHolder.this.mDuration);
                com.xunmeng.pinduoduo.global_notification.b.c f = cVar2.f();
                if (f != null) {
                    f.d();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                PLog.logI("GlobalNotificationViewHolder", "Show Global NotificationView:" + l.q(cVar2) + ",entity:" + com.xunmeng.pinduoduo.chat.api.foundation.f.e(globalEntity), "0");
                cVar2.c(globalEntity);
                b.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        PLog.logI("GlobalNotificationViewHolder", "OnClick Global NotificationView:" + l.q(cVar2) + ", entity:" + globalEntity.toString() + "Track State:" + GlobalNotificationViewHolder.this.mState.toString(), "0");
                        if (GlobalNotificationViewHolder.this.mState.f15603a == 1) {
                            cVar2.d();
                            if (GlobalNotificationViewHolder.this.isValidActivity()) {
                                PLog.logI("GlobalNotificationViewHolder", "Click Handle GlobalEntity.GlobalEntityClickHandler:" + globalEntity.getType(), "0");
                                if (aVar != null && com.xunmeng.pinduoduo.apollo.a.l().s("ab_app_chat_global_notification_view_holder_on_click_60400", true)) {
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073yG", "0");
                                    aVar.a(globalEntity, GlobalNotificationViewHolder.this.mActivity);
                                    return;
                                }
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00073yH", "0");
                                GlobalNotificationViewHolder.this.onNotificationClicked(globalEntity, GlobalNotificationViewHolder.this.mActivity);
                                t.a(90465, 83, 1);
                            }
                        }
                    }
                });
                GlobalNotificationViewHolder.this.trackImprGlobalNotification(globalEntity);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        b.startAnimation(this.mAppearAnimation);
        this.mState.f15603a = 0;
    }

    public void trackImprGlobalNotification(GlobalEntity globalEntity) {
        long j;
        if (globalEntity == null) {
            return;
        }
        long j2 = 0;
        long e = com.aimi.android.common.e.d.a().e("KEY_FROM_FOREGROUND_GAP_4340", 0L);
        if (e > 0) {
            j = SystemClock.elapsedRealtime() - e;
        } else {
            j = 0;
        }
        if (j >= 0) {
            j2 = j;
        }
        JsonObject jsonObject = (JsonObject) m.b.a(globalEntity).g(d.f15607a).b();
        if (jsonObject != null) {
            EventTrackSafetyUtils.Builder impr = EventTrackSafetyUtils.with(this.mActivity).pageElSn(99638).pageSection("user_notification").append("push_url", (String) m.b.a(jsonObject.get(LiveChatRichSpan.CONTENT_TYPE_CONTENT)).g(e.f15608a).c(com.pushsdk.a.d)).append("type", "app").append("from_foreground_gap", (Object) Long.valueOf(j2)).impr();
            int b = p.b((Integer) m.b.a(jsonObject).g(f.f15609a).g(g.f15610a).c(0));
            if (b != 0) {
                impr.append("show_style", b);
            }
            String str = (String) m.b.a(jsonObject).g(h.f15611a).g(i.f15612a).c(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                impr.append("msg_id", str);
            }
            impr.track();
        }
    }

    public GlobalNotificationViewHolder() {
    }

    public GlobalNotificationViewHolder(Activity activity) {
        bindActivity(activity);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationViewHolderService
    public void bindActivity(Activity activity) {
        PLog.logI("GlobalNotificationViewHolder", getClass().getPackage().toString(), "0");
        this.mActivity = activity;
        a aVar = new a();
        this.mState = aVar;
        aVar.f15603a = 3;
    }

    public void disappearAnimation(final View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        view.clearAnimation();
        this.mDisappearAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                GlobalNotificationViewHolder.this.mState.f15603a = 3;
                GlobalNotificationViewHolder.this.mHandler.post("GlobalNotificationViewHolder#onAnimationEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.global_notification.holder.GlobalNotificationViewHolder.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GlobalNotificationViewHolder.this.mRootView.removeView(view);
                        PLog.logI("GlobalNotificationViewHolder", "Global Notification Disappear on Animation End:" + l.q(GlobalNotificationViewHolder.this.mCurrentView), "0");
                    }
                });
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        view.startAnimation(this.mDisappearAnimation);
        this.mState.f15603a = 2;
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationViewHolderService
    public void showMsg(ViewGroup viewGroup, GlobalEntity globalEntity, int i, com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a aVar) {
        if (com.xunmeng.pinduoduo.chat.api.c.c.a()) {
            blackListTrack(globalEntity, viewGroup);
        } else if (viewGroup != null && globalEntity != null) {
            if (this.mRootView == null) {
                this.mRootView = viewGroup;
                this.mMarginTop = i;
                Context context = viewGroup.getContext();
                this.mAppearAnimation = AnimationUtils.loadAnimation(context, R.anim.pdd_res_0x7f0100a9);
                this.mDisappearAnimation = AnimationUtils.loadAnimation(context, R.anim.pdd_res_0x7f0100aa);
            }
            appearViewV2(globalEntity, aVar);
        }
    }
}
