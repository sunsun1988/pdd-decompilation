package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.a;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MallUserInfo;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatMallInfo;
import com.xunmeng.pinduoduo.chat.service.chatInfo.c;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m implements a.InterfaceC0513a<Conversation>, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d {
    public static com.android.efix.a i;
    private String v;
    private com.xunmeng.pinduoduo.chat.foundation.a.t y;
    private ConcurrentLinkedQueue<String> z = new ConcurrentLinkedQueue<>();
    private String w = com.aimi.android.common.auth.b.g();
    private com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> x = com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.e.c();

    private void A(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, i, false, 21450).f1422a) {
            return;
        }
        final List<String> B = B(collection);
        B.removeAll(this.z);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(B) == 0) {
            return;
        }
        this.z.addAll(B);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PDD.MallConversationModel", "fetching ids: " + this.z);
        final long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        com.xunmeng.pinduoduo.chat.service.chatInfo.c.b().e(B, new c.InterfaceC0553c(this, B, realLocalTimeV2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.v
            private final m b;
            private final List c;
            private final long d;

            @Override // com.xunmeng.pinduoduo.chat.service.chatInfo.c.InterfaceC0553c
            public void a(List list) {
                this.b.n(this.c, this.d, list);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = B;
                this.d = realLocalTimeV2;
            }
        });
    }

    private List<String> B(Collection<Conversation> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, this, i, false, 21460);
        if (c.f1422a) {
            return (List) c.b;
        }
        return m.b.i(collection).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.w

            /* renamed from: a  reason: collision with root package name */
            private final m f10094a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f10094a.m((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10094a = this;
            }
        }).o(x.f10095a).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.y

            /* renamed from: a  reason: collision with root package name */
            private final m f10096a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f10096a.k((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10096a = this;
            }
        }).k();
    }

    private void C(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, i, false, 21462).f1422a) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        m.b.i(collection).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, arrayList) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.z

            /* renamed from: a  reason: collision with root package name */
            private final m f10097a;
            private final List b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10097a.j(this.b, (Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10097a = this;
                this.b = arrayList;
            }
        });
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
            this.x.b(arrayList);
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.v).t(arrayList);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.a.InterfaceC0513a
    public void a(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, i, false, 21463).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.base.b.b.a(this, i2);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void c() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21405).f1422a) {
            return;
        }
        List<Conversation> k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.v).k();
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.g(this.v, com.xunmeng.pinduoduo.aop_defensor.l.u(k));
        List k2 = m.b.i(k).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.n

            /* renamed from: a  reason: collision with root package name */
            private final m f10086a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f10086a.u((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10086a = this;
            }
        }).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.o

            /* renamed from: a  reason: collision with root package name */
            private final m f10087a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f10087a.t((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10087a = this;
            }
        }).k();
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("PDD.MallConversationModel", "loadAllConversationList Mall size %s mall cidList %s", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(k2)), m.b.i(k2).n(t.f10092a).k());
        this.x.b(k2);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void d(final Collection<Conversation> collection) {
        if (!com.android.efix.d.c(new Object[]{collection}, this, i, false, 21420).f1422a && collection != null && collection.size() != 0) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "PDD.MallConversationModel#fillUserInfo", new Runnable(this, collection) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.u

                /* renamed from: a  reason: collision with root package name */
                private final m f10093a;
                private final Collection b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10093a.s(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10093a = this;
                    this.b = collection;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void e(com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, i, false, 21410).f1422a) {
            return;
        }
        this.x.h(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void f(com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, i, false, 21418).f1422a) {
            return;
        }
        this.x.i(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public Collection<Conversation> g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, i, false, 21404);
        if (c.f1422a) {
            return (Collection) c.b;
        }
        return this.x.f();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21421).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.v).i(this);
        this.x.i(this.y);
        this.x.g();
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onAdd(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, i, false, 21427).f1422a) {
            return;
        }
        this.x.b(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onChange(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, i, false, 21449).f1422a) {
            return;
        }
        this.x.b(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onDelete(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, i, false, 21438).f1422a) {
            return;
        }
        this.x.c(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(List list, Conversation conversation) {
        String str;
        MallUserInfo l;
        if (conversation instanceof MConversation) {
            MConversation mConversation = (MConversation) conversation;
            String str2 = null;
            if (mConversation.getFrom() != null && !TextUtils.isEmpty(mConversation.getFrom().getCs_uid()) && !com.xunmeng.pinduoduo.chat.foundation.utils.z.d() && (l = com.xunmeng.pinduoduo.chat.mallsdk.i.a(conversation.getIdentifier()).b().l(mConversation.getMallId(this.w), mConversation.getFrom().getCs_uid())) != null) {
                str2 = l.getAvatar();
                str = l.getNickname();
            } else {
                str = null;
            }
            String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "mall_service_nick");
            if (!TextUtils.equals((String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "mall_service_avatar"), str2) || !TextUtils.equals(str3, str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(conversation.getExt(), "mall_service_avatar", str2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(conversation.getExt(), "mall_service_nick", str);
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("PDD.MallConversationModel", "mallId:%s, serviceAvatar:%s, serviceNick:%s", mConversation.getMallId(this.w), str2, str);
                list.add(conversation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String k(Conversation conversation) {
        return ((MConversation) conversation).getMallId(this.w);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean m(Conversation conversation) {
        if ((conversation instanceof MConversation) && !TextUtils.isEmpty(((MConversation) conversation).getMallId(this.w))) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(List list, List list2, long j) {
        final ArrayList arrayList = new ArrayList();
        final HashMap hashMap = new HashMap();
        m.b.i(this.x.f()).n(p.f10088a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, hashMap) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.q

            /* renamed from: a  reason: collision with root package name */
            private final m f10089a;
            private final Map b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10089a.q(this.b, (MConversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10089a = this;
                this.b = hashMap;
            }
        });
        m.b.i(list).n(r.f10090a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, hashMap, arrayList) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.s

            /* renamed from: a  reason: collision with root package name */
            private final m f10091a;
            private final Map b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10091a.p(this.b, this.c, (ChatMallInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10091a = this;
                this.b = hashMap;
                this.c = arrayList;
            }
        });
        this.x.b(arrayList);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.v).t(arrayList);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("PDD.MallConversationModel", "fetching mallIdSize %d, updateListSize: %d, costTime: %d, mallIds: %s", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list2)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)), Long.valueOf(TimeStamp.getRealLocalTimeV2() - j), list2);
        this.z.removeAll(list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(Map map, MConversation mConversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, mConversation.getMallId(this.w), mConversation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean u(Conversation conversation) {
        if ((conversation instanceof MConversation) && !TextUtils.isEmpty(((MConversation) conversation).getMallId(this.w))) {
            return true;
        }
        return false;
    }

    public m(String str) {
        this.v = str;
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str).h(this);
        com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.m.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10085a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10085a, false, 21412).f1422a) {
                    return;
                }
                m.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10085a, false, 21416).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10085a, false, 21414).f1422a) {
                    return;
                }
                m.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10085a, false, 21419).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.y = tVar;
        this.x.h(tVar);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PDD.MallConversationModel", "init MallConversationViewModel " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean l(Conversation conversation) {
        if (!TextUtils.isEmpty(conversation.getNickName()) && !TextUtils.isEmpty(conversation.getLogo()) && com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "app_timeline_display_name_pinyin") != null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(final List list, final long j, final List list2) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 0) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "PDD.MallConversationModel#fetchInfoCallback", new Runnable(this, list2, list, j) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.aa

            /* renamed from: a  reason: collision with root package name */
            private final m f10055a;
            private final List b;
            private final List c;
            private final long d;

            @Override // java.lang.Runnable
            public void run() {
                this.f10055a.o(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10055a = this;
                this.b = list2;
                this.c = list;
                this.d = j;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(Map map, List list, ChatMallInfo chatMallInfo) {
        MConversation mConversation = (MConversation) com.xunmeng.pinduoduo.aop_defensor.l.h(map, chatMallInfo.getMallId());
        if (mConversation != null && TextUtils.equals(mConversation.getMallId(this.w), chatMallInfo.getMallId())) {
            if (!TextUtils.equals(mConversation.getLogo(), chatMallInfo.getLogo()) || !TextUtils.equals(mConversation.getNickName(), chatMallInfo.getMallName()) || !TextUtils.equals((String) com.xunmeng.pinduoduo.aop_defensor.l.h(mConversation.getExt(), "app_timeline_display_name_pinyin"), chatMallInfo.getPinyins())) {
                mConversation.setLogo(chatMallInfo.getLogo());
                mConversation.setNickName(chatMallInfo.getMallName());
                com.xunmeng.pinduoduo.aop_defensor.l.I(mConversation.getExt(), "app_timeline_display_name_pinyin", chatMallInfo.getPinyins());
                list.add(mConversation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(Collection collection) {
        A(collection);
        C(collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean t(Conversation conversation) {
        return conversation.getUid().contains(this.w);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MConversation r(Conversation conversation) {
        return (MConversation) conversation;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public String b() {
        return this.v;
    }
}
