package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ay extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("forward", getValue("direction"))) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.chat_update_app_action_not_support), 17);
            return;
        }
        String value = getValue("web_key");
        if (value.endsWith("/?") && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_navigate_web_key_5050", true)) {
            com.xunmeng.pinduoduo.chat.foundation.utils.d.k(aVar.e(), com.xunmeng.pinduoduo.aop_defensor.i.b(value, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(value) - 2));
        } else if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_navigate_ignore_url_parse_5530", true) && !TextUtils.isEmpty(getValue("native_key"))) {
            ForwardProps forwardProps = new ForwardProps(value + ".html?" + getValue("search"));
            forwardProps.setType(getValue("native_key"));
            if (!TextUtils.isEmpty(getValue("search"))) {
                forwardProps.setProps(com.xunmeng.pinduoduo.chat.foundation.utils.d.m(getValue("search")).toString());
            }
            com.xunmeng.pinduoduo.router.e.a(aVar.e(), forwardProps, null);
        } else {
            RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(aVar.e(), value + ".html?" + getValue("search")));
        }
    }
}
