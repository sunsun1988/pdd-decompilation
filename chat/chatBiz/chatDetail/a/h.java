package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.biz.selectFile.p;
import com.xunmeng.pinduoduo.chat.biz.selectFile.z;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;
import com.xunmeng.pinduoduo.chat.mallsdk.entity.FileEntity;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.ChatGoodsInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.util.ChatStorageType;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatOrderInfo;
import com.xunmeng.pinduoduo.deprecated.chat.model.MallSessionModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.al;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.a f9880a = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.a();
    public MsgPageProps b;
    public String c;

    public void d(String str) {
        u(str, -1, null, null, null);
    }

    public void e(String str, JsonElement jsonElement, LstMessage lstMessage) {
        u(str, -1, null, jsonElement, lstMessage);
    }

    public void f(String str, ChatGoodsInfo chatGoodsInfo, JsonElement jsonElement, String str2) {
        t(str, 0, chatGoodsInfo, jsonElement, null, str2);
    }

    public void g(String str, ChatOrderInfo chatOrderInfo, JsonElement jsonElement) {
        u(str, 1, chatOrderInfo, jsonElement, null);
    }

    private void u(String str, int i, BaseInfo baseInfo, JsonElement jsonElement, LstMessage lstMessage) {
        t(str, i, baseInfo, jsonElement, lstMessage, com.pushsdk.a.d);
    }

    private void w(String str) {
        String str2;
        String c;
        LstMessage a2 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.a(16, "[文件]", this.b);
        FileEntity fileEntity = new FileEntity();
        File file = new File(str);
        boolean g = p.b().g(file.getName());
        fileEntity.fileName = file.getName();
        if (g) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        fileEntity.fileType = str2;
        if (g) {
            c = "https://img.pddpic.com/a/i/image_file_icon.png.slim.png";
        } else {
            c = p.b().c(file.getName(), false);
        }
        fileEntity.iconUrl = c;
        long length = file.length();
        long j = 0;
        if (length > 0) {
            j = 1 + ((length - 1) / 1024);
        }
        fileEntity.size = j;
        a2.setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(fileEntity), JsonObject.class));
        MMessage.MMessageExt mMessageExt = new MMessage.MMessageExt();
        mMessageExt.localFilePath = str;
        Message e = d.e(a2, 0);
        ((MMessage) e).setMessageExt(mMessageExt);
        d.c(e, MallSessionModel.getInstance().getOrderSn(a2.getMallId()), this.c);
    }

    public void h(int i, int i2, JsonObject jsonObject, String str, LstMessage lstMessage) {
        String str2;
        if (jsonObject != null && jsonObject.has("orderSequenceNo")) {
            MallSessionModel.getInstance().cacheOrderSn(this.b.mallExtInfo.mallId, (String) m.b.a(jsonObject).g(i.f9887a).g(j.f9888a).b());
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = com.xunmeng.pinduoduo.aop_defensor.l.l(str);
        } else {
            str2 = com.pushsdk.a.d;
        }
        LstMessage a2 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.a(i, str2, this.b);
        if (lstMessage != null) {
            a2.setQuoteMsg((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage), JsonObject.class));
        }
        a2.setSub_type(i2);
        if (jsonObject != null) {
            a2.setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new Gson().toJson((JsonElement) jsonObject), JsonObject.class));
        }
        d.b(a2, -1L, MallSessionModel.getInstance().getOrderSn(a2.getMallId()), this.c);
    }

    public void k(String str, JsonObject jsonObject) {
        LstMessage a2 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.a(42, str, this.b);
        if (jsonObject != null) {
            a2.setInfo(jsonObject);
        }
        d.b(a2, -1L, MallSessionModel.getInstance().getOrderSn(a2.getMallId()), this.c);
    }

    public void l(String str, boolean z) {
        LstMessage a2 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.a(1, str, this.b);
        Size size = new Size(str);
        size.setOriginLocalPath(str);
        a2.setSize(size);
        a2.setRaw(z);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072V6\u0005\u0007%s", "0", this.c);
        d.b(a2, -1L, MallSessionModel.getInstance().getOrderSn(a2.getMallId()), this.c);
    }

    public void p(Context context, int i, int i2, Intent intent, String str, String str2) {
        boolean z;
        boolean z2;
        int i3;
        if (intent == null) {
            return;
        }
        if (i != 102) {
            if (i != 103) {
                if (i != 105) {
                    if (i != 106) {
                        if (i != 1001) {
                            if (i == 3001 && i2 == -1) {
                                String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "save_path");
                                if (!TextUtils.isEmpty(f)) {
                                    str2 = f;
                                }
                                A(context, str2);
                                return;
                            }
                            return;
                        } else if (i2 == -1) {
                            ArrayList<String> k = com.xunmeng.pinduoduo.aop_defensor.j.k(intent, "select_result");
                            boolean a2 = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "raw", false);
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00072VA\u0005\u0007%s", "0", Boolean.valueOf(a2));
                            if (k != null && com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0 && !TextUtils.isEmpty(this.b.mallExtInfo.mallId)) {
                                if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(k).o(l.f9890a).k()) < com.xunmeng.pinduoduo.aop_defensor.l.u(k)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
                                while (true) {
                                    if (V.hasNext()) {
                                        if (al.e((String) V.next())) {
                                            z2 = true;
                                            break;
                                        }
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                }
                                if (z && z2) {
                                    i3 = 2;
                                } else if (z2) {
                                    i3 = 0;
                                } else {
                                    i3 = 1;
                                }
                                NewEventTrackerUtils.with(context).pageElSn(276624).append("type", i3).click().track();
                                if (z2) {
                                    x(k, a2, false, true);
                                    return;
                                } else {
                                    x(k, a2, false, true);
                                    return;
                                }
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    x(com.xunmeng.pinduoduo.aop_defensor.j.k(intent, "select_result"), false, true, false);
                } else if (i2 == -1) {
                    String f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "key_to_get_select_file");
                    if (!TextUtils.isEmpty(f2)) {
                        NewEventTrackerUtils.with(context).pageElSn(6534952).click().track();
                        y(z.a().e(f2));
                    }
                }
            } else if (i2 == -1) {
                String f3 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "save_path");
                int b = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "take_media_type", 0);
                if (!TextUtils.isEmpty(f3)) {
                    if (1 == b) {
                        A(context, f3);
                    } else {
                        B(f3);
                    }
                }
            }
        } else if (i2 == -1) {
            String f4 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "save_path");
            if (!TextUtils.isEmpty(f4)) {
                str = f4;
            }
            if (!TextUtils.isEmpty(str)) {
                B(str);
            }
        }
    }

    public void q(GifMessage gifMessage) {
        if (gifMessage != null) {
            LstMessage a2 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.a(5, gifMessage.getConversationDescription(), this.b);
            a2.setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new Gson().toJson(gifMessage), JsonObject.class));
            d.b(a2, -1L, com.pushsdk.a.d, this.c);
        }
    }

    public h(MsgPageProps msgPageProps) {
        this.b = msgPageProps;
        this.c = msgPageProps.identifier;
    }

    private void A(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            NewEventTrackerUtils.with(context).pageElSn(276623).click().track();
            z(str);
        }
    }

    private void B(String str) {
        if (!TextUtils.isEmpty(str)) {
            v(str);
        }
    }

    private void t(final String str, final int i, final BaseInfo baseInfo, final JsonElement jsonElement, final LstMessage lstMessage, final String str2) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgSendFeature#doSendTextMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h.1
            @Override // java.lang.Runnable
            public void run() {
                String str3;
                if (baseInfo instanceof ChatOrderInfo) {
                    MallSessionModel.getInstance().cacheOrderSn(h.this.b.mallExtInfo.mallId, ((ChatOrderInfo) baseInfo).getOrderSequenceNo());
                }
                if (!TextUtils.isEmpty(str)) {
                    str3 = com.xunmeng.pinduoduo.aop_defensor.l.l(str);
                } else {
                    str3 = com.pushsdk.a.d;
                }
                LstMessage a2 = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.g.a(0, str3, h.this.b);
                LstMessage lstMessage2 = lstMessage;
                if (lstMessage2 != null) {
                    a2.setQuoteMsg((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage2), JsonObject.class));
                }
                a2.setSub_type(i);
                if (baseInfo != null) {
                    JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new Gson().toJson(baseInfo), JsonObject.class);
                    if (i != 0) {
                        jsonObject.remove("tagHint");
                        jsonObject.remove("tagHintType");
                    } else if (!TextUtils.isEmpty(str2) && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_goods_card_page_from_5780", true)) {
                        JsonObject bizContext = a2.getBizContext();
                        if (bizContext == null) {
                            bizContext = new JsonObject();
                            a2.setBizContext(bizContext);
                        }
                        bizContext.addProperty("page_from", Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str2)));
                    }
                    JsonElement jsonElement2 = jsonElement;
                    if (jsonElement2 != null && i == 1) {
                        jsonObject.add("order_param", jsonElement2);
                    }
                    a2.setInfo(jsonObject);
                }
                d.a(a2, -1L, MallSessionModel.getInstance().getOrderSn(a2.getMallId()), h.this.c);
            }
        });
    }

    private void v(final String str) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgSendFeature#sendImageMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h.3
            @Override // java.lang.Runnable
            public void run() {
                h.this.l(str, false);
            }
        });
    }

    private void x(final List<String> list, final boolean z, final boolean z2, final boolean z3) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgSendFeature#sendMediaListMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z4;
                ChatStorageType chatStorageType;
                String f;
                if (com.xunmeng.pinduoduo.chat.foundation.utils.z.y() && z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    for (String str : list) {
                        if (al.e(str)) {
                            chatStorageType = ChatStorageType.VIDEO;
                        } else {
                            chatStorageType = ChatStorageType.IMAGE;
                        }
                        if (z4) {
                            f = com.xunmeng.pinduoduo.chat.unifylayer.util.a.g(str, chatStorageType, true);
                        } else {
                            f = com.xunmeng.pinduoduo.chat.unifylayer.util.a.f(str, chatStorageType, true);
                        }
                        if (!TextUtils.isEmpty(f)) {
                            arrayList.add(f);
                        } else {
                            PLog.logE("MsgSendFeature", "send media internalPath is null! " + str, "0");
                        }
                    }
                    h.this.m(arrayList, z, z2);
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.chat.api.a.d.b().h(e);
                }
            }
        });
    }

    private void y(final List<com.xunmeng.pinduoduo.chat.biz.selectFile.a> list) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "sendFileListMessage", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.k

            /* renamed from: a  reason: collision with root package name */
            private final h f9889a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f9889a.r(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9889a = this;
                this.b = list;
            }
        });
    }

    private void z(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgSendFeature#sendVideoMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h.6
            @Override // java.lang.Runnable
            public void run() {
                h.this.f9880a.a(h.this.b.mallExtInfo.mallId, str, h.this.b.mallExtInfo.referPage, h.this.b.mallExtInfo.mallId, h.this.c);
            }
        });
    }

    public void i(Message message) {
        String str;
        String orderSn = MallSessionModel.getInstance().getOrderSn(message.getLstMessage().getMallId());
        if (message instanceof MMessage) {
            str = ((MMessage) message).getCmd();
        } else {
            str = com.pushsdk.a.d;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("send_faq", str)) {
            t.a(90465, 87, 1);
            com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.c).e().b(message.getLstMessage(), orderSn, com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()), null);
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.b.identifier).z(message);
    }

    public void j(final String str, final JsonObject jsonObject) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgSendFeature#sendLogisticsDetailMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h.2
            @Override // java.lang.Runnable
            public void run() {
                h.this.k(str, jsonObject);
            }
        });
    }

    public void m(List<String> list, boolean z, boolean z2) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            PLog.logI("MsgSendFeature", "path: %s", "0", str);
            if (z2) {
                w(str);
            } else if (al.e(str)) {
                this.f9880a.a(this.b.mallExtInfo.mallId, str, this.b.mallExtInfo.referPage, this.b.mallExtInfo.mallId, this.c);
            } else {
                Size size = new Size(str);
                if (z && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_send_big_photo_file_5700", true) && ((Math.max(size.getHeight(), size.getWidth()) >= 7680 && Math.min(size.getHeight(), size.getWidth()) >= 4320) || new File(str).length() > 10485760)) {
                    w(str);
                } else {
                    l(str, z);
                }
            }
        }
    }

    public void n(LstMessage lstMessage) {
        d.b(lstMessage, -1L, MallSessionModel.getInstance().getOrderSn(lstMessage.getMallId()), this.c);
    }

    public void o(final LstMessage lstMessage) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgSendFeature#sendActionMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    h.this.n(lstMessage);
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.chat.api.a.d.b().h(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String h = com.xunmeng.pinduoduo.chat.unifylayer.util.a.h(((com.xunmeng.pinduoduo.chat.biz.selectFile.a) V.next()).f9692a);
            if (!TextUtils.isEmpty(h)) {
                w(h);
            }
        }
    }
}
