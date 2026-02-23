package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.chat.biz.highlayer.HighLayerJumpEntity;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class dw extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        HighLayerJumpEntity highLayerJumpEntity = (HighLayerJumpEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.d(getParams(), HighLayerJumpEntity.class);
        if (aVar.f9893a instanceof PDDFragment) {
            com.xunmeng.pinduoduo.chat.biz.highlayer.a.c(highLayerJumpEntity, (PDDFragment) aVar.f9893a, aVar, message);
        }
    }
}
