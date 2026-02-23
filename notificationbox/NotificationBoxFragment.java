package com.xunmeng.pinduoduo.notificationbox;

import android.app.NotificationManager;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_badge.enitity.BadgeResult;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.av;
import com.xunmeng.pinduoduo.chat.messagebox.chat.IMsgBoxChatService;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment;
import com.xunmeng.pinduoduo.notificationbox.apm.MsgBoxApmViewModel;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.parent.AbsBoxMsgAdapter;
import com.xunmeng.pinduoduo.notificationbox.parent.NotificationBoxAdapterV2;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.push.IPushUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NotificationBoxFragment extends PDDFragment implements View.OnLongClickListener, BaseLoadingListAdapter.OnLoadMoreListener, CommonTitleBar.OnTitleBarListener, com.xunmeng.pinduoduo.chat.api.c.b, com.xunmeng.pinduoduo.popup.page.a {
    public static com.android.efix.a b;
    private CommonTitleBar I;
    private ProductListView J;
    private View K;
    private LinearLayout L;
    private boolean M;
    private AbsBoxMsgAdapter N;
    private com.xunmeng.pinduoduo.notificationbox.g.a P;
    private ImpressionTracker S;
    private ViewTreeObserver T;
    private com.xunmeng.pinduoduo.notificationbox.h.a V;
    private com.xunmeng.pinduoduo.notificationbox.utils.c W;
    private String X;
    private MsgBoxApmViewModel Z;
    private boolean aa;
    @EventTrackInfo(key = "msg_group")
    private String mMsgGroup;
    @EventTrackInfo(key = "page_sn", value = "10076")
    private String pageSn;
    private final int H = 15;
    private aj O = new aj();
    private int R = 0;
    private boolean U = true;
    private ViewTreeObserver.OnGlobalLayoutListener Y = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (NotificationBoxFragment.this.U) {
                NotificationBoxFragment.this.J.scrollToPosition(0);
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "NotificationBoxFragment#onGlobalLayout", new Runnable() { // from class: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NotificationBoxFragment.this.U = false;
                        if (NotificationBoxFragment.this.T != null && NotificationBoxFragment.this.T.isAlive()) {
                            NotificationBoxFragment.this.T.removeGlobalOnLayoutListener(NotificationBoxFragment.this.Y);
                        }
                    }
                }, 500L);
            }
        }
    };
    au c = new au();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends CMTCallback<JsonObject> {
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, JsonObject jsonObject) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074cV\u0005\u0007%s\u0005\u0007%s", "0", NotificationBoxFragment.this.mMsgGroup, jsonObject.toString());
            String str = (String) m.a.a(jsonObject).g(ab.f18378a).g(ac.f18379a).b();
            com.xunmeng.pinduoduo.chat.sync.b.b y = com.xunmeng.pinduoduo.chat.sync.b.b.y();
            y.putString("NotificationBoxFragment_msg_group_" + NotificationBoxFragment.this.mMsgGroup, str);
            if (AbTest.isTrue("ab_chat_notification_enable_menu_refresh_6960", true)) {
                JsonElement jsonElement = (JsonElement) m.a.a(str).g(ad.f18380a).g(ae.f18381a).b();
                if ((jsonElement instanceof com.google.gson.g) && NotificationBoxFragment.this.L != null && NotificationBoxFragment.this.L.getVisibility() == 0) {
                    NotificationBoxFragment.this.ad((com.google.gson.g) jsonElement);
                }
            }
        }

        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject d(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends NetworkWrapV2.a<JsonObject> {
        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
        /* renamed from: f */
        public void a(NetworkWrapV2.b bVar, JsonObject jsonObject) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074cO\u0005\u0007%s\u0005\u0007%s", "0", NotificationBoxFragment.this.mMsgGroup, com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.a.a(jsonObject).g(af.f18382a).g(ag.f18383a).c(false))) {
                NotificationBoxFragment notificationBoxFragment = NotificationBoxFragment.this;
                View af = notificationBoxFragment.af(notificationBoxFragment.L, R.id.pdd_res_0x7f091126, "post_express");
                if (af != null) {
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(af.findViewById(R.id.pdd_res_0x7f091238), ah.f18384a);
                }
            }
        }

        AnonymousClass3(Class cls) {
            super(cls);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 implements am {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f18366a;

        AnonymousClass4(boolean z) {
            this.f18366a = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(List list, int i, boolean z) {
            if (NotificationBoxFragment.this.isAdded()) {
                NotificationBoxFragment.this.ak();
                NotificationBoxFragment.this.ai(list, false, i, z);
            }
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.am
        public void c(final List<NotificationItem> list, final int i) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final boolean z = this.f18366a;
            threadPool.uiTask(threadBiz, "NotificationBoxFragment#loadData", new Runnable(this, list, i, z) { // from class: com.xunmeng.pinduoduo.notificationbox.ai

                /* renamed from: a  reason: collision with root package name */
                private final NotificationBoxFragment.AnonymousClass4 f18385a;
                private final List b;
                private final int c;
                private final boolean d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f18385a.e(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18385a = this;
                    this.b = list;
                    this.c = i;
                    this.d = z;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.am
        public void d() {
        }
    }

    private String ab(String str) {
        String str2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 9977);
        if (c.f1422a) {
            return (String) c.b;
        }
        String b2 = com.xunmeng.pinduoduo.chat.messagebox.b.b.b(com.xunmeng.pinduoduo.chat.messagebox.service.a.f11959a);
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_group_0_box_separate_5540", false);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("0", str) && !TextUtils.equals(b2, "true") && !s) {
            return ImString.get(R.string.notification_type_order);
        }
        if (com.xunmeng.pinduoduo.chat.messagebox.service.b.a()) {
            str2 = com.xunmeng.pinduoduo.chat.messagebox.service.b.b().e(str);
        } else {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "0", ImString.get(R.string.app_notification_box_type_order));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "1", ImString.get(R.string.notification_type_promotion));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "5", ImString.get(R.string.app_notification_type_brand_entry));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "6", ImString.get(R.string.app_notification_box_pdd_payment));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "7", ImString.get(R.string.app_notification_box_logistics_assist));
            str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, str);
        }
        if (TextUtils.isEmpty(str2)) {
            return com.pushsdk.a.d;
        }
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r2, "6") != false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ac() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.ac():void");
    }

    private void ae() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 9981).f1422a) {
            return;
        }
        NetworkWrapV2.a("/api/morder/box_show_tip", new JsonObject(), new AnonymousClass3(JsonObject.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View af(ViewGroup viewGroup, int i, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i), str}, this, b, false, 9982);
        if (c.f1422a) {
            return (View) c.b;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            Object tag = childAt.getTag(i);
            if ((tag instanceof String) && TextUtils.equals((String) tag, str)) {
                return childAt;
            }
        }
        return null;
    }

    private void ag() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 9984).f1422a) {
            return;
        }
        ah(false, 15, false);
    }

    private void ah(final boolean z, int i, final boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, b, false, 9985).f1422a) {
            return;
        }
        if (d(this.mMsgGroup)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074d4", "0");
            this.P.a(z2, new AnonymousClass4(z2));
            return;
        }
        this.O.a(this.R, i, this.mMsgGroup, new am() { // from class: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.5
            @Override // com.xunmeng.pinduoduo.notificationbox.am
            public void c(List<NotificationItem> list, int i2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074cL\u0005\u0007%s", "0", JSONFormatUtils.toJson(list));
                if (NotificationBoxFragment.this.isAdded()) {
                    NotificationBoxFragment.this.ak();
                    NotificationBoxFragment.this.ai(list, z, i2, z2);
                }
            }

            @Override // com.xunmeng.pinduoduo.notificationbox.am
            public void d() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ai(List<NotificationItem> list, boolean z, int i, boolean z2) {
        boolean z3;
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, b, false, 9987).f1422a) {
            return;
        }
        if (!this.aa) {
            this.aa = true;
            MsgBoxApmViewModel msgBoxApmViewModel = this.Z;
            if (msgBoxApmViewModel != null) {
                msgBoxApmViewModel.setProcessDataEndTimeMills();
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 0) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("7", this.mMsgGroup) && !com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                NotificationItem notificationItem = (NotificationItem) V.next();
                if (notificationItem.getTemplate() != null && notificationItem.getTemplate().firstUnread) {
                    notificationItem.getTemplate().unreadCount = i;
                    break;
                }
            }
        }
        if (!z2 && this.N.getItemCount() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.N.setData(list, z);
        this.N.stopLoadingMore(true);
        if (z3) {
            if (!TextUtils.equals("5", this.mMsgGroup) && !TextUtils.equals("1", this.mMsgGroup)) {
                this.J.scrollToPosition(0);
                return;
            }
            this.U = true;
            ViewTreeObserver viewTreeObserver = this.J.getViewTreeObserver();
            this.T = viewTreeObserver;
            viewTreeObserver.addOnGlobalLayoutListener(this.Y);
        }
    }

    private void aj(Message0 message0) {
        boolean z;
        int i;
        if (com.android.efix.d.c(new Object[]{message0}, this, b, false, 9988).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074dq\u0005\u0007%s", "0", message0.payload.toString());
        String optString = message0.payload.optString("msg_group", null);
        if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, this.mMsgGroup)) {
            this.R = 0;
            if (!isAdded()) {
                return;
            }
            if (ak().getItemCount() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 1;
            } else {
                i = 15;
            }
            ah(false, i, true);
            if (!d(this.mMsgGroup) && isResumed()) {
                final String optString2 = message0.payload.optString("notification_id", null);
                if (!TextUtils.isEmpty(optString2)) {
                    ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "NotificationBoxFragment#onReceiveNewPush", new Runnable() { // from class: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.6
                        @Override // java.lang.Runnable
                        public void run() {
                            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(NotificationBoxFragment.this.X).b().o(optString2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbsBoxMsgAdapter ak() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 9989);
        if (c.f1422a) {
            return (AbsBoxMsgAdapter) c.b;
        }
        if (this.N == null) {
            NotificationBoxAdapterV2 notificationBoxAdapterV2 = new NotificationBoxAdapterV2(this.c);
            this.N = notificationBoxAdapterV2;
            com.xunmeng.pinduoduo.notificationbox.h.a aVar = new com.xunmeng.pinduoduo.notificationbox.h.a(this.O, notificationBoxAdapterV2, this.mMsgGroup);
            this.V = aVar;
            this.W = new com.xunmeng.pinduoduo.notificationbox.utils.c(aVar, this.P, this.J, this.N, this.mMsgGroup);
            this.N.setOnLoadMoreListener(this);
            this.J.setAdapter(this.N);
            if (this.N != null) {
                getLifecycle().a(this.N);
            }
        }
        if (this.S == null) {
            ProductListView productListView = this.J;
            AbsBoxMsgAdapter absBoxMsgAdapter = this.N;
            RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(productListView, absBoxMsgAdapter, absBoxMsgAdapter);
            recyclerViewTrackableManager.setOnScreenCalculator(new com.xunmeng.pinduoduo.notificationbox.j.b());
            ImpressionTracker impressionTracker = new ImpressionTracker(recyclerViewTrackableManager);
            this.S = impressionTracker;
            impressionTracker.startTracking();
        }
        return this.N;
    }

    private void al() {
        Context context;
        if (com.android.efix.d.c(new Object[0], this, b, false, 10004).f1422a || !isAdded() || (context = getContext()) == null) {
            return;
        }
        Object P = com.xunmeng.pinduoduo.aop_defensor.l.P(context, "notification");
        if (P instanceof NotificationManager) {
            NotificationManager notificationManager = (NotificationManager) P;
            try {
                if (com.xunmeng.pinduoduo.basekit.util.n.f8803a) {
                    ((IPushUtils) Router.build("PushUtils").getModuleService(IPushUtils.class)).clearMiPushNotify(getContext());
                }
                notificationManager.cancelAll();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074dX", "0");
            } catch (Throwable th) {
                PLog.e("NotificationBoxFragment", th);
            }
        }
    }

    private boolean am(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 10006);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.isEmpty(str) || com.xunmeng.pinduoduo.aop_defensor.l.S("null", str);
    }

    private void an() {
        LinearLayout linearLayout;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 10011).f1422a && (linearLayout = this.L) != null && linearLayout.getChildCount() > 0) {
            for (int i = 0; i < this.L.getChildCount(); i++) {
                Object tag = this.L.getChildAt(i).getTag(R.id.pdd_res_0x7f090310);
                if (tag instanceof com.xunmeng.pinduoduo.app_badge.c) {
                    com.xunmeng.pinduoduo.app_badge.a.h((com.xunmeng.pinduoduo.app_badge.c) tag);
                }
            }
        }
    }

    public static boolean d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, b, true, 10005);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074e6\u0005\u0007%s", "0", str);
        return TextUtils.equals(str, "0") || TextUtils.equals(str, "7");
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, b, false, 10010).f1422a) {
            return;
        }
        if (TextUtils.equals(this.mMsgGroup, "7")) {
            com.xunmeng.pinduoduo.chat.sync.b.b y = com.xunmeng.pinduoduo.chat.sync.b.b.y();
            String b2 = y.b("NotificationBoxFragment_msg_group_" + this.mMsgGroup);
            if (!am(b2)) {
                JsonElement jsonElement = (JsonElement) m.a.a(b2).g(s.f18525a).g(t.f18526a).b();
                if (jsonElement instanceof com.google.gson.g) {
                    String e = com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonElement);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, "menus", e);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074ex\u0005\u0007%s", "0", e);
                }
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "msg_group", this.mMsgGroup);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.c.b
    public boolean a(GlobalEntity globalEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{globalEntity}, this, b, false, 10009);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (globalEntity == null || globalEntity.getType() != 5) {
            return true;
        }
        return !TextUtils.equals((String) m.a.a(globalEntity.getExtra()).g(q.f18523a).g(r.f18524a).c(com.pushsdk.a.d), this.mMsgGroup);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 10014);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, b, false, 10015).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{popupInfoModel}, this, b, false, 10016);
        if (c.f1422a) {
            return (PopupLoadResult) c.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 10013);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, b, false, 9976);
        if (c.f1422a) {
            return (View) c.b;
        }
        MsgBoxApmViewModel msgBoxApmViewModel = this.Z;
        if (msgBoxApmViewModel != null) {
            msgBoxApmViewModel.setFragmentInitViewStartTimeMills();
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060087);
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0748, viewGroup, false);
        this.I = (CommonTitleBar) inflate.findViewById(R.id.pdd_res_0x7f09057a);
        this.J = (ProductListView) inflate.findViewById(R.id.pdd_res_0x7f091328);
        this.K = inflate.findViewById(R.id.pdd_res_0x7f0905ce);
        this.L = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090ddf);
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f090c47);
        View findViewById2 = inflate.findViewById(R.id.pdd_res_0x7f090c2a);
        View findViewById3 = inflate.findViewById(R.id.pdd_res_0x7f090f77);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f0908c6);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091bbe);
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, 8);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.mMsgGroup)) {
            this.J.setPadding(0, 0, 0, ScreenUtil.dip2px(48.0f));
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", this.mMsgGroup)) {
            this.I.setRightIconText(ImString.getString((int) R.string.app_notification_setting));
            NewEventTrackerUtils.with(getContext()).pageElSn(4864898).impr().track();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("5", this.mMsgGroup)) {
            this.J.setPadding(0, 0, 0, ScreenUtil.dip2px(48.0f));
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("6", this.mMsgGroup)) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_notification_box_sub_title_picc", true)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, 0);
                imageView.setImageResource(R.drawable.pdd_res_0x7f070333);
                textView.setVisibility(8);
            }
            this.J.setPadding(0, 0, 0, 0);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("7", this.mMsgGroup)) {
            this.J.setPadding(0, ScreenUtil.dip2px(9.0f), 0, ScreenUtil.dip2px(12.0f));
        }
        String ab = ab(this.mMsgGroup);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_notification_box_menu_switch_5410", true)) {
            ac();
        }
        this.I.setTitle(ab);
        this.I.setOnTitleBarListener(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, true);
        linearLayoutManager.setStackFromEnd(true);
        this.J.setLayoutManager(linearLayoutManager);
        this.J.setPullRefreshEnabled(false);
        this.J.setDescendantFocusability(393216);
        ag();
        MsgBoxApmViewModel msgBoxApmViewModel2 = this.Z;
        if (msgBoxApmViewModel2 != null) {
            msgBoxApmViewModel2.setFragmentInitViewEndTimeMills();
        }
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 9983).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        registerEvent(BotMessageConstants.ON_PUSH_NOTIFICATION_RECEIVE);
        registerEvent("CLOSE_MSG_TIPS_SUBMIT");
        registerEvent("notibox_valid_touch_status_changed");
        registerEvent("notibox_activity_notify_set_changed");
        registerEvent("msg_flow_notify_dataset_changed");
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_msg_box_cancel_all_notification_4860", false)) {
            al();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
    public void onBack(View view) {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 9995).f1422a && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 9993).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            ImpressionTracker impressionTracker = this.S;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
                return;
            }
            return;
        }
        ImpressionTracker impressionTracker2 = this.S;
        if (impressionTracker2 != null) {
            impressionTracker2.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 9974).f1422a) {
            return;
        }
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.Z = (MsgBoxApmViewModel) ViewModelProviders.of(activity).get(MsgBoxApmViewModel.class);
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            try {
                this.mMsgGroup = Integer.toString(new JSONObject(forwardProps.getProps()).optInt("msg_group"));
            } catch (Exception e) {
                PLog.e("NotificationBoxFragment", com.pushsdk.a.d, e);
            }
        }
        this.P = new com.xunmeng.pinduoduo.notificationbox.g.ae(this.mMsgGroup);
        this.c.f18395a = this.mMsgGroup;
        this.c.d = this;
        this.c.c = this.P;
        this.c.b = this;
        this.X = com.aimi.android.common.auth.b.g();
        ((IMsgBoxChatService) Router.build("IMsgBoxChatService").getModuleService(IMsgBoxChatService.class)).onMessageBoxPageCreate();
        ((com.xunmeng.pinduoduo.chat.base.lego.aq) com.xunmeng.pinduoduo.chat.api.foundation.o.a(com.xunmeng.pinduoduo.chat.base.lego.aq.class)).a();
        av.b().c();
        com.xunmeng.pinduoduo.chat.base.legoBuiltIn.a.b().c();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 10000).f1422a) {
            return;
        }
        super.onDestroy();
        an();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 10001).f1422a) {
            return;
        }
        super.onDestroyView();
        ((IMsgBoxChatService) Router.build("IMsgBoxChatService").getModuleService(IMsgBoxChatService.class)).onMessageBoxPageDestroy();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 9991).f1422a && isAdded()) {
            this.R = ak().getItemCount();
            ah(true, 15, false);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, this, b, false, 10007);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.notificationbox.utils.c cVar = this.W;
        if (cVar != null) {
            return cVar.e(view);
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 9998).f1422a) {
            return;
        }
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dB", "0");
            sendPageChanged(false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants.ON_PUSH_NOTIFICATION_RECEIVE) != false) goto L10;
     */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r9) {
        /*
            r8 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r9
            com.android.efix.a r3 = com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.b
            r4 = 9973(0x26f5, float:1.3975E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r8, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            super.onReceive(r9)
            java.lang.String r1 = r9.name
            r3 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r1)
            r5 = 4
            r6 = 3
            r7 = 2
            switch(r4) {
                case -1331002060: goto L4c;
                case -1270324550: goto L42;
                case 1623159658: goto L38;
                case 1676411188: goto L2e;
                case 1886671847: goto L24;
                default: goto L23;
            }
        L23:
            goto L55
        L24:
            java.lang.String r2 = "notibox_activity_notify_set_changed"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L55
            r2 = 2
            goto L56
        L2e:
            java.lang.String r2 = "notibox_valid_touch_status_changed"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L55
            r2 = 3
            goto L56
        L38:
            java.lang.String r2 = "msg_flow_notify_dataset_changed"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L55
            r2 = 4
            goto L56
        L42:
            java.lang.String r2 = "CLOSE_MSG_TIPS_SUBMIT"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L55
            r2 = 1
            goto L56
        L4c:
            java.lang.String r4 = "on_push_notification_receive"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r4)
            if (r1 == 0) goto L55
            goto L56
        L55:
            r2 = -1
        L56:
            if (r2 == 0) goto La4
            if (r2 == r0) goto L9c
            if (r2 == r7) goto L81
            if (r2 == r6) goto L76
            if (r2 == r5) goto L61
            goto La7
        L61:
            com.xunmeng.pinduoduo.threadpool.ThreadPool r9 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
            com.xunmeng.pinduoduo.threadpool.ThreadBiz r0 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Chat
            com.xunmeng.pinduoduo.threadpool.PddHandler r9 = r9.getMainHandler(r0)
            com.xunmeng.pinduoduo.notificationbox.b r0 = new com.xunmeng.pinduoduo.notificationbox.b
            r0.<init>(r8)
            java.lang.String r1 = "NotificationBoxFragment#onReceive"
            r9.post(r1, r0)
            goto La7
        L76:
            org.json.JSONObject r9 = r9.payload
            java.lang.String r0 = "valid_touch_existed"
            boolean r9 = r9.optBoolean(r0)
            r8.M = r9
            goto La7
        L81:
            com.xunmeng.pinduoduo.notificationbox.h.a r0 = r8.V
            if (r0 == 0) goto La7
            org.json.JSONObject r0 = r9.payload
            java.lang.String r1 = "tag_id"
            long r0 = r0.optLong(r1)
            org.json.JSONObject r9 = r9.payload
            java.lang.String r2 = "is_remind_closed"
            boolean r9 = r9.optBoolean(r2)
            com.xunmeng.pinduoduo.notificationbox.h.a r2 = r8.V
            r3 = 0
            r2.c(r0, r3, r9)
            goto La7
        L9c:
            com.xunmeng.pinduoduo.notificationbox.h.a r0 = r8.V
            if (r0 == 0) goto La7
            r0.b(r9)
            goto La7
        La4:
            r8.aj(r9)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 9992).f1422a) {
            return;
        }
        super.onResume();
        MsgBoxApmViewModel msgBoxApmViewModel = this.Z;
        if (msgBoxApmViewModel != null) {
            msgBoxApmViewModel.setFragmentResumedTimeMills();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
    public void onShare(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 9996).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.R("1", this.mMsgGroup)) {
            RouterService.getInstance().go(getContext(), "notification_box_notify_setting.html", null);
            NewEventTrackerUtils.with(getContext()).pageElSn(4864898).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 9997).f1422a) {
            return;
        }
        super.onStart();
        sendPageChanged(true);
        Message0 message0 = new Message0("enter_box_page");
        try {
            message0.payload.put("group_id", this.mMsgGroup);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        MessageCenter.getInstance().send(message0);
        if (!d(this.mMsgGroup)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "NotificationBoxFragment#markConversationRead", new Runnable() { // from class: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.chat.messagebox.service.g.a(NotificationBoxFragment.this.X).c().u(NotificationBoxFragment.this.mMsgGroup);
                }
            });
            return;
        }
        AbsBoxMsgAdapter absBoxMsgAdapter = this.N;
        if (absBoxMsgAdapter != null && absBoxMsgAdapter.getItemCount() > 0) {
            this.N.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 9999).f1422a) {
            return;
        }
        super.onStop();
        if (TextUtils.equals(this.mMsgGroup, "7")) {
            m.a.a(this.N).g(m.f18519a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.notificationbox.o

                /* renamed from: a  reason: collision with root package name */
                private final NotificationBoxFragment f18521a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f18521a.h((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18521a = this;
                }
            }).f(p.f18522a);
        }
        if (d(this.mMsgGroup)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "NotificationBoxFragment#markConversationRead2", new Runnable() { // from class: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.8
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.chat.messagebox.service.g.a(NotificationBoxFragment.this.X).c().u(NotificationBoxFragment.this.mMsgGroup);
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void sendPageChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 10002).f1422a) {
            return;
        }
        Message0 message0 = new Message0(BotMessageConstants.APP_PAGE_CHANGED);
        message0.put("enter", Boolean.valueOf(z));
        message0.put("type", getTypeName());
        message0.put("msg_group", Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(this.mMsgGroup)));
        if (!z) {
            PLog.logI("NotificationBoxFragment", "msgGroup and mValidTouchExisted is: " + this.mMsgGroup + " * " + this.M, "0");
            message0.put("notification_groupId", this.mMsgGroup);
            message0.put("notification_touched", Boolean.valueOf(this.M));
        }
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 10012).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ad(com.google.gson.g r18) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment.ad(com.google.gson.g):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject f(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(TextView textView, BadgeResult badgeResult) {
        if (badgeResult != null && badgeResult.count > 0) {
            textView.setVisibility(0);
            StringBuilder sb = new StringBuilder();
            sb.append(badgeResult.count);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, sb);
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject t(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "msg_group", this.mMsgGroup);
        HttpCall.get().url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/fission/functions/app-chat/messagebox-menu").tag(requestTag()).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new AnonymousClass2()).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u() {
        AbsBoxMsgAdapter absBoxMsgAdapter = this.N;
        if (absBoxMsgAdapter != null && absBoxMsgAdapter.getItemCount() > 0) {
            this.N.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ AbsBoxMsgAdapter h(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            NotificationItem notificationItem = (NotificationItem) V.next();
            if (notificationItem.template != null) {
                notificationItem.template.hasRead = true;
                notificationItem.template.firstUnread = false;
            }
        }
        return this.N;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(JsonElement jsonElement, String str, View view, String str2, View view2) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (jsonElement instanceof com.google.gson.g) {
            com.xunmeng.pinduoduo.notificationbox.widget.c cVar = new com.xunmeng.pinduoduo.notificationbox.widget.c(view2);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.notificationbox.widget.OptionsPopupWindow");
            cVar.a(this.mMsgGroup, (com.google.gson.g) jsonElement);
            cVar.b(view2);
        } else {
            RouterService.getInstance().go(getContext(), str, null);
        }
        Object tag = view.getTag(R.id.pdd_res_0x7f091126);
        if ((tag instanceof String) && TextUtils.equals((String) tag, "post_express")) {
            View findViewById = view.findViewById(R.id.pdd_res_0x7f091238);
            if (findViewById != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
            }
            NewEventTrackerUtils.with(view2.getContext()).pageElSn(4960055).click().track();
            return;
        }
        NewEventTrackerUtils.with(view2.getContext()).pageElSn(4390501).append("msg_group", this.mMsgGroup).append("menu_type", str2).click().track();
    }
}
