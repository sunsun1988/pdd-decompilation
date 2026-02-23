package com.xunmeng.pinduoduo.social.mall.base.fragment;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.IEvent;
import com.android.efix.d;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.track.EpvTracker;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.l;
import com.xunmeng.pinduoduo.interfaces.m;
import com.xunmeng.pinduoduo.social.mall.base.a.b;
import com.xunmeng.pinduoduo.social.mall.base.fragment.a.a;
import com.xunmeng.pinduoduo.social.mall.base.fragment.b.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class BaseChildTrackMallMomentFragment<V extends a, P extends com.xunmeng.pinduoduo.social.mall.base.fragment.a.a<V>, A extends b> extends BaseMallMomentFragment<V, P, A> implements l {
    protected int d;
    protected int e;
    protected String f;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f22302a = com.xunmeng.pinduoduo.social.mall.c.a.q();
    private volatile boolean w = false;
    private boolean x = false;

    private void y() {
        if (!this.w && this.x) {
            this.w = true;
            h(true);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752R", "0");
        }
    }

    public void g(boolean z) {
        if (this.x != z) {
            if (this.w && !z) {
                this.w = z;
                PLog.logI(com.pushsdk.a.d, "\u0005\u000752S", "0");
                h(this.w);
            } else if (!this.w && isResumed() && z) {
                this.w = z;
                PLog.logI(com.pushsdk.a.d, "\u0005\u000752Y", "0");
                h(this.w);
            }
            this.x = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(boolean z) {
        if (z) {
            if (l()) {
                i();
            }
            if (this.epvTracker != null) {
                this.epvTracker.g();
            }
        } else if (this.epvTracker != null) {
            this.epvTracker.d(false);
        }
    }

    public void i() {
        Map<String, String> pageSource;
        if (this.pvCount > 0) {
            if (this.epvTracker != null) {
                this.epvTracker.e();
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000753p", "0");
        IEvent pVEvent = getPVEvent();
        if (pVEvent != null) {
            HashMap hashMap = new HashMap(32);
            FragmentActivity activity = getActivity();
            if ((activity instanceof com.xunmeng.pinduoduo.base.activity.b) && (pageSource = ((com.xunmeng.pinduoduo.base.activity.b) activity).getPageSource(false, getIndex())) != null && !pageSource.isEmpty()) {
                hashMap.putAll(pageSource);
            }
            EventTrackSafetyUtils.trackEvent(this, EventTrackSafetyUtils.FragmentType.CURRENT, pVEvent, hashMap);
        }
        this.pvCount++;
    }

    public void j() {
        if (this.epvTracker != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753w", "0");
            EventTrackSafetyUtils.with(this, EventTrackSafetyUtils.FragmentType.CURRENT).appendSafely(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, this.f).append(getEpvBackExtra()).op(EventStat.Op.EPV).subOp("back").track();
        }
    }

    public void k() {
        if (this.epvTracker != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753U", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "enter_time", String.valueOf(this.epvTracker.m()));
            String str = this.f;
            if (str != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, str);
            }
            Map<String, String> epvLeaveExtra = getEpvLeaveExtra();
            if (epvLeaveExtra != null) {
                hashMap.putAll(epvLeaveExtra);
            }
            EventTrackSafetyUtils.trackEvent(this, EventTrackSafetyUtils.FragmentType.CURRENT, EventWrapper.wrap(EventStat.Op.EPV).subOp("leave"), hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void registerEpvTracker() {
        if (this.f22302a && l()) {
            this.epvTracker = new EpvTracker(this) { // from class: com.xunmeng.pinduoduo.social.mall.base.fragment.BaseChildTrackMallMomentFragment.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f22303a;

                @Override // com.xunmeng.pinduoduo.base.track.EpvTracker
                public void c(EpvTracker.Action action) {
                    if (d.c(new Object[]{action}, this, f22303a, false, 14283).f1422a) {
                        return;
                    }
                    super.c(action);
                    BaseChildTrackMallMomentFragment.this.f = action.toString();
                }

                @Override // com.xunmeng.pinduoduo.base.track.EpvTracker
                public void d(boolean z) {
                    if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f22303a, false, 14288).f1422a) {
                        return;
                    }
                    PLog.logI("Pdd.BaseChildTrackMallMomentFragment", "epvTracker onLeave leaveCount=" + BaseChildTrackMallMomentFragment.this.d + ", backCount=" + BaseChildTrackMallMomentFragment.this.e, "0");
                    if (BaseChildTrackMallMomentFragment.this.getContext() != null && BaseChildTrackMallMomentFragment.this.d == BaseChildTrackMallMomentFragment.this.e) {
                        BaseChildTrackMallMomentFragment.this.d++;
                        BaseChildTrackMallMomentFragment.this.k();
                    }
                }

                @Override // com.xunmeng.pinduoduo.base.track.EpvTracker
                public void e() {
                    if (d.c(new Object[0], this, f22303a, false, 14290).f1422a) {
                        return;
                    }
                    PLog.logI("Pdd.BaseChildTrackMallMomentFragment", "epvTracker onBack leaveCount=" + BaseChildTrackMallMomentFragment.this.d + ", backCount=" + BaseChildTrackMallMomentFragment.this.e, "0");
                    if (BaseChildTrackMallMomentFragment.this.getActivity() != null && BaseChildTrackMallMomentFragment.this.d > BaseChildTrackMallMomentFragment.this.e) {
                        BaseChildTrackMallMomentFragment.this.e++;
                        BaseChildTrackMallMomentFragment.this.j();
                    }
                }
            };
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean isNestedFragment(boolean z) {
        if (l()) {
            if (!z && super.isNestedFragment(z)) {
                return true;
            }
            return false;
        }
        return super.isNestedFragment(z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        y();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.w) {
            this.w = false;
            h(false);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        g(z);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public void F(m mVar) {
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public int D() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public boolean K() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public boolean L() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.fragment.BaseMallMomentFragment, com.xunmeng.pinduoduo.social.mall.a.e.c
    public Fragment c() {
        return this;
    }

    protected boolean l() {
        return false;
    }
}
