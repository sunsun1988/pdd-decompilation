package com.xunmeng.pinduoduo.pddxing.report;

import com.xunmeng.pinduoduo.pddxing.report.PddReporter;
import com.xunmeng.pinduoduo.pddxing.report.Reporter;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class AnalysisReport {
    private static boolean enable = true;
    private static Reporter.Builder activeBuilder = new PddReporter.Builder();
    private static final HashMap<String, String> uploadTags = new HashMap<>();

    public static void enable(boolean z) {
        enable = z;
    }

    public static void setBuilder(Reporter.Builder builder) {
        activeBuilder = builder;
    }

    private AnalysisReport() {
    }

    public static Reporter.Builder getBuilder() {
        return activeBuilder;
    }

    public static boolean isEnabled() {
        return enable;
    }
}
