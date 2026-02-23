package com.xunmeng.pinduoduo.chat.biz.report;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.chat.api.service.IChatReportService;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatReportServiceImpl implements IChatReportService {
    @Override // com.xunmeng.pinduoduo.chat.api.service.IChatReportService
    public void reportGlobalNotificationGetNullActivity(Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(b.a("30007")).o(34).B(map).F());
    }
}
