package com.xunmeng.pinduoduo.chat.newChat.liaoliao;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService;
import com.xunmeng.pinduoduo.chat.api.service.message.SearchResultEntity;
import com.xunmeng.pinduoduo.chat.api.service.message.UserInfoEntity;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.af;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.GroupMemberServiceImpl;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.MallRecordInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.LogisticsConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsGroupConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MessageExternalServiceImpl implements IMsgExternalService {
    public static com.android.efix.a efixTag;

    private synchronized boolean check() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21640);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        } else if (!com.aimi.android.common.auth.b.K()) {
            return false;
        } else {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            return true;
        }
    }

    private void create(final List<String> list, final String str, final String str2, final String str3, final String str4, final com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, str, str2, str3, str4, gVar}, this, efixTag, false, 21646).f1422a) {
            return;
        }
        final String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(6).i();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageExternalServiceImpl#create", new Runnable(this, i, list, str, str3, str4, gVar, str2) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.a

            /* renamed from: a  reason: collision with root package name */
            private final MessageExternalServiceImpl f12755a;
            private final String b;
            private final List c;
            private final String d;
            private final String e;
            private final String f;
            private final com.xunmeng.pinduoduo.chat.api.foundation.g g;
            private final String h;

            @Override // java.lang.Runnable
            public void run() {
                this.f12755a.lambda$create$0$MessageExternalServiceImpl(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12755a = this;
                this.b = i;
                this.c = list;
                this.d = str;
                this.e = str3;
                this.f = str4;
                this.g = gVar;
                this.h = str2;
            }
        });
    }

    private List<Conversation> filteredInvalidConv(List<Conversation> list, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 21657);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (z) {
            return list;
        }
        return m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.p

            /* renamed from: a  reason: collision with root package name */
            private final MessageExternalServiceImpl f12770a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12770a.bridge$lambda$0$MessageExternalServiceImpl((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12770a = this;
            }
        }).k();
    }

    private List<ConversationEntity> getGroupConversationList(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 21656);
        if (c.f1422a) {
            return (List) c.b;
        }
        String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(6).i();
        List<Conversation> filteredInvalidConv = filteredInvalidConv(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(i).k(), z);
        refreshConversationList(filteredInvalidConv);
        final List<ConversationEntity> convEntityList = toConvEntityList(filteredInvalidConv);
        m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(i).k()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(convEntityList) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.o

            /* renamed from: a  reason: collision with root package name */
            private final List f12769a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                m.b.i(this.f12769a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((Group) obj) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.f

                    /* renamed from: a  reason: collision with root package name */
                    private final Group f12760a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj2) {
                        MessageExternalServiceImpl.lambda$getGroupConversationList$10$MessageExternalServiceImpl(this.f12760a, (ConversationEntity) obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12760a = r1;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12769a = convEntityList;
            }
        });
        return convEntityList;
    }

    private List<ConversationEntity> getLogisticsConversation() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21660);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (com.xunmeng.pinduoduo.chat.base.c.a.j()) {
            List<Conversation> k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(7).i()).k();
            if (!com.xunmeng.pinduoduo.chat.base.c.b.b(k)) {
                Conversation conversation = (Conversation) com.xunmeng.pinduoduo.aop_defensor.l.y(k, 0);
                conversation.setLogo("https://funimg.pddpic.com/after_sale/2020-12-22/f68c6bf7-5d5d-48a5-8b9b-374a7a25fbae.png");
                conversation.setNickName("物流客服");
                com.xunmeng.pinduoduo.aop_defensor.l.I(conversation.getExt(), "app_timeline_display_name_pinyin", "[{\"isChinese\":true,\"pinyin\":[\"wu\"]},{\"isChinese\":true,\"pinyin\":[\"liu\"]},{\"isChinese\":true,\"pinyin\":[\"ke\"]},{\"isChinese\":true,\"pinyin\":[\"fu\"]}]");
                return toConvEntityList(Collections.singletonList(conversation));
            }
            return null;
        }
        return null;
    }

    private List<ConversationEntity> getMallConversationList(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 21659);
        if (c.f1422a) {
            return (List) c.b;
        }
        String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i();
        List<Conversation> k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(i).k();
        final List<MallRecordInfo> g = com.xunmeng.pinduoduo.chat.mallsdk.i.a(i).e().g(m.b.i(k).n(q.f12771a).k());
        m.b.i(k).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(g) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.r

            /* renamed from: a  reason: collision with root package name */
            private final List f12780a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                m.b.i(this.f12780a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((Conversation) obj) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.e

                    /* renamed from: a  reason: collision with root package name */
                    private final Conversation f12759a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj2) {
                        MessageExternalServiceImpl.lambda$getMallConversationList$13$MessageExternalServiceImpl(this.f12759a, (MallRecordInfo) obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12759a = r1;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12780a = g;
            }
        });
        if (z) {
            k = m.b.i(k).o(s.f12781a).k();
        }
        return toConvEntityList(k);
    }

    private List<ConversationEntity> getSingleConversationList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21655);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<Conversation> k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(1).i()).k();
        refreshConversationList(k);
        return toConvEntityList(k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$getMallConversationList$13$MessageExternalServiceImpl(Conversation conversation, MallRecordInfo mallRecordInfo) {
        if (TextUtils.equals(((MConversation) conversation).getMallId(com.aimi.android.common.auth.b.g()), mallRecordInfo.getMallId())) {
            conversation.setNickName(mallRecordInfo.getMallName());
            conversation.setLogo(mallRecordInfo.getMallAvatar());
        }
    }

    private void refreshConversationList(final List<Conversation> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, efixTag, false, 21661).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageExternalServiceImpl#refreshConversationList", new Runnable(list) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.t

                /* renamed from: a  reason: collision with root package name */
                private final List f12782a;

                @Override // java.lang.Runnable
                public void run() {
                    m.a.a(af.b(((Conversation) com.xunmeng.pinduoduo.aop_defensor.l.y(r0, 0)).getIdentifier())).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this.f12782a) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.d

                        /* renamed from: a  reason: collision with root package name */
                        private final List f12758a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) obj).d(this.f12758a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12758a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12782a = list;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: selfInGroupConv */
    public boolean bridge$lambda$0$MessageExternalServiceImpl(Conversation conversation) {
        Object h;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{conversation}, this, efixTag, false, 21658);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return conversation == null || (h = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "is_self_in_group")) == null || !TextUtils.equals(String.valueOf(h), "false");
    }

    public static ConversationEntity toConvEntity(Conversation conversation) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{conversation}, null, efixTag, true, 21662);
        if (c.f1422a) {
            return (ConversationEntity) c.b;
        }
        if (conversation == null) {
            return null;
        }
        ConversationEntity conversationEntity = new ConversationEntity();
        if (conversation instanceof MomentsConversation) {
            conversationEntity.setType(0);
        } else if (conversation instanceof MomentsGroupConversation) {
            conversationEntity.setType(1);
        } else if (conversation instanceof MConversation) {
            if (((MConversation) conversation).isOfficial()) {
                conversationEntity.setType(4);
            } else {
                conversationEntity.setType(3);
            }
        } else if (conversation instanceof LogisticsConversation) {
            conversationEntity.setType(5);
        }
        conversationEntity.setUid(conversation.getUid());
        conversationEntity.setLogo(conversation.getLogo());
        conversationEntity.setNickName(conversation.getNickName());
        conversationEntity.setUpdateTime(conversation.getUpdateTime());
        conversationEntity.setTop(conversation.isTop());
        conversationEntity.setPinyin((String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "app_timeline_display_name_pinyin"));
        return conversationEntity;
    }

    public static List<ConversationEntity> toConvEntityList(List<Conversation> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, efixTag, true, 21663);
        if (c.f1422a) {
            return (List) c.b;
        }
        return m.b.i(list).n(c.f12757a).k();
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void createGroup(List<String> list, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, gVar}, this, efixTag, false, 21641).f1422a) {
            return;
        }
        createGroup(list, com.pushsdk.a.d, com.pushsdk.a.d, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void createGroup(List<String> list, String str, String str2, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, str, str2, gVar}, this, efixTag, false, 21642).f1422a) {
            return;
        }
        create(list, str, str2, com.pushsdk.a.d, com.pushsdk.a.d, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void createGroup(List<String> list, String str, String str2, String str3, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, str, str2, str3, gVar}, this, efixTag, false, 21643).f1422a) {
            return;
        }
        create(list, str, str2, str3, com.pushsdk.a.d, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void createGroup(List<String> list, String str, String str2, String str3, String str4, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (com.android.efix.d.c(new Object[]{list, str, str2, str3, str4, gVar}, this, efixTag, false, 21644).f1422a) {
            return;
        }
        create(list, str, str2, str3, str4, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void createGroupAndCode(com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
        if (com.android.efix.d.c(new Object[]{gVar}, this, efixTag, false, 21664).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.api.service.message.a.a(this, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void createGroupResult(final List<String> list, final com.xunmeng.pinduoduo.chat.api.foundation.g<String> gVar) {
        if (com.android.efix.d.c(new Object[]{list, gVar}, this, efixTag, false, 21647).f1422a) {
            return;
        }
        final String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(6).i();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "createGroupResult", new Runnable(this, i, list, gVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.b

            /* renamed from: a  reason: collision with root package name */
            private final MessageExternalServiceImpl f12756a;
            private final String b;
            private final List c;
            private final com.xunmeng.pinduoduo.chat.api.foundation.g d;

            @Override // java.lang.Runnable
            public void run() {
                this.f12756a.lambda$createGroupResult$1$MessageExternalServiceImpl(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12756a = this;
                this.b = i;
                this.c = list;
                this.d = gVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public String decryptGroupId(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 21654);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!com.aimi.android.common.auth.b.K()) {
            return str;
        }
        return com.xunmeng.pinduoduo.chat.api.utils.a.d(str, com.xunmeng.pinduoduo.timeline.extension.b.b.b(), new String(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}));
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public String encryptGroupId(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 21653);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!com.aimi.android.common.auth.b.K()) {
            return str;
        }
        return com.xunmeng.pinduoduo.chat.api.utils.a.e(str, com.xunmeng.pinduoduo.timeline.extension.b.b.b(), new String(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}));
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public List<ConversationEntity> getConversationList(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 21648);
        if (c.f1422a) {
            return (List) c.b;
        }
        return getConversationList(i, false);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public List<ConversationEntity> getConversationList(int i, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 21649);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (!check()) {
            return new ArrayList();
        }
        if (i == 0) {
            return getSingleConversationList();
        }
        if (i == 1) {
            return getGroupConversationList(z);
        }
        if (i == 2) {
            ArrayList arrayList = new ArrayList();
            List<ConversationEntity> singleConversationList = getSingleConversationList();
            List<ConversationEntity> groupConversationList = getGroupConversationList(z);
            if (singleConversationList != null) {
                arrayList.addAll(singleConversationList);
            }
            if (groupConversationList != null) {
                arrayList.addAll(groupConversationList);
            }
            return arrayList;
        } else if (i == 3) {
            return getMallConversationList(true);
        } else {
            if (i == 4) {
                ArrayList arrayList2 = new ArrayList();
                List<ConversationEntity> singleConversationList2 = getSingleConversationList();
                List<ConversationEntity> groupConversationList2 = getGroupConversationList(z);
                List<ConversationEntity> mallConversationList = getMallConversationList(true);
                if (singleConversationList2 != null) {
                    arrayList2.addAll(singleConversationList2);
                }
                if (groupConversationList2 != null) {
                    arrayList2.addAll(groupConversationList2);
                }
                if (mallConversationList != null) {
                    arrayList2.addAll(mallConversationList);
                }
                return arrayList2;
            } else if (i == 5) {
                ArrayList arrayList3 = new ArrayList();
                List<ConversationEntity> singleConversationList3 = getSingleConversationList();
                List<ConversationEntity> mallConversationList2 = getMallConversationList(!com.xunmeng.pinduoduo.chat.base.c.a.j());
                List<ConversationEntity> logisticsConversation = getLogisticsConversation();
                if (singleConversationList3 != null) {
                    arrayList3.addAll(singleConversationList3);
                }
                if (mallConversationList2 != null) {
                    arrayList3.addAll(mallConversationList2);
                }
                if (logisticsConversation != null) {
                    arrayList3.addAll(logisticsConversation);
                }
                return arrayList3;
            } else {
                return new ArrayList();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void queryGroupMember(final String str, final com.xunmeng.pinduoduo.chat.api.foundation.c<List<SearchResultEntity>> cVar) {
        if (com.android.efix.d.c(new Object[]{str, cVar}, this, efixTag, false, 21650).f1422a) {
            return;
        }
        final String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageExternalServiceImpl#queryGroupMember", new Runnable(this, h, str, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.m

            /* renamed from: a  reason: collision with root package name */
            private final MessageExternalServiceImpl f12767a;
            private final String b;
            private final String c;
            private final com.xunmeng.pinduoduo.chat.api.foundation.c d;

            @Override // java.lang.Runnable
            public void run() {
                this.f12767a.lambda$queryGroupMember$7$MessageExternalServiceImpl(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12767a = this;
                this.b = h;
                this.c = str;
                this.d = cVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService
    public void refreshUserInfo(final List<UserInfoEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, efixTag, false, 21651).f1422a) {
            return;
        }
        final String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageExternalServiceImpl#refreshUserInfo", new Runnable(this, list, h) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.n

            /* renamed from: a  reason: collision with root package name */
            private final MessageExternalServiceImpl f12768a;
            private final List b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                this.f12768a.lambda$refreshUserInfo$9$MessageExternalServiceImpl(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12768a = this;
                this.b = list;
                this.c = h;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$getMallConversationList$15$MessageExternalServiceImpl(Conversation conversation) {
        if (conversation instanceof MConversation) {
            return !((MConversation) conversation).isOfficial();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$queryGroupMember$4$MessageExternalServiceImpl(SearchResultEntity searchResultEntity, Group group) {
        if (TextUtils.equals(searchResultEntity.entity.getUid(), group.getGroupId())) {
            searchResultEntity.entity.setGroupNum(com.xunmeng.pinduoduo.aop_defensor.l.u(group.getGroupMembers()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SearchResultEntity lambda$queryGroupMember$5$MessageExternalServiceImpl(List list, GroupMemberServiceImpl.SearchResult searchResult) {
        final SearchResultEntity searchResultEntity = new SearchResultEntity();
        searchResultEntity.entity = toConvEntity(searchResult.conversation);
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(searchResultEntity) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.l

            /* renamed from: a  reason: collision with root package name */
            private final SearchResultEntity f12766a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                MessageExternalServiceImpl.lambda$queryGroupMember$4$MessageExternalServiceImpl(this.f12766a, (Group) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12766a = searchResultEntity;
            }
        });
        searchResultEntity.matchPosition = searchResult.matchPosition;
        searchResultEntity.name = searchResult.name;
        searchResultEntity.uid = searchResult.uid;
        return searchResultEntity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ UserInfo lambda$refreshUserInfo$8$MessageExternalServiceImpl(UserInfoEntity userInfoEntity) {
        UserInfo userInfo = new UserInfo();
        userInfo.setUid(userInfoEntity.getUid());
        userInfo.setNickname(userInfoEntity.getNickName());
        userInfo.setRemarkName(userInfoEntity.getRemarkName());
        userInfo.setNickNamePinyin(userInfoEntity.getNickNamePinyin());
        userInfo.setPinyin(userInfoEntity.getRemarkNamePinyin());
        return userInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$queryGroupMember$3$MessageExternalServiceImpl(GroupMemberServiceImpl.SearchResult searchResult) {
        return bridge$lambda$0$MessageExternalServiceImpl(searchResult.conversation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$getGroupConversationList$10$MessageExternalServiceImpl(Group group, ConversationEntity conversationEntity) {
        if (TextUtils.equals(conversationEntity.getUid(), group.getGroupId())) {
            conversationEntity.setGroupNum(com.xunmeng.pinduoduo.aop_defensor.l.u(group.getGroupMembers()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$create$0$MessageExternalServiceImpl(String str, List list, String str2, String str3, String str4, final com.xunmeng.pinduoduo.chat.api.foundation.g gVar, final String str5) {
        if (!check()) {
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(str).q(list, str2, str3, str4, new com.xunmeng.pinduoduo.chat.api.foundation.g<String>() { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.MessageExternalServiceImpl.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str6, Object obj) {
                com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                if (gVar2 != null) {
                    gVar2.b(str6, obj);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: f */
            public void a(String str6) {
                if (!TextUtils.isEmpty(str6)) {
                    com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                    if (gVar2 != null) {
                        gVar2.a(true);
                    }
                    com.xunmeng.pinduoduo.chat.chatBiz.a.a.f("pdd_chat_setting");
                    com.xunmeng.pinduoduo.chat.chatBiz.a.a.f("pdd_moments_chat_new");
                    ForwardProps forwardProps = new ForwardProps("moments_group_chat.html");
                    forwardProps.setType("moments_group_chat");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("group_id", str6);
                        if (!TextUtils.isEmpty(str5)) {
                            jSONObject.put("back_url", str5);
                        }
                    } catch (Exception e) {
                        PLog.logE("MessageExternalServiceImpl", Log.getStackTraceString(e), "0");
                    }
                    forwardProps.setProps(jSONObject.toString());
                    com.xunmeng.pinduoduo.router.e.a(NewBaseApplication.getContext(), forwardProps, null);
                    return;
                }
                com.xunmeng.pinduoduo.chat.api.foundation.g gVar3 = gVar;
                if (gVar3 != null) {
                    gVar3.b("groupId empty", null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createGroupResult$1$MessageExternalServiceImpl(final String str, List list, final com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
        if (!check()) {
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(str).q(list, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, new com.xunmeng.pinduoduo.chat.api.foundation.g<String>() { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.MessageExternalServiceImpl.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str2, Object obj) {
                com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                if (gVar2 != null) {
                    gVar2.b(str2, obj);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: f */
            public void a(final String str2) {
                if (!TextUtils.isEmpty(str2)) {
                    com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(str).m(str2, new com.xunmeng.pinduoduo.chat.api.foundation.g<GetGroupInfoHttpCall.GroupInfoResponse>() { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.MessageExternalServiceImpl.2.1
                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                        public void b(String str3, Object obj) {
                            if (gVar != null) {
                                gVar.b("groupId empty", null);
                            }
                        }

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                        /* renamed from: e */
                        public void a(GetGroupInfoHttpCall.GroupInfoResponse groupInfoResponse) {
                            if (com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(str).l(str2) == null) {
                                Conversation createConv = Conversation.createConv(str);
                                createConv.setUid(str2);
                                createConv.setLastMessageStatus(1);
                                if (groupInfoResponse != null) {
                                    createConv.setNickName(groupInfoResponse.groupName);
                                    createConv.setLogo(groupInfoResponse.avatar);
                                }
                                com.xunmeng.pinduoduo.aop_defensor.l.I(createConv.getExt(), "is_self_in_group", true);
                                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(str).o(createConv);
                            }
                            if (gVar != null) {
                                gVar.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(groupInfoResponse));
                            }
                        }
                    });
                    return;
                }
                com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                if (gVar2 != null) {
                    gVar2.b("groupId empty", null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$queryGroupMember$6$MessageExternalServiceImpl(String str, com.xunmeng.pinduoduo.chat.api.foundation.c cVar, List list) {
        final List<Group> p = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(str).p(m.b.i(list).n(i.f12763a).k());
        cVar.accept(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.j

            /* renamed from: a  reason: collision with root package name */
            private final MessageExternalServiceImpl f12764a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12764a.lambda$queryGroupMember$3$MessageExternalServiceImpl((GroupMemberServiceImpl.SearchResult) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12764a = this;
            }
        }).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(p) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.k

            /* renamed from: a  reason: collision with root package name */
            private final List f12765a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return MessageExternalServiceImpl.lambda$queryGroupMember$5$MessageExternalServiceImpl(this.f12765a, (GroupMemberServiceImpl.SearchResult) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12765a = p;
            }
        }).k());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$queryGroupMember$7$MessageExternalServiceImpl(final String str, String str2, final com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
        if (!check()) {
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.d(str).n(str2, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.liaoliao.h

            /* renamed from: a  reason: collision with root package name */
            private final MessageExternalServiceImpl f12762a;
            private final String b;
            private final com.xunmeng.pinduoduo.chat.api.foundation.c c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12762a.lambda$queryGroupMember$6$MessageExternalServiceImpl(this.b, this.c, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12762a = this;
                this.b = str;
                this.c = cVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$refreshUserInfo$9$MessageExternalServiceImpl(List list, String str) {
        if (check() && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.d(str).m(m.b.i(list).n(g.f12761a).k());
        }
    }
}
