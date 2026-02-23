package com.xunmeng.pinduoduo.effect.e_component.report;

import android.util.Pair;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ReportMemberSplitter {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Class<?>, Map<ReportMemberType.MemberType, List<Pair<ReportMemberEntry, MemberTypeConverter<?>>>>> f14412a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.effect.e_component.report.ReportMemberSplitter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14413a;

        static {
            int[] iArr = new int[ReportMemberType.MemberType.values().length];
            f14413a = iArr;
            try {
                iArr[ReportMemberType.MemberType.FLOAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14413a[ReportMemberType.MemberType.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14413a[ReportMemberType.MemberType.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14413a[ReportMemberType.MemberType.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14413a[ReportMemberType.MemberType.TAG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1 A[Catch: all -> 0x016c, TryCatch #0 {, blocks: (B:6:0x000c, B:8:0x0014, B:10:0x0016, B:11:0x0032, B:13:0x0038, B:24:0x005a, B:26:0x0060, B:28:0x006a, B:27:0x0063, B:35:0x009b, B:37:0x00a1, B:39:0x00ab, B:38:0x00a4, B:29:0x0071, B:31:0x007b, B:32:0x0086, B:34:0x0090, B:40:0x00b2, B:42:0x00bc, B:43:0x00c8, B:44:0x00f5, B:45:0x00f6, B:47:0x0100, B:48:0x010c, B:49:0x0139, B:50:0x013a, B:51:0x016a), top: B:58:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4 A[Catch: all -> 0x016c, TryCatch #0 {, blocks: (B:6:0x000c, B:8:0x0014, B:10:0x0016, B:11:0x0032, B:13:0x0038, B:24:0x005a, B:26:0x0060, B:28:0x006a, B:27:0x0063, B:35:0x009b, B:37:0x00a1, B:39:0x00ab, B:38:0x00a4, B:29:0x0071, B:31:0x007b, B:32:0x0086, B:34:0x0090, B:40:0x00b2, B:42:0x00bc, B:43:0x00c8, B:44:0x00f5, B:45:0x00f6, B:47:0x0100, B:48:0x010c, B:49:0x0139, B:50:0x013a, B:51:0x016a), top: B:58:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberType.MemberType, java.util.List<android.util.Pair<com.xunmeng.pinduoduo.effect.e_component.report.ReportMemberEntry, com.xunmeng.pinduoduo.effect.e_component.report.MemberTypeConverter<?>>>> obtainAndSplitReportMemberEntries(java.lang.Class<? extends com.xunmeng.pinduoduo.effect.e_component.report.BasicReportStage> r9) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.effect.e_component.report.ReportMemberSplitter.obtainAndSplitReportMemberEntries(java.lang.Class):java.util.Map");
    }

    ReportMemberSplitter() {
    }
}
