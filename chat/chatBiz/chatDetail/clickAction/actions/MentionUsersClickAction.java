package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MentionUsersClickAction extends e {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class MentionUserParams {
        public List<String> scid_list;
        public String text;
        public List<String> welcome_text;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        JsonObject params = getParams();
        if (params != null) {
            MentionUserParams mentionUserParams = (MentionUserParams) com.xunmeng.pinduoduo.chat.api.foundation.f.d(params, MentionUserParams.class);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_exe_mention_user_click_action_5830", true)) {
                Group o = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(dVar.k).o(message.getTo());
                if (o != null && com.xunmeng.pinduoduo.chat.base.c.b.b(o.getGroupMembers())) {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_group_dissolved));
                    return true;
                }
                dVar.j(Event.obtain("input_panel_input_at_text_clear_old_text", mentionUserParams));
            }
        }
        return true;
    }
}
