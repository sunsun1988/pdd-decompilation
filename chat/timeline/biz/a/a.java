package com.xunmeng.pinduoduo.chat.timeline.biz.a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.timeline.biz.a.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public MsgPageProps f12917a;
    public Set<String> b = new HashSet();
    private c.a i;
    private Context j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.timeline.biz.a.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements c.a<Message> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean f(Message message) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(a.this.f12917a.uid, message.getCid(a.this.f12917a.selfUserId));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean c(Message message) {
            return !TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.util.l.j(message.getLstMessage().getInfo(), "red_envelope_sn"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean e(Message message) {
            if (message.getId() != null) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(List list) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Message message = (Message) V.next();
                String j = com.xunmeng.pinduoduo.basekit.util.l.j(message.getLstMessage().getInfo(), "red_envelope_sn");
                if (!a.this.b.contains(j)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000732X\u0005\u0007%s\u0005\u0007%s", "0", message.getMsgId(), j);
                    a.this.b.add(j);
                    Message0 message0 = new Message0("moments_send_red_envelope_success");
                    message0.put("red_envelope_sn", j);
                    MessageCenter.getInstance().send(message0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean d(Message message) {
            if ((message.getFrom() != null && TextUtils.equals(message.getFrom(), a.this.f12917a.selfUserId)) || (message.getTo() != null && TextUtils.equals(message.getTo(), a.this.f12917a.selfUserId))) {
                return true;
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Message> list) {
            final List k = m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.a.h

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f12924a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f12924a.f((Message) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12924a = this;
                }
            }).o(i.f12925a).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.a.j

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f12926a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f12926a.d((Message) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12926a = this;
                }
            }).o(k.f12927a).k();
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "RedEnvelopePresenter#addRedEnvelope", new Runnable(this, k) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.a.l

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f12928a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12928a.b(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12928a = this;
                    this.b = k;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Message> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.c(this, list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Message> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(int i, Intent intent) {
        if (i == 1) {
            com.xunmeng.pinduoduo.amui.toast.a.e(ImString.get(R.string.app_timeline_chat_send_red_envelope_success)).r(0).s(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#CC000000")).t(ScreenUtil.dip2px(5.0f)).u(R.drawable.pdd_res_0x7f070443).x(NewBaseApplication.getContext());
        }
    }

    private void k() {
        this.i = new AnonymousClass1();
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.b(this.f12917a.identifier).h(this.i);
    }

    private void l(final com.xunmeng.pinduoduo.api_router.interfaces.d dVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scid", this.f12917a.uid);
            jSONObject.put("is_group_chat", false);
        } catch (JSONException e) {
            PLog.i("RedEnvelopePresenter", "click send red_coupon error, ", e);
        }
        dVar.s(jSONObject);
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "RedEnvelopePresenter#jumpToRedEnvelopePageForSingleChat", new Runnable(dVar) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.a.f

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.api_router.interfaces.d f12922a;

            @Override // java.lang.Runnable
            public void run() {
                RouterService.getInstance().go(this.f12922a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12922a = dVar;
            }
        });
    }

    private void m(final com.xunmeng.pinduoduo.api_router.interfaces.d dVar, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("group_id", this.f12917a.uid);
            jSONObject.put("is_group_chat", true);
            jSONObject.put("group_chat_type", 0);
            jSONObject.put("member_count", i);
        } catch (JSONException e) {
            PLog.i("RedEnvelopePresenter", "jumpToRedEnvelopePageForGroupChat error, ", e);
        }
        dVar.s(jSONObject);
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "jumpToRedEnvelopePageForGroupChat", new Runnable(dVar) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.a.g

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.api_router.interfaces.d f12923a;

            @Override // java.lang.Runnable
            public void run() {
                RouterService.getInstance().go(this.f12923a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12923a = dVar;
            }
        });
    }

    public void c() {
        final com.xunmeng.pinduoduo.api_router.interfaces.d y = new com.xunmeng.pinduoduo.api_router.interfaces.d(this.j, "moments_send_red_packet.html").x(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, this.f12917a.fragment).y(b.b);
        if (p.g((Boolean) m.b.a(this.f12917a.getBizPlugin()).g(c.f12919a).g(d.f12920a).b())) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "jumpToSendRedEnvelopePage", new Runnable(this, y) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.a.e

                /* renamed from: a  reason: collision with root package name */
                private final a f12921a;
                private final com.xunmeng.pinduoduo.api_router.interfaces.d b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12921a.g(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12921a = this;
                    this.b = y;
                }
            });
        } else {
            l(y);
        }
    }

    public void d() {
        if (this.i != null) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.b(this.f12917a.identifier).i(this.i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(com.xunmeng.pinduoduo.api_router.interfaces.d dVar) {
        Group o = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.f12917a.identifier).o(this.f12917a.uid);
        if (o != null) {
            m(dVar, com.xunmeng.pinduoduo.aop_defensor.l.u(o.getGroupMembers()));
        } else {
            l(dVar);
        }
    }

    public a(Context context, MsgPageProps msgPageProps) {
        this.f12917a = msgPageProps;
        this.j = context;
        k();
    }
}
