package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends a<Conversation> {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.xunmeng.pinduoduo.base.fragment.BaseFragment r9) {
        /*
            r8 = this;
            T r0 = r8.t
            if (r0 != 0) goto L5
            return
        L5:
            T r0 = r8.t
            boolean r0 = r0 instanceof com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DarenConversation
            java.lang.String r1 = "type"
            java.lang.String r2 = "unread_count"
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L5b
            com.xunmeng.pinduoduo.chat.service.live.f r0 = com.xunmeng.pinduoduo.chat.service.live.f.b()
            T r5 = r8.t
            com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation r5 = (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation) r5
            java.lang.String r5 = r5.getUid()
            boolean r0 = r0.h(r5)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r9)
            r5 = 2008214(0x1ea496, float:2.814107E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.pageElSn(r5)
            T r5 = r8.t
            com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation r5 = (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation) r5
            int r5 = r5.getRemindType()
            if (r5 != r4) goto L37
            r3 = 1
        L37:
            java.lang.String r5 = "shield_conversation"
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r5, r3)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r1, r4)
            java.lang.String r1 = "live_video"
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r1, r0)
            T r0 = r8.t
            com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation r0 = (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation) r0
            int r0 = r0.getAllUnreadCount()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r2, r0)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.impr()
            r9.track()
            goto Lb5
        L5b:
            T r0 = r8.t
            com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation r0 = (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation) r0
            java.lang.String r0 = r0.getUid()
            T r5 = r8.t
            boolean r5 = r5 instanceof com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsConversation
            r6 = 4376506(0x42c7ba, float:6.132791E-39)
            if (r5 == 0) goto L6f
            java.lang.String r5 = "scid"
            goto L80
        L6f:
            T r5 = r8.t
            boolean r5 = r5 instanceof com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsGroupConversation
            if (r5 == 0) goto L7d
            java.lang.String r0 = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group.encryptId(r0)
            java.lang.String r5 = "scgid"
            r7 = 1
            goto L81
        L7d:
            java.lang.String r5 = ""
            r6 = 0
        L80:
            r7 = 0
        L81:
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils.with(r9)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.pageElSn(r6)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r5, r0)
            T r0 = r8.t
            com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation r0 = (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation) r0
            int r0 = r0.getAllUnreadCount()
            if (r0 <= 0) goto L98
            r3 = 1
        L98:
            java.lang.String r0 = "state"
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r0, r3)
            T r0 = r8.t
            com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation r0 = (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation) r0
            int r0 = r0.getAllUnreadCount()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r2, r0)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.append(r1, r7)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r9 = r9.impr()
            r9.track()
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.d.b(com.xunmeng.pinduoduo.base.fragment.BaseFragment):void");
    }

    public d(Conversation conversation) {
        super(conversation);
    }
}
