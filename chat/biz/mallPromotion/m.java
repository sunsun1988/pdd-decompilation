package com.xunmeng.pinduoduo.chat.biz.mallPromotion;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.c;
import com.xunmeng.pinduoduo.chat.biz.mallPromotion.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.chat.api.foundation.c<com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.a> f9574a;
    private final String c;
    private final String d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.mallPromotion.m$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.b<c.a> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.b e(JsonElement jsonElement) {
            return (com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.b) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonElement, com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.b.class);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        /* renamed from: b */
        public void h(final c.a aVar) {
            if (aVar == null) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(m.this.f9574a, n.f9576a);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072RQ\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(aVar));
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MallPromotionModel#getPromotionData", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.chat.biz.mallPromotion.o

                /* renamed from: a  reason: collision with root package name */
                private final m.AnonymousClass1 f9577a;
                private final c.a b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9577a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9577a = this;
                    this.b = aVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(c.a aVar) {
            final com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.a aVar2 = new com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.a();
            aVar2.d = (com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.b) m.a.a(aVar).g(p.f9578a).g(q.f9579a).g(r.f9580a).c(new com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.b());
            aVar2.c = aVar.e;
            aVar2.f9563a = aVar.h;
            aVar2.b = aVar.j;
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(m.this.f9574a, new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar2) { // from class: com.xunmeng.pinduoduo.chat.biz.mallPromotion.s

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.a f9581a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(this.f9581a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9581a = aVar2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void g(String str, Object obj) {
            PLog.logI("MallPromotionModel", "get mall promotion lego template error: " + str, "0");
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b
        public void f() {
        }
    }

    public void b(String str, int i) {
        if (this.c == null) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("mall_id", this.c);
        if (!TextUtils.isEmpty(this.d)) {
            jsonObject2.addProperty("refer_page_name", this.d);
        }
        if (!TextUtils.isEmpty(str)) {
            jsonObject2.addProperty("goods_id", str);
        }
        if (i > 0 && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mall_promotion_page_from_5800", true)) {
            jsonObject2.addProperty("page_from", Integer.valueOf(i));
        }
        jsonObject.addProperty("name", "chat-promotion");
        jsonObject.add("params", jsonObject2);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072RQ\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
        new com.xunmeng.pinduoduo.chat.biz.lego.c().a("chat-promotion", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), new AnonymousClass1());
    }

    public m(String str, String str2, com.xunmeng.pinduoduo.chat.api.foundation.c<com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.a> cVar) {
        this.c = str;
        this.d = str2;
        this.f9574a = cVar;
    }
}
