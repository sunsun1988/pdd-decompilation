package com.xunmeng.pinduoduo.chat.timeline.group;

import android.content.Context;
import android.util.Log;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa;
import com.xunmeng.pinduoduo.chat.timeline.group.SingleSettingFragment;
import com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment;
import com.xunmeng.pinduoduo.chat.timeline.group.view.RecycleviewItem;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SingleSettingFragment extends MomentsBaseSettingFragment {
    @EventTrackInfo(key = "page_name", value = "pdd_chat_group_setting")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "43569")
    private String pageSn;

    private void A(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", str);
            jSONObject.put("display_name", str2);
            jSONObject.put("avatar", str3);
            jSONObject.put("soc_from", "10110");
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "PDD_CHAT");
            com.xunmeng.pinduoduo.social.common.b.f(this.g.getContext(), jSONObject);
        } catch (JSONException e) {
            PLog.logE("PDDFragment", Log.getStackTraceString(e), "0");
        }
        NewEventTrackerUtils.with(this).pageElSn(4372589).click().track();
    }

    private List<RecycleviewItem> B(UserInfo userInfo) {
        ArrayList arrayList = new ArrayList();
        RecycleviewItem recycleviewItem = new RecycleviewItem();
        recycleviewItem.type = 0;
        recycleviewItem.avatar = userInfo.getAvatar();
        recycleviewItem.name = userInfo.getDisplayName();
        recycleviewItem.uid = userInfo.getUid();
        arrayList.add(recycleviewItem);
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment
    protected void d(RecycleviewItem recycleviewItem) {
        if (recycleviewItem.type == 0) {
            A(recycleviewItem.uid, recycleviewItem.name, recycleviewItem.avatar);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (this.pageContext.isEmpty()) {
            getPageContext();
        }
        super.statPV(this.pageContext);
    }

    @Override // com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment
    public void a() {
        super.a();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "PDDFragment#start", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.a

            /* renamed from: a  reason: collision with root package name */
            private final SingleSettingFragment f12939a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12939a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12939a = this;
            }
        });
    }

    public void b(UserInfo userInfo) {
        if (!isAdded()) {
            return;
        }
        l(B(userInfo));
        k(this.g, userInfo.getUid());
    }

    @Override // com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment
    protected void c(String str) {
        RouterService routerService = RouterService.getInstance();
        Context context = getContext();
        routerService.go(context, "timeline_group_chat_report.html?other_scid=" + str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        final aa aaVar = (aa) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(h().c)).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.b

            /* renamed from: a  reason: collision with root package name */
            private final SingleSettingFragment f12942a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f12942a.f((ISDKOpenPoint) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12942a = this;
            }
        }).b();
        if (aaVar != null) {
            aaVar.c(Arrays.asList(h().b), new g<List<UserInfo>>() { // from class: com.xunmeng.pinduoduo.chat.timeline.group.SingleSettingFragment.1

                /* compiled from: Pdd */
                /* renamed from: com.xunmeng.pinduoduo.chat.timeline.group.SingleSettingFragment$1$1  reason: invalid class name and collision with other inner class name */
                /* loaded from: classes4.dex */
                public class C05611 implements g<Boolean> {
                    final /* synthetic */ List c;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    public final /* synthetic */ void f(List list) {
                        UserInfo userInfo = (UserInfo) l.y(list, 0);
                        userInfo.setFriend(true);
                        SingleSettingFragment.this.b(userInfo);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    public final /* synthetic */ void g(List list, Boolean bool) {
                        UserInfo userInfo = (UserInfo) l.y(list, 0);
                        if (p.g(bool)) {
                            userInfo.setFriend(true);
                        } else {
                            userInfo.setFriend(false);
                        }
                        SingleSettingFragment.this.b(userInfo);
                    }

                    C05611(List list) {
                        this.c = list;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                    public void b(String str, Object obj) {
                        PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
                        final List list = this.c;
                        mainHandler.post("PDDFragment#start3", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.d

                            /* renamed from: a  reason: collision with root package name */
                            private final SingleSettingFragment.AnonymousClass1.C05611 f12962a;
                            private final List b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f12962a.f(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f12962a = this;
                                this.b = list;
                            }
                        });
                    }

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                    /* renamed from: e */
                    public void a(final Boolean bool) {
                        PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
                        final List list = this.c;
                        mainHandler.post("PDDFragment#start2", new Runnable(this, list, bool) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.c

                            /* renamed from: a  reason: collision with root package name */
                            private final SingleSettingFragment.AnonymousClass1.C05611 f12961a;
                            private final List b;
                            private final Boolean c;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f12961a.g(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f12961a = this;
                                this.b = list;
                                this.c = bool;
                            }
                        });
                    }
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: e */
                public void a(List<UserInfo> list) {
                    if (list != null && l.u(list) > 0) {
                        aaVar.d(SingleSettingFragment.this.h().b, new C05611(list));
                    }
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str, Object obj) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ aa f(ISDKOpenPoint iSDKOpenPoint) {
        return iSDKOpenPoint.getUserService(h().c);
    }

    @Override // com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.xunmeng.pinduoduo.chat.timeline.group.base.MomentsBaseSettingFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
