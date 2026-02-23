package com.xunmeng.pinduoduo.chat.timeline.video;

import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.helper.IChatGlobalService;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatSoundVideoPrepareService implements IChatGlobalService {
    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.helper.IChatGlobalService
    public void prepare(String str, Message message, g<Message> gVar) {
        if (gVar != null) {
            gVar.b("-1", null);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.helper.IChatGlobalService
    public String parseSummary(LstMessage lstMessage) {
        if (lstMessage.getType() == 57) {
            return ImString.getString((int) R.string.app_timeline_chat_sound_video_summary);
        }
        return null;
    }
}
