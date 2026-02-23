package com.xunmeng.pinduoduo.chat.daren.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.daren.a.a;
import com.xunmeng.pinduoduo.chat.daren.setting.model.bean.DarenProfileResponse;
import com.xunmeng.pinduoduo.chat.daren.userinfo.e;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.f;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public MsgPageProps f10718a;
    public f b;
    private e d;
    private com.xunmeng.pinduoduo.chat.daren.setting.model.a e;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.daren.a.a$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<DarenProfileResponse> {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: b */
        public void e(final DarenProfileResponse darenProfileResponse) {
            if (darenProfileResponse != null && darenProfileResponse.result != null) {
                a.this.b.dispatchSingleEvent(Event.obtain("msg_only_head_update_title", darenProfileResponse.result.nickname));
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MsgFlowPresenter#getRealUserInfo", new Runnable(this, darenProfileResponse) { // from class: com.xunmeng.pinduoduo.chat.daren.a.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a.AnonymousClass1 f10721a;
                    private final DarenProfileResponse b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f10721a.c(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10721a = this;
                        this.b = darenProfileResponse;
                    }
                });
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072XL", "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(DarenProfileResponse darenProfileResponse) {
            Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(a.this.f10718a.identifier).l(a.this.f10718a.uid);
            if (l != null) {
                com.xunmeng.pinduoduo.chat.daren.userinfo.model.a.d(l, darenProfileResponse.result);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(a.this.f10718a.identifier).t(Collections.singletonList(l));
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.daren.a.a$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<JSONObject> {
        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: b */
        public void e(JSONObject jSONObject) {
            if (jSONObject == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072XL", "0");
                return;
            }
            final boolean optBoolean = jSONObject.optBoolean("result");
            a.this.b.dispatchSingleEvent(Event.obtain("msg_only_head_silence_state", Boolean.valueOf(optBoolean)));
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MsgFlowPresenter#getSilenceState", new Runnable(this, optBoolean) { // from class: com.xunmeng.pinduoduo.chat.daren.a.c

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass2 f10722a;
                private final boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10722a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10722a = this;
                    this.b = optBoolean;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(boolean z) {
            Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(a.this.f10718a.identifier).l(a.this.f10718a.uid);
            if (l != null) {
                l.setRemindType(z ? 1 : 0);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(a.this.f10718a.identifier).t(Collections.singletonList(l));
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
        }
    }

    private void f() {
        this.e.b(this.f10718a.uid, new AnonymousClass1());
    }

    private void g() {
        this.e.c(this.f10718a.uid, com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(this.f10718a.identifier).e(), new AnonymousClass2());
    }

    private void h() {
        this.d.a(Arrays.asList(this.f10718a.uid));
    }

    public a(MsgPageProps msgPageProps, f fVar) {
        this.f10718a = msgPageProps;
        this.d = new com.xunmeng.pinduoduo.chat.daren.userinfo.f(msgPageProps.identifier);
        this.e = new com.xunmeng.pinduoduo.chat.daren.setting.model.a(msgPageProps.identifier);
        this.b = fVar;
    }

    public void c() {
        f();
        g();
        h();
    }
}
