package com.xunmeng.pinduoduo.ui_home_activity.b;

import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.home.api.IHome;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.activity.HomeActivity;
import com.xunmeng.pinduoduo.util_home_activity.HomeActivityUtil;
import com.xunmeng.router.Router;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private SparseArray<IHomeBiz.a.C0678a> e;
    private SparseArray<IHomeBiz.a.C0678a> f;
    private HomeActivity g;
    private PddHandler h;
    private boolean d = false;
    private PddHandler.e i = new PddHandler.e(this) { // from class: com.xunmeng.pinduoduo.ui_home_activity.b.b

        /* renamed from: a  reason: collision with root package name */
        private final a f25113a;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
        public void handleMessage(Message message) {
            this.f25113a.c(message);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25113a = this;
        }
    };
    private boolean j = i.a("ab_home_bottom_tab_track_info_6760", false);

    private void k() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sT", "0");
        if (!this.d) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            int keyAt = this.f.keyAt(i);
            if (n(keyAt) && !this.h.hasMessages(o(keyAt))) {
                Message obtain = Message.obtain();
                obtain.what = o(keyAt);
                obtain.obj = Integer.valueOf(keyAt);
                this.h.sendMessageDelayed("HomeBadgeTrack#trackBadge", obtain, 500L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void c(Message message) {
        if (message.obj != null && (message.obj instanceof Integer)) {
            int b = p.b((Integer) message.obj);
            if (n(b) && this.d) {
                IHomeBiz.a.C0678a c0678a = this.f.get(b);
                m(b, c0678a);
                this.e.put(b, c0678a);
            }
        }
    }

    private void m(int i, IHomeBiz.a.C0678a c0678a) {
        HomeBottomTab t = this.g.t(i);
        IHome iHome = (IHome) Router.build("home_interface").getGlobalService(IHome.class);
        if (t != null && c0678a != null) {
            HashMap hashMap = new HashMap();
            if (this.j && t.trackInfo != null) {
                HomeActivityUtil.addJsonObjectToMap(hashMap, t.trackInfo);
            }
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(NewBaseApplication.getContext()).pageElSn(t.getBadgeElSN()).append("page_section", "app_tab_list").append("page_name", "under_tab").append("badge_num", c0678a.b).append(iHome.getBottomTabExtMap(HomeActivityUtil.getUrlPath(t.link)));
            if (l.M(hashMap) > 0) {
                append.append(hashMap);
            }
            append.impr().track();
            PLog.logD("PddHome.HomeBadgeTrack", "trackExpore: BadgeElSN=" + t.getBadgeElSN() + ",badge_num=" + c0678a.b, "0");
        }
    }

    private boolean n(int i) {
        IHomeBiz.a.C0678a c0678a = this.e.get(i);
        IHomeBiz.a.C0678a c0678a2 = this.f.get(i);
        if (c0678a2 == null || !c0678a2.f16352a) {
            return false;
        }
        if (c0678a == null) {
            return true;
        }
        return !TextUtils.equals(HomeActivityUtil.badgeString(c0678a.b), HomeActivityUtil.badgeString(c0678a2.b));
    }

    public void a(boolean z) {
        PLog.logI("PddHome.HomeBadgeTrack", "onVisibleChange visible:" + z, "0");
        this.d = z;
        k();
    }

    public void b(int i, IHomeBiz.a.C0678a c0678a) {
        if (c0678a != null && c0678a.f16352a) {
            PLog.logI("PddHome.HomeBadgeTrack", "onTabBadgeSet tab:" + i + ",param.number:" + c0678a.b + ",param.show:" + c0678a.f16352a, "0");
            this.f.put(i, c0678a);
            k();
        }
    }

    public a(HomeActivity homeActivity) {
        PLog.logI("PddHome.HomeBadgeTrack", "init", "0");
        this.g = homeActivity;
        this.e = new SparseArray<>(5);
        this.f = new SparseArray<>(5);
        this.h = ThreadPool.getInstance().newMainHandler(ThreadBiz.Home, this.i);
    }

    private int o(int i) {
        return i + 2522348;
    }
}
