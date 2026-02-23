package com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin;

import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.liveSource.bean.CooperationSourceCardBean;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bj;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.sendmsgmodel.SendMessageBean;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.GoodsBean;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.LiaoliaoGoodsMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.ImageMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<JsonObject> {
        final /* synthetic */ String c;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g d;

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731M\u0005\u0007%s\u0005\u0007%s", "0", str, com.xunmeng.pinduoduo.chat.api.foundation.f.e(obj));
            this.d.b(str, obj);
        }

        AnonymousClass1(String str, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            this.c = str;
            this.d = gVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(JsonObject jsonObject, String str, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            com.google.gson.g k = com.xunmeng.pinduoduo.basekit.util.l.k(jsonObject, "messages");
            if (k == null) {
                return;
            }
            for (int i = 0; i < k.f(); i++) {
                Message b = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.b((LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(k.g(i).getAsJsonObject(), LstMessage.class));
                if (b != null) {
                    com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).y(null, b);
                }
            }
            gVar.a(true);
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(final JsonObject jsonObject) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_insert_in_db_bactch_5800", true)) {
                com.xunmeng.pinduoduo.chat.sync.a.a b = com.xunmeng.pinduoduo.chat.sync.a.a.b();
                final String str = this.c;
                final com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.d;
                b.c(new Runnable(jsonObject, str, gVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.g

                    /* renamed from: a  reason: collision with root package name */
                    private final JsonObject f12743a;
                    private final String b;
                    private final com.xunmeng.pinduoduo.chat.api.foundation.g c;

                    @Override // java.lang.Runnable
                    public void run() {
                        a.AnonymousClass1.f(this.f12743a, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12743a = jsonObject;
                        this.b = str;
                        this.c = gVar;
                    }
                });
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.api.foundation.g<JsonObject> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731L\u0005\u0007%s\u0005\u0007%s", "0", str, com.xunmeng.pinduoduo.chat.api.foundation.f.e(obj));
            this.c.b(str, obj);
        }

        AnonymousClass2(com.xunmeng.pinduoduo.chat.api.foundation.g gVar, String str, String str2) {
            this.c = gVar;
            this.d = str;
            this.e = str2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(JsonObject jsonObject, com.xunmeng.pinduoduo.chat.api.foundation.g gVar, String str, String str2) {
            JsonObject jsonObject2;
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_networkV2_6040", true)) {
                jsonObject2 = (JsonObject) m.b.a(jsonObject).g(i.f12745a).g(j.f12746a).b();
            } else {
                jsonObject2 = (JsonObject) m.b.a(jsonObject).g(k.f12747a).g(l.f12748a).g(m.f12749a).g(n.f12750a).b();
            }
            if (jsonObject2 == null) {
                gVar.b("发送失败，请稍后重试", null);
                return;
            }
            Message b = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.b((LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject2, LstMessage.class));
            if (b != null) {
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(str).y(str2, b);
            }
            gVar.a(true);
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: f */
        public void a(final JsonObject jsonObject) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_insert_in_db_bactch_5990", true)) {
                com.xunmeng.pinduoduo.chat.sync.a.a b = com.xunmeng.pinduoduo.chat.sync.a.a.b();
                final com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.c;
                final String str = this.d;
                final String str2 = this.e;
                b.c(new Runnable(jsonObject, gVar, str, str2) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.h

                    /* renamed from: a  reason: collision with root package name */
                    private final JsonObject f12744a;
                    private final com.xunmeng.pinduoduo.chat.api.foundation.g b;
                    private final String c;
                    private final String d;

                    @Override // java.lang.Runnable
                    public void run() {
                        a.AnonymousClass2.g(this.f12744a, this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12744a = jsonObject;
                        this.b = gVar;
                        this.c = str;
                        this.d = str2;
                    }
                });
            }
        }
    }

    public static <T> void b(String str, final SendMessageBean.ExternalSendMessageModel<T> externalSendMessageModel) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731R\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(externalSendMessageModel));
        if (externalSendMessageModel == null || !com.aimi.android.common.auth.b.K()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ExternalService sendMessage", new Runnable(externalSendMessageModel) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.b

            /* renamed from: a  reason: collision with root package name */
            private final SendMessageBean.ExternalSendMessageModel f12739a;

            @Override // java.lang.Runnable
            public void run() {
                a.i(this.f12739a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12739a = externalSendMessageModel;
            }
        });
    }

    public static void c(String str, final List<String> list, final List<String> list2, final com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007322\u0005\u0007%s\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(list), com.xunmeng.pinduoduo.chat.api.foundation.f.e(list2));
        if (gVar == null) {
            return;
        }
        if (list2 != null && list != null) {
            if (!com.aimi.android.common.auth.b.K()) {
                gVar.b("not login", null);
                return;
            } else {
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ExternalService#sendGoodslist1", new Runnable(list, list2, gVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.c

                    /* renamed from: a  reason: collision with root package name */
                    private final List f12740a;
                    private final List b;
                    private final com.xunmeng.pinduoduo.chat.api.foundation.g c;

                    @Override // java.lang.Runnable
                    public void run() {
                        a.g(this.f12740a, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12740a = list;
                        this.b = list2;
                        this.c = gVar;
                    }
                });
                return;
            }
        }
        gVar.b("goodsIdList or toIdList  null", null);
    }

    public static void d(final String str, final String str2, final String str3, final JsonObject jsonObject, final com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007323\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3, com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
        if (str != null && str2 != null && str3 != null && gVar != null) {
            if (!com.aimi.android.common.auth.b.K()) {
                gVar.b("not login", null);
            } else {
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ExternalService#sendTemplateMessage", new Runnable(str, str2, str3, jsonObject, gVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.d

                    /* renamed from: a  reason: collision with root package name */
                    private final String f12741a;
                    private final String b;
                    private final String c;
                    private final JsonObject d;
                    private final com.xunmeng.pinduoduo.chat.api.foundation.g e;

                    @Override // java.lang.Runnable
                    public void run() {
                        a.f(this.f12741a, this.b, this.c, this.d, this.e);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12741a = str;
                        this.b = str2;
                        this.c = str3;
                        this.d = jsonObject;
                        this.e = gVar;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(List list, List list2, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            String e = e(str);
            n(e, str, list2, new AnonymousClass1(e, gVar));
        }
    }

    private static void j(String str, SendMessageBean.ExternalSendMessageModel<SendMessageBean.ShopCard> externalSendMessageModel) {
        if (externalSendMessageModel != null && externalSendMessageModel.info != null) {
            CooperationSourceCardBean cooperationSourceCardBean = new CooperationSourceCardBean();
            SendMessageBean.ShopCard shopCard = externalSendMessageModel.info;
            cooperationSourceCardBean.mall_id = shopCard.mall_id;
            cooperationSourceCardBean.avatar = shopCard.avatar;
            cooperationSourceCardBean.title = shopCard.title;
            cooperationSourceCardBean.link_url = shopCard.link_url;
            cooperationSourceCardBean.focus_num = shopCard.focus_num;
            cooperationSourceCardBean.have_ping_num = shopCard.have_ping_num;
            cooperationSourceCardBean.goods_num = shopCard.goods_num;
            cooperationSourceCardBean.is_brand = shopCard.is_brand;
            cooperationSourceCardBean.type = shopCard.type;
            bj.a(63, cooperationSourceCardBean, str, externalSendMessageModel.fromId, externalSendMessageModel.toId);
        }
    }

    private static void k(String str, SendMessageBean.ExternalSendMessageModel<SendMessageBean.Goods> externalSendMessageModel) {
        if (externalSendMessageModel != null && externalSendMessageModel.info != null) {
            GoodsBean goodsBean = new GoodsBean();
            SendMessageBean.Goods goods = externalSendMessageModel.info;
            goodsBean.goodsId = goods.goodsId;
            goodsBean.goodsName = goods.goodsName;
            goodsBean.goodsPrice = goods.goodsPrice;
            goodsBean.goodsHDThumbUrl = goods.goodsHDThumbUrl;
            goodsBean.linkUrl = goods.linkUrl;
            goodsBean.salesTip = goods.salesTip;
            LiaoliaoGoodsMessage.sendGoodsMessage(goodsBean, str, externalSendMessageModel.fromId, externalSendMessageModel.toId);
        }
    }

    private static void l(String str, SendMessageBean.ExternalSendMessageModel<SendMessageBean.Video> externalSendMessageModel) {
        if (externalSendMessageModel != null && externalSendMessageModel.info != null) {
            if (externalSendMessageModel.info.isLocalPath) {
                VideoMessage.sendVideoMessage(externalSendMessageModel.info.videoPath, str, externalSendMessageModel.fromId, externalSendMessageModel.toId);
            } else {
                VideoMessage.sendHttpVideoMessage(externalSendMessageModel.info.videoPath, externalSendMessageModel.info.infoEntity, str, externalSendMessageModel.fromId, externalSendMessageModel.toId);
            }
        }
    }

    private static void m(String str, SendMessageBean.ExternalSendMessageModel<SendMessageBean.Image> externalSendMessageModel) {
        if (externalSendMessageModel != null && externalSendMessageModel.info != null) {
            if (externalSendMessageModel.info.isLocalPath) {
                ImageMessage.sendImageMessage(externalSendMessageModel.info.photoPath, false, str, externalSendMessageModel.fromId, externalSendMessageModel.toId);
            } else {
                ImageMessage.sendHttpImageMessage(externalSendMessageModel.info.photoPath, externalSendMessageModel.info.width, externalSendMessageModel.info.height, str, externalSendMessageModel.fromId, externalSendMessageModel.toId);
            }
        }
    }

    private static void n(String str, String str2, List<String> list, final com.xunmeng.pinduoduo.chat.api.foundation.g<JsonObject> gVar) {
        if (str != null && str2 != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("chat_type_id", Integer.valueOf(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(str).e()));
            jsonObject.addProperty("conv_uid", str2);
            com.google.gson.g gVar2 = new com.google.gson.g();
            m.b.i(list).m(e.a(gVar2));
            jsonObject.add("goods_list", gVar2);
            NetworkWrapV2.a("/api/fission/functions/app-chat/moments-chat-send-goods-card", jsonObject, new NetworkWrapV2.a<JsonObject>(JsonObject.class) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.3
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
                /* renamed from: f */
                public void a(NetworkWrapV2.b bVar, JsonObject jsonObject2) {
                    if (bVar != null) {
                        com.xunmeng.pinduoduo.chat.api.foundation.g gVar3 = gVar;
                        gVar3.b(com.pushsdk.a.d + bVar.f8959a, bVar.b);
                        PLog.logE("ExternalService", "sendGoodsCardHttp " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bVar), "0");
                        return;
                    }
                    gVar.a(jsonObject2);
                }
            });
            com.xunmeng.pinduoduo.chat.base.c.s.a("ExternalService", "url: /api/fission/functions/app-chat/moments-chat-send-goods-card params " + jsonObject.toString());
            return;
        }
        gVar.b("convUid null", null);
    }

    public static void a(String str, int i, String str2, String str3, JsonObject jsonObject) {
        DefaultMessage.sendMessage(e(str3), i, str2, str3, jsonObject);
    }

    public static String e(String str) {
        String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        if (com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(h).l(str) != null) {
            return h;
        }
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(String str, String str2, String str3, JsonObject jsonObject, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
        com.xunmeng.pinduoduo.chat.newChat.init.g.a();
        new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.a().a(str, str2, str3, jsonObject, new AnonymousClass2(gVar, str, str3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(final List list, final List list2, final com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
        com.xunmeng.pinduoduo.chat.newChat.init.g.a();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ExternalService#sendGoodslist2", new Runnable(list, list2, gVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.f

            /* renamed from: a  reason: collision with root package name */
            private final List f12742a;
            private final List b;
            private final com.xunmeng.pinduoduo.chat.api.foundation.g c;

            @Override // java.lang.Runnable
            public void run() {
                a.h(this.f12742a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12742a = list;
                this.b = list2;
                this.c = gVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(SendMessageBean.ExternalSendMessageModel externalSendMessageModel) {
        com.xunmeng.pinduoduo.chat.newChat.init.g.a();
        String e = e(externalSendMessageModel.toId);
        int i = externalSendMessageModel.msgType;
        if (i != 1) {
            if (i != 14) {
                if (i != 53) {
                    if (i == 63) {
                        j(e, externalSendMessageModel);
                        return;
                    }
                    return;
                }
                k(e, externalSendMessageModel);
                return;
            }
            l(e, externalSendMessageModel);
            return;
        }
        m(e, externalSendMessageModel);
    }
}
