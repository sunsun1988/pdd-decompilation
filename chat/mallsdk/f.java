package com.xunmeng.pinduoduo.chat.mallsdk;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.MallRecordInfo;
import com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.router.Router;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public String f11853a;

    public int b(final LstMessage lstMessage, String str, long j, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        if (lstMessage == null) {
            return -3;
        }
        if (TextUtils.isEmpty(lstMessage.getClientMsgId())) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallBizService", "sendFaq clientMsgId is null");
            lstMessage.setClientMsgId(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.a());
        }
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallBizService", "sendFaq, message = " + com.xunmeng.pinduoduo.chat.mallsdk.impl.a.a(lstMessage));
        final Message message = ((IMallSDKOpenPoint) Router.build("chat_mall_sdk_open_point_service").getModuleService(IMallSDKOpenPoint.class)).toNew(com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.g.c(lstMessage, 0));
        MMessage mMessage = (MMessage) message;
        mMessage.getMessageExt().identifier = this.f11853a;
        int c = new com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a().c(lstMessage, str, new com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.f.1
            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            /* renamed from: e */
            public void g(com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a aVar) {
                if (aVar != null) {
                    message.setStatus(aVar.d);
                    message.setMsgId(aVar.b);
                    lstMessage.setMsg_id(aVar.b);
                    lstMessage.setSendStatus(aVar.d);
                    message.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage));
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallBizService", "doMessageAck, requestId: %d, msgId: %s, content:%s, status: %s", Integer.valueOf(aVar.f11871a), aVar.b, com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(message.getLstMessage().getContent()), Integer.valueOf(aVar.d));
                    i.a(f.this.f11853a).d().t(message);
                }
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.g(aVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            public void f(int i, String str2) {
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallBizService", "sendFaq error, errCode = " + i + ", errMessage = " + str2);
                message.setStatus(2);
                lstMessage.setSendStatus(2);
                i.a(f.this.f11853a).d().t(message);
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.f(i, str2);
                }
            }
        });
        if (c < 0) {
            message.setStatus(2);
        } else {
            mMessage.setRequestId(c);
            message.setStatus(0);
        }
        if (j < 0) {
            i.a(this.f11853a).d().y(null, message);
        } else {
            i.a(this.f11853a).d().t(message);
        }
        mMessage.setCmd("send_faq");
        return c;
    }

    public int c(String str, String str2, int i, LstMessage lstMessage, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        if (lstMessage == null) {
            return -3;
        }
        return new com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a().d(str, str2, i, lstMessage, new com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.f.2
            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            /* renamed from: c */
            public void g(com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a aVar) {
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.g(aVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            public void f(int i2, String str3) {
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.f(i2, str3);
                }
            }
        });
    }

    public int d(String str, String str2, int i, final LstMessage lstMessage, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        if (lstMessage == null) {
            return -3;
        }
        if (TextUtils.isEmpty(lstMessage.getClientMsgId())) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallBizService", "sendCmd clientMsgId is null");
            lstMessage.setClientMsgId(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.a());
        }
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallBizService", "sendCmd, message = " + com.xunmeng.pinduoduo.chat.mallsdk.impl.a.a(lstMessage));
        final Message message = ((IMallSDKOpenPoint) Router.build("chat_mall_sdk_open_point_service").getModuleService(IMallSDKOpenPoint.class)).toNew(com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.g.c(lstMessage, 0));
        MMessage mMessage = (MMessage) message;
        mMessage.getMessageExt().identifier = this.f11853a;
        int d = new com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a().d(str, str2, i, lstMessage, new com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.f.3
            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            /* renamed from: e */
            public void g(com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a aVar) {
                if (aVar != null) {
                    message.setStatus(aVar.d);
                    message.setMsgId(aVar.b);
                    lstMessage.setMsg_id(aVar.b);
                    lstMessage.setSendStatus(aVar.d);
                    message.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage));
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallBizService", "doMessageAck, requestId: %d, msgId: %s, content:%s, status: %s", Integer.valueOf(aVar.f11871a), aVar.b, com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(message.getLstMessage().getContent()), Integer.valueOf(aVar.d));
                    i.a(f.this.f11853a).d().t(message);
                }
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.g(aVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            public void f(int i2, String str3) {
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallBizService", "sendCmd error, errCode = " + i2 + ", errMessage = " + str3);
                message.setStatus(2);
                lstMessage.setSendStatus(2);
                i.a(f.this.f11853a).d().t(message);
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.f(i2, str3);
                }
            }
        });
        if (d < 0) {
            message.setStatus(2);
        } else {
            mMessage.setRequestId(d);
            message.setStatus(0);
        }
        i.a(this.f11853a).d().y(null, message);
        return d;
    }

    public MallRecordInfo f(String str) {
        return MallRecordInfo.convertToMallInfo(new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.b().b(str));
    }

    public List<MallRecordInfo> g(List<String> list) {
        return MallRecordInfo.convertToMallInfoList(new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.b().a(list));
    }

    public void h(MallRecordInfo mallRecordInfo) {
        if (mallRecordInfo != null) {
            new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.b().c(MallRecordInfo.convertToMallRecord(mallRecordInfo));
        }
    }

    public f(String str) {
        this.f11853a = str;
    }

    public int e(final Message message, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a> bVar) {
        final LstMessage lstMessage = message.getLstMessage();
        MMessage mMessage = (MMessage) message;
        String str = mMessage.getMessageExt().orderSn;
        com.xunmeng.pinduoduo.chat.sync.b.a.a(lstMessage.getType(), lstMessage.getSub_type(), 1, false);
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallBizService", "sendMessageV2, id is %s", message.getId());
        int b = new com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a().b(lstMessage, str, new com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.f.4
            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            public void f(int i, String str2) {
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallBizService", "sendMessage error, id is %s, errCode = %s, errMessage = %s ", message.getId(), Integer.valueOf(i), str2);
                Message message2 = message;
                if (message2 != null) {
                    message2.setStatus(2);
                    lstMessage.setSendStatus(2);
                    i.a(f.this.f11853a).d().t(message);
                    com.xunmeng.pinduoduo.chat.sync.b.a.b(lstMessage.getType(), lstMessage.getSub_type());
                }
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.f(i, str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
            /* renamed from: e */
            public void g(com.xunmeng.pinduoduo.chat.mallsdk.httpCall.c.a aVar) {
                Message message2;
                if (aVar != null && (message2 = message) != null) {
                    message2.setStatus(aVar.d);
                    message.setMsgId(aVar.b);
                    ((MMessage) message).setAnomalousStatus(aVar.e);
                    lstMessage.setMsg_id(aVar.b);
                    lstMessage.setSendStatus(aVar.d);
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_new_set_ts_5990", true)) {
                        if (aVar.g > com.xunmeng.pinduoduo.basekit.commonutil.b.b(lstMessage.getTs())) {
                            lstMessage.setTs(String.valueOf(aVar.g));
                        }
                    } else {
                        lstMessage.setTs(String.valueOf(aVar.g));
                    }
                    if (!TextUtils.isEmpty(aVar.c)) {
                        lstMessage.setSignature(aVar.c);
                    }
                    message.setLstMessage(lstMessage);
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallBizService", "doMessageAck, id is %s, requestId: %d, msgId: %s, content:%s, status: %s", message.getId(), Integer.valueOf(aVar.f11871a), aVar.b, com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(message.getLstMessage().getContent()), Integer.valueOf(aVar.d));
                    i.a(f.this.f11853a).d().t(message);
                }
                com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.g(aVar);
                }
            }
        });
        mMessage.setRequestId(b);
        mMessage.setCmd("send_message");
        return b;
    }
}
