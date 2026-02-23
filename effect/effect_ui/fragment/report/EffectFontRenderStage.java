package com.xunmeng.pinduoduo.effect.effect_ui.fragment.report;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect.e_component.report.BasicReportStage;
import com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportGroupId;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMember;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberNullValue;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberType;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportTransient;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
@ReportGroupId(70106)
/* loaded from: classes.dex */
public class EffectFontRenderStage extends BasicReportStage {
    @ReportMemberNullValue("Unknown")
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("event_id")
    public String event_id;
    @ReportTransient
    public long renderFinishTime;
    @ReportTransient
    public long renderStartTime;
    @ReportMemberNullValue("Unknown")
    @ReportMemberType(ReportMemberType.MemberType.STRING)
    @ReportMember(PayChannel.IconContentVO.TYPE_TEXT)
    public String text;

    @ReportMember("text_num")
    public int getTextNum() {
        if (!TextUtils.isEmpty(this.text)) {
            return l.m(this.text);
        }
        return 0;
    }

    @ReportMember("totalRenderTime")
    public Float getTotalRenderTime() {
        long j = this.renderFinishTime;
        long j2 = this.renderStartTime;
        if (j > j2 && j2 > 0) {
            return Float.valueOf((float) (j - j2));
        }
        return Float.valueOf(0.0f);
    }

    public EffectFontRenderStage(ReportStageOwner reportStageOwner) {
        super(reportStageOwner);
    }
}
