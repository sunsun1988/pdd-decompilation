package com.xunmeng.pinduoduo.chat.mallsdk.model;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.auth.b;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonObject;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichText;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.chat.base.c.r;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g;
import com.xunmeng.pinduoduo.router.e;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallConversation {
    private static final String TAG = "MallConversation";
    private String cid;
    private String content;
    private User from;
    private JsonObject info;
    private int is_rich_text;
    private String lastMallReadMsgId;
    private String mall_icon_url;
    private String mall_name;
    private RichText rich_text;
    private String status;
    private User to;
    private long ts;
    private int type;
    private long updateTime;
    private String msg_id = a.d;
    private int sub_type = -1;
    private long unread_count = 0;
    private boolean isOfficial = false;
    private int lastMsgSendStatus = -1;
    private ConversationExt conversationExt = new ConversationExt();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ConversationExt {
        public LstMessage.ConversationNotify conversationNotify;
        public String draft;
        public String lastOppositeReadMsgId;
        public String lastReplyMsg;
        public String mallMentionMsgId;
        public String mallMentionPriority;
        public String mallMentionText;
        public String mallServiceAvatar;
        public String mallServiceNick;
        public String minSupportReadMarkMsgId;
        public int paymentSelectCount;
        public String pinyin;
        public boolean setUnread;
        public String tempAvatar;
        public String tempName;
        public boolean top;
    }

    public static String getDisplayText(int i, JsonObject jsonObject, int i2, boolean z, RichText richText, String str) {
        if (i != 1) {
            if (i != 14) {
                if (i != 16) {
                    if (i != 42) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i == 0) {
                                    if (i2 != 0) {
                                        if (i2 != 1) {
                                            if (i2 != 2) {
                                                if (i2 == 3) {
                                                    return ImString.get(R.string.chat_group_card_conversation);
                                                }
                                            } else {
                                                return ImString.get(R.string.chat_goods_card_conversation);
                                            }
                                        } else {
                                            return ImString.get(R.string.chat_user_order_card_conversation);
                                        }
                                    } else {
                                        return ImString.get(R.string.chat_user_goods_card_conversation);
                                    }
                                }
                                if (z && richText != null && l.u(richText.getContent()) > 0) {
                                    String text = ((RichTextItem) l.y(richText.getContent(), 0)).getText();
                                    if (!TextUtils.isEmpty(text)) {
                                        return text;
                                    }
                                    return str;
                                }
                                return str;
                            }
                            if (jsonObject != null && jsonObject.has("description")) {
                                try {
                                    String asString = jsonObject.get("description").getAsString();
                                    return "[" + asString + "]";
                                } catch (Exception e) {
                                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.c(TAG, a.d + l.s(e));
                                }
                            }
                            return ImString.get(R.string.im_gif_conversation_description);
                        }
                        return ImString.get(R.string.chat_comment_conversation);
                    }
                    return ImString.get(R.string.chat_user_logistics_detail_card_conversation);
                }
                return "[文件]";
            }
            return ImString.get(R.string.chat_video_conversation);
        }
        return ImString.get(R.string.chat_image_conversation);
    }

    public static String getMallId(User user, User user2, boolean z, String str) {
        String str2;
        String str3;
        String str4;
        if (user != null) {
            str2 = user.getRole();
        } else {
            str2 = a.d;
        }
        if (user != null) {
            str3 = user.getUid();
        } else {
            str3 = a.d;
        }
        if (user2 != null) {
            str4 = user2.getUid();
        } else {
            str4 = a.d;
        }
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            if (str3 == null || l.R(str3, str)) {
                str3 = str4;
            }
        } else if (l.R(User.ROLE_USER, str2)) {
            if (user2 != null) {
                str3 = user2.getMall_id();
            }
            str3 = a.d;
        } else {
            if (user != null) {
                str3 = user.getMall_id();
            }
            str3 = a.d;
        }
        if (TextUtils.isEmpty(str3) && z) {
            str3 = r.a();
        }
        return str3 != null ? str3 : a.d;
    }

    public static MallConversation newOfficial() {
        MallConversation mallConversation = new MallConversation();
        mallConversation.content = a.d;
        mallConversation.type = 0;
        mallConversation.setMall_icon_url(a.d);
        mallConversation.setMall_name(ImString.get(R.string.mall_official_name));
        mallConversation.isOfficial = true;
        mallConversation.status = "read";
        mallConversation.ts = 0L;
        return mallConversation;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MallConversation)) {
            return false;
        }
        String g = b.g();
        return TextUtils.equals(getMallId(g), ((MallConversation) obj).getMallId(g));
    }

    public long getAllUnreadCount() {
        long j = this.unread_count;
        if (j >= 1) {
            return j;
        }
        if (this.conversationExt.setUnread) {
            return 1L;
        }
        return this.unread_count;
    }

    public String getCid() {
        User user;
        if (TextUtils.isEmpty(this.cid) && (user = this.to) != null && this.from != null) {
            return g.a(user.getUid(), this.from.getUid());
        }
        return this.cid;
    }

    public String getKey() {
        return "mall_" + getMallId(b.g());
    }

    public String getMallId(String str) {
        return getMallId(this.from, this.to, this.isOfficial, str);
    }

    public String getMsg_id() {
        if (this.msg_id == null) {
            this.msg_id = a.d;
        }
        return this.msg_id;
    }

    public boolean isRichText() {
        if (this.is_rich_text > 0) {
            return true;
        }
        return false;
    }

    public void setConversationExt(ConversationExt conversationExt) {
        if (conversationExt == null) {
            return;
        }
        this.conversationExt = conversationExt;
    }

    public String toString() {
        return "Conversation{from=" + this.from + ", to=" + this.to + ", msg_id='" + this.msg_id + "', ts='" + this.ts + "', content='" + this.content + "', status='" + this.status + "', mall_name='" + this.mall_name + "', mall_icon_url='" + this.mall_icon_url + "', type=" + this.type + '}';
    }

    public static void chatWithMall(Context context, MallConversation mallConversation) {
        e.a(context, getChatWithMall(mallConversation), null);
    }

    public static ForwardProps getChatWithMall(MallConversation mallConversation) {
        String mallId = mallConversation.getMallId(b.g());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", "list");
            jSONObject.put("mall_avatar", mallConversation.getMall_icon_url());
            jSONObject.put("mall_id", mallId);
            jSONObject.put("mall_name", mallConversation.getMall_name());
            return RouterService.getInstance().getForwardProps(PageUrlJoint.chat("chat", mallId), new JSONObject().put("chat", jSONObject));
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c(TAG, l.s(e));
            return null;
        }
    }

    public String getDisplayName() {
        return getMall_name();
    }

    public String getImageUrl() {
        return getMall_icon_url();
    }

    public String getTitle() {
        if (isOfficial()) {
            return "官方";
        }
        return "店";
    }

    public int hashCode() {
        String mallId = getMallId(b.g());
        if (TextUtils.isEmpty(mallId)) {
            return super.hashCode();
        }
        return l.i(mallId);
    }

    public boolean isOfficial() {
        return l.R(getMallId(b.g()), r.a());
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setFrom(User user) {
        this.from = user;
    }

    public void setInfo(JsonObject jsonObject) {
        this.info = jsonObject;
    }

    public void setIs_rich_text(int i) {
        this.is_rich_text = i;
    }

    public void setLastMallReadMsgId(String str) {
        this.lastMallReadMsgId = str;
    }

    public void setLastMsgSendStatus(int i) {
        this.lastMsgSendStatus = i;
    }

    public void setMall_icon_url(String str) {
        this.mall_icon_url = str;
    }

    public void setMall_name(String str) {
        this.mall_name = str;
    }

    public void setMsg_id(String str) {
        this.msg_id = str;
    }

    public void setOfficial(boolean z) {
        this.isOfficial = z;
    }

    public void setRich_text(RichText richText) {
        this.rich_text = richText;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setSub_type(int i) {
        this.sub_type = i;
    }

    public void setTo(User user) {
        this.to = user;
    }

    public void setTs(long j) {
        this.ts = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUnread_count(long j) {
        this.unread_count = j;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public String getContent() {
        return this.content;
    }

    public ConversationExt getConversationExt() {
        return this.conversationExt;
    }

    public int getConversationType() {
        return 1;
    }

    public User getFrom() {
        return this.from;
    }

    public int getImagePlaceHolder() {
        return R.drawable.pdd_res_0x7f0704a5;
    }

    public JsonObject getInfo() {
        return this.info;
    }

    public int getIs_rich_text() {
        return this.is_rich_text;
    }

    public String getLastMallReadMsgId() {
        return this.lastMallReadMsgId;
    }

    public int getLastMsgSendStatus() {
        return this.lastMsgSendStatus;
    }

    public String getMall_icon_url() {
        return this.mall_icon_url;
    }

    public String getMall_name() {
        return this.mall_name;
    }

    public RichText getRich_text() {
        return this.rich_text;
    }

    public String getStatus() {
        return this.status;
    }

    public int getSub_type() {
        return this.sub_type;
    }

    public User getTo() {
        return this.to;
    }

    public long getTs() {
        return this.ts;
    }

    public int getType() {
        return this.type;
    }

    public long getUnread_count() {
        return this.unread_count;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }
}
