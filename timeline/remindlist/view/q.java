package com.xunmeng.pinduoduo.timeline.remindlist.view;

import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindResp;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindUpdateResp;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface q extends com.aimi.android.common.mvp.a {
    void M(int i, RemindResp remindResp, int i2);

    void Y(int i, RemindResp remindResp, int i2);

    void Z(RemindUpdateResp remindUpdateResp);

    void aa(List<MomentTemplateInfo> list);
}
