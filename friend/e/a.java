package com.xunmeng.pinduoduo.friend.e;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends com.xunmeng.pinduoduo.social.common.event.a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(FriendInfo friendInfo) {
        try {
            com.xunmeng.pinduoduo.social.common.event.c.a().c(new com.xunmeng.pinduoduo.social.common.event.b(this, new JSONObject(JSONFormatUtils.toJson(friendInfo))));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i) {
        super(i);
    }
}
