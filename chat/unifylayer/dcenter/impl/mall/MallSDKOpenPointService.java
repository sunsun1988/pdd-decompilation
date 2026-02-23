package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.entity.MessageListItem;
import com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MallConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.ImageMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallSDKOpenPointService implements IMallSDKOpenPoint {
    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public boolean clearMessageCache(Message message) {
        if (message == null) {
            return false;
        }
        if (message.getType() == 1) {
            ImageMessage.clearCache(message.getLstMessage());
            return true;
        } else if (message.getType() == 14) {
            if (message instanceof MMessage) {
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_convert_image_6370", true)) {
                    com.xunmeng.pinduoduo.chat.unifylayer.util.a.i((String) l.h(message.getExt(), "msgVideoLocalPath"));
                } else {
                    com.xunmeng.pinduoduo.chat.unifylayer.util.a.i(((MMessage) message).getMessageExt().videoPath);
                }
            }
            VideoMessage.clearCache(message.getLstMessage());
            return true;
        } else {
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public com.xunmeng.pinduoduo.chat.mallsdk.a.b getMsgSendPrepare(int i) {
        if (i == 1) {
            return new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.g();
        }
        if (i == 14) {
            return new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.l();
        }
        if (i == 16) {
            return new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ LstMessage.MessageContext lambda$fillConversation$0$MallSDKOpenPointService(JsonObject jsonObject) {
        return (LstMessage.MessageContext) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, LstMessage.MessageContext.class);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public Conversation createConvByIdentifier(String str) {
        return new MConversation();
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public void fillConversation(Conversation conversation, LstMessage lstMessage) {
        LstMessage.MessageContext messageContext;
        MConversation mConversation = (MConversation) conversation;
        mConversation.setFrom(lstMessage.getFrom());
        mConversation.setTo(lstMessage.getTo());
        mConversation.setUid(lstMessage.getCid());
        mConversation.setMsg_id(lstMessage.getMsg_id());
        mConversation.setLastMsgId(lstMessage.getMsg_id());
        mConversation.setDisplayTime(com.xunmeng.pinduoduo.basekit.commonutil.b.b(lstMessage.getTs()));
        mConversation.setUpdateTime(com.xunmeng.pinduoduo.basekit.commonutil.b.b(lstMessage.getTs()));
        mConversation.setContent(lstMessage.getContent());
        mConversation.setType(lstMessage.getType());
        mConversation.setSub_type(lstMessage.getSub_type());
        mConversation.setIs_rich_text(lstMessage.isRichText() ? 1 : 0);
        mConversation.setRich_text(lstMessage.getRich_text());
        mConversation.setInfo(lstMessage.getInfo());
        mConversation.setLastMessageStatus(lstMessage.getSendStatus());
        mConversation.setSummary(MallConversation.getDisplayText(lstMessage.getType(), lstMessage.getInfo(), lstMessage.getSub_type(), lstMessage.isRichText(), lstMessage.getRich_text(), lstMessage.getContent()));
        LstMessage.ConversationNotify conversationNotify = (LstMessage.ConversationNotify) m.b.a(lstMessage).g(e.f13147a).g(f.f13148a).g(g.f13149a).b();
        if (conversationNotify != null) {
            conversationNotify.msg_id = lstMessage.getMsg_id();
            l.I(mConversation.getExt(), "conversation_ext_conversation_notify", conversationNotify);
        } else if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_remove_conv_notify_field_6180", true)) {
            Object h = l.h(mConversation.getExt(), "conversation_ext_conversation_notify");
            if ((h instanceof LstMessage.ConversationNotify) && TextUtils.equals(((LstMessage.ConversationNotify) h).msg_id, lstMessage.getMsg_id())) {
                mConversation.getExt().remove("conversation_ext_conversation_notify");
            }
        }
        if (com.xunmeng.pinduoduo.chat.base.c.a.f() && com.xunmeng.pinduoduo.chat.mallsdk.g.a().c() && (messageContext = (LstMessage.MessageContext) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getContext(), LstMessage.MessageContext.class)) != null && !TextUtils.isEmpty(messageContext.mention_text) && !TextUtils.equals(lstMessage.getFrom().getUid(), com.aimi.android.common.auth.b.g())) {
            Object h2 = l.h(mConversation.getExt(), "conversation_mention_text_priority");
            int i = 100;
            if (h2 instanceof String) {
                i = com.xunmeng.pinduoduo.basekit.commonutil.b.e((String) h2, 100);
            }
            if (messageContext.mention_priority >= i) {
                l.I(mConversation.getExt(), "conversation_mention_text", messageContext.mention_text);
                l.I(mConversation.getExt(), "conversation_mention_text_msgid", lstMessage.getMsg_id());
                Map<String, Object> ext = mConversation.getExt();
                l.I(ext, "conversation_mention_text_priority", com.pushsdk.a.d + messageContext.mention_priority);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public Conversation convToNew(MallConversation mallConversation) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.c.a(mallConversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public List<Conversation> convToNewList(List<MallConversation> list) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.c.c(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public MallConversation convToOld(Conversation conversation) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.c.b(conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public List<MallConversation> convToOldList(List<Conversation> list) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.c.d(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public String getMallIdentifier() {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public Message toNew(MessageListItem messageListItem) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.a(messageListItem);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public List<Message> toNewList(List<MessageListItem> list) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.c(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public MessageListItem toOld(Message message) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.b(message);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint
    public List<MessageListItem> toOldList(List<Message> list) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.d(list);
    }
}
