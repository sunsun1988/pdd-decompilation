package com.xunmeng.pinduoduo.apm.crash.processexit;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    @SerializedName("ignore_exit_descriptions")

    /* renamed from: a  reason: collision with root package name */
    List<String> f6599a;
    @SerializedName("exit_reasons_ab_keys")
    Map<String, String> b;
    @SerializedName("exit_info_mappings")
    List<C0366a> c;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.crash.processexit.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0366a {
        @SerializedName("regex")

        /* renamed from: a  reason: collision with root package name */
        String f6600a;
        @SerializedName("result")
        String b;
    }
}
