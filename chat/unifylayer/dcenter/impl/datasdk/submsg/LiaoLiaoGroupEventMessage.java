package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.GroupInstructInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LiaoLiaoGroupEventMessage extends DefaultMessage {
    private static Boolean setNewName;

    public static String getNameConcat(List<GroupInstructInfo.OperatorUser> list) {
        StringBuilder sb = new StringBuilder();
        String b = com.xunmeng.pinduoduo.timeline.extension.b.b.b();
        if (list != null) {
            int i = 0;
            while (true) {
                if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                    break;
                } else if (i >= 20) {
                    sb.append("等");
                    sb.append(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
                    sb.append("位好友");
                    break;
                } else {
                    if (TextUtils.equals(b, ((GroupInstructInfo.OperatorUser) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).user_id)) {
                        sb.append("、");
                        sb.append("你");
                    } else {
                        sb.append("、");
                        sb.append(((GroupInstructInfo.OperatorUser) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).name);
                    }
                    i++;
                }
            }
        }
        String sb2 = sb.toString();
        if (!TextUtils.isEmpty(sb2)) {
            sb2 = com.xunmeng.pinduoduo.aop_defensor.i.a(sb2, 1);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("你", sb2)) {
            return sb2;
        }
        return "\"" + sb2 + "\"";
    }

    public static List<GroupInstructInfo.OperatorUser> getOperateUserList(LstMessage lstMessage) {
        ArrayList arrayList = new ArrayList();
        if (lstMessage.getInfo() != null) {
            GroupInstructInfo groupInstructInfo = (GroupInstructInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), GroupInstructInfo.class);
            if (groupInstructInfo == null) {
                return arrayList;
            }
            swapSelfToFirstLocation(groupInstructInfo);
            setNewMemberName(groupInstructInfo, lstMessage.getTo().getUid());
            arrayList.add(groupInstructInfo.operator);
            if (groupInstructInfo.operated_users != null) {
                arrayList.addAll(groupInstructInfo.operated_users);
            }
        }
        return arrayList;
    }

    private static String getOperatorName(GroupInstructInfo.OperatorUser operatorUser) {
        if (operatorUser.is_me) {
            return "你";
        }
        return "\"" + operatorUser.name + "\"";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$swapSelfToFirstLocation$0$LiaoLiaoGroupEventMessage(String str, List list, GroupInstructInfo.OperatorUser operatorUser) {
        if (TextUtils.equals(str, operatorUser.user_id)) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(list, 0, operatorUser);
        } else {
            list.add(operatorUser);
        }
    }

    private static void setNewMemberName(GroupInstructInfo groupInstructInfo, final String str) {
        if (groupInstructInfo != null) {
            setNewMemberNameByUserId(str, groupInstructInfo.operator);
            m.b.i(groupInstructInfo.operated_users).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.m

                /* renamed from: a  reason: collision with root package name */
                private final String f13105a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    LiaoLiaoGroupEventMessage.setNewMemberNameByUserId(this.f13105a, (GroupInstructInfo.OperatorUser) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13105a = str;
                }
            });
        }
    }

    private static void swapSelfToFirstLocation(GroupInstructInfo groupInstructInfo) {
        if (groupInstructInfo != null) {
            final String b = com.xunmeng.pinduoduo.timeline.extension.b.b.b();
            final ArrayList arrayList = new ArrayList();
            m.b.i(groupInstructInfo.operated_users).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(b, arrayList) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.l

                /* renamed from: a  reason: collision with root package name */
                private final String f13104a;
                private final List b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    LiaoLiaoGroupEventMessage.lambda$swapSelfToFirstLocation$0$LiaoLiaoGroupEventMessage(this.f13104a, this.b, (GroupInstructInfo.OperatorUser) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13104a = b;
                    this.b = arrayList;
                }
            });
            groupInstructInfo.operated_users = arrayList;
        }
    }

    public static String getSummaryMsg(LstMessage lstMessage) {
        if (lstMessage.getInfo() != null) {
            GroupInstructInfo groupInstructInfo = (GroupInstructInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), GroupInstructInfo.class);
            if (groupInstructInfo == null || groupInstructInfo.need_show == 0) {
                return com.pushsdk.a.d;
            }
            swapSelfToFirstLocation(groupInstructInfo);
            setNewMemberName(groupInstructInfo, lstMessage.getTo().getUid());
            if (groupInstructInfo.state_type != 1 && groupInstructInfo.state_type != 3) {
                if (groupInstructInfo.state_type != 2 && groupInstructInfo.state_type != 4) {
                    if (groupInstructInfo.state_type == 6) {
                        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s将%s移出了群聊", "你", getNameConcat(groupInstructInfo.operated_users));
                    }
                    if (groupInstructInfo.state_type == 7) {
                        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s将%s移出了群聊", "\"" + groupInstructInfo.operator.name + "\"", "你");
                    } else if (groupInstructInfo.state_type == 8) {
                        return getNameConcat(Arrays.asList(groupInstructInfo.operator)) + "修改群名为\"" + groupInstructInfo.group_name + "\"";
                    } else if (groupInstructInfo.state_type == 9) {
                        return "你发起了群聊，仅需两步可邀请微信好友进群";
                    } else {
                        if (groupInstructInfo.state_type == 10) {
                            return com.xunmeng.pinduoduo.aop_defensor.h.h("%s通过%s分享的群口令加入群聊", getNameConcat(groupInstructInfo.operated_users), getOperatorName(groupInstructInfo.operator));
                        }
                        if (groupInstructInfo.state_type == 11) {
                            return com.xunmeng.pinduoduo.aop_defensor.h.h("%s通过%s分享的群口令加入群聊，你也可以邀请微信好友进群", getNameConcat(groupInstructInfo.operated_users), getOperatorName(groupInstructInfo.operator));
                        }
                        if (groupInstructInfo.state_type == 12) {
                            return "欢迎回到群聊";
                        }
                        if (groupInstructInfo.state_type == 14) {
                            return com.xunmeng.pinduoduo.aop_defensor.h.h("%s身份未经核实，请注意隐私安全", getNameConcat(groupInstructInfo.operated_users));
                        }
                        if (groupInstructInfo.state_type == 13) {
                            return "该群聊存在风险，进行转账、汇款等资金往来时，请务必核实对方真实身份";
                        }
                        if (groupInstructInfo.state_type == 15) {
                            return com.xunmeng.pinduoduo.aop_defensor.h.h("你已经屏蔽了%s的消息，你需要将上述联系人解除屏蔽才能邀请其加入群聊", getNameConcat(groupInstructInfo.operated_users));
                        }
                        if (groupInstructInfo.state_type == 16) {
                            return com.xunmeng.pinduoduo.aop_defensor.h.h("你已经拉黑了%s，你需要将上述联系人解除黑名单后才能邀请其加入群聊", getNameConcat(groupInstructInfo.operated_users));
                        }
                        if (groupInstructInfo.state_type == 17) {
                            return com.xunmeng.pinduoduo.aop_defensor.h.h("你和%s不是好友关系，无法邀请上述联系人加入群聊", getNameConcat(groupInstructInfo.operated_users));
                        }
                        if (groupInstructInfo.state_type == 18) {
                            return com.xunmeng.pinduoduo.aop_defensor.h.h("%s拒绝加入群聊", getNameConcat(groupInstructInfo.operated_users));
                        }
                        if (groupInstructInfo.state_type == 19) {
                            return "此群已被解散";
                        }
                    }
                } else {
                    return com.xunmeng.pinduoduo.aop_defensor.h.h("%s邀请%s加入了群聊，可邀请更多好友进群", "\"" + groupInstructInfo.operator.name + "\"", getNameConcat(groupInstructInfo.operated_users));
                }
            } else {
                return com.xunmeng.pinduoduo.aop_defensor.h.h("%s邀请%s加入了群聊，可邀请更多好友进群", "你", getNameConcat(groupInstructInfo.operated_users));
            }
        }
        return ImString.get(R.string.app_chat_type_not_support);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setNewMemberNameByUserId(String str, GroupInstructInfo.OperatorUser operatorUser) {
        List<UserInfo> a2;
        final String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        aa aaVar = (aa) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(h)).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(h) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.n

            /* renamed from: a  reason: collision with root package name */
            private final String f13106a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                aa userService;
                userService = ((ISDKOpenPoint) obj).getUserService(this.f13106a);
                return userService;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13106a = h;
            }
        }).b();
        if (aaVar != null && (a2 = aaVar.a(Arrays.asList(operatorUser.user_id))) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(a2) > 0) {
            operatorUser.name = ((UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, 0)).getDisplayName();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public boolean showNameOnConversation() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public boolean showUnread() {
        return false;
    }
}
