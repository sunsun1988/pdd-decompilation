package com.xunmeng.pinduoduo.timeline.widget.danmu;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Message;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.util.MarmotErrorEvent;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.widget.danmu.l;
import com.xunmeng.pinduoduo.timeline.widget.danmu.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m<T> {
    public static final double c = com.xunmeng.pinduoduo.basekit.commonutil.b.h(Configuration.getInstance().getConfiguration("timeline.danmu_time_interval_protect_factor", "0.2"), 0.2d);
    private static long n;

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<BaseDanMuContainer<T>> f25060a;
    public final long b;
    final PddHandler d;
    public boolean e;
    public AnimatorSet f;
    public Animator g;
    public boolean h;
    public long i;
    public long j;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    class a implements PddHandler.b {
        private boolean j(Fragment fragment) {
            return (fragment == null || !fragment.isAdded() || com.xunmeng.pinduoduo.util.a.c(fragment.getContext())) ? false : true;
        }

        a() {
        }

        protected void b(BaseDanMuContainer<T> baseDanMuContainer) {
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075qt", "0");
            long danMuShowInterval = baseDanMuContainer.getDanMuShowInterval();
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            double d = (double) danMuShowInterval;
            double d2 = m.c;
            Double.isNaN(d);
            if (c - m.this.i < d * d2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075qu", "0");
                return;
            }
            Fragment currentFragment = baseDanMuContainer.getCurrentFragment();
            w<T> wVar = baseDanMuContainer.danMuCache;
            if (j(currentFragment) && wVar != null) {
                LayoutInflater layoutInflater = currentFragment.getLayoutInflater();
                if (layoutInflater == null) {
                    PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075qX", "0");
                    return;
                }
                l<T> dataLinkedList = baseDanMuContainer.getDataLinkedList();
                if (dataLinkedList.k()) {
                    PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075qY", "0");
                    return;
                }
                m.this.k(baseDanMuContainer);
                l.a<T> l = dataLinkedList.l();
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "onStartRunning: list: " + dataLinkedList, "0");
                if (dataLinkedList.n()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075re", "0");
                    m.this.d.sendEmptyMessage("DanMuHandler#onStartRunning", 5);
                    return;
                } else if (l == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075rf", "0");
                    HashMap hashMap = new HashMap(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Message", "onStartRunning: currentDanMuDataNode is null");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "DataList", dataLinkedList.toString());
                    com.xunmeng.pinduoduo.social.common.q.b.b.a(MarmotErrorEvent.DANMU_RUNNING_UNEXPECTED, hashMap);
                    m.this.d.sendEmptyMessage("DanMuHandler#onStartRunning", 5);
                    return;
                } else {
                    T t = l.f25059a;
                    if (t == null) {
                        PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rC", "0");
                        HashMap hashMap2 = new HashMap(2);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "Message", "onStartRunning: Data does not exist");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "DataList", dataLinkedList.toString());
                        com.xunmeng.pinduoduo.social.common.q.b.b.a(MarmotErrorEvent.DANMU_RUNNING_UNEXPECTED, hashMap2);
                        m.this.d.sendEmptyMessage("DanMuHandler#onStartRunning", 5);
                        return;
                    }
                    View a2 = wVar.a(baseDanMuContainer, layoutInflater);
                    if (a2.getParent() != null) {
                        HashMap hashMap3 = new HashMap(2);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "Message", "onStartRunning: cache is not used");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "DataList", dataLinkedList.toString());
                        com.xunmeng.pinduoduo.social.common.q.b.b.a(MarmotErrorEvent.DANMU_RUNNING_UNEXPECTED, hashMap3);
                        PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rQ", "0");
                        a2 = baseDanMuContainer.createDanMuItemView(layoutInflater);
                    }
                    baseDanMuContainer.addView(baseDanMuContainer.bindData(t, a2));
                    if (baseDanMuContainer.state == 1) {
                        if (dataLinkedList.o()) {
                            m.this.d.sendEmptyMessageDelayed("DanMuHandler#onStartRunning", 5, danMuShowInterval);
                        } else {
                            m.this.d.sendEmptyMessageDelayed("DanMuHandler#onStartRunning", 0, danMuShowInterval);
                        }
                        m.this.i = c;
                        return;
                    }
                    return;
                }
            }
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075qv", "0");
        }

        protected void c(BaseDanMuContainer<T> baseDanMuContainer) {
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rR", "0");
            if (baseDanMuContainer.getChildCount() == 0) {
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rS", "0");
                return;
            }
            View childAt = baseDanMuContainer.getChildAt(0);
            Animator transparentAnimator = baseDanMuContainer.getTransparentAnimator();
            if (transparentAnimator == null) {
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rT", "0");
                return;
            }
            m.this.g = transparentAnimator.clone();
            m.this.g.setTarget(childAt);
            m.this.g.start();
        }

        protected void d(BaseDanMuContainer<T> baseDanMuContainer, JSONObject jSONObject) {
            T t = (T) jSONObject.opt(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            boolean optBoolean = jSONObject.optBoolean("isPending", false);
            m.this.d.removeMessages(0);
            if (t == null) {
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rU", "0");
                return;
            }
            Fragment currentFragment = baseDanMuContainer.getCurrentFragment();
            w<T> wVar = baseDanMuContainer.danMuCache;
            if (currentFragment != null && wVar != null) {
                LayoutInflater layoutInflater = currentFragment.getLayoutInflater();
                if (layoutInflater == null) {
                    PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rW", "0");
                    return;
                }
                l<T> dataLinkedList = baseDanMuContainer.getDataLinkedList();
                if (optBoolean) {
                    if (m.this.e) {
                        if (dataLinkedList.k()) {
                            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rX", "0");
                            HashMap hashMap = new HashMap(2);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Message", "onDanMuInsert: pending-list is empty");
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "DataList", dataLinkedList.toString());
                            com.xunmeng.pinduoduo.social.common.q.b.b.a(MarmotErrorEvent.DANMU_RUNNING_UNEXPECTED, hashMap);
                        } else {
                            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "pending: insertData = " + t, "0");
                            baseDanMuContainer.bindData(t, baseDanMuContainer.getChildAt(baseDanMuContainer.getChildCount() - 1));
                            if (dataLinkedList.c != null) {
                                dataLinkedList.c.f25059a = t;
                            }
                        }
                    } else {
                        PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "onDanMuInsert: First pending... insertData: " + t, "0");
                        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(m.this.f).f(r.b);
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(m.this.g).f(s.b);
                        m.this.e = true;
                        baseDanMuContainer.addView(baseDanMuContainer.bindData(t, baseDanMuContainer.createDanMuItemView(layoutInflater)));
                        m.this.j = c;
                        dataLinkedList.g(t);
                        dataLinkedList.l();
                        PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "First pending: list: " + dataLinkedList, "0");
                    }
                    if (dataLinkedList.o()) {
                        m.this.d.sendEmptyMessageDelayed("DanMuHandler#onDanMuInsert", 5, baseDanMuContainer.getDanMuShowInterval());
                        return;
                    } else {
                        m.this.d.sendEmptyMessageDelayed("DanMuHandler#onDanMuInsert", 0, baseDanMuContainer.getDanMuShowInterval());
                        return;
                    }
                }
                if (m.this.e) {
                    m.this.k(baseDanMuContainer);
                    m.this.e = false;
                }
                long danMuItemInsertDelay = baseDanMuContainer.getDanMuItemInsertDelay();
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "Not pending: insertDelay = " + danMuItemInsertDelay, "0");
                if (danMuItemInsertDelay == 0) {
                    long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(m.this.f).f(t.b);
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(m.this.g).f(u.b);
                    baseDanMuContainer.addView(baseDanMuContainer.bindData(t, baseDanMuContainer.createDanMuItemView(layoutInflater)));
                    m.this.j = c2;
                    dataLinkedList.g(t);
                    dataLinkedList.l();
                    PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "Not pending: " + dataLinkedList, "0");
                    if (dataLinkedList.o()) {
                        m.this.d.sendEmptyMessageDelayed("DanMuHandler#onDanMuInsert", 5, baseDanMuContainer.getDanMuShowInterval());
                        return;
                    } else {
                        m.this.d.sendEmptyMessageDelayed("DanMuHandler#onDanMuInsert", 0, baseDanMuContainer.getDanMuShowInterval());
                        return;
                    }
                }
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "Not pending: insertData = " + t, "0");
                dataLinkedList.g(t);
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "Not pending: list: " + dataLinkedList, "0");
                m.this.d.sendEmptyMessageDelayed("DanMuHandler#onDanMuInsert", 0, danMuItemInsertDelay);
                return;
            }
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075rV", "0");
        }

        protected void e(BaseDanMuContainer<T> baseDanMuContainer, T t) {
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "onDanMuDelete: deleteData = " + t, "0");
            l<T> dataLinkedList = baseDanMuContainer.getDataLinkedList();
            if (dataLinkedList.k()) {
                PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075si", "0");
                HashMap hashMap = new HashMap(2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Message", "onDanMuDelete: DanMu container is not totally prepared");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "DataList", dataLinkedList.toString());
                com.xunmeng.pinduoduo.social.common.q.b.b.a(MarmotErrorEvent.DANMU_RUNNING_UNEXPECTED, hashMap);
                return;
            }
            m.this.k(baseDanMuContainer);
            dataLinkedList.h(t);
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "onDanMuDelete: list: " + dataLinkedList, "0");
        }

        protected void f(final BaseDanMuContainer<T> baseDanMuContainer) {
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075sz", "0");
            final l<T> dataLinkedList = baseDanMuContainer.getDataLinkedList();
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "onDanMuAllVanish: list: " + dataLinkedList, "0");
            m.this.k(baseDanMuContainer);
            dataLinkedList.m();
            int childCount = baseDanMuContainer.getChildCount();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < childCount; i++) {
                View childAt = baseDanMuContainer.getChildAt(i);
                Animator itemVanishAnimator = baseDanMuContainer.getItemVanishAnimator();
                if (itemVanishAnimator == null) {
                    PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075sX", "0");
                    return;
                }
                Animator clone = itemVanishAnimator.clone();
                clone.setTarget(childAt);
                arrayList.add(clone);
            }
            m.this.f = new AnimatorSet();
            m.this.f.playTogether(arrayList);
            m.this.f.addListener(new com.xunmeng.pinduoduo.social.common.k.a() { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.m.a.1
                @Override // com.xunmeng.pinduoduo.social.common.k.a, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075r0", "0");
                    m.this.h = true;
                    m.this.d.removeMessages(0);
                }

                @Override // com.xunmeng.pinduoduo.social.common.k.a, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075qs", "0");
                    a.this.g(baseDanMuContainer);
                    if (m.this.h) {
                        m.this.h = false;
                    } else if (baseDanMuContainer.isEnableRepeatScroll) {
                        if (dataLinkedList.k()) {
                            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075qZ", "0");
                        } else if (!m.this.d.hasMessages(0) && baseDanMuContainer.state == 1) {
                            m.this.d.sendEmptyMessageDelayed("DanMuHandler#onDanMuAllVanish", 0, baseDanMuContainer.getDanMuNextRoundStartsWaitTime());
                        }
                    }
                }
            });
            m.this.f.start();
        }

        public void g(BaseDanMuContainer<T> baseDanMuContainer) {
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "onRoundEnd: views number: " + baseDanMuContainer.getChildCount(), "0");
            baseDanMuContainer.removeAllViews();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(BaseDanMuContainer baseDanMuContainer) {
            PLog.logI("timeline.danmu.DanMuHandler" + m.this.b, "\u0005\u00075tf", "0");
            m.this.d.removeCallbacksAndMessages(null);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(baseDanMuContainer).f(v.b);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(final Message message) {
            final BaseDanMuContainer<T> baseDanMuContainer = m.this.f25060a.get();
            if (baseDanMuContainer != null && baseDanMuContainer.isFragmentActive()) {
                b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, message, baseDanMuContainer) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.p
                    private final m.a b;
                    private final Message c;
                    private final BaseDanMuContainer d;

                    @Override // com.xunmeng.pinduoduo.amui.a.c
                    public void a() {
                        this.b.i(this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = message;
                        this.d = baseDanMuContainer;
                    }
                }).b(new com.xunmeng.pinduoduo.amui.a.c(this, baseDanMuContainer) { // from class: com.xunmeng.pinduoduo.timeline.widget.danmu.q
                    private final m.a b;
                    private final BaseDanMuContainer c;

                    @Override // com.xunmeng.pinduoduo.amui.a.c
                    public void a() {
                        this.b.h(this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = baseDanMuContainer;
                    }
                }).c("timeline.danmu.DanMuHandler");
            } else {
                m.this.d.removeCallbacksAndMessages(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ void i(Message message, BaseDanMuContainer baseDanMuContainer) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                f(baseDanMuContainer);
                                return;
                            }
                            return;
                        } else if (message.obj != null) {
                            e(baseDanMuContainer, message.obj);
                            return;
                        } else {
                            return;
                        }
                    } else if (message.obj instanceof JSONObject) {
                        d(baseDanMuContainer, (JSONObject) message.obj);
                        return;
                    } else {
                        return;
                    }
                }
                c(baseDanMuContainer);
                return;
            }
            b(baseDanMuContainer);
        }
    }

    public void l() {
        this.e = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(BaseDanMuContainer<T> baseDanMuContainer) {
        T t;
        PLog.logI("timeline.danmu.DanMuHandler" + this.b, "\u0005\u00075qx", "0");
        l<T> dataLinkedList = baseDanMuContainer.getDataLinkedList();
        if (dataLinkedList.n()) {
            PLog.logI("timeline.danmu.DanMuHandler" + this.b, "\u0005\u00075qy", "0");
            return;
        }
        l.a<T> aVar = dataLinkedList.c;
        if (aVar == null) {
            PLog.logI("timeline.danmu.DanMuHandler" + this.b, "\u0005\u00075qz", "0");
            HashMap hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Message", "pendingInsertEnd: currentDanMuDataNode is null");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "DataList", dataLinkedList.toString());
            com.xunmeng.pinduoduo.social.common.q.b.b.a(MarmotErrorEvent.DANMU_RUNNING_UNEXPECTED, hashMap);
        } else if (this.e) {
            this.e = false;
            T t2 = aVar.f25059a;
            if (!baseDanMuContainer.isEnableRepeatScroll && t2 != null) {
                dataLinkedList.h(t2);
            }
            if (baseDanMuContainer.getOnInsertListener() != null && t2 != null) {
                baseDanMuContainer.getOnInsertListener().a(t2);
                PLog.logI("timeline.danmu.DanMuHandler" + this.b, "onPendingInsertEnd data: " + t2, "0");
            }
        } else if (ci.z() && !baseDanMuContainer.isEnableRepeatScroll && (t = aVar.f25059a) != null) {
            dataLinkedList.h(t);
        }
    }

    public void m() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).f(n.b);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.g).f(o.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(BaseDanMuContainer<T> baseDanMuContainer) {
        long j = n;
        n = 1 + j;
        this.b = j;
        this.f25060a = new WeakReference<>(baseDanMuContainer);
        this.g = new ObjectAnimator();
        this.f = new AnimatorSet();
        this.d = ThreadPool.getInstance().newMainHandler(ThreadBiz.PXQ, new a());
    }
}
