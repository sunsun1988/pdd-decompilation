package com.xunmeng.pinduoduo.timeline.new_moments.a;

import android.app.Activity;
import android.net.Uri;
import android.os.SystemClock;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.event.FriendState;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.star_friend.StarFriendGlobalData;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.social.common.util.bk;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.MomentsFragment;
import com.xunmeng.pinduoduo.timeline.b.bd;
import com.xunmeng.pinduoduo.timeline.b.be;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendUnlockMomentsData;
import com.xunmeng.pinduoduo.timeline.entity.Friend;
import com.xunmeng.pinduoduo.timeline.entity.FriendOpRedEnvelopeModuleData;
import com.xunmeng.pinduoduo.timeline.entity.InteractionBadgeTrackable;
import com.xunmeng.pinduoduo.timeline.entity.LegoTemplateData;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecData;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecInfo;
import com.xunmeng.pinduoduo.timeline.entity.MIBaseData;
import com.xunmeng.pinduoduo.timeline.entity.MallMomentTrackable;
import com.xunmeng.pinduoduo.timeline.entity.ModuleGuideStarFriendData;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionABTriggerData;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentEntranceTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentInteractionActionTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentStarFriendGuideTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentTrackable;
import com.xunmeng.pinduoduo.timeline.entity.PxqDynamicViewTrackableV8;
import com.xunmeng.pinduoduo.timeline.entity.RpAssistantModuleData;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import com.xunmeng.pinduoduo.timeline.entity.trackable.AddFriendsTrackable;
import com.xunmeng.pinduoduo.timeline.helper.mi.MIModule;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager;
import com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.ModuleNewTopUgcCellBinderOpt;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.TrendsInteractionActionCellBinderOpt;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.TrendsUserInfoCellV2BinderOpt;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.pe;
import com.xunmeng.pinduoduo.timeline.new_moments.d.cf;
import com.xunmeng.pinduoduo.timeline.new_moments.d.cg;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ch;
import com.xunmeng.pinduoduo.timeline.new_moments.section.InteractionEntrySection;
import com.xunmeng.pinduoduo.timeline.new_moments.section.LegoTemplateBaseSection;
import com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection;
import com.xunmeng.pinduoduo.timeline.new_moments.section.MomentDetailSection;
import com.xunmeng.pinduoduo.timeline.new_moments.section.MomentGuideStarFriendSection;
import com.xunmeng.pinduoduo.timeline.service.da;
import com.xunmeng.pinduoduo.timeline.service.di;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends az implements com.xunmeng.pinduoduo.timeline.listener.h, com.xunmeng.pinduoduo.timeline.new_moments.c.a, ITrack {
    public static com.android.efix.a ar;
    public boolean as;
    public boolean at;
    public final MomentsFragment au;
    private final boolean cT;
    private final boolean cU;
    private final boolean cV;
    private final boolean cW;
    private final boolean cX;
    private final boolean cY;
    private final boolean cZ;
    private final boolean da;
    private final boolean db;
    private final List<Integer> dc;
    private final List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> dd;
    private cg de;
    private cf df;
    private ch dg;
    private Set<Integer> dh;
    private final List<Moment> di;
    private boolean dj;
    private boolean dk;
    private final List<com.xunmeng.pinduoduo.social.new_moments.b.a> dl;
    private boolean dm;
    private Runnable dn;

    /* renamed from: do  reason: not valid java name */
    private Runnable f10do;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.new_moments.a.g$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f23851a;
        final /* synthetic */ Activity b;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f23851a, false, 16733).f1422a) {
                return;
            }
            List j = a.b.h(com.xunmeng.pinduoduo.popup.j.K(this.b).getAllPopLayers()).n(ay.f23842a).j();
            if (j != null && !j.isEmpty()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075hW", "0");
            } else if (jSONObject != null && com.xunmeng.pinduoduo.util.x.a(g.this.cF())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ig", "0");
                boolean optBoolean = jSONObject.optBoolean("display");
                JSONArray optJSONArray = jSONObject.optJSONArray("mall_list");
                if (jSONObject.optBoolean("has_showed")) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ih", "0");
                    di.aB(true);
                } else if (optBoolean && optJSONArray != null && optJSONArray.length() > 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ii", "0");
                    bj.f(this.b, "pxq_mall_tl_popup.html?lego_type=v8&lego_ssr_api=/api/pxq_lego_popup/get_config/pxq_mall_tl_popup&lego_minversion=5.57.0&minversion=5.57.0&pageName=pxq_mall_tl_popup&lego_cache_enable=1&_pdd_fs=1&_pdd_tc=ffffff&_pdd_nc=ffffff&rp=0", "Timeline.MomentsListAdapterV2", jSONObject.toString(), false, true, "pxq_mall_tl_popup", new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.g.1.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f23852a;

                        @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                        public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                            String name;
                            String name2;
                            if (com.android.efix.d.c(new Object[]{aVar, popupState, popupState2}, this, f23852a, false, 16736).f1422a) {
                                return;
                            }
                            Object[] objArr = new Object[2];
                            if (popupState == null) {
                                name = com.pushsdk.a.d;
                            } else {
                                name = popupState.name();
                            }
                            objArr[0] = name;
                            if (popupState2 == null) {
                                name2 = com.pushsdk.a.d;
                            } else {
                                name2 = popupState2.name();
                            }
                            objArr[1] = name2;
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hV\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                            if (g.this.au.i() && popupState2 == PopupState.IMPRN) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075il", "0");
                                di.aB(true);
                            }
                        }
                    }, null);
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f23851a, false, 16734).f1422a) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ij", "0");
            g.this.at = false;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f23851a, false, 16735).f1422a) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ik", "0");
            g.this.at = false;
        }

        AnonymousClass1(Activity activity) {
            this.b = activity;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean e(com.xunmeng.pinduoduo.popup.container.b bVar) {
            if (bVar.d() == 0) {
                return true;
            }
            return false;
        }
    }

    private void dA() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16835).f1422a) {
            return;
        }
        MomentsFragment momentsFragment = this.au;
        if ((momentsFragment instanceof MomentsFragment) && momentsFragment.i()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jL", "0");
            momentsFragment.K();
        }
    }

    private void dB() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16836).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075jM", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
        while (V.hasNext()) {
            if (((com.xunmeng.pinduoduo.social.new_moments.b.a) V.next()) instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ab) {
                V.remove();
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V2.next()).h(n.f23855a).f(o.b);
        }
    }

    private int dC(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, ar, false, 16856);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int s = this.m.s(i2);
        if (s != 952786 && s != 952787) {
            if (s == 952782) {
                return 110048;
            }
            return s;
        }
        return dD(s, i, i2);
    }

    private int dD(int i, int i2, int i3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, ar, false, 16858);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i2 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
            if (952787 == i) {
                return w(i3);
            }
            return u(i3);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kB", "0");
        return 9997;
    }

    private void dE(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16864).f1422a) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.au).h(p.f23856a).j(null);
        if (com.xunmeng.pinduoduo.social.common.n.a.d().l() && recyclerView != null) {
            if (recyclerView.isComputingLayout()) {
                PLog.logI("Timeline.MomentsListAdapterV2", "notifyDataChanged: postNotifyDataChanged, caller = " + str, "0");
                dF(str);
                return;
            }
            PLog.logI("Timeline.MomentsListAdapterV2", "notifyDataChanged: hit, caller = " + str, "0");
            com.xunmeng.pinduoduo.social.common.apm.f.b().l(str);
            com.xunmeng.pinduoduo.social.common.apm.f.b().m(str);
            com.xunmeng.pinduoduo.social.common.apm.f.b().k(str);
            notifyDataSetChanged();
            return;
        }
        dF(str);
    }

    private void dF(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16872).f1422a) {
            return;
        }
        if (this.dn != null) {
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.social.common.apm.f.b().l(str);
        this.dn = new Runnable(this, str, elapsedRealtime) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.q

            /* renamed from: a  reason: collision with root package name */
            private final g f23857a;
            private final String b;
            private final long c;

            @Override // java.lang.Runnable
            public void run() {
                this.f23857a.cj(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23857a = this;
                this.b = str;
                this.c = elapsedRealtime;
            }
        };
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsListAdapter#postNotifyDataChanged", this.dn);
    }

    private void dG(final List<Integer> list) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16866).f1422a) {
            return;
        }
        if (this.f10do == null && this.dn == null) {
            z = false;
        }
        if (z) {
            return;
        }
        this.f10do = new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.r

            /* renamed from: a  reason: collision with root package name */
            private final g f23858a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f23858a.ci(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23858a = this;
                this.b = list;
            }
        };
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsListAdapter#postNotifySingleModuleImpl", this.f10do);
    }

    private void dH(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16867).f1422a) {
            return;
        }
        am(aY(i));
    }

    private void dI(String str) {
        User user;
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16875).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
            if (aiVar != null && (user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aiVar.u).h(u.f23860a).j(null)) != null && TextUtils.equals(str, user.getScid())) {
                V.remove();
            }
        }
        com.xunmeng.pinduoduo.timeline.helper.mi.a.g(str, this.r, this.dd);
        dJ(true);
    }

    private void dJ(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16873).f1422a) {
            return;
        }
        dz(0);
        a();
        int d = com.xunmeng.pinduoduo.social.common.e.a.b.d();
        MomentsFragment momentsFragment = this.au;
        if (momentsFragment instanceof MomentsFragment) {
            if (z) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) < d) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075lt\u0005\u0007%s", "0", Integer.valueOf(d));
                    momentsFragment.onLoadMore();
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) == com.xunmeng.pinduoduo.social.common.e.a.b.d() - 1 || com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) == com.xunmeng.pinduoduo.social.common.e.a.b.d() - 2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075lu", "0");
                momentsFragment.onLoadMore();
            }
        }
    }

    private void dK(String str) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 23578).f1422a) {
            return;
        }
        if (str != null && this.r != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
                if (aiVar != null && aiVar.u != null) {
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str, aiVar.u.getBroadcastSn())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        V.remove();
                    }
                }
            }
        }
        com.xunmeng.pinduoduo.timeline.helper.mi.a.f(str, this.r, this.dd);
        dJ(false);
    }

    private void dL(Moment moment) {
        MomentsFragment momentsFragment;
        if (com.android.efix.d.c(new Object[]{moment}, this, ar, false, 16893).f1422a) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(ab.f23822a).j(com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str) && !this.cB.contains(str)) {
            this.cB.add(str);
        }
        dM(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(ac.f23823a).j(-1)));
        if (moment != null && (momentsFragment = this.au) != null) {
            EventTrackSafetyUtils.Builder a2 = com.xunmeng.pinduoduo.social.common.util.h.a(momentsFragment.getContext(), moment);
            if (!TextUtils.isEmpty(moment.getIRec())) {
                a2.append("i_rec", moment.getIRec());
            }
            a2.pageElSn(97522).impr().track();
        }
    }

    private void dM(int i) {
        Activity cE;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16894).f1422a && com.xunmeng.pinduoduo.timeline.d.a.b(i)) {
            boolean aC = di.aC();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075mm\u0005\u0007%s", "0", Boolean.valueOf(aC));
            if (!aC && (cE = cE()) != null) {
                List j = a.b.h(com.xunmeng.pinduoduo.popup.j.K(cE).getAllPopLayers()).n(ad.f23824a).j();
                if (j != null && !j.isEmpty()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075mI", "0");
                } else if (this.at) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075mJ", "0");
                } else {
                    this.at = true;
                    HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.social.common.constant.a.r()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass1(cE)).build().execute();
                }
            }
        }
    }

    private boolean dN(com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar, MomentAdditionModuleData momentAdditionModuleData) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{agVar, momentAdditionModuleData}, this, ar, false, 23601);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (agVar != null && agVar.K != null) {
            MomentModuleData momentModuleData = agVar.K;
            if (momentAdditionModuleData != null && momentAdditionModuleData.getObject() != null) {
                agVar.L(momentModuleData.fromAdditionData(momentAdditionModuleData));
                agVar.b();
                return true;
            }
        }
        return false;
    }

    private void dO(Map<Integer, Integer> map) {
        int i;
        if (com.android.efix.d.c(new Object[]{map}, this, ar, false, 16946).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pA\u0005\u0007%s", "0", Boolean.valueOf(this.cV));
        if (!this.cV) {
            return;
        }
        if (map != null && !map.isEmpty()) {
            for (Integer num : map.keySet()) {
                Integer num2 = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(map, num);
                Iterator<Integer> it = this.dh.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (com.xunmeng.pinduoduo.aop_defensor.p.b(it.next()) >= com.xunmeng.pinduoduo.aop_defensor.p.b(num)) {
                            i = 1;
                            break;
                        }
                    } else {
                        i = 0;
                        break;
                    }
                }
                NewEventTrackerUtils.with(cF()).pageElSn(7585274).append("is_jumped", i).append("module_type", (Object) num2).impr().track();
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pB", "0");
    }

    private void dP(List<FriendInfo> list, FriendInfo friendInfo, com.xunmeng.pinduoduo.social.common.event.b bVar) {
        if (com.android.efix.d.c(new Object[]{list, friendInfo, bVar}, this, ar, false, 23629).f1422a) {
            return;
        }
        JSONObject jSONObject = bVar.b;
        final String f = bVar.f();
        if (jSONObject != null) {
            friendInfo.setFriendShipStatus(jSONObject.optInt("friend_ship_status", 0));
            friendInfo.setFriendShipStatusDesc(jSONObject.optString("friend_ship_status_desc"));
            int d = bVar.d();
            if (d != 1) {
                if (d != 2) {
                    if (d != 6) {
                        if (d != 9) {
                            return;
                        }
                    } else {
                        friendInfo.setFriendInfoState(FriendState.REC_IGNORE.value());
                        try {
                            com.xunmeng.pinduoduo.social.common.util.a.e(list, new com.xunmeng.pinduoduo.arch.foundation.a.d(f) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.aq

                                /* renamed from: a  reason: collision with root package name */
                                private final String f23835a;

                                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                                public boolean test(Object obj) {
                                    return g.cd(this.f23835a, (FriendInfo) obj);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f23835a = f;
                                }
                            });
                            return;
                        } catch (Exception e) {
                            PLog.e("Timeline.MomentsListAdapterV2", "updateFriendInfo", e);
                            return;
                        }
                    }
                } else {
                    friendInfo.setPass(true);
                    return;
                }
            }
            friendInfo.setSent(jSONObject.optBoolean("sent", false));
            friendInfo.setPass(jSONObject.optBoolean("pass"));
        }
    }

    private void dQ() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16974).f1422a || !this.cX) {
            return;
        }
        this.dl.clear();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) {
                this.dl.add(aVar);
            } else if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ag) && ((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) aVar).r()) {
                this.dl.add(aVar);
            }
        }
    }

    private void dp() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16745).f1422a) {
            return;
        }
        this.m.l(8, 952786, new cf.d(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.h
            private final g b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.ct(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void dq() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16752).f1422a) {
            return;
        }
        this.m.l(8, 952787, new cf.d(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.i
            private final g b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.cs(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void dr() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16753).f1422a) {
            return;
        }
        this.m.k(8, 952783, new cf.c(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.t
            private final g b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.c
            public boolean a(int i) {
                return this.b.cr(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void ds() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16755).f1422a) {
            return;
        }
        this.m.k(8, 952784, new cf.c(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.ae
            private final g b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.c
            public boolean a(int i) {
                return this.b.cq(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void dt() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16757).f1422a) {
            return;
        }
        this.m.k(8, 952782, new cf.c(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.ap
            private final g b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.c
            public boolean a(int i) {
                return this.b.cp(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void du() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16761).f1422a) {
            return;
        }
        if (this.dg == null) {
            ch chVar = new ch();
            this.dg = chVar;
            chVar.b();
        }
        if (this.de == null) {
            cg cgVar = new cg();
            this.de = cgVar;
            cgVar.b();
        }
        if (this.df == null) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.cf cfVar = new com.xunmeng.pinduoduo.timeline.new_moments.d.cf();
            this.df = cfVar;
            cfVar.b();
        }
    }

    private void dv() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16762).f1422a) {
            return;
        }
        this.o.remove(this.dg);
        this.o.remove(this.de);
        this.o.remove(this.df);
    }

    private void dw() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16764).f1422a) {
            return;
        }
        this.o.add(this.dg);
        this.o.add(this.de);
        this.o.add(this.df);
    }

    private void dx(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        boolean z5 = false;
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), new Byte(z4 ? (byte) 1 : (byte) 0), str}, this, ar, false, 16828).f1422a && list != null) {
            PLog.logI("Timeline.MomentsListAdapterV2", "patchMoments momentSectionModelsList size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(list) + ", momentSectionModels size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) + ", isFirstLoad = " + z + ", isReversedAction = " + z2 + ", isFromCache = " + z4 + ", isUnAwareRefresh = " + z3 + ", caller = " + str, "0");
            com.xunmeng.pinduoduo.timeline.b.e.d(list, 4);
            com.xunmeng.pinduoduo.timeline.helper.mi.a.c(list, this.dd);
            if (z) {
                this.r.clear();
                this.o.clear();
                this.di.clear();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
                    if (aiVar != null && aiVar.u != null) {
                        this.di.add(aiVar.u);
                    }
                }
            }
            com.xunmeng.pinduoduo.timeline.b.aq.removeDuplicate(this.r, list);
            dk.h(list);
            if (z2) {
                this.r.addAll(0, list);
                com.xunmeng.pinduoduo.timeline.helper.mi.a.e(list, this.r, this.dd);
            } else {
                this.r.addAll(list);
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.o);
            if (this.cY) {
                if (this.o.contains(this.dg)) {
                    u--;
                }
                if (this.o.contains(this.de)) {
                    u--;
                }
                if (this.o.contains(this.df)) {
                    u--;
                }
            }
            PLog.logI("Timeline.MomentsListAdapterV2", "patchMoments momentSectionModelsList = " + com.xunmeng.pinduoduo.aop_defensor.l.u(list) + ", momentSectionModels = " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) + ", oldSize = " + u, "0");
            if (z2) {
                this.o.addAll(0, list);
                dz(0);
                if (!z3) {
                    notifyItemRangeInserted(0, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
                } else {
                    aZ(str);
                }
            } else {
                this.o.addAll(list);
                dz(u);
                aZ(str);
            }
            aQ((z || z3) ? true : true);
        }
    }

    private void dy(boolean z) {
        MomentModuleData momentModuleData;
        boolean z2;
        boolean z3;
        boolean z4;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16832).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsListAdapterV2", "generatePositionArray isRequestAdditionModuleExtraData = " + z, "0");
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd); i++) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i);
            if (agVar != null && (momentModuleData = agVar.K) != null) {
                if (momentModuleData.getPreLoadPos() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.cU && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z && !z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                aJ(momentModuleData, hashSet3, hashSet, hashSet2, z4);
            }
        }
        if (z) {
            bD(hashSet, hashSet2);
            bG(hashSet3);
        }
    }

    private void dz(int i) {
        MomentModuleData momentModuleData;
        int position;
        MomentModuleData momentModuleData2;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16833).f1422a) {
            return;
        }
        dv();
        if (i == 0) {
            if (!this.cW) {
                dB();
            }
            this.dc.clear();
            this.o.clear();
            this.o.addAll(this.r);
        }
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd); i2++) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i2);
            if (agVar != null && (momentModuleData = agVar.K) != null && (position = momentModuleData.getPosition()) >= i && position <= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                if (position < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, position) instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ag) {
                        this.o.set(position, agVar);
                        int i3 = -1;
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar2 = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, position);
                        if (agVar2 != null && (momentModuleData2 = agVar2.K) != null) {
                            i3 = momentModuleData2.getType();
                        }
                        int type = momentModuleData.getType();
                        HashMap hashMap = new HashMap(2);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pre_type", String.valueOf(i3));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "replaced_type", String.valueOf(type));
                        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(30040).f("The position already exists module type").d(10086).g(hashMap).l();
                    } else if (!this.dc.contains(Integer.valueOf(position))) {
                        com.xunmeng.pinduoduo.aop_defensor.l.C(this.o, position, agVar);
                        this.dc.add(Integer.valueOf(position));
                        com.xunmeng.pinduoduo.timeline.helper.mi.a.d(i2, momentModuleData, this.r, this.o);
                    }
                } else if (!this.dc.contains(Integer.valueOf(position))) {
                    com.xunmeng.pinduoduo.aop_defensor.l.C(this.o, position, agVar);
                    this.dc.add(Integer.valueOf(position));
                    com.xunmeng.pinduoduo.timeline.helper.mi.a.d(i2, momentModuleData, this.r, this.o);
                }
            }
        }
        aR();
        if (!this.cW) {
            dA();
        }
        dw();
        dQ();
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16862).f1422a) {
            return;
        }
        dE(com.pushsdk.a.d);
    }

    public void aA(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16769).f1422a) {
            return;
        }
        this.dd.clear();
        this.dd.addAll(list);
        dy(z);
        dz(0);
    }

    public void aB(int i, com.xunmeng.pinduoduo.timeline.new_moments.base.k kVar) {
        final int b;
        MomentModuleData momentModuleData;
        if (com.android.efix.d.c(new Object[]{new Integer(i), kVar}, this, ar, false, 16772).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = null;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd)) {
                break;
            }
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar2 = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i2);
            if (agVar2 != null && (momentModuleData = agVar2.K) != null) {
                int position = momentModuleData.getPosition();
                if (i3 == -1 && i4 != -1 && position != i4 + 1) {
                    i3 = i2;
                }
                if (momentModuleData.getType() == i) {
                    agVar = agVar2;
                    break;
                }
                i4 = position;
            }
            i2++;
        }
        if (agVar != null && i3 > 0) {
            PLog.logI("Timeline.MomentsListAdapterV2", "topArrayPosition: " + i3, "0");
            if (kVar != null && kVar.b(agVar) && (b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i3 - 1)).h(au.f23839a).h(av.f23840a).j(-1))) != -1) {
                int indexOf = this.dd.indexOf(agVar);
                this.dd.remove(agVar);
                com.xunmeng.pinduoduo.aop_defensor.l.C(this.dd, i3, agVar);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(agVar.K).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(b) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.aw
                    private final int b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((MomentModuleData) obj).setPosition(this.b + 1);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = b;
                    }
                });
                for (int i5 = i3 + 1; i5 <= indexOf; i5++) {
                    if (i5 >= 0 && i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd)) {
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i5)).h(ax.f23841a).f(j.b);
                    }
                }
                dz(0);
                a();
            }
        }
    }

    public void aC(final ModuleGuideStarFriendData moduleGuideStarFriendData) {
        if (com.android.efix.d.c(new Object[]{moduleGuideStarFriendData}, this, ar, false, 16783).f1422a) {
            return;
        }
        aE(100005, moduleGuideStarFriendData.getBroadcastSn(), moduleGuideStarFriendData, true, new com.xunmeng.pinduoduo.timeline.new_moments.base.j(this, moduleGuideStarFriendData) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.k
            private final g b;
            private final ModuleGuideStarFriendData c;

            @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.j
            public void a(com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar) {
                this.b.cm(this.c, agVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = moduleGuideStarFriendData;
            }
        });
    }

    public void aD(final int i, final int i2, int i3) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, ar, false, 16787).f1422a || this.t == null) {
            return;
        }
        ThreadPool.getInstance().postDelayTaskWithView(this.t, ThreadBiz.PXQ, "MomentsListAdapterV2#scrollToTargetRow", new Runnable(this, i, i2) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.l

            /* renamed from: a  reason: collision with root package name */
            private final g f23853a;
            private final int b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                this.f23853a.cl(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23853a = this;
                this.b = i;
                this.c = i2;
            }
        }, i3);
    }

    public void aE(int i, String str, Object obj, boolean z, com.xunmeng.pinduoduo.timeline.new_moments.base.j jVar) {
        int i2;
        MomentModuleData momentModuleData;
        int position;
        MomentModuleData momentModuleData2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, obj, new Byte(z ? (byte) 1 : (byte) 0), jVar}, this, ar, false, 16789).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str) && obj != null) {
            int i3 = 0;
            while (true) {
                if (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i3);
                    if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.b) && TextUtils.equals(str, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.timeline.new_moments.d.b) aVar).u).h(m.f23854a).j(com.pushsdk.a.d))) {
                        i2 = i3 + 1;
                        break;
                    }
                    i3++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 < 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075id", "0");
                if (jVar != null) {
                    jVar.a(null);
                    return;
                }
                return;
            }
            if (z && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar2 = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2);
                if ((aVar2 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ag) && (momentModuleData2 = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) aVar2).K) != null && momentModuleData2.getType() == i) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ie", "0");
                    if (jVar != null) {
                        jVar.a(null);
                        return;
                    }
                    return;
                }
            }
            int i4 = -1;
            for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd); i5++) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i5);
                if (agVar != null && (momentModuleData = agVar.K) != null && (position = momentModuleData.getPosition()) >= i2) {
                    if (i4 == -1) {
                        i4 = i5;
                    }
                    momentModuleData.setPosition(position + 1);
                }
            }
            if (i4 == -1) {
                i4 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd);
            }
            MomentModuleData momentModuleData3 = new MomentModuleData();
            momentModuleData3.setPosition(i2);
            momentModuleData3.setObject(obj);
            momentModuleData3.setType(i);
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag d = be.d(momentModuleData3, this.dd);
            d.L(momentModuleData3);
            d.b();
            com.xunmeng.pinduoduo.aop_defensor.l.C(this.dd, i4, d);
            dz(0);
            aQ(true);
            notifyDataSetChanged();
            if (jVar != null) {
                jVar.a(d);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hX", "0");
        if (jVar != null) {
            jVar.a(null);
        }
    }

    public List<MomentModuleData> aG() {
        MomentModuleData momentModuleData;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16800);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(0);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd); i++) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i);
            if (agVar != null && (momentModuleData = agVar.K) != null) {
                arrayList.add(momentModuleData);
            }
        }
        return arrayList;
    }

    public void aH(List<MomentModuleData> list) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY;
        if (!com.android.efix.d.c(new Object[]{list}, this, ar, false, 16810).f1422a && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                MomentModuleData momentModuleData = (MomentModuleData) V.next();
                if (momentModuleData != null && (aY = aY(momentModuleData.getType())) != null) {
                    aY.B(momentModuleData);
                }
            }
        }
    }

    public void aI(List<MomentModuleData> list, Set<String> set, Set<Integer> set2, Set<Integer> set3, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, set, set2, set3, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16814).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            aJ((MomentModuleData) V.next(), set, set2, set3, z);
        }
    }

    public void aJ(MomentModuleData momentModuleData, Set<String> set, Set<Integer> set2, Set<Integer> set3, boolean z) {
        if (com.android.efix.d.c(new Object[]{momentModuleData, set, set2, set3, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16816).f1422a) {
            return;
        }
        if (MIModule.isMIRequestExtra(momentModuleData.getType())) {
            if (z) {
                if (MIModule.getSceneType(momentModuleData.getType()) != -1) {
                    set2.add(Integer.valueOf(MIModule.getSceneType(momentModuleData.getType())));
                    return;
                } else {
                    set3.add(Integer.valueOf(momentModuleData.getType()));
                    return;
                }
            }
            return;
        }
        LegoTemplateData legoTemplateData = null;
        if (momentModuleData.getType() != 25 && momentModuleData.getType() != 65 && momentModuleData.getType() != 79 && momentModuleData.getType() != 69 && momentModuleData.getType() != 73) {
            if (momentModuleData.getType() == 44) {
                if (z) {
                    set3.add(Integer.valueOf(momentModuleData.getType()));
                    return;
                }
                return;
            }
            if (momentModuleData.getObject() instanceof LegoTemplateData) {
                legoTemplateData = (LegoTemplateData) momentModuleData.getObject();
            }
            if (legoTemplateData != null && legoTemplateData.isUseLegoTemplate()) {
                if (legoTemplateData.isUseBypassData()) {
                    if (z) {
                        set3.add(Integer.valueOf(momentModuleData.getType()));
                        return;
                    }
                    return;
                } else if (!TextUtils.isEmpty(legoTemplateData.getTemplateName())) {
                    set.add(legoTemplateData.getTemplateName());
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (momentModuleData.getObject() instanceof LegoTemplateData) {
            legoTemplateData = (LegoTemplateData) momentModuleData.getObject();
        }
        if (legoTemplateData != null && !TextUtils.isEmpty(legoTemplateData.getTemplateName())) {
            set.add(legoTemplateData.getTemplateName());
        }
    }

    public void aK(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, boolean z, String str) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), str}, this, ar, false, 16820).f1422a) {
            return;
        }
        aN(list, z, false, false, str);
    }

    public void aL(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16822).f1422a) {
            return;
        }
        aO(list, z, false, false);
    }

    public void aM(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, boolean z, boolean z2, String str) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str}, this, ar, false, 16824).f1422a) {
            return;
        }
        dx(list, z, false, false, z2, str);
    }

    public void aN(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, boolean z, boolean z2, boolean z3, String str) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), str}, this, ar, false, 16826).f1422a) {
            return;
        }
        dx(list, z, z2, z3, false, str);
    }

    public void aO(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, ar, false, 16827).f1422a) {
            return;
        }
        dx(list, z, z2, z3, false, com.pushsdk.a.d);
    }

    public void aP() {
        Moment moment;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16829).f1422a || this.dm) {
            return;
        }
        this.dm = true;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
            if (aiVar != null && (moment = aiVar.u) != null && moment.isNeedLocateTop()) {
                moment.setNeedLocateTop(false);
                int indexOf = this.o.indexOf(aiVar);
                if (indexOf == -1) {
                    return;
                }
                int i = 0;
                for (int i2 = 0; i2 < indexOf; i2++) {
                    i += ((com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2)).d();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ix\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", ((com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2)).getClass(), Integer.valueOf(i2), Integer.valueOf(((com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2)).d()));
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= aiVar.d()) {
                        break;
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.y(aiVar.f(), i3) instanceof com.xunmeng.pinduoduo.social.new_moments.a.h) {
                        i += i3;
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iT\u0005\u0007%s", "0", Integer.valueOf(i3));
                        break;
                    } else {
                        i3++;
                    }
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ja\u0005\u0007%s", "0", Integer.valueOf(i));
                new bd().c(this.t, i + this.m.u(8));
                return;
            }
        }
    }

    public void aQ(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16831).f1422a) {
            return;
        }
        if (z) {
            aj();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar = (com.xunmeng.pinduoduo.timeline.new_moments.base.o) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, aVar);
            if (oVar == null) {
                oVar = new com.xunmeng.pinduoduo.timeline.new_moments.base.o(this, aVar);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.q, aVar, oVar);
            }
            if (((AbstractSection) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, aVar)) == null) {
                if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, aVar, new MomentDetailSection((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar, oVar));
                } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ae) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, aVar, new MomentGuideStarFriendSection((com.xunmeng.pinduoduo.timeline.new_moments.d.ae) aVar, oVar));
                } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.r) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, aVar, new InteractionEntrySection((com.xunmeng.pinduoduo.timeline.new_moments.d.r) aVar, oVar));
                } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.u) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, aVar, new LegoTemplateBaseSection((com.xunmeng.pinduoduo.timeline.new_moments.d.u) aVar, oVar));
                } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ag) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, aVar, new ModuleBaseSection((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) aVar, oVar));
                }
            }
        }
    }

    public void aR() {
        MomentModuleData momentModuleData;
        if (!com.android.efix.d.c(new Object[0], this, ar, false, 16834).f1422a && this.cT && this.dj) {
            boolean bt = bt();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jt\u0005\u0007%s", "0", Boolean.valueOf(bt));
            if (bt) {
                return;
            }
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd); i++) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i);
                if (agVar != null && (momentModuleData = agVar.K) != null && momentModuleData.getPosition() > com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) && !this.o.contains(agVar)) {
                    this.o.add(agVar);
                }
            }
        }
    }

    public void aS(WorkSpec workSpec) {
        if (com.android.efix.d.c(new Object[]{workSpec}, this, ar, false, 16838).f1422a) {
            return;
        }
        da.z().V(workSpec);
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(14);
        if ((aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.r) && ((com.xunmeng.pinduoduo.timeline.new_moments.d.r) aY).q(workSpec)) {
            an(aY);
        }
    }

    public void aT(com.xunmeng.pinduoduo.social.common.comment.u uVar) {
        if (com.android.efix.d.c(new Object[]{uVar}, this, ar, false, 16839).f1422a) {
            return;
        }
        da.z().Z(uVar);
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(14);
        if ((aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.r) && ((com.xunmeng.pinduoduo.timeline.new_moments.d.r) aY).G(uVar)) {
            an(aY);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public boolean aU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16841);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        MomentsFragment momentsFragment = this.au;
        if ((momentsFragment instanceof MomentsFragment) && momentsFragment.i()) {
            boolean aW = aW();
            boolean aa = momentsFragment.aa();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075k4\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(aW), Boolean.valueOf(aa), Boolean.valueOf(this.dj));
            return (aW || aa || !this.dj) ? false : true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public boolean aV() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16844);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.dj) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kk", "0");
            return false;
        }
        MomentsFragment momentsFragment = this.au;
        if ((momentsFragment instanceof MomentsFragment) && momentsFragment.i()) {
            boolean aa = momentsFragment.aa();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kl\u0005\u0007%s", "0", Boolean.valueOf(aa));
            return !aa && this.dj && this.dk;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public boolean aW() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16847);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (this.r == null || this.r.isEmpty()) ? false : true;
    }

    public void aX() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16850).f1422a) {
            return;
        }
        h(SectionEvent.obtain("module_type_interaction_remind_entrance", null));
    }

    public com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY(int... iArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{iArr}, this, ar, false, 23560);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) c.b;
        }
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next();
                if (agVar != null && b == agVar.i()) {
                    return agVar;
                }
            }
        }
        return null;
    }

    public void aZ(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16861).f1422a) {
            return;
        }
        dE(str);
    }

    public boolean av(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16750);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i);
            if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ag) {
                return com.xunmeng.pinduoduo.timeline.d.c.a(aVar.i());
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public DynamicViewEntity ax() {
        DynamicViewEntity dynamicViewEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16758);
        if (c.f1422a) {
            return (DynamicViewEntity) c.b;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next();
            if ((agVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.n) && agVar.r() && (dynamicViewEntity = ((com.xunmeng.pinduoduo.timeline.new_moments.d.n) agVar).C) != null) {
                return dynamicViewEntity;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az
    public com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> ay(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, ar, false, 16949);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.app_dynamic_view.f.b) c.b;
        }
        final com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> a2 = LegoDynamicHolderManager.a(viewGroup, new LegoDynamicHolderManager.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.g.3
            public static com.android.efix.a e;

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public Activity a() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, e, false, 16739);
                if (c2.f1422a) {
                    return (Activity) c2.b;
                }
                return g.this.cE();
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public void b(String str, boolean z) {
                if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, e, false, 16740).f1422a) {
                    return;
                }
                g.this.ap(str, z);
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public String c(String str) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, e, false, 16741);
                if (c2.f1422a) {
                    return (String) c2.b;
                }
                return g.this.bI(str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public JSONObject d(String str) {
                int i;
                boolean z = true;
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, e, false, 16742);
                if (c2.f1422a) {
                    return (JSONObject) c2.b;
                }
                if (g.this.f21826a != null) {
                    i = g.this.f21826a.t();
                } else {
                    i = 1;
                }
                z = (g.this.f21826a == null || !g.this.f21826a.u()) ? false : false;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("timeline_type", i);
                    jSONObject.put("show_new_recommend_feed_style", z);
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
                return jSONObject;
            }
        });
        if (ci.bf()) {
            a2.itemView.setOnLongClickListener(new View.OnLongClickListener(a2) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.ah

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.app_dynamic_view.f.b f23827a;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return g.cg(this.f23827a, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23827a = a2;
                }
            });
        }
        return a2;
    }

    public void az(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16766).f1422a) {
            return;
        }
        aA(list, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d9, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r11, "add") != false) goto L47;
     */
    @Override // com.xunmeng.pinduoduo.timeline.listener.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.new_moments.a.g.b(java.lang.String):void");
    }

    public void bA(LittleFriendRecData littleFriendRecData) {
        if (com.android.efix.d.c(new Object[]{littleFriendRecData}, this, ar, false, 16926).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075oM", "0");
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(34);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ci) {
            if (littleFriendRecData == null) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.d.ci) aY).q(null);
            } else {
                LittleFriendRecData littleFriendRecData2 = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ci) aY).p;
                if (littleFriendRecData2 != null) {
                    littleFriendRecData2.setFriendInfoList(littleFriendRecData.getFriendInfoList());
                    littleFriendRecData2.setHasSendRequest(true);
                    littleFriendRecData2.setNeedForceScrollFirst(true);
                }
            }
            an(aY);
        }
    }

    public void bB(List<String> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16927).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075oN", "0");
        if (list != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(34);
            if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ci) {
                List list2 = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.timeline.new_moments.d.ci) aY).p).h(ag.f23826a).j(new ArrayList(0));
                if (list2 != null && !list2.isEmpty()) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V.hasNext()) {
                        LittleFriendRecInfo littleFriendRecInfo = (LittleFriendRecInfo) V.next();
                        if (littleFriendRecInfo == null || list.contains(littleFriendRecInfo.getScid())) {
                            V.remove();
                        }
                    }
                }
                an(aY);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075oZ", "0");
    }

    public void bC(boolean z) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar;
        UgcEntity c;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16928).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(28);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.l lVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.l) aY;
            if (lVar.r() && (oVar = (com.xunmeng.pinduoduo.timeline.new_moments.base.o) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, lVar)) != null && (c = com.xunmeng.pinduoduo.timeline.b.bj.c(lVar.q())) != null && this.t != null) {
                c.setStarFriendPush(z);
                RecyclerView.ViewHolder findViewHolderForLayoutPosition = this.t.findViewHolderForLayoutPosition(oVar.d(0));
                if (findViewHolderForLayoutPosition instanceof pe) {
                    ((pe) findViewHolderForLayoutPosition).l();
                }
            }
        }
    }

    public void bD(Set<Integer> set, Set<Integer> set2) {
        if (com.android.efix.d.c(new Object[]{set, set2}, this, ar, false, 16930).f1422a) {
            return;
        }
        bE(set, set2, null, false);
    }

    public void bE(Set<Integer> set, Set<Integer> set2, Map<Integer, Integer> map, boolean z) {
        if (com.android.efix.d.c(new Object[]{set, set2, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16932).f1422a) {
            return;
        }
        MomentsFragment momentsFragment = this.au;
        if (momentsFragment instanceof MomentsFragment) {
            if (!set.isEmpty() || !set2.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!set.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        for (Integer num : set) {
                            jSONArray.put(num);
                        }
                        jSONObject.put("scenes", jSONArray);
                    }
                    if (!set2.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (Integer num2 : set2) {
                            jSONArray2.put(num2);
                        }
                        jSONObject.put("types", jSONArray2);
                    }
                } catch (JSONException e) {
                    PLog.e("Timeline.MomentsListAdapterV2", "requestAdditionModuleExtraData", e);
                }
                momentsFragment.aj(jSONObject, map, z);
            }
        }
    }

    public void bF(List<MomentAdditionModuleData> list, List<MomentAdditionABTriggerData> list2, Map<Integer, Integer> map, boolean z) {
        LegoTemplateData legoTemplateData;
        if (com.android.efix.d.c(new Object[]{list, list2, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16936).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pf\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (z) {
            dO(map);
        }
        HashSet hashSet = new HashSet();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        boolean z2 = false;
        boolean z3 = false;
        while (V.hasNext()) {
            MomentAdditionModuleData momentAdditionModuleData = (MomentAdditionModuleData) V.next();
            if (MIModule.isMIModule(momentAdditionModuleData.getType())) {
                if ((momentAdditionModuleData.getObject() instanceof MIBaseData) && com.xunmeng.pinduoduo.timeline.helper.mi.a.b(momentAdditionModuleData.getType(), (MIBaseData) momentAdditionModuleData.getObject(), this.r, this.dd)) {
                    z2 = true;
                    z3 = true;
                }
            } else if (MIModule.isMIModule(MIModule.getModuleTypeBySceneType(momentAdditionModuleData.getScene()))) {
                if ((momentAdditionModuleData.getObject() instanceof MIBaseData) && com.xunmeng.pinduoduo.timeline.helper.mi.a.b(MIModule.getModuleTypeBySceneType(momentAdditionModuleData.getScene()), (MIBaseData) momentAdditionModuleData.getObject(), this.r, this.dd)) {
                    z2 = true;
                    z3 = true;
                }
            } else {
                z2 |= dN(aY(momentAdditionModuleData.getType()), momentAdditionModuleData);
                if ((momentAdditionModuleData.getObject() instanceof LegoTemplateData) && (legoTemplateData = (LegoTemplateData) momentAdditionModuleData.getObject()) != null && !TextUtils.isEmpty(legoTemplateData.getTemplateName())) {
                    hashSet.add(legoTemplateData.getTemplateName());
                }
            }
        }
        boolean a2 = com.xunmeng.pinduoduo.timeline.manager.o.a(list2, this.dd) | z2;
        PLog.logI("Timeline.MomentsListAdapterV2", "updateAdditionModule isNeedInsertModuleMixes = " + a2 + ", isNeedCreateSections = " + z3, "0");
        if (a2) {
            dz(0);
            if (z3) {
                aQ(true);
            }
            a();
        }
        bG(hashSet);
    }

    public void bG(Set<String> set) {
        if (com.android.efix.d.c(new Object[]{set}, this, ar, false, 16947).f1422a) {
            return;
        }
        MomentsFragment momentsFragment = this.au;
        if ((momentsFragment instanceof MomentsFragment) && !set.isEmpty()) {
            momentsFragment.ao(set);
        }
    }

    public void bH(List<MomentTemplateInfo> list) {
        MomentModuleData momentModuleData;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16948).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
        while (true) {
            boolean hasNext = V.hasNext();
            String str = com.pushsdk.a.d;
            if (!hasNext) {
                break;
            }
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next();
            if ((agVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.u) && (momentModuleData = agVar.K) != null) {
                LegoTemplateData legoTemplateData = null;
                if (momentModuleData.getObject() instanceof LegoTemplateData) {
                    legoTemplateData = (LegoTemplateData) momentModuleData.getObject();
                }
                if (legoTemplateData != null) {
                    String templateName = legoTemplateData.getTemplateName();
                    if (!TextUtils.isEmpty(templateName)) {
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                        while (true) {
                            if (!V2.hasNext()) {
                                break;
                            }
                            MomentTemplateInfo momentTemplateInfo = (MomentTemplateInfo) V2.next();
                            if (TextUtils.equals(momentTemplateInfo.getTemplateName(), templateName)) {
                                str = momentTemplateInfo.getTemplate();
                                break;
                            }
                        }
                        DynamicViewEntity h = com.xunmeng.pinduoduo.timeline.manager.n.h(templateName, str, momentModuleData.getData(), "10104");
                        if (h != null) {
                            momentModuleData.setObject(h);
                            agVar.L(momentModuleData);
                            agVar.b();
                            z = true;
                        }
                    }
                }
            }
        }
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pR", "0");
            dQ();
            a();
        }
    }

    public String bI(String str) {
        int indexOf;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, ar, false, 23604);
        if (c.f1422a) {
            return (String) c.b;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next();
            if ((agVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.u) && TextUtils.equals(str, com.xunmeng.pinduoduo.timeline.manager.n.k(((com.xunmeng.pinduoduo.timeline.new_moments.d.u) agVar).C, "identifier")) && (indexOf = this.o.indexOf(agVar)) >= 0) {
                JSONArray jSONArray = new JSONArray();
                int i = indexOf;
                while (true) {
                    i--;
                    if (i >= 0) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i) instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) {
                            jSONArray.put(com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i)).h(ai.f23828a).h(aj.f23829a).j(0L));
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    indexOf++;
                    if (indexOf < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, indexOf) instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) {
                            jSONArray.put(com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, indexOf)).h(ak.f23830a).h(al.f23831a).j(0L));
                            break;
                        }
                    } else {
                        break;
                    }
                }
                return jSONArray.toString();
            }
        }
        return null;
    }

    public void bJ() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16952).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(28);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l) {
            UgcEntity c = com.xunmeng.pinduoduo.timeline.b.bj.c(((com.xunmeng.pinduoduo.timeline.new_moments.d.l) aY).q());
            StarFriendGlobalData starFriendGlobalData = com.xunmeng.pinduoduo.social.common.star_friend.a.c().b;
            if (c != null) {
                c.setStarFriends(starFriendGlobalData.getStarFriendList());
                Boolean pushSetting = starFriendGlobalData.getPushSetting();
                if (pushSetting != null) {
                    c.setStarFriendPush(com.xunmeng.pinduoduo.aop_defensor.p.g(pushSetting));
                }
            }
            ba(28);
        }
    }

    public void bK(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, ar, false, 16954).f1422a) {
            return;
        }
        MomentsFragment momentsFragment = this.au;
        if ((momentsFragment instanceof MomentsFragment) && momentsFragment.i()) {
            List<StarFriendEntity> fromJson2List = JSONFormatUtils.fromJson2List(jSONObject.optString("selected_friends"), StarFriendEntity.class);
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(28);
            if (!(aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l)) {
                return;
            }
            com.xunmeng.pinduoduo.timeline.b.bj.s(((com.xunmeng.pinduoduo.timeline.new_moments.d.l) aY).q());
            momentsFragment.af(fromJson2List, true);
            if (com.xunmeng.pinduoduo.basekit.util.p.a(momentsFragment.getContext())) {
                com.xunmeng.pinduoduo.social.common.star_friend.d.h(momentsFragment.requestTag(), true, null, null);
                bC(true);
            }
            ActivityToastUtil.showActivityToast(momentsFragment.getActivity(), ImString.get(R.string.app_timeline_star_friends_add_rec_success));
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public void bL(WorkSpec workSpec) {
        if (com.android.efix.d.c(new Object[]{workSpec}, this, ar, false, 16956).f1422a) {
            return;
        }
        da.z().W(workSpec);
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(14);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.r) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.d.r) aY).C(workSpec);
            an(aY);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public void bM(Moment moment) {
        boolean z;
        Moment moment2;
        Moment moment3;
        if (com.android.efix.d.c(new Object[]{moment}, this, ar, false, 16957).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("updateUnlockModuleByMoment:has newMoment=");
        if (moment != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        PLog.logI("Timeline.MomentsListAdapterV2", sb.toString(), "0");
        com.xunmeng.pinduoduo.social.new_moments.b.a a2 = com.xunmeng.pinduoduo.timeline.b.ak.a(this.o, 49);
        if (!(a2 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) || (moment2 = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) a2).u) == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.r)) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i);
                if (aiVar != null && (moment3 = aiVar.u) != null && TextUtils.equals(moment3.getBroadcastSn(), moment2.getBroadcastSn())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (-1 == i) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qd", "0");
            return;
        }
        if (moment != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qe", "0");
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai f = be.f(cF(), moment);
            if (f != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.C(this.r, i + 1, f);
            }
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
        while (true) {
            if (!V.hasNext()) {
                break;
            } else if (((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next()) instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.p) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075qw", "0");
                V.remove();
                break;
            }
        }
        dz(0);
        aQ(true);
        a();
    }

    public void bN(JSONObject jSONObject) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.o oVar;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, ar, false, 16958).f1422a) {
            return;
        }
        if (jSONObject == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qV", "0");
            return;
        }
        List<Friend> list = null;
        try {
            list = JSONFormatUtils.a(jSONObject.toString(), "rec_user_list", new TypeToken<List<Friend>>() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.b_5$4
            }.getType());
        } catch (Throwable th) {
            PLog.e("Timeline.MomentsListAdapterV2", "updateFriendGuideRedEnvelopeModuleUseSubstitutionModule", th);
        }
        if (list != null && !list.isEmpty()) {
            CollectionUtils.removeNull(list);
            CollectionUtils.removeDuplicate(list);
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(51, 70);
            if (!(aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.o) || (friendOpRedEnvelopeModuleData = (oVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.o) aY).q) == null) {
                return;
            }
            friendOpRedEnvelopeModuleData.setFriendList(list);
            friendOpRedEnvelopeModuleData.setShowAnimator(true);
            friendOpRedEnvelopeModuleData.setShowFriendModule(true);
            friendOpRedEnvelopeModuleData.setStretch(false);
            ba(oVar.p);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qW", "0");
    }

    public void bO(JSONObject jSONObject) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.o oVar;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, ar, false, 16961).f1422a || jSONObject == null) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(51, 70);
        if (!(aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.o) || (friendOpRedEnvelopeModuleData = (oVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.o) aY).q) == null) {
            return;
        }
        String optString = jSONObject.optString("broadcast_sn");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(friendOpRedEnvelopeModuleData.getItemInfoList());
        while (V.hasNext()) {
            FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo = (FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) V.next();
            if (redEnvelopeItemInfo != null && TextUtils.equals(optString, redEnvelopeItemInfo.getBroadcastSn())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075rg", "0");
                redEnvelopeItemInfo.setEnvelopeOpened(true);
                friendOpRedEnvelopeModuleData.setOpenedBroadcastSn(optString);
                z = true;
            }
        }
        if (z) {
            ba(oVar.p);
        }
    }

    public void bP(JSONObject jSONObject) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.o oVar;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, ar, false, 16964).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075rh", "0");
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(jSONObject.optInt("additional_type"));
        if ((aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.o) && (friendOpRedEnvelopeModuleData = (oVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.o) aY).q) != null) {
            String optString = jSONObject.optString("broadcast_sn");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(friendOpRedEnvelopeModuleData.getItemInfoList());
            while (V.hasNext()) {
                FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo = (FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) V.next();
                if (redEnvelopeItemInfo != null && TextUtils.equals(optString, redEnvelopeItemInfo.getBroadcastSn())) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075rg", "0");
                    redEnvelopeItemInfo.setEnvelopeOpened(true);
                    friendOpRedEnvelopeModuleData.setOpenedBroadcastSn(optString);
                    z = true;
                }
            }
            if (z) {
                ba(oVar.p);
            }
        }
    }

    public void bQ(String str, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.o oVar;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData;
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, ar, false, 16966).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(51, 70);
        if (!(aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.o) || (friendOpRedEnvelopeModuleData = (oVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.o) aY).q) == null) {
            return;
        }
        int i2 = oVar.p;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(friendOpRedEnvelopeModuleData.getItemInfoList());
        if (AbTest.instance().isFlowControl("ab_timeline_multi_friend_accept_status_sync", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075rY", "0");
            return;
        }
        while (V.hasNext()) {
            FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo = (FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) V.next();
            if (redEnvelopeItemInfo != null && TextUtils.equals(str, redEnvelopeItemInfo.getUser().getScid())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075rg", "0");
                if (i == 2) {
                    V.remove();
                    an(aY);
                    return;
                }
                redEnvelopeItemInfo.setFriendStatus(i);
                ba(i2);
                return;
            }
        }
    }

    public void bR(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16968).f1422a) {
            return;
        }
        an(ah(str));
    }

    public void bS(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, ar, false, 16970).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsListAdapterV2", "notifyUpdateMomentFriendUnlock:newUserStatus=" + i, "0");
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(49);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.p) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.d.p) aY).C(str, i);
            am(aY);
        }
    }

    public void bT(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, ar, false, 16971).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsListAdapterV2", "notifyUpdateMomentFriendUnlockList:newUserStatus=" + i, "0");
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(49);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.p) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.d.p) aY).D(str, i);
            am(aY);
        }
    }

    public void bU(com.xunmeng.pinduoduo.social.common.event.b bVar) {
        FriendInfo friendInfo;
        FriendInfo friendInfo2;
        if (com.android.efix.d.c(new Object[]{bVar}, this, ar, false, 23609).f1422a || !com.xunmeng.pinduoduo.timeline.manager.k.c().d()) {
            return;
        }
        final String f = bVar.f();
        PLog.logI("Timeline.MomentsListAdapterV2", "notifyUpdateOptAddFriendsComponent: scid = " + f, "0");
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(100);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.aa) {
            List<FriendInfo> q = ((com.xunmeng.pinduoduo.timeline.new_moments.d.aa) aY).q();
            if (!com.xunmeng.pinduoduo.social.common.util.a.c(q) && (friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.social.common.util.a.g(q, new com.xunmeng.pinduoduo.arch.foundation.a.d(f) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.am

                /* renamed from: a  reason: collision with root package name */
                private final String f23832a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return g.cf(this.f23832a, (FriendInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23832a = f;
                }
            })) != null) {
                dP(q, friendInfo2, bVar);
            }
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
            if (aiVar != null) {
                Moment moment = aiVar.u;
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(an.f23833a).j(-1));
                if (moment != null && (b == 601 || b == 604)) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(aiVar.f());
                    while (V2.hasNext()) {
                        com.xunmeng.pinduoduo.social.new_moments.a.ab abVar = (com.xunmeng.pinduoduo.social.new_moments.a.ab) V2.next();
                        if (abVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.b.a) {
                            List<FriendInfo> g = ((com.xunmeng.pinduoduo.timeline.new_moments.b.a) abVar).g();
                            if (!com.xunmeng.pinduoduo.social.common.util.a.c(g) && (friendInfo = (FriendInfo) com.xunmeng.pinduoduo.social.common.util.a.g(g, new com.xunmeng.pinduoduo.arch.foundation.a.d(f) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.ao

                                /* renamed from: a  reason: collision with root package name */
                                private final String f23834a;

                                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                                public boolean test(Object obj) {
                                    return g.ce(this.f23834a, (FriendInfo) obj);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f23834a = f;
                                }
                            })) != null) {
                                dP(g, friendInfo, bVar);
                            }
                        }
                    }
                }
            }
        }
        a();
    }

    public void bV(List<UgcEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16972).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(28);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l) {
            com.xunmeng.pinduoduo.timeline.b.at.c(list);
            com.xunmeng.pinduoduo.timeline.b.at.d(list);
            com.xunmeng.pinduoduo.timeline.b.bj.i(list);
            ((com.xunmeng.pinduoduo.timeline.new_moments.d.l) aY).p(list);
            aY.b();
            ba(28);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public boolean bW(String str) {
        Moment moment;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, ar, false, 16975);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.cZ && !TextUtils.isEmpty(str)) {
            int i = 0;
            while (true) {
                if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i);
                    if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) && (moment = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar).u) != null && TextUtils.equals(moment.getBroadcastSn(), str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar2 = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2);
                    if (aVar2 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l) {
                        return true;
                    }
                    if (!(aVar2 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ac)) {
                        List<com.xunmeng.pinduoduo.social.new_moments.a.ab> f = aVar2.f();
                        if (!com.xunmeng.pinduoduo.social.common.util.a.c(f) && (((com.xunmeng.pinduoduo.social.new_moments.a.ab) com.xunmeng.pinduoduo.aop_defensor.l.y(f, com.xunmeng.pinduoduo.aop_defensor.l.u(f) - 1)) instanceof com.xunmeng.pinduoduo.social.new_moments.a.ap)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public boolean bX() {
        com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16977);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) > 0 && (aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) - 1)) != null && aiVar.u != null && aiVar.u.getTrendSourceType() == 35;
    }

    public void bY() {
        com.xunmeng.pinduoduo.timeline.new_moments.d.u uVar;
        int i;
        JSONObject jSONObjectData;
        MomentsFragment momentsFragment;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16978).f1422a || !this.db) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sA", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next();
            if ((agVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.u) && ((i = (uVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.u) agVar).i()) == 92 || i == 95 || i == 98)) {
                if (uVar.C != null && (jSONObjectData = uVar.C.getJSONObjectData()) != null) {
                    String optString = jSONObjectData.optString("status", com.pushsdk.a.d);
                    PLog.logI("Timeline.MomentsListAdapterV2", "tryFindAndRefreshRpAssistantModule, module is Found and status = " + optString, "0");
                    if (!TextUtils.equals("1", optString) && (momentsFragment = this.au) != null) {
                        momentsFragment.aw(i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public void bZ(int i, RpAssistantModuleData rpAssistantModuleData) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), rpAssistantModuleData}, this, ar, false, 16980).f1422a || !this.db) {
            return;
        }
        if (rpAssistantModuleData.isQualified() && rpAssistantModuleData.getData() != null) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(i);
            if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.u) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.u uVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.u) aY;
                DynamicViewEntity dynamicViewEntity = uVar.C;
                if (dynamicViewEntity != null) {
                    dynamicViewEntity.setData(rpAssistantModuleData.getData());
                }
                uVar.C = dynamicViewEntity;
                uVar.b();
                PLog.logI("Timeline.MomentsListAdapterV2", "refreshRpAssistantModule, refresh moduleType = " + i, "0");
                a();
                return;
            }
            return;
        }
        PLog.logI("Timeline.MomentsListAdapterV2", "refreshRpAssistantModule, close moduleType = " + i, "0");
        i(i);
    }

    public void ba(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16865).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(i));
        dG(arrayList);
    }

    public void bb(long j) {
        Moment moment;
        MallUpdateInfo mallUpdateInfo;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, ar, false, 16869).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kV", "0");
        if (-1 == j) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kW", "0");
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
            if (aiVar != null && aiVar.u != null && (mallUpdateInfo = (moment = aiVar.u).getMallUpdateInfo()) != null && j == mallUpdateInfo.getMallId()) {
                if (moment.getRecHistoryType() != 0) {
                    i = moment.getRecHistoryType();
                }
                V.remove();
            }
        }
        if (i != 0) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
            while (true) {
                if (!V2.hasNext()) {
                    break;
                }
                com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar2 = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V2.next();
                if (aiVar2 != null && aiVar2.u != null) {
                    Moment moment2 = aiVar2.u;
                    if (moment2.getTrendSourceType() == 35) {
                        moment2.setRecHistoryType(i);
                        moment2.setShowHotTitle(true);
                        aiVar2.b();
                        break;
                    }
                }
            }
        }
        dJ(true);
    }

    public void bc() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16870).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kX", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
            if (aiVar != null && ((MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aiVar.u).h(s.f23859a).j(null)) != null) {
                V.remove();
            }
        }
        dJ(true);
    }

    public void bd(String str, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), new Integer(i2)}, this, ar, false, 16871).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075l9\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i), Integer.valueOf(i2));
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075la", "0");
        } else if (i == 2 && i2 == 1) {
            dI(str);
        }
    }

    public void be(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, ar, false, 16874).f1422a || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("broadcast_sn");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lv\u0005\u0007%s", "0", optString);
        dK(optString);
    }

    public void bf(List<String> list) {
        Moment moment;
        if (!com.android.efix.d.c(new Object[]{list}, this, ar, false, 16876).f1422a && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
                if (aiVar != null && (moment = aiVar.u) != null && list.contains(moment.getBroadcastSn())) {
                    V.remove();
                }
            }
            dJ(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public void bg(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16877).f1422a) {
            return;
        }
        am(aY(i));
    }

    public Moment bh() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16895);
        if (c.f1422a) {
            return (Moment) c.b;
        }
        if (!this.r.isEmpty()) {
            return ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, 0)).u;
        }
        return null;
    }

    public Moment bi() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16896);
        if (c.f1422a) {
            return (Moment) c.b;
        }
        if (!this.r.isEmpty()) {
            return ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) - 1)).u;
        }
        return null;
    }

    public List<Moment> bj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16897);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.r != null && !this.r.isEmpty()) {
            ArrayList arrayList = new ArrayList(0);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
                if (aiVar != null && aiVar.u != null) {
                    arrayList.add(aiVar.u);
                }
            }
            return arrayList;
        }
        return null;
    }

    public void bk() {
        ch chVar;
        if (!com.android.efix.d.c(new Object[0], this, ar, false, 16898).f1422a && (chVar = this.dg) != null) {
            an(chVar);
        }
    }

    public void bl(boolean z) {
        cg cgVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16899).f1422a && (cgVar = this.de) != null) {
            cgVar.p = z;
            an(this.de);
        }
    }

    public void bm(List<User> list) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.cf cfVar;
        if (!com.android.efix.d.c(new Object[]{list}, this, ar, false, 16900).f1422a && (cfVar = this.df) != null) {
            cfVar.q(list);
            an(this.df);
        }
    }

    public void bn(List<UgcOutBean> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, ar, false, 16902).f1422a && list != null) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(14);
            if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.r) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.d.r) aY).E(list);
                an(aY);
            }
        }
    }

    public List<UgcOutBean> bo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16904);
        if (c.f1422a) {
            return (List) c.b;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(14);
        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.r) {
            return ((com.xunmeng.pinduoduo.timeline.new_moments.d.r) aY).D();
        }
        return null;
    }

    public void bp(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16905).f1422a) {
            return;
        }
        this.dj = z;
        if (aU()) {
            a();
        }
    }

    public void bq() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16907).f1422a) {
            return;
        }
        this.cB.clear();
    }

    public void bs() {
        this.dk = true;
    }

    public boolean bt() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16909);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        MomentsFragment momentsFragment = this.au;
        if ((momentsFragment instanceof MomentsFragment) && momentsFragment.i()) {
            return momentsFragment.aa();
        }
        return false;
    }

    public String bu() {
        com.xunmeng.pinduoduo.social.new_moments.a.ab g;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16912);
        if (c.f1422a) {
            return (String) c.b;
        }
        int i = -1;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o); i2++) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2);
            if (aVar != null) {
                if (14 == aVar.i()) {
                    i = i2;
                }
                if (-1 != i && i2 > i && aVar.d() > 0 && 100000 != aVar.i() && (g = aVar.g()) != null) {
                    return g.r;
                }
            }
        }
        return null;
    }

    public int bv(String str, int i) {
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        com.xunmeng.pinduoduo.social.new_moments.a.ab e;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, ar, false, 16914);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        int v = this.m.v(8);
        for (int u = this.m.u(8); u < v; u++) {
            int w = this.m.w(u);
            if (w >= 0 && w < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) && (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w)) != null && (e = aVar.e(i)) != null && TextUtils.equals(e.r, str)) {
                return u;
            }
        }
        return -1;
    }

    public Pair<Integer, Moment> bw(String str) {
        Moment moment;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, ar, false, 16917);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int v = this.m.v(8);
        for (int u = this.m.u(8); u < v; u++) {
            int w = this.m.w(u);
            if (cL(u) && w >= 0 && w < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w);
                if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) && (moment = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar).u) != null && TextUtils.equals(str, moment.getBroadcastSn())) {
                    return new Pair<>(Integer.valueOf(u), moment);
                }
            }
        }
        return null;
    }

    public void bx(JSONObject jSONObject, boolean z) {
        if (com.android.efix.d.c(new Object[]{jSONObject, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16921).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nw", "0");
        MomentsFragment momentsFragment = this.au;
        if (jSONObject != null && (momentsFragment instanceof MomentsFragment)) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(28);
            if (!(aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l)) {
                return;
            }
            Pair<List<StarFriendEntity>, List<StarFriendEntity>> t = com.xunmeng.pinduoduo.timeline.b.bj.t(com.xunmeng.pinduoduo.timeline.b.bj.a(((com.xunmeng.pinduoduo.timeline.new_moments.d.l) aY).q()), JSONFormatUtils.fromJson2List(jSONObject.optString("selected_friends"), StarFriendEntity.class));
            List<StarFriendEntity> list = (List) t.first;
            List<StarFriendEntity> list2 = (List) t.second;
            if (!list2.isEmpty()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075nO", "0");
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075nP", "0");
                if (z) {
                    momentsFragment.af(list2, false);
                }
            }
            if (!list.isEmpty()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oa", "0");
                if (z) {
                    momentsFragment.af(list, true);
                }
            }
            if (z) {
                if (!list.isEmpty() || !list2.isEmpty()) {
                    ActivityToastUtil.showActivityToast(momentsFragment.getActivity(), ImString.get(R.string.app_timeline_star_friends_saved));
                    return;
                }
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nx", "0");
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public void by(String str, int i) {
        MomentsFragment momentsFragment;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, ar, false, 16923).f1422a && (momentsFragment = this.au) != null) {
            momentsFragment.ag(str, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public void bz() {
        MomentModuleData momentModuleData;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16924).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ou", "0");
        bA(null);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.dd);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next();
            if (agVar != null && (momentModuleData = agVar.K) != null && momentModuleData.getType() == 34) {
                momentModuleData.setData(JSONFormatUtils.getGson().toJsonTree(null));
                return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.listener.h
    public void c(final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16919).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsListAdapterV2", "starFriendChangePushSetting:isChecked=" + z, "0");
        final MomentsFragment momentsFragment = this.au;
        if (momentsFragment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075mW", "0");
        } else {
            com.xunmeng.pinduoduo.social.common.star_friend.d.h(momentsFragment.requestTag(), z, null, new com.xunmeng.pinduoduo.social.common.service.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.g.2
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.social.common.service.a
                public void a(int i, JSONObject jSONObject) {
                    int i2;
                    if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, c, false, 16737).f1422a) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075hT", "0");
                    FragmentActivity activity = momentsFragment.getActivity();
                    if (z) {
                        i2 = R.string.app_timeline_new_top_ugc_star_friend_push_enable;
                    } else {
                        i2 = R.string.app_timeline_new_top_ugc_star_friend_push_disable;
                    }
                    ActivityToastUtil.showActivityToast(activity, ImString.get(i2));
                }

                @Override // com.xunmeng.pinduoduo.social.common.service.a
                public void b(String str) {
                    if (com.android.efix.d.c(new Object[]{str}, this, c, false, 16738).f1422a) {
                        return;
                    }
                    PLog.logI("Timeline.MomentsListAdapterV2", "changePushSetting:onFail:errorMsg=" + ((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(str).j(com.pushsdk.a.d)), "0");
                    FragmentActivity activity = momentsFragment.getActivity();
                    if (TextUtils.isEmpty(str)) {
                        str = ImString.get(R.string.app_timeline_star_friends_push_setting_fail);
                    }
                    ActivityToastUtil.showActivityToast(activity, str);
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public boolean ca(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, ar, false, 23633);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.timeline.manager.k.h(str, this.o);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public int cb(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, ar, false, 23639);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (TextUtils.equals(str, "tl_friend_rec_optimize")) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.dd); i++) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.dd, i);
                if (agVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.aa) {
                    return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(agVar.K).h(ar.f23836a).j(0)) - i;
                }
            }
        } else {
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.r); i2++) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i2);
                if (aiVar != null) {
                    String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aiVar.u).h(as.f23837a).j(com.pushsdk.a.d);
                    if (!TextUtils.isEmpty(str3) && TextUtils.equals(str3, str2)) {
                        return i2;
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ci(List list) {
        this.f10do = null;
        MomentsFragment momentsFragment = this.au;
        if (momentsFragment != null && momentsFragment.i()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                dH(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean cq(int i) {
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        return i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) && (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i)) != null && 952784 == aVar.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean cr(int i) {
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        return i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) && (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i)) != null && 952783 == aVar.i();
    }

    @Override // com.xunmeng.pinduoduo.timeline.listener.h
    public void d() {
        List<StarFriendEntity> b;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16920).f1422a) {
            return;
        }
        MomentsFragment momentsFragment = this.au;
        if (momentsFragment == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075mW", "0");
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(28);
        if ((aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l) && (b = com.xunmeng.pinduoduo.timeline.b.bj.b(((com.xunmeng.pinduoduo.timeline.new_moments.d.l) aY).q())) != null && !com.xunmeng.pinduoduo.social.common.util.a.c(b)) {
            ArrayList arrayList = new ArrayList(0);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
            while (V.hasNext()) {
                StarFriendEntity starFriendEntity = (StarFriendEntity) V.next();
                if (starFriendEntity != null && starFriendEntity.isSelected()) {
                    arrayList.add(starFriendEntity);
                }
            }
            PLog.logI("Timeline.MomentsListAdapterV2", "recStarFriendAdd:selectedList=" + arrayList, "0");
            if (arrayList.isEmpty()) {
                ActivityToastUtil.showActivityToast(momentsFragment.getActivity(), ImString.get(R.string.app_timeline_star_friends_add_rec_empty));
                return;
            }
            Message0 message0 = new Message0("MOMENTS_STAR_FRIEND_TIMELINE_REC_CONFIRM");
            message0.put("selected_friends", JSONFormatUtils.toJson(arrayList));
            MessageCenter.getInstance().send(message0);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j, com.xunmeng.pinduoduo.social.common.g.b
    public void e(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, ar, false, 16868).f1422a) {
            return;
        }
        super.e(moment);
        if (moment != null) {
            dK(moment.getBroadcastSn());
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, ar, false, 16878);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list.isEmpty()) {
            return null;
        }
        this.dh.clear();
        ArrayList arrayList = new ArrayList();
        MomentsFragment momentsFragment = this.au;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            int dataPosition = getDataPosition(b);
            this.dh.add(Integer.valueOf(dataPosition));
            if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                int dC = dC(dataPosition, b);
                if (dC != 952783 && dC != 952784 && dC != 27 && dC != 30 && dC != 45 && dC != 46 && dC != 47 && dC != 49 && dC != 64 && dC != 69 && !MIModule.isMIModuleViewType(dC)) {
                    if (dC == 6) {
                        InteractionBadgeTrackable interactionBadgeTrackable = da.z().u;
                        if (interactionBadgeTrackable == null) {
                            str = StringUtil.get32UUID();
                        } else {
                            str = (String) interactionBadgeTrackable.t;
                        }
                        InteractionBadgeTrackable interactionBadgeTrackable2 = new InteractionBadgeTrackable(str);
                        da.z().u = interactionBadgeTrackable2;
                        arrayList.add(interactionBadgeTrackable2);
                    } else if (com.xunmeng.pinduoduo.timeline.d.d.a(dC)) {
                        com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, dataPosition);
                        if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.u) {
                            DynamicViewEntity dynamicViewEntity = ((com.xunmeng.pinduoduo.timeline.new_moments.d.u) aVar).C;
                            if (momentsFragment != null && momentsFragment.i() && momentsFragment.al() != null && dynamicViewEntity != null) {
                                RecyclerView.ViewHolder findViewHolderForAdapterPosition = momentsFragment.al().findViewHolderForAdapterPosition(b);
                                if (findViewHolderForAdapterPosition instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                                    PxqDynamicViewTrackableV8 pxqDynamicViewTrackableV8 = new PxqDynamicViewTrackableV8(momentsFragment.getContext(), dynamicViewEntity, ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition).af(), null, b, momentsFragment.getListId());
                                    pxqDynamicViewTrackableV8.setModuleType(aVar.i());
                                    arrayList.add(pxqDynamicViewTrackableV8);
                                }
                            }
                        }
                    } else if (dC != 110038 && dC != 113000) {
                        if (com.xunmeng.pinduoduo.timeline.d.b.a(dC)) {
                            com.xunmeng.pinduoduo.social.new_moments.b.a aVar2 = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, dataPosition);
                            if (momentsFragment != null && (aVar2 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai)) {
                                Moment moment = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar2).u;
                                int indexOf = this.r.indexOf(aVar2);
                                if (moment != null && com.xunmeng.pinduoduo.timeline.d.a.b(moment.getType())) {
                                    MallMomentTrackable mallMomentTrackable = new MallMomentTrackable(moment, indexOf, momentsFragment.getListId());
                                    if (!arrayList.contains(mallMomentTrackable)) {
                                        arrayList.add(mallMomentTrackable);
                                    }
                                }
                            }
                        } else if (dC == 83) {
                            com.xunmeng.pinduoduo.social.new_moments.b.a aVar3 = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, dataPosition);
                            if (aVar3 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.aa) {
                                com.xunmeng.pinduoduo.timeline.b.d.a(arrayList, new AddFriendsTrackable("add_friends_specs"));
                            } else if (aVar3 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) {
                                com.xunmeng.pinduoduo.timeline.b.d.a(arrayList, new AddFriendsTrackable((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar3).u).h(v.f23861a).j(com.pushsdk.a.d)));
                            }
                        }
                    } else {
                        com.xunmeng.pinduoduo.social.new_moments.b.a aVar4 = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, dataPosition);
                        if (momentsFragment != null && (aVar4 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai)) {
                            int indexOf2 = this.r.indexOf(aVar4);
                            int indexOf3 = this.dl.indexOf(aVar4);
                            if (dC == 110038) {
                                MomentTrackable momentTrackable = new MomentTrackable(((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar4).u, momentsFragment.getListId(), indexOf2, indexOf3);
                                if (!arrayList.contains(momentTrackable)) {
                                    arrayList.add(momentTrackable);
                                }
                            } else {
                                MomentInteractionActionTrackable momentInteractionActionTrackable = new MomentInteractionActionTrackable(((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar4).u, b, momentsFragment.getListId());
                                if (!arrayList.contains(momentInteractionActionTrackable)) {
                                    arrayList.add(momentInteractionActionTrackable);
                                }
                            }
                        }
                    }
                } else {
                    MomentEntranceTrackable momentEntranceTrackable = new MomentEntranceTrackable(Integer.valueOf(dC));
                    momentEntranceTrackable.position = b;
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar5 = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, dataPosition);
                    momentEntranceTrackable.moduleType = aVar5.i();
                    if (dC != 27) {
                        arrayList.add(momentEntranceTrackable);
                    } else if (aVar5 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l) {
                        boolean j = com.xunmeng.pinduoduo.timeline.b.bj.j(com.xunmeng.pinduoduo.timeline.b.bj.c(((com.xunmeng.pinduoduo.timeline.new_moments.d.l) aVar5).q()));
                        arrayList.add(momentEntranceTrackable);
                        if (j) {
                            arrayList.add(new MomentStarFriendGuideTrackable());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16855);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int s = this.m.s(i);
        if (s != 952786 && s != 952787) {
            if (s == 952782) {
                return 110048;
            }
            return s;
        }
        return dD(s, this.m.w(i), i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16849);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.r) > 0;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, ar, false, 16854).f1422a) {
            return;
        }
        if (viewHolder instanceof LoadingFooterHolder) {
            ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.moment_footer_text));
        }
        viewHolder.itemView.setBackgroundColor(-723724);
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingHeader(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, ar, false, 16853).f1422a) {
            return;
        }
        super.onBindLoadingHeader(viewHolder);
        viewHolder.itemView.setBackgroundColor(-723724);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        AddFriendUnlockMomentsData addFriendUnlockMomentsData;
        int i;
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16881).f1422a || list.isEmpty()) {
            return;
        }
        MomentsFragment momentsFragment = this.au;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof MomentStarFriendGuideTrackable) {
                int E = di.E();
                PLog.logI("Timeline.MomentsListAdapterV2", "MomentStarFriendGuideTrackable:imprCount=" + E, "0");
                EventTrackSafetyUtils.with(momentsFragment).pageElSn(5388558).impr().track();
                com.xunmeng.pinduoduo.timeline.manager.q.n().w(E + 1);
                com.xunmeng.pinduoduo.timeline.manager.q.n().x(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
            } else if (trackable instanceof MomentEntranceTrackable) {
                MomentEntranceTrackable momentEntranceTrackable = (MomentEntranceTrackable) trackable;
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) momentEntranceTrackable.t);
                int i2 = momentEntranceTrackable.moduleType;
                if (b == 952783) {
                    NewEventTrackerUtils.with(momentsFragment).pageElSn(96244).impr().track();
                } else if (b == 952784) {
                    EventTrackSafetyUtils.with(momentsFragment).pageElSn(539433).append("empty", this.r.isEmpty()).impr().track();
                } else {
                    int i3 = 2;
                    if (b == 27) {
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY = aY(28);
                        if (aY instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.l) {
                            com.xunmeng.pinduoduo.timeline.new_moments.d.l lVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.l) aY;
                            UgcEntity c = com.xunmeng.pinduoduo.timeline.b.bj.c(lVar.q());
                            List list2 = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(c).h(w.f23862a).j(null);
                            List<StarFriendEntity> c2 = com.xunmeng.pinduoduo.social.common.star_friend.b.c(list2);
                            if (c != null) {
                                if (list2.isEmpty() || c2.isEmpty()) {
                                    if (!list2.isEmpty()) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                }
                                PLog.logI("Timeline.MomentsListAdapterV2", "profile_status=" + i3, "0");
                                EventTrackSafetyUtils.with(momentsFragment).pageElSn(4637919).append("profile_status", i3).append("style", 1).impr().track();
                            }
                            List<StarFriendEntity> b2 = com.xunmeng.pinduoduo.timeline.b.bj.b(lVar.q());
                            if (b2 != null && !b2.isEmpty()) {
                                EventTrackSafetyUtils.with(momentsFragment).pageElSn(5651068).append("recommend_number", com.xunmeng.pinduoduo.aop_defensor.l.u(b2)).impr().track();
                            }
                        }
                    } else if (b == 30) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lL", "0");
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY2 = aY(i2);
                        if (aY2 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ci) {
                            EventTrackSafetyUtils.with(momentsFragment).pageElSn(5180551).append(BaseFragment.EXTRA_KEY_SCENE, com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.timeline.new_moments.d.ci) aY2).p).h(x.f23863a).j(0)).impr().track();
                        }
                    } else if (b == 45) {
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY3 = aY(49);
                        if ((aY3 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.p) && (addFriendUnlockMomentsData = ((com.xunmeng.pinduoduo.timeline.new_moments.d.p) aY3).p) != null && momentsFragment != null) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lM", "0");
                            com.xunmeng.pinduoduo.timeline.b.ah.a(momentsFragment.getContext(), addFriendUnlockMomentsData).pageElSn(6244547).impr().track();
                        }
                    } else if (b == 69) {
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY4 = aY(100005);
                        if (aY4 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ae) {
                            ModuleGuideStarFriendData moduleGuideStarFriendData = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ae) aY4).p;
                            EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(momentsFragment).pageElSn(7827293);
                            if (moduleGuideStarFriendData != null && com.xunmeng.pinduoduo.aop_defensor.l.u(moduleGuideStarFriendData.getOtherFrdList()) > 0) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            pageElSn.appendSafely("module_type", (Object) Integer.valueOf(i)).impr().track();
                        }
                    } else if (b != 46 && b != 47) {
                        if (b == 49) {
                            com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY5 = aY(49);
                            if ((aY5 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.p) && ((com.xunmeng.pinduoduo.timeline.new_moments.d.p) aY5).q != null && momentsFragment != null) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075m7", "0");
                                EventTrackSafetyUtils.with(momentsFragment.getContext()).pageElSn(6757311).impr().track();
                            }
                        } else if (b == 64) {
                            EventTrackSafetyUtils.with(momentsFragment).pageElSn(7513537).impr().track();
                        } else if (b == 73) {
                            EventTrackSafetyUtils.with(momentsFragment).pageElSn(6167403).impr().track();
                        } else if (b == 74) {
                            com.xunmeng.pinduoduo.social.common.util.aj.a(64, 4);
                            EventTrackSafetyUtils.with(momentsFragment).pageElSn(7409709).impr().track();
                        }
                    } else {
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ag aY6 = aY(51, 70);
                        if (aY6 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.o) {
                            com.xunmeng.pinduoduo.timeline.new_moments.d.o oVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.o) aY6;
                            FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = oVar.q;
                            int i4 = oVar.p;
                            if (51 == i4) {
                                if (friendOpRedEnvelopeModuleData != null && momentsFragment != null) {
                                    EventTrackSafetyUtils.with(momentsFragment).pageElSn(6472482).append("red_packet_number", com.xunmeng.pinduoduo.aop_defensor.l.u(friendOpRedEnvelopeModuleData.getItemInfoList())).impr().track();
                                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(friendOpRedEnvelopeModuleData.getItemInfoList()) == 1) {
                                        EventTrackSafetyUtils.with(momentsFragment).pageElSn(6472481).impr().track();
                                        EventTrackSafetyUtils.with(momentsFragment).pageElSn(6684375).impr().track();
                                    }
                                }
                            } else if (70 == i4 && friendOpRedEnvelopeModuleData != null && momentsFragment != null) {
                                EventTrackSafetyUtils.with(momentsFragment).pageElSn(7603151).impr().track();
                            }
                        }
                    }
                }
            } else if (trackable instanceof InteractionBadgeTrackable) {
                EventTrackSafetyUtils.with(momentsFragment).pageElSn(544352).append("head_number", com.xunmeng.pinduoduo.timeline.manager.q.n().d).append("ui_type", com.xunmeng.pinduoduo.timeline.manager.q.n().c ? 1 : 0).appendSafely("remind_avatar_list", com.xunmeng.pinduoduo.timeline.manager.q.n().e).appendSafely("remind_type_list", com.xunmeng.pinduoduo.timeline.manager.q.n().f).impr().track();
                com.xunmeng.pinduoduo.timeline.manager.q.n().z(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
            } else if (trackable instanceof MomentInteractionActionTrackable) {
                Moment moment = ((MomentInteractionActionTrackable) trackable).getMoment();
                if (moment != null && momentsFragment != null) {
                    com.xunmeng.pinduoduo.social.common.util.h.a(momentsFragment.getContext(), moment).pageElSn(7162525).impr().track();
                }
            } else if (trackable instanceof MomentTrackable) {
                MomentTrackable momentTrackable = (MomentTrackable) trackable;
                Moment moment2 = (Moment) momentTrackable.t;
                int i5 = momentTrackable.idx;
                int i6 = momentTrackable.index;
                if (moment2 != null) {
                    moment2.setIdx(i5);
                    moment2.setIndex(i6);
                    if (com.xunmeng.pinduoduo.social.common.util.ap.b(moment2)) {
                        if (502 == moment2.getType() && momentsFragment != null) {
                            EventTrackSafetyUtils.Builder e = com.xunmeng.pinduoduo.social.common.util.h.e(momentsFragment.getContext(), moment2);
                            if (!TextUtils.isEmpty(moment2.getIRec())) {
                                e.append("i_rec", moment2.getIRec());
                            }
                            e.pageElSn(3717227).append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment2.getAdsConfig()).h(y.f23864a).j(com.pushsdk.a.d)).impr().track();
                            com.xunmeng.pinduoduo.social.common.util.ap.a(momentsFragment.getContext(), moment2);
                            if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21826a).h(z.f23865a).j(1)) == 3 && moment2.getModuleType() == 0) {
                                com.xunmeng.pinduoduo.timeline.k.b.a(moment2);
                            }
                        }
                    } else {
                        dL(moment2);
                        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21826a).h(aa.f23821a).j(1)) == 3 && moment2.getModuleType() == 0) {
                            com.xunmeng.pinduoduo.timeline.k.b.a(moment2);
                        }
                    }
                    if (momentsFragment != null) {
                        ac(momentsFragment.getContext(), moment2);
                    }
                }
            } else if (trackable instanceof PxqDynamicViewTrackableV8) {
                PxqDynamicViewTrackableV8 pxqDynamicViewTrackableV8 = (PxqDynamicViewTrackableV8) trackable;
                pxqDynamicViewTrackableV8.track();
                int moduleType = pxqDynamicViewTrackableV8.getModuleType();
                String k = com.xunmeng.pinduoduo.timeline.manager.n.k(((com.xunmeng.pinduoduo.app_dynamic_view.d.a) trackable).getDynamicViewEntity(), "identifier");
                if (!TextUtils.isEmpty(k)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("identifier", k);
                    } catch (Exception e2) {
                        ThrowableExtension.printStackTrace(e2);
                    }
                    PLog.logI("Timeline.MomentsListAdapterV2", "send PDD_TIMELINE_EVENT_EXTRA_REPORT_TO_LEGO, moduleType = " + moduleType + ", identifier = " + k, "0");
                    AMNotification.get().broadcast("PDDMomentsLegoCellImpr", jSONObject);
                }
            } else if (trackable instanceof AddFriendsTrackable) {
                if (momentsFragment != null) {
                    EventTrackSafetyUtils.with(momentsFragment.getContext()).pageElSn(8815220).impr().track();
                }
                bk.b(100, 4);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16892).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof MallMomentTrackable) {
                MallMomentTrackable mallMomentTrackable = (MallMomentTrackable) trackable;
                Moment moment = (Moment) mallMomentTrackable.t;
                int i = mallMomentTrackable.idx;
                if (moment != null) {
                    moment.setIdx(i);
                    MomentsFragment momentsFragment = this.au;
                    if (momentsFragment != null) {
                        ad(momentsFragment.getContext(), moment, trackable.elaspedTime);
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public int u(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16859);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int w = this.m.w(i);
        if (w < 0 || w >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
            return 14;
        }
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w);
        if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ag) {
            int y = this.m.y(i);
            List<com.xunmeng.pinduoduo.social.new_moments.a.ab> f = aVar.f();
            if (com.xunmeng.pinduoduo.social.common.util.a.c(f) || y < 0 || y >= com.xunmeng.pinduoduo.aop_defensor.l.u(f)) {
                return 14;
            }
            return ((com.xunmeng.pinduoduo.social.new_moments.a.ab) com.xunmeng.pinduoduo.aop_defensor.l.y(f, y)).h();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean cd(String str, FriendInfo friendInfo) {
        if (friendInfo != null && TextUtils.equals(friendInfo.getScid(), str)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean ce(String str, FriendInfo friendInfo) {
        if (friendInfo != null && TextUtils.equals(friendInfo.getScid(), str)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean cf(String str, FriendInfo friendInfo) {
        if (friendInfo != null && TextUtils.equals(friendInfo.getScid(), str)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cm(ModuleGuideStarFriendData moduleGuideStarFriendData, com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar) {
        int i;
        int indexOf;
        if (agVar != null) {
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            di.ag(moduleGuideStarFriendData.getScid());
            if (DateUtil.isSameDay(di.af(), c)) {
                i = di.ad() + 1;
            } else {
                i = 1;
            }
            di.ac(i);
            di.ae(c);
            if (!AbTest.instance().isFlowControl("app_timeline_enable_scroll_to_target_cell_6510", true) || (indexOf = this.o.indexOf(agVar)) == -1) {
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < indexOf; i3++) {
                if (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                    i2 += ((com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i3)).d();
                }
            }
            aD(i2 + 1, ScreenUtil.dip2px(75.0f), 250);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean cp(int i) {
        int i2;
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        if (!this.da) {
            return false;
        }
        if (this.f21826a != null) {
            i2 = this.f21826a.t();
        } else {
            i2 = 1;
        }
        if (i2 != 3 || i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) || (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i)) == null || 952782 != aVar.i()) {
            return false;
        }
        return true;
    }

    public g(MomentsFragment momentsFragment) {
        super(momentsFragment);
        this.cT = com.xunmeng.pinduoduo.timeline.b.ap.y();
        this.cU = com.xunmeng.pinduoduo.timeline.b.ap.D();
        this.cV = com.xunmeng.pinduoduo.timeline.b.ap.G();
        this.cW = com.xunmeng.pinduoduo.timeline.b.ap.Q();
        this.cX = com.xunmeng.pinduoduo.timeline.b.ap.ae();
        this.cY = com.xunmeng.pinduoduo.timeline.b.ap.ak();
        this.cZ = com.xunmeng.pinduoduo.timeline.b.ap.aG();
        this.da = com.xunmeng.pinduoduo.timeline.b.ap.aP();
        this.db = com.xunmeng.pinduoduo.timeline.b.ap.aT();
        this.dc = new ArrayList();
        this.dd = new ArrayList(0);
        this.dh = new HashSet();
        this.di = new ArrayList(0);
        this.dl = new ArrayList();
        this.m.i(9999).g(8, this.o);
        dp();
        dq();
        dt();
        dr();
        ds();
        this.m.h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.at

            /* renamed from: a  reason: collision with root package name */
            private final g f23838a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23838a.cu();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23838a = this;
            }
        }).e(this.cA, this).q();
        if (this.n && (this.o instanceof com.xunmeng.pinduoduo.social.common.c.c)) {
            this.m.f((com.xunmeng.pinduoduo.social.common.c.c) this.o);
        }
        this.au = momentsFragment;
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.b(this.cD);
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.d(this.cD);
        if (com.xunmeng.pinduoduo.social.common.n.a.d().j()) {
            this.cD.c(27, ModuleNewTopUgcCellBinderOpt.class);
            this.cD.c(110038, TrendsUserInfoCellV2BinderOpt.class);
            this.cD.c(113000, TrendsInteractionActionCellBinderOpt.class);
        }
        du();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean cg(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, View view) {
        Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(ImString.getString((int) R.string.app_timeline_json_debug_page_url)).buildUpon();
        if (bVar.z() != 0) {
            buildUpon.appendQueryParameter("_lego_data_model", JSONFormatUtils.toJson(bVar.z()));
        }
        RouterService.getInstance().go(view.getContext(), buildUpon.toString(), null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean ch(com.xunmeng.pinduoduo.popup.container.b bVar) {
        if (bVar.d() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void ck(MomentModuleData momentModuleData) {
        boolean isPreLoadCellInserted = momentModuleData.isPreLoadCellInserted();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sW\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(momentModuleData.getType()), Boolean.valueOf(isPreLoadCellInserted));
        if (isPreLoadCellInserted) {
            momentModuleData.setPreLoadCellInserted(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cj(String str, long j) {
        com.xunmeng.pinduoduo.social.common.apm.f.b().m(str);
        com.xunmeng.pinduoduo.social.common.apm.f.b().k(str);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        PLog.logI("Timeline.MomentsListAdapterV2", "postNotifyDataChanged: costTime = " + (elapsedRealtime - j) + ", caller = " + str, "0");
        this.dn = null;
        MomentsFragment momentsFragment = this.au;
        if (momentsFragment != null && momentsFragment.i()) {
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cl(int i, int i2) {
        boolean z;
        LinearLayoutManager linearLayoutManager;
        int findLastVisibleItemPosition;
        if (com.xunmeng.pinduoduo.util.x.a(cF()) && this.t != null) {
            RecyclerView.LayoutManager layoutManager = this.t.getLayoutManager();
            if (this.t.getScrollState() == 0) {
                z = true;
            } else {
                z = false;
            }
            if ((layoutManager instanceof LinearLayoutManager) && z && (findLastVisibleItemPosition = (linearLayoutManager = (LinearLayoutManager) layoutManager).findLastVisibleItemPosition()) <= i) {
                PLog.logI("Timeline.MomentsListAdapterV2", "scrolling， targetRow: " + i + " lastRow: " + findLastVisibleItemPosition, "0");
                linearLayoutManager.scrollToPositionWithOffset(i, this.t.getHeight() - i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int cs(int i) {
        if (cM(i)) {
            return ((com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i)).d();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int ct(int i) {
        if (av(i)) {
            return ((com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i)).d();
        }
        return 0;
    }

    public List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> aF() {
        return this.dd;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.a
    public com.xunmeng.pinduoduo.timeline.listener.h aw() {
        return this;
    }

    public List<Moment> br() {
        return this.di;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az
    public List<String> c() {
        return this.cB;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az
    public /* bridge */ /* synthetic */ BaseSocialFragment cc() {
        return this.au;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean cu() {
        return this.hasMorePage;
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public String g() {
        return "10104";
    }
}
