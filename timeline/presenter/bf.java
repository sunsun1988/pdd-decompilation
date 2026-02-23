package com.xunmeng.pinduoduo.timeline.presenter;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.social.common.entity.HistoryEntranceInfo;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionABTriggerData;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentListData;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface bf extends com.aimi.android.common.mvp.a {
    void P(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list);

    void U(List<UgcEntity> list);

    void V(List<UgcOutBean> list);

    void W(JsonObject jsonObject);

    void X(MomentsListResponse momentsListResponse, boolean z, boolean z2, int i);

    void ab();

    void ac(MomentListData momentListData);

    void ae(boolean z);

    void ak(List<MomentAdditionModuleData> list, List<MomentAdditionABTriggerData> list2, Map<Integer, Integer> map, boolean z);

    void ap(List<MomentTemplateInfo> list);

    void ar(JsonObject jsonObject, HistoryEntranceInfo historyEntranceInfo);
}
