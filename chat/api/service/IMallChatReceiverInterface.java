package com.xunmeng.pinduoduo.chat.api.service;

import com.xunmeng.router.ModuleService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IMallChatReceiverInterface extends ModuleService {
    List<String> getMessages();

    void setMsgGlobalReceiver(d dVar);
}
