package com.xunmeng.pinduoduo.base.track;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.app_status.c;
import com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.e.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class EpvTracker {
    private static final boolean o;

    /* renamed from: a  reason: collision with root package name */
    private long f8682a;
    private Action b;
    protected BaseFragment f;
    private boolean n = false;
    private boolean p = true;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum Action {
        FORWARD("forward"),
        BACKWARD("backward"),
        FOREGROUND("foreground"),
        BACKGROUND("background"),
        SELECT_TAB("select_tab"),
        UPSLIDE("upslide"),
        DOWNSLIDE("downslide"),
        LEFTSLIDE("leftslide"),
        RIGHTSLIDE("rightslide");
        
        private String value;

        Action(String str) {
            this.value = str;
        }

        String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    static {
        boolean z = false;
        o = (e.c("ab_activity_opt_check_background_65100", false) || !com.aimi.android.common.build.a.Y()) ? true : true;
    }

    private boolean q(Context context) {
        boolean a2;
        if (o) {
            a2 = c.a();
        } else {
            a2 = AppUtils.a(context);
        }
        return !a2;
    }

    public void c(Action action) {
        this.b = action;
        Logger.logI("EpvTracker", "setAction action=" + action, "0");
    }

    public void d(boolean z) {
        Context context;
        String str;
        BaseFragment baseFragment = this.f;
        if (baseFragment != null && (context = baseFragment.getContext()) != null) {
            Logger.logI("EpvTracker", "onLeave action=" + this.b, "0");
            Map<String, String> l = l();
            l.put("enter_time", String.valueOf(this.f8682a));
            Action action = this.b;
            if (action != null) {
                l.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, action.getValue());
                if (this.b == Action.BACKWARD && (context instanceof BaseFragmentActivity)) {
                    if (((BaseFragmentActivity) context).aq == 1) {
                        str = "slide";
                    } else {
                        str = "click";
                    }
                    l.put("action_type", str);
                }
            }
            Map<String, String> epvLeaveExtra = this.f.getEpvLeaveExtra();
            if (epvLeaveExtra != null) {
                l.putAll(epvLeaveExtra);
            }
            EventTrackSafetyUtils.trackEvent(this.f, EventWrapper.wrap(EventStat.Op.EPV).subOp("leave"), l);
        }
    }

    public void e() {
        boolean z;
        String str;
        BaseFragment baseFragment = this.f;
        if (baseFragment != null && baseFragment.getActivity() != null) {
            Logger.logI("EpvTracker", "onBack action=" + this.b, "0");
            Map<String, String> epvBackExtra = this.f.getEpvBackExtra();
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.f);
            Action action = this.b;
            if (action != null) {
                z = true;
            } else {
                z = false;
            }
            if (action != null) {
                str = action.getValue();
            } else {
                str = null;
            }
            with.appendIf(z, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, str).append(epvBackExtra).op(EventStat.Op.EPV).subOp("back").track();
        }
    }

    public void h() {
        BaseFragment baseFragment = this.f;
        if (baseFragment == null || baseFragment.getActivity() == null || this.f.isHidden()) {
            return;
        }
        if (this.p) {
            this.p = false;
        } else if (this.n) {
            this.n = false;
            c(Action.BACKWARD);
        } else {
            c(Action.FOREGROUND);
        }
    }

    public void i() {
        BaseFragment baseFragment = this.f;
        if (baseFragment == null || baseFragment.getActivity() == null || this.f.isHidden()) {
            return;
        }
        if (q(this.f.getContext())) {
            c(Action.BACKGROUND);
        } else if (!com.xunmeng.pinduoduo.util.a.f().l(this.f.getActivity())) {
            this.n = true;
            c(Action.FORWARD);
        } else {
            c(Action.BACKWARD);
        }
    }

    public void j(boolean z) {
        c(Action.SELECT_TAB);
    }

    public Map<String, String> l() {
        return new HashMap();
    }

    public EpvTracker(BaseFragment baseFragment) {
        this.f = baseFragment;
    }

    public void g() {
        this.f8682a = TimeStamp.getRealLocalTimeV2();
    }

    public Action k() {
        return this.b;
    }

    public long m() {
        return this.f8682a;
    }
}
