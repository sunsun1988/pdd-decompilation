package com.xunmeng.pinduoduo.timeline.widget.danmu;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Message;
import android.support.v4.app.Fragment;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class BaseDanMuContainer<T> extends LinearLayout implements android.arch.lifecycle.f {
    private final float appearingPivotX;
    private final float appearingPivotY;
    protected Fragment currentFragment;
    w<T> danMuCache;
    m<T> danMuHandler;
    private long danMuItemAppearingTime;
    private long danMuItemDisappearingTime;
    protected long danMuItemInsertDelay;
    private final int danMuItemMaxNum;
    private long danMuItemTransparentTime;
    private final long danMuNextRoundStartsWaitTime;
    private final long danMuShowInterval;
    private final float disappearTransitionY;
    protected boolean isEnableRepeatScroll;
    private Animator itemVanishAnimator;
    private LayoutTransition layoutTransition;
    protected l<T> mDataLinkedList;
    protected a<T> onDanMuItemClickListener;
    protected b<T> onInsertListener;
    protected List<T> pauseInsertDataList;
    volatile int state;
    private Animator transparentAnimator;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a<T> {
        void a(T t);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b<T> {
        void a(T t);
    }

    public BaseDanMuContainer(Context context) {
        this(context, null);
    }

    public BaseDanMuContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void initState() {
        this.state = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ float lambda$setLayoutTransition$0$BaseDanMuContainer(float f) {
        if (f < 0.5d) {
            return 4.0f * f * f * f;
        }
        return (float) (1.0d - (Math.pow((f * (-2.0f)) + 2.0f, 3.0d) / 2.0d));
    }

    public abstract View bindData(T t, View view);

    public abstract View createDanMuItemView(LayoutInflater layoutInflater);

    public void impr() {
        setVisibility(0);
    }

    public void insert(T t) {
        insert(t, false);
    }

    private void initOtherAnimator() {
        if (this.transparentAnimator == null) {
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat(View.ALPHA, 1.0f, 0.0f));
            this.transparentAnimator = ofPropertyValuesHolder;
            ofPropertyValuesHolder.setDuration(this.danMuItemTransparentTime);
            this.transparentAnimator.addListener(new com.xunmeng.pinduoduo.social.common.k.a() { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.BaseDanMuContainer.2
                @Override // com.xunmeng.pinduoduo.social.common.k.a, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075qQ", "0");
                }

                @Override // com.xunmeng.pinduoduo.social.common.k.a, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075qE", "0");
                    if (x.a(BaseDanMuContainer.this.getContext()) && BaseDanMuContainer.this.getChildCount() > 0) {
                        BaseDanMuContainer.this.removeViewAt(0);
                    }
                }
            });
        }
        if (this.itemVanishAnimator == null) {
            ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat("translationY", 0.0f, -ScreenUtil.dip2px(this.disappearTransitionY)), PropertyValuesHolder.ofFloat(AnimationItem.TYPE_ALPHA, 1.0f, 0.0f));
            this.itemVanishAnimator = ofPropertyValuesHolder2;
            ofPropertyValuesHolder2.setDuration(this.danMuItemTransparentTime);
        }
    }

    public void clearData() {
        this.mDataLinkedList.j();
    }

    public void delete(final T t) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, t) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.g
            private final BaseDanMuContainer b;
            private final Object c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.lambda$delete$6$BaseDanMuContainer(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = t;
            }
        }).c("timeline.danmu.DanMuContainer");
    }

    public void destroy() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.h
            private final BaseDanMuContainer b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.lambda$destroy$7$BaseDanMuContainer();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("timeline.danmu.DanMuContainer");
    }

    public void dismiss() {
        setVisibility(8);
    }

    protected void initComponent() {
        this.danMuHandler = new m<>(this);
        this.danMuCache = new w<>(this.danMuItemMaxNum);
        this.mDataLinkedList = new l<>();
    }

    public void insert(final T t, final boolean z) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, t, z) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.f
            private final BaseDanMuContainer b;
            private final Object c;
            private final boolean d;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.lambda$insert$5$BaseDanMuContainer(this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = t;
                this.d = z;
            }
        }).c("timeline.danmu.DanMuContainer");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isFragmentActive() {
        Fragment fragment = this.currentFragment;
        if (fragment == null || !fragment.isAdded() || com.xunmeng.pinduoduo.util.a.c(this.currentFragment.getContext())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$destroy$7$BaseDanMuContainer() {
        if (this.state == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075rr", "0");
            this.danMuHandler.d.removeCallbacksAndMessages(null);
            this.danMuCache.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$insert$4$BaseDanMuContainer(Message message) {
        this.danMuHandler.d.sendMessage("BaseDanMuContainer#insert", message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$insert$5$BaseDanMuContainer(Object obj, boolean z) {
        if (this.state != 1 && this.state != 0) {
            if (this.pauseInsertDataList == null) {
                this.pauseInsertDataList = new ArrayList();
            }
            this.pauseInsertDataList.add(obj);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075s4", "0");
        JSONObject jSONObject = new JSONObject();
        Message message = null;
        try {
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, obj);
            jSONObject.put("isPending", z);
            message = Message.obtain();
            message.what = 3;
            message.obj = jSONObject;
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.danMuHandler.d.removeMessages(0);
        this.danMuHandler.d.removeMessages(5);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(message).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.j
            private final BaseDanMuContainer b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj2) {
                this.b.lambda$insert$4$BaseDanMuContainer((Message) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.state = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$pause$3$BaseDanMuContainer() {
        if (this.state == 1) {
            PLog.logI("timeline.danmu.DanMuContainer", "pause", "0");
            this.state = 2;
            this.danMuHandler.d.removeMessages(0);
            this.danMuHandler.k(this);
            while (getChildCount() > this.danMuItemMaxNum) {
                removeViewAt(0);
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuHandler).h(k.f25057a).f(c.b);
            this.danMuHandler.h = true;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075sJ\u0005\u0007%s", "0", Boolean.valueOf(this.danMuHandler.d.hasMessages(0)));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075sK\u0005\u0007%s", "0", Boolean.valueOf(this.danMuHandler.d.hasMessages(5)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$reset$8$BaseDanMuContainer() {
        PLog.logI("timeline.danmu.DanMuContainer", "reset", "0");
        this.state = 0;
        setLayoutTransition(null);
        removeAllViews();
        this.danMuHandler.d.removeCallbacksAndMessages(null);
        this.danMuHandler.l();
        this.danMuHandler.h = false;
        this.danMuHandler.m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$restart$2$BaseDanMuContainer() {
        if (this.state == 2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075sL", "0");
            this.danMuHandler.h = false;
            if (!this.danMuHandler.d.hasMessages(0)) {
                this.danMuHandler.d.sendEmptyMessageDelayed("BaseDanMuContainer#restart", 0, this.danMuShowInterval);
            }
            this.state = 1;
            notifyRestartInsert();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$start$1$BaseDanMuContainer() {
        if (this.state == 0) {
            PLog.logI("timeline.danmu.DanMuContainer", GestureAction.ACTION_START, "0");
            this.state = 1;
            if (getLayoutTransition() == null) {
                setLayoutTransition(this.layoutTransition);
            }
            if (!this.danMuHandler.d.hasMessages(0)) {
                this.danMuHandler.d.sendEmptyMessageDelayed("BaseDanMuContainer#start", 0, this.danMuShowInterval);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void notifyRestartInsert() {
        List<T> list = this.pauseInsertDataList;
        if (list != null && !list.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qN\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.pauseInsertDataList)));
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.pauseInsertDataList);
            while (V.hasNext()) {
                insert(V.next());
            }
            this.pauseInsertDataList.clear();
        }
    }

    public void pause() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.e
            private final BaseDanMuContainer b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.lambda$pause$3$BaseDanMuContainer();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("timeline.danmu.DanMuContainer");
    }

    protected void removePauseDataList(T t) {
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(this.pauseInsertDataList)) {
            this.pauseInsertDataList.remove(t);
        }
    }

    public void reset() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.i
            private final BaseDanMuContainer b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.lambda$reset$8$BaseDanMuContainer();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("timeline.danmu.DanMuContainer");
    }

    public void restart() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.d
            private final BaseDanMuContainer b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.lambda$restart$2$BaseDanMuContainer();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("timeline.danmu.DanMuContainer");
    }

    public void setDataList(List<T> list) {
        this.mDataLinkedList.e(list);
    }

    public void setLayoutTransition() {
        this.layoutTransition = new LayoutTransition();
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat(View.SCALE_X, 0.0f, 1.0f), PropertyValuesHolder.ofFloat(View.SCALE_Y, 0.0f, 1.0f), PropertyValuesHolder.ofFloat(View.ALPHA, 0.0f, 1.0f), PropertyValuesHolder.ofFloat("pivotX", ScreenUtil.dip2px(this.appearingPivotX), ScreenUtil.dip2px(this.appearingPivotX)), PropertyValuesHolder.ofFloat("pivotY", ScreenUtil.dip2px(this.appearingPivotY), ScreenUtil.dip2px(this.appearingPivotY)));
        TimeInterpolator timeInterpolator = com.xunmeng.pinduoduo.timeline.widget.danmu.a.f25056a;
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat(View.ALPHA, 0.0f, 0.0f));
        this.layoutTransition.setAnimator(2, ofPropertyValuesHolder);
        this.layoutTransition.setAnimator(3, ofPropertyValuesHolder2);
        this.layoutTransition.setDuration(2, this.danMuItemAppearingTime);
        this.layoutTransition.setDuration(3, 0L);
        this.layoutTransition.setInterpolator(0, timeInterpolator);
        this.layoutTransition.setInterpolator(1, timeInterpolator);
        this.layoutTransition.addTransitionListener(new LayoutTransition.TransitionListener() { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.BaseDanMuContainer.1
            @Override // android.animation.LayoutTransition.TransitionListener
            public void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
                PLog.logI("timeline.danmu.DanMuContainer", "isFragmentActive: " + BaseDanMuContainer.this.isFragmentActive(), "0");
                PLog.logI("timeline.danmu.DanMuContainer", "getChildCount: " + BaseDanMuContainer.this.getChildCount() + " danMuItemMaxNum: " + BaseDanMuContainer.this.danMuItemMaxNum, "0");
                if (i == 2) {
                    PLog.logI("timeline.danmu.DanMuContainer", "isFragmentActive: " + BaseDanMuContainer.this.isFragmentActive(), "0");
                    PLog.logI("timeline.danmu.DanMuContainer", "getChildCount: " + BaseDanMuContainer.this.getChildCount() + " danMuItemMaxNum: " + BaseDanMuContainer.this.danMuItemMaxNum, "0");
                    if (BaseDanMuContainer.this.isFragmentActive() && BaseDanMuContainer.this.getChildCount() == BaseDanMuContainer.this.danMuItemMaxNum) {
                        BaseDanMuContainer.this.danMuHandler.d.sendEmptyMessage("BaseDanMuContainer#startTransition", 1);
                    }
                }
            }

            @Override // android.animation.LayoutTransition.TransitionListener
            public void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
            }
        });
        setLayoutTransition(this.layoutTransition);
    }

    public void start() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.b
            private final BaseDanMuContainer b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.lambda$start$1$BaseDanMuContainer();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("timeline.danmu.DanMuContainer");
    }

    public BaseDanMuContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.v, i, 0);
        this.danMuItemMaxNum = obtainStyledAttributes.getInteger(7, 2);
        this.danMuShowInterval = obtainStyledAttributes.getInteger(8, 1000);
        this.danMuNextRoundStartsWaitTime = obtainStyledAttributes.getInteger(10, VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);
        this.danMuItemAppearingTime = obtainStyledAttributes.getInteger(3, 250);
        this.danMuItemDisappearingTime = obtainStyledAttributes.getInteger(4, 250);
        this.danMuItemTransparentTime = obtainStyledAttributes.getInteger(9, 250);
        this.danMuItemInsertDelay = obtainStyledAttributes.getInteger(6, 1000);
        this.appearingPivotX = obtainStyledAttributes.getDimension(1, 0.0f);
        this.appearingPivotY = obtainStyledAttributes.getDimension(2, 60.0f);
        this.disappearTransitionY = obtainStyledAttributes.getDimension(5, 20.0f);
        this.isEnableRepeatScroll = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        long max = Math.max(Math.max(this.danMuItemAppearingTime, this.danMuItemDisappearingTime), this.danMuItemTransparentTime);
        this.danMuItemAppearingTime = max;
        this.danMuItemDisappearingTime = max;
        this.danMuItemTransparentTime = max;
        initComponent();
        initState();
        setLayoutTransition();
        initOtherAnimator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void lambda$delete$6$BaseDanMuContainer(Object obj) {
        if ((ci.u() && this.state != 0) || this.state == 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075rw", "0");
            removePauseDataList(obj);
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = obj;
            this.danMuHandler.d.sendMessage("BaseDanMuContainer#delete", obtain);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qH", "0");
        view.setTranslationY(0.0f);
        if (getChildCount() > this.danMuItemMaxNum + 1) {
            this.danMuHandler.d.sendEmptyMessage("BaseDanMuContainer#startTransition", 1);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qG", "0");
        view.setTranslationY(0.0f);
    }

    public float getAppearingPivotX() {
        return this.appearingPivotX;
    }

    public float getAppearingPivotY() {
        return this.appearingPivotY;
    }

    public Fragment getCurrentFragment() {
        return this.currentFragment;
    }

    public long getDanMuItemAppearingTime() {
        return this.danMuItemAppearingTime;
    }

    public long getDanMuItemDisappearingTime() {
        return this.danMuItemDisappearingTime;
    }

    public long getDanMuItemInsertDelay() {
        return this.danMuItemInsertDelay;
    }

    public int getDanMuItemMaxNum() {
        return this.danMuItemMaxNum;
    }

    public long getDanMuItemTransparentTime() {
        return this.danMuItemTransparentTime;
    }

    public long getDanMuNextRoundStartsWaitTime() {
        return this.danMuNextRoundStartsWaitTime;
    }

    public long getDanMuShowInterval() {
        return this.danMuShowInterval;
    }

    public l<T> getDataLinkedList() {
        return this.mDataLinkedList;
    }

    public float getDisappearTransitionY() {
        return this.disappearTransitionY;
    }

    public Animator getItemVanishAnimator() {
        return this.itemVanishAnimator;
    }

    public a<T> getOnDanMuItemClickListener() {
        return this.onDanMuItemClickListener;
    }

    public b<T> getOnInsertListener() {
        return this.onInsertListener;
    }

    public int getState() {
        return this.state;
    }

    public Animator getTransparentAnimator() {
        return this.transparentAnimator;
    }

    public boolean isEnableRepeatScroll() {
        return this.isEnableRepeatScroll;
    }

    public void setCurrentFragment(Fragment fragment) {
        this.currentFragment = fragment;
    }

    public void setEnableRepeatScroll(boolean z) {
        this.isEnableRepeatScroll = z;
    }

    public void setItemVanishAnimator(Animator animator) {
        this.itemVanishAnimator = animator;
    }

    public void setOnDanMuItemClickListener(a<T> aVar) {
        this.onDanMuItemClickListener = aVar;
    }

    public void setOnInsertListener(b<T> bVar) {
        this.onInsertListener = bVar;
    }

    public void setTransparentAnimator(Animator animator) {
        this.transparentAnimator = animator;
    }
}
