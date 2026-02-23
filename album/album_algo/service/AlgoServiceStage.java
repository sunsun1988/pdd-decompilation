package com.xunmeng.pinduoduo.album.album_algo.service;

import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.effect.e_component.report.BasicReportStage;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMember;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberNullValue;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberType;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportTransient;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AlgoServiceStage extends BasicReportStage {
    public static com.android.efix.a efixTag;
    @ReportTransient
    public long downloadEndTime;
    @ReportTransient
    public long downloadStartTime;
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("effect_name")
    public String effectName;
    @ReportTransient
    public long endTime;
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember(Consts.ERRPR_CODE)
    public int errorCode;
    @ReportMemberType(ReportMemberType.MemberType.STRING)
    @ReportMember(Consts.ERROR_MSG)
    public String errorMsg;
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("real_code")
    public int realCode;
    @ReportTransient
    public long requestEndTime;
    @ReportTransient
    public long requestStartTime;
    @ReportMemberNullValue("Result Not Set")
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("result_succeed")
    public Boolean resultSucceed;
    @ReportTransient
    public long startTime;
    @ReportMemberNullValue("Unknown")
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("save_type")
    public String type;
    @ReportTransient
    public long uploadEndTime;
    @ReportTransient
    public long uploadStartTime;

    @ReportMember("download_duration")
    private Long getDownloadDuration() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20058);
        if (c.f1422a) {
            return (Long) c.b;
        }
        long j = this.downloadEndTime;
        long j2 = this.downloadStartTime;
        if (j > j2) {
            return Long.valueOf(j - j2);
        }
        return null;
    }

    @ReportMember(Consts.DURATION)
    private Long getDuration() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20060);
        if (c.f1422a) {
            return (Long) c.b;
        }
        long j = this.endTime;
        long j2 = this.startTime;
        if (j > j2) {
            return Long.valueOf(j - j2);
        }
        return null;
    }

    @ReportMember("request_duration")
    private Long getRequestDuration() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20057);
        if (c.f1422a) {
            return (Long) c.b;
        }
        long j = this.requestEndTime;
        long j2 = this.requestStartTime;
        if (j > j2) {
            return Long.valueOf(j - j2);
        }
        return null;
    }

    @ReportMember("upload_duration")
    private Long getUploadDuration() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20056);
        if (c.f1422a) {
            return (Long) c.b;
        }
        long j = this.uploadEndTime;
        long j2 = this.uploadStartTime;
        if (j > j2) {
            return Long.valueOf(j - j2);
        }
        return null;
    }
}
