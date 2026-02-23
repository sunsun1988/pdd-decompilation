package com.xunmeng.pinduoduo.mall.r;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends Trackable<MallCommentInfoEntity.AppendEntity> {
    public void a(Context context, Map<String, String> map) {
        super.track();
        NewEventTrackerUtils.with(context).pageElSn(1204947).append(map).impr().track();
    }

    public a(MallCommentInfoEntity.AppendEntity appendEntity) {
        super(appendEntity);
    }
}
