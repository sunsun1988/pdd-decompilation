package com.xunmeng.pinduoduo.chat.biz.recommend;

import android.content.Intent;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface ITimeRecommendService extends ModuleService {
    void jumpToTimeLineGoodsSelectPage(PDDFragment pDDFragment, boolean z, boolean z2, String str, Integer num);

    void onGoodsOrMallSelected(Intent intent, String str);
}
