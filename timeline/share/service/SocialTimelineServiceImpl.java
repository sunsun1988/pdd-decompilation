package com.xunmeng.pinduoduo.timeline.share.service;

import android.content.Context;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.interfaces.c;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SocialTimelineServiceImpl implements ISocialTimelineService {
    @Override // com.xunmeng.pinduoduo.timeline.share.service.ISocialTimelineService
    public void showChatShareDialog(Context context, List<User> list, JSONObject jSONObject, c<JSONObject> cVar) {
        com.xunmeng.pinduoduo.timeline.share.a aVar = new com.xunmeng.pinduoduo.timeline.share.a(context, list, jSONObject, cVar);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.share.a_5");
        aVar.show();
    }
}
