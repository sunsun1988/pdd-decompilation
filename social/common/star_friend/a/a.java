package com.xunmeng.pinduoduo.social.common.star_friend.a;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a extends com.xunmeng.pinduoduo.social.common.event.a implements c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public <T extends FriendInfo> void a(List<T> list) {
        try {
            b bVar = new b(this);
            bVar.h = JSONFormatUtils.fromJson2List(JSONFormatUtils.toJson(list), StarFriendEntity.class);
            com.xunmeng.pinduoduo.social.common.star_friend.c.a().c(bVar);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        try {
            b bVar = new b(this);
            bVar.i = Boolean.valueOf(z);
            com.xunmeng.pinduoduo.social.common.star_friend.c.a().c(bVar);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i) {
        super(i);
    }
}
