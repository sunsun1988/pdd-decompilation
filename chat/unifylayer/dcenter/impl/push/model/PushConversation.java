package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PushConversation extends Conversation {
    private long innerDisplayTime;
    private String innerSummary;
    private int innerUnreadCount;
    private long innerUpdateTime;
    private String mentionId;
    private String mentionText;
    private String msgGroup;
    private String notificationId;
    private String setTopByUser;

    private boolean group0BoxSeparate() {
        String b = com.xunmeng.pinduoduo.chat.messagebox.b.b.b(com.xunmeng.pinduoduo.chat.messagebox.service.a.f11959a);
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_group_0_box_separate_5540", false);
        if (!TextUtils.equals(b, "true") && !s) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String toString() {
        return "PushConversation{summary=" + getSummary() + ", unreadCount=" + getAllUnreadCount() + ", updateTime=" + getUpdateTime() + ", displayTime=" + getDisplayTime() + ", innerUnreadCount=" + this.innerUnreadCount + ", innerUpdateTime=" + this.innerUpdateTime + ", innerDisplayTime=" + this.innerDisplayTime + ", innerSummary=" + this.innerSummary + ", msgGroup=" + this.msgGroup + ", notificationId=" + this.notificationId + '}';
    }

    public PushConversation() {
        this.innerUnreadCount = 0;
        this.msgGroup = com.pushsdk.a.d;
    }

    public PushConversation(String str, String str2, String str3) {
        this.innerUnreadCount = 0;
        this.msgGroup = com.pushsdk.a.d;
        this.msgGroup = StringUtil.ifNullToEmpty(str);
        this.notificationId = str3;
        setSummary(str2);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public int getAllUnreadCount() {
        return super.getAllUnreadCount() + this.innerUnreadCount;
    }

    public int getDisplayImage() {
        if (com.xunmeng.pinduoduo.chat.messagebox.service.b.a()) {
            if (com.xunmeng.pinduoduo.chat.messagebox.service.b.b().g(this.msgGroup)) {
                return R.drawable.pdd_res_0x7f07033a;
            }
            return 0;
        } else if (l.R("6", this.msgGroup)) {
            return R.drawable.pdd_res_0x7f07033a;
        } else {
            return 0;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public long getDisplayTime() {
        return Math.max(super.getDisplayTime(), this.innerDisplayTime);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getIdentifier() {
        return com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(8);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getLogo() {
        if (com.xunmeng.pinduoduo.chat.messagebox.service.b.a()) {
            if (TextUtils.equals("0", this.msgGroup) && !group0BoxSeparate()) {
                return "https://img.pddpic.com/a/i/6b92cbbd-2934-4d7b-adaa-ba16121bdbcc.png";
            }
            return com.xunmeng.pinduoduo.chat.messagebox.service.b.b().f(this.msgGroup);
        }
        String str = this.msgGroup;
        char c = 65535;
        int i = l.i(str);
        if (i != 48) {
            if (i != 49) {
                switch (i) {
                    case 53:
                        if (l.R(str, "5")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 54:
                        if (l.R(str, "6")) {
                            c = 3;
                            break;
                        }
                        break;
                    case SocialConsts.IUgcType.TOPIC /* 55 */:
                        if (l.R(str, "7")) {
                            c = 4;
                            break;
                        }
                        break;
                }
            } else if (l.R(str, "1")) {
                c = 1;
            }
        } else if (l.R(str, "0")) {
            c = 0;
        }
        if (c != 0) {
            if (c != 2) {
                if (c != 3) {
                    if (c == 4) {
                        return "https://img.pddpic.com/a/i/6b92cbbd-2934-4d7b-adaa-ba16121bdbcc.png";
                    }
                    return "https://img.pddpic.com/a/i/afc63ffe-2302-465b-9857-3cd00e9947c8.png";
                }
                return "https://img.pddpic.com/a/i/3ce4989b-2fa7-4b96-9962-443f160b008e.png";
            }
            return "https://img.pddpic.com/a/i/fe855b12-047e-4577-b8ed-d3d97d018cf5.png";
        } else if (!group0BoxSeparate()) {
            return "https://img.pddpic.com/a/i/6b92cbbd-2934-4d7b-adaa-ba16121bdbcc.png";
        } else {
            return "https://img.pddpic.com/a/i/500a0eb0-0bcb-498c-99ce-faeb8c59c2e0.png";
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getNickName() {
        if (com.xunmeng.pinduoduo.chat.messagebox.service.b.a()) {
            if (TextUtils.equals("0", this.msgGroup) && !group0BoxSeparate()) {
                return ImString.get(R.string.notification_type_order);
            }
            return com.xunmeng.pinduoduo.chat.messagebox.service.b.b().e(this.msgGroup);
        }
        String str = this.msgGroup;
        char c = 65535;
        int i = l.i(str);
        if (i != 48) {
            if (i != 49) {
                switch (i) {
                    case 53:
                        if (l.R(str, "5")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 54:
                        if (l.R(str, "6")) {
                            c = 3;
                            break;
                        }
                        break;
                    case SocialConsts.IUgcType.TOPIC /* 55 */:
                        if (l.R(str, "7")) {
                            c = 4;
                            break;
                        }
                        break;
                }
            } else if (l.R(str, "1")) {
                c = 1;
            }
        } else if (l.R(str, "0")) {
            c = 0;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            return com.pushsdk.a.d;
                        }
                        return ImString.get(R.string.app_chat_notification_type_logistics_assist);
                    }
                    return ImString.get(R.string.app_chat_notification_type_pdd_payment);
                }
                return ImString.get(R.string.app_chat_notification_type_brand_entry);
            }
            return ImString.get(R.string.notification_type_promotion);
        } else if (group0BoxSeparate()) {
            return ImString.get(R.string.app_chat_notification_type_order);
        } else {
            return ImString.get(R.string.notification_type_order);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getSummary() {
        if (super.getUpdateTime() > this.innerUpdateTime) {
            return super.getSummary();
        }
        if (TextUtils.equals(this.msgGroup, "7")) {
            return "[物流客服]" + this.innerSummary;
        }
        return this.innerSummary;
    }

    public String getTag() {
        if (com.xunmeng.pinduoduo.chat.messagebox.service.b.a()) {
            return com.xunmeng.pinduoduo.chat.messagebox.service.b.b().d(this.msgGroup);
        }
        return "官方";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public long getUpdateTime() {
        return Math.max(super.getUpdateTime(), this.innerUpdateTime);
    }

    public void setInnerDisplayTime(long j) {
        this.innerDisplayTime = j;
    }

    public void setInnerSummary(String str) {
        this.innerSummary = str;
    }

    public void setInnerUnreadCount(int i) {
        this.innerUnreadCount = i;
    }

    public void setInnerUpdateTime(long j) {
        this.innerUpdateTime = j;
    }

    public void setMentionId(String str) {
        this.mentionId = str;
    }

    public void setMentionText(String str) {
        this.mentionText = str;
    }

    public void setSetTopByUser(String str) {
        this.setTopByUser = str;
    }

    public int getConversationType() {
        return 2;
    }

    public long getInnerDisplayTime() {
        return this.innerDisplayTime;
    }

    public String getInnerSummary() {
        return this.innerSummary;
    }

    public int getInnerUnreadCount() {
        return this.innerUnreadCount;
    }

    public long getInnerUpdateTime() {
        return this.innerUpdateTime;
    }

    public String getMentionId() {
        return this.mentionId;
    }

    public String getMentionText() {
        return this.mentionText;
    }

    public String getMsgGroup() {
        return this.msgGroup;
    }

    public String getNotificationId() {
        return this.notificationId;
    }

    public String getSetTopByUser() {
        return this.setTopByUser;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getUid() {
        return this.msgGroup;
    }
}
