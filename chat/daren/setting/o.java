package com.xunmeng.pinduoduo.chat.daren.setting;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.daren.setting.model.bean.DarenProfileResponse;
import com.xunmeng.pinduoduo.chat.daren.setting.o;
import com.xunmeng.pinduoduo.chat.daren.userinfo.model.UserStatus;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.daren.UserInfo;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public DarenUserFragment f10763a;
    private String r;
    private String s;
    private com.xunmeng.pinduoduo.chat.daren.userinfo.e t;
    private com.xunmeng.pinduoduo.chat.daren.setting.model.a u;
    public PddHandler b = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
    private FavoriteService v = (FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.daren.setting.o$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<List<UserInfo>> {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: b */
        public void e(final List<UserInfo> list) {
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                o.this.b.post("DarenUserPresenter#initUserInfo1", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.y

                    /* renamed from: a  reason: collision with root package name */
                    private final o.AnonymousClass1 f10778a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f10778a.c(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10778a = this;
                        this.b = list;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(List list) {
            o.this.f10763a.a((UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            o.this.f10763a.c(((UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getUid());
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.daren.setting.o$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<UserStatus> {
        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: b */
        public void e(final UserStatus userStatus) {
            if (userStatus == null) {
                return;
            }
            o.this.b.post("DarenUserPresenter#getUserStatusInfo", new Runnable(this, userStatus) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.z

                /* renamed from: a  reason: collision with root package name */
                private final o.AnonymousClass2 f10779a;
                private final UserStatus b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10779a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10779a = this;
                    this.b = userStatus;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            o.this.f10763a.d(false);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
            o.this.b.post("getUserStatusInfo onError", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.aa

                /* renamed from: a  reason: collision with root package name */
                private final o.AnonymousClass2 f10743a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10743a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10743a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(UserStatus userStatus) {
            o.this.f10763a.d(userStatus.isBlacklist_status());
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.daren.setting.o$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<DarenProfileResponse> {
        AnonymousClass3() {
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: b */
        public void e(final DarenProfileResponse darenProfileResponse) {
            o.this.b.post("DarenUserPresenter#refreshFollowLayout", new Runnable(this, darenProfileResponse) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.ab

                /* renamed from: a  reason: collision with root package name */
                private final o.AnonymousClass3 f10744a;
                private final DarenProfileResponse b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10744a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10744a = this;
                    this.b = darenProfileResponse;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            o.this.f10763a.e(com.pushsdk.a.d);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
            o.this.b.post("refreshFollowLayout onError", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.ac

                /* renamed from: a  reason: collision with root package name */
                private final o.AnonymousClass3 f10745a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10745a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10745a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(DarenProfileResponse darenProfileResponse) {
            o.this.f10763a.e(darenProfileResponse.result.desc);
        }
    }

    private void w() {
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "DarenUserPresenter#initUserInfo2", new Runnable(this, anonymousClass1) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.p

            /* renamed from: a  reason: collision with root package name */
            private final o f10769a;
            private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10769a.q(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10769a = this;
                this.b = anonymousClass1;
            }
        });
    }

    private void z() {
        this.u.b(this.r, new AnonymousClass3());
        this.v.getFollowStatus(com.pushsdk.a.d, 1, this.r, new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.s

            /* renamed from: a  reason: collision with root package name */
            private final o f10772a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f10772a.k(i, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10772a = this;
            }
        }, h("2012075"));
    }

    public void e() {
        this.v.unifyPut(com.pushsdk.a.d, 1, this.r, new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.t

            /* renamed from: a  reason: collision with root package name */
            private final o f10773a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f10773a.i(i, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10773a = this;
            }
        }, h("2012075"));
    }

    public void f(final boolean z, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> aVar) {
        this.f10763a.g();
        this.t.d(this.r, z, new com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.daren.setting.o.4
            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            public void d(String str, Object obj) {
                o.this.f10763a.hideLoading();
                o.this.f10763a.h();
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(!z));
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            /* renamed from: f */
            public void e(Boolean bool) {
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(z));
                }
                o.this.f10763a.hideLoading();
            }
        });
    }

    public void g(final boolean z, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> aVar) {
        this.f10763a.g();
        this.t.e(this.r, z, new com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.daren.setting.o.5
            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            public void d(String str, Object obj) {
                o.this.f10763a.hideLoading();
                o.this.f10763a.h();
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(!z));
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            /* renamed from: f */
            public void e(Boolean bool) {
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(z));
                }
                o.this.f10763a.hideLoading();
            }
        });
    }

    public Map<String, String> h(String str) {
        HashMap hashMap = new HashMap(2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", "43569");
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(final int i, final Object obj) {
        this.b.post("mFavoriteService unifyPut", new Runnable(this, i, obj) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.u

            /* renamed from: a  reason: collision with root package name */
            private final o f10774a;
            private final int b;
            private final Object c;

            @Override // java.lang.Runnable
            public void run() {
                this.f10774a.j(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10774a = this;
                this.b = i;
                this.c = obj;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(int i, Object obj) {
        if (i == 0) {
            if (obj instanceof JSONObject) {
                try {
                    JSONObject jSONObject = ((JSONObject) obj).getJSONObject("result");
                    if (jSONObject != null && !TextUtils.isEmpty(jSONObject.getString(ErrorPayload.STYLE_TOAST))) {
                        ToastUtil.showCustomToast(jSONObject.getString(ErrorPayload.STYLE_TOAST));
                    }
                } catch (JSONException e) {
                    PLog.logE("DarenUserPresenter", Log.getStackTraceString(e), "0");
                }
            }
            this.f10763a.f(true);
            return;
        }
        ToastUtil.showCustomToast("关注失败，请稍后重试");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(final int i, final JSONObject jSONObject) {
        this.b.post("DarenUserPresenter#getFollowStatus", new Runnable(this, i, jSONObject) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.v

            /* renamed from: a  reason: collision with root package name */
            private final o f10775a;
            private final int b;
            private final JSONObject c;

            @Override // java.lang.Runnable
            public void run() {
                this.f10775a.l(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10775a = this;
                this.b = i;
                this.c = jSONObject;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(int i, JSONObject jSONObject) {
        if (i == 0) {
            this.f10763a.f(jSONObject.optBoolean("status"));
            return;
        }
        this.f10763a.f(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(Object obj) {
        boolean z;
        DarenUserFragment darenUserFragment = this.f10763a;
        if (obj != null && TextUtils.equals(String.valueOf(obj), "true")) {
            z = true;
        } else {
            z = false;
        }
        darenUserFragment.d(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(Conversation conversation) {
        if (conversation != null && conversation.getRemindType() == 1) {
            this.f10763a.b(true);
        } else {
            this.f10763a.b(false);
        }
    }

    public o(DarenUserFragment darenUserFragment, String str, String str2) {
        this.f10763a = darenUserFragment;
        this.r = str;
        this.s = str2;
        this.t = new com.xunmeng.pinduoduo.chat.daren.userinfo.f(str2);
        this.u = new com.xunmeng.pinduoduo.chat.daren.setting.model.a(str2);
    }

    private void x() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "DarenUserPresenter#initDisturbSwitch1", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.q

            /* renamed from: a  reason: collision with root package name */
            private final o f10770a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10770a.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10770a = this;
            }
        });
    }

    private void y() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "DarenUserPresenter#initBlackSwitch1", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.r

            /* renamed from: a  reason: collision with root package name */
            private final o f10771a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10771a.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10771a = this;
            }
        });
    }

    public void c() {
        w();
        x();
        y();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m() {
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.s).l(this.r);
        if (l != null && l.getExt().containsKey("is_user_blacked")) {
            final Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(l.getExt(), "is_user_blacked");
            this.b.post("DarenUserPresenter#initBlackSwitch2", new Runnable(this, h) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.w

                /* renamed from: a  reason: collision with root package name */
                private final o f10776a;
                private final Object b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10776a.n(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10776a = this;
                    this.b = h;
                }
            });
            return;
        }
        this.t.f(this.r, new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        final Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.s).l(this.r);
        this.b.post("DarenUserPresenter#initDisturbSwitch2", new Runnable(this, l) { // from class: com.xunmeng.pinduoduo.chat.daren.setting.x

            /* renamed from: a  reason: collision with root package name */
            private final o f10777a;
            private final Conversation b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10777a.p(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10777a = this;
                this.b = l;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar) {
        if (com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.s).l(this.r) == null) {
            this.t.b(Arrays.asList(this.r), aVar);
        } else {
            this.t.c(Arrays.asList(this.r), aVar);
        }
    }

    public void d() {
        z();
    }
}
