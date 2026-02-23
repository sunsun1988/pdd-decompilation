package com.xunmeng.pinduoduo.effect.effect_ui.mosaic.report;

import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.effect.e_component.report.BasicReportStage;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMember;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberNullValue;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberType;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportTransient;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class MosaicParseReportStage extends BasicReportStage {
    @ReportMemberNullValue("unset")
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("biz_type")
    public String bizType;
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("eType")
    public String eType;
    @ReportTransient
    public long end;
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember(Consts.ERRPR_CODE)
    public int errorCode;
    @ReportMember("exceptions")
    public List<Throwable> exceptions;
    @ReportTransient
    public boolean isLoadBitmap;
    @ReportTransient
    public boolean isSuccess;
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("material_id")
    public long mId;
    @ReportMemberNullValue("unset")
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("sceneId")
    public String sceneId;
    @ReportTransient
    public long start;
    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("tab_id")
    public long tabId;

    @ReportMember(Consts.DURATION)
    public Float duration() {
        long j = this.end;
        long j2 = this.start;
        if (j > j2) {
            return Float.valueOf((float) (j - j2));
        }
        return null;
    }

    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("status")
    public String getStatus() {
        if (this.isSuccess) {
            return "SUCCESS";
        }
        return "FAIL";
    }

    @ReportMemberType(ReportMemberType.MemberType.TAG)
    @ReportMember("isLoadBitmap")
    public String isLoadBitmap() {
        return String.valueOf(this.isLoadBitmap);
    }

    public MosaicParseReportStage() {
        super(70106L, null, true);
        this.isLoadBitmap = false;
        this.eType = "mosaic_resource_parse";
        this.mId = -1L;
        this.tabId = -1L;
        this.isSuccess = false;
        this.errorCode = -1;
        this.exceptions = Collections.synchronizedList(new LinkedList());
    }
}
