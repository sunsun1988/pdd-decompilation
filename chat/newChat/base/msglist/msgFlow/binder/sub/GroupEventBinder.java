package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.GroupInstructInfo;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bk;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GroupEventBinder extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<GroupEventViewHolder> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class GroupEventViewHolder extends BaseViewHolder {
        private bk shareViewHolder;

        public GroupEventViewHolder(MessageFlowProps messageFlowProps, View view) {
            super(messageFlowProps, view);
            bk bkVar = new bk();
            this.shareViewHolder = bkVar;
            bkVar.a(this.itemView, 2);
        }

        public void bindData(Message message, LstMessage lstMessage) {
            this.shareViewHolder.b(message, 2, new bk.b() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.GroupEventBinder.GroupEventViewHolder.1
                @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bk.b
                public void b(View view, GroupInstructInfo.OperatorUser operatorUser) {
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_nav_to_profile_6040", false)) {
                        GroupEventBinder.this.u(operatorUser.user_id, operatorUser.name, com.pushsdk.a.d);
                    }
                }
            });
        }
    }

    public void u(String str, String str2, String str3) {
        String str4;
        JSONObject jSONObject = new JSONObject();
        Group o = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.f.identifier).o(this.f.pageProps.uid);
        try {
            jSONObject.put("other_scid", str);
            jSONObject.put("display_name", str2);
            jSONObject.put("avatar", str3);
            jSONObject.put("soc_from", "10109");
            String str5 = com.pushsdk.a.d;
            if (o != null) {
                str4 = o.getGroupName();
            } else {
                str4 = com.pushsdk.a.d;
            }
            jSONObject.put("chat_group_name", str4);
            if (o != null) {
                str5 = o.getGroupId();
            }
            jSONObject.put("chat_group_id", str5);
            com.xunmeng.pinduoduo.social.common.b.f(this.f.pageProps.fragment.getContext(), jSONObject);
        } catch (JSONException e) {
            PLog.logE("GroupEventBinder", e.getMessage(), "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<GroupEventViewHolder> asVar, Message message, int i) {
        asVar.o().bindData(message, message.getLstMessage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public GroupEventViewHolder n(ViewGroup viewGroup, int i) {
        return new GroupEventViewHolder(this.f, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0113, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int m(Message message) {
        return 2;
    }
}
