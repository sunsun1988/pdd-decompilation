package com.xunmeng.pinduoduo.adapter_sdk.track;

import com.xunmeng.core.track.ITracker;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements IBotCMTKV {

    /* renamed from: a  reason: collision with root package name */
    com.xunmeng.core.track.api.a f6065a = ITracker.cmtKV();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.adapter_sdk.track.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0326a {

        /* renamed from: a  reason: collision with root package name */
        static final a f6066a = new a();
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBLongDataMapReport(long j, Map<String, String> map, Map<String, Long> map2) {
        this.f6065a.G(j, map, map2);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBLongDataMapReport(long j, Map<String, String> map, Map<String, Long> map2, boolean z) {
        this.f6065a.F(j, map, map2, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBLongDataMapReportWithTags(long j, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        this.f6065a.E(j, map, map2, map3);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBLongDataMapReportWithTags(long j, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3, boolean z) {
        this.f6065a.D(j, map, map2, map3, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReport(long j, Map<String, String> map) {
        this.f6065a.K(j, map);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReport(long j, Map<String, String> map, Map<String, Float> map2) {
        this.f6065a.C(j, map, map2);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReport(long j, Map<String, String> map, Map<String, Float> map2, boolean z) {
        this.f6065a.B(j, map, map2, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReport(long j, Map<String, String> map, boolean z) {
        this.f6065a.J(j, map, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReportWithTags(long j, Map<String, String> map, Map<String, String> map2) {
        this.f6065a.I(j, map, map2);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReportWithTags(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3) {
        this.f6065a.A(j, map, map2, map3);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReportWithTags(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, boolean z) {
        this.f6065a.z(j, map, map2, map3, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void cmtPBReportWithTags(long j, Map<String, String> map, Map<String, String> map2, boolean z) {
        this.f6065a.H(j, map, map2, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void reportStringFloatLongMap(long j, Map<String, String> map, Map<String, Float> map2, Map<String, Long> map3) {
        this.f6065a.x(j, map, map2, map3);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void reportStringFloatLongMap(long j, Map<String, String> map, Map<String, Float> map2, Map<String, Long> map3, boolean z) {
        this.f6065a.w(j, map, map2, map3, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void reportStringFloatLongMapWithTags(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        this.f6065a.v(j, map, map2, map3, map4);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void reportStringFloatLongMapWithTags(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4, boolean z) {
        this.f6065a.t(j, map, map2, map3, map4, z);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addCmtLog(String str, String str2, String str3, String str4, int i, int i2, long j, long j2, long j3, boolean z, String str5) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addCmtLog(String str, int i, int i2, long j, long j2, long j3, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addCmtExtLog(String str, int i, int i2, long j, long j2, long j3) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addKVCmtLog(int i, int i2, int i3, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addKVCmtLog(String str, String str2, int i, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void onGlideResponse(String str, int i, long j, long j2) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addKVCmtLog(int i, int i2, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addKVCmtLog(String str, String str2, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotCMTKV
    public void addPageTimeMonitor(int i, String... strArr) {
    }

    public static a b() {
        return C0326a.f6066a;
    }
}
