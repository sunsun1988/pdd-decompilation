package com.xunmeng.pinduoduo.common.upload.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.net_base.hera.a.e;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private String M;
    private List<String> N;
    private long O;
    private long P;
    private boolean Q;
    private boolean R;
    private boolean S;

    /* renamed from: a  reason: collision with root package name */
    public Map<String, List<String>> f13798a;
    public Map<String, List<String>> b;
    public Map<String, List<String>> c;
    public Map<String, List<String>> d;
    public Map<String, List<String>> e;
    public Map<String, List<String>> f;
    public Map<String, String> g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.common.upload.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0600a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f13813a = new a();
    }

    private a() {
        String configuration = Configuration.getInstance().getConfiguration("galerie_upload.replace_ip", "{\"file.pinduoduo.com\": [\"121.5.80.117\"], \"file-b.pinduoduo.com\": [\"114.110.96.10\"]}");
        String configuration2 = Configuration.getInstance().getConfiguration("galerie_upload.exclude_exif", "{\"exclude_exif\":[\"ColorSpace\",\"PixelXDimension\",\"PixelYDimension\",\"ImageWidth\",\"ImageLength\",\"Orientation\",\"LightSource\"]}");
        String configuration3 = Configuration.getInstance().getConfiguration("galerie_upload.break_point", "{\"enable_break_point\": [\"talent-video-platform\",\"talent-video-platform-b\"]}");
        String configuration4 = Configuration.getInstance().getConfiguration("galerie_upload.multi_point", "{\"exclude_multi_point\": []}");
        String configuration5 = Configuration.getInstance().getConfiguration("galerie_upload.anti_token_path", "{\"enable_anti_token_path\": [\"/api/galerie/public/signature\",\"/image/signature\",\"/file/signature\",\"/v4/store_image\",\"/v2/general_file\",\"/api/galerie/large_file/v2/upload_init\",\"/galerie/business/get_signature\"]}");
        String configuration6 = Configuration.getInstance().getConfiguration("galerie_upload.anti_token_tag", "{\"enable_anti_token_tag\": [\"\"]}");
        this.M = Configuration.getInstance().getConfiguration("galerie_upload.ip_strategy", "{\"ipRetryGap\": \"2\", \"ipRetryOffset\": \"1\"}");
        String configuration7 = Configuration.getInstance().getConfiguration("galerie_upload.force_upload_prefix", "[\"kuajing-file.pinduoduo.com\"]");
        String configuration8 = Configuration.getInstance().getConfiguration("galerie_upload.force_ipv6_domain", "{\"file.pinduoduo.com\": \"file-ipv6.pinduoduo.com\", \"file-b.pinduoduo.com\": \"file-b-ipv6.pinduoduo.com\", \"api.pinduoduo.com\": \"api-ipv6.pinduoduo.com\"}");
        String configuration9 = Configuration.getInstance().getConfiguration("galerie_upload.split_threshold", "5242880");
        String configuration10 = Configuration.getInstance().getConfiguration("galerie_upload.split_part_size", "5242880");
        String configuration11 = Configuration.getInstance().getConfiguration("galerie_upload.input_stream_read_size", "1048576");
        this.f13798a = (Map) JSONFormatUtils.fromJson(configuration, Map.class);
        this.b = (Map) JSONFormatUtils.fromJson(configuration2, Map.class);
        this.c = (Map) JSONFormatUtils.fromJson(configuration3, Map.class);
        this.d = (Map) JSONFormatUtils.fromJson(configuration4, Map.class);
        this.e = (Map) JSONFormatUtils.fromJson(configuration5, Map.class);
        this.f = (Map) JSONFormatUtils.fromJson(configuration6, Map.class);
        this.g = (Map) JSONFormatUtils.fromJson(configuration8, Map.class);
        this.N = (List) JSONFormatUtils.fromJson(configuration7, List.class);
        this.h = e.b(configuration9, 5242880L);
        this.O = e.b(configuration10, 5242880L);
        this.P = e.b(configuration11, 1048576L);
        Configuration.getInstance().registerListener("galerie_upload.replace_ip", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.replace_ip", str) && str3 != null) {
                    a.this.f13798a = (Map) JSONFormatUtils.fromJson(str3, Map.class);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073cl\u0005\u0007%s", "0", a.this.f13798a);
                }
            }
        });
        Configuration.getInstance().registerListener("galerie_upload.exclude_exif", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.12
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.exclude_exif", str) && str3 != null) {
                    a.this.b = (Map) JSONFormatUtils.fromJson(str3, Map.class);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073cu\u0005\u0007%s", "0", a.this.b);
                }
            }
        });
        Configuration.getInstance().registerListener("galerie_upload.break_point", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.13
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.break_point", str) && str3 != null) {
                    a.this.c = (Map) JSONFormatUtils.fromJson(str3, Map.class);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073cV\u0005\u0007%s", "0", a.this.c);
                }
            }
        });
        Configuration.getInstance().registerListener("galerie_upload.multi_point", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.14
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.multi_point", str) && str3 != null) {
                    a.this.d = (Map) JSONFormatUtils.fromJson(str3, Map.class);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073cT\u0005\u0007%s", "0", a.this.d);
                }
            }
        });
        Configuration.getInstance().registerListener("galerie_upload.anti_token_path", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.2
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.anti_token_path", str) && str3 != null) {
                    a.this.e = (Map) JSONFormatUtils.fromJson(str3, Map.class);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073cj\u0005\u0007%s", "0", a.this.e);
                }
            }
        });
        Configuration.getInstance().registerListener("galerie_upload.anti_token_tag", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.3
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.anti_token_tag", str) && str3 != null) {
                    a.this.f = (Map) JSONFormatUtils.fromJson(str3, Map.class);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073ci\u0005\u0007%s", "0", a.this.f);
                }
            }
        });
        Configuration.getInstance().registerListener("galerie_upload.split_threshold", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.4
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.split_threshold", str) && str3 != null) {
                    a.this.h = e.b(str3, 5242880L);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073ch\u0005\u0007%d", "0", Long.valueOf(a.this.h));
                }
            }
        });
        Configuration.getInstance().registerListener("galerie_upload.force_ipv6_domain", new d() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.5
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("galerie_upload.force_ipv6_domain", str) && str3 != null) {
                    a.this.g = (Map) JSONFormatUtils.fromJson(str3, Map.class);
                    Logger.logI("Galerie.Upload.ConfigUtils", "update ipv4ToIpv6DomainMap:" + a.this.g, "0");
                }
            }
        });
        this.i = AbTest.instance().isFlowControl("ab_enable_upload_parallel_5950", true);
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.6
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.this.i = AbTest.instance().isFlowControl("ab_enable_upload_parallel_5950", true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cF\u0005\u0007%b", "0", Boolean.valueOf(a.this.i));
            }
        });
        this.j = AbTest.instance().isFlowControl("ab_enable_upload_check_exif", true);
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.7
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.this.j = AbTest.instance().isFlowControl("ab_enable_upload_check_exif", true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cB\u0005\u0007%b", "0", Boolean.valueOf(a.this.j));
            }
        });
        this.k = AbTest.instance().isFlowControl("ab_enable_support_multi_point_5900", true);
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.8
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.this.k = AbTest.instance().isFlowControl("ab_enable_support_multi_point_5900", true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cA\u0005\u0007%b", "0", Boolean.valueOf(a.this.k));
            }
        });
        this.l = AbTest.instance().isFlowControl("ab_enable_support_break_point_5850", true);
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.9
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.this.l = AbTest.instance().isFlowControl("ab_enable_support_break_point_5850", true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cz\u0005\u0007%b", "0", Boolean.valueOf(a.this.l));
            }
        });
        this.m = AbTest.instance().isFlowControl("ab_enable_pipeline_control", false);
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.10
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.this.m = AbTest.instance().isFlowControl("ab_enable_pipeline_control", false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cx\u0005\u0007%b", "0", Boolean.valueOf(a.this.m));
            }
        });
        this.n = AbTest.instance().isFlowControl("ab_enable_use_mogr_operation_6510", false);
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.common.upload.a.a.11
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.this.n = AbTest.instance().isFlowControl("ab_enable_use_mogr_operation_6510", false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cv\u0005\u0007%b", "0", Boolean.valueOf(a.this.n));
            }
        });
        this.Q = AbTest.instance().isFlowControl("ab_enable_pipeline_resplit_6500", true);
        this.R = AbTest.instance().isFlowControl("ab_enable_single_threadpool_6500", true);
        this.S = AbTest.instance().isFlowControl("ab_enable_custom_input_stream_model_6300", false);
        Logger.logI("Galerie.Upload.ConfigUtils", "galerie init, ipConfigStr:%s, exifStr:%s, breakPointStr:%s, multiPointStr:%s, antiTokenPathStr:%s, antiTokenTagStr:%s, domainChangeMapStr:%s, ipStrategyConfigStr:%s, confirmUploadParallel:%b, enableUploadCheckExif:%b, abSupportMultiSet:%b, abSupportBreakPoint:%b, abEnablePipelineControl:%b, abEnablePipelineReSplit:%b, abEnableSingleThreadpool:%b, abEnableCustomInputStreamModel:%b, abEnableUseMogrOperation:%b, splitThreshold:%d, splitPartSize:%d. customInputStreamReadSize:%d", "0", configuration, configuration2, configuration3, configuration4, configuration5, configuration6, configuration8, this.M, Boolean.valueOf(this.i), Boolean.valueOf(this.j), Boolean.valueOf(this.k), Boolean.valueOf(this.l), Boolean.valueOf(this.m), Boolean.valueOf(this.Q), Boolean.valueOf(this.R), Boolean.valueOf(this.S), Boolean.valueOf(this.n), Long.valueOf(this.h), Long.valueOf(this.O), Long.valueOf(this.P));
    }

    public boolean K() {
        return AbTest.instance().isFlowControl("ab_enable_upload_api_prefix_64500", true);
    }

    public boolean L() {
        return AbTest.instance().isFlowControl("ab_enable_media_type_check_64500", false);
    }

    public static a o() {
        return C0600a.f13813a;
    }

    public long A() {
        return this.P;
    }

    public boolean B() {
        return this.i;
    }

    public boolean C() {
        return this.j;
    }

    public boolean D() {
        return this.k;
    }

    public boolean E() {
        return this.l;
    }

    public boolean F() {
        return this.m;
    }

    public boolean G() {
        return this.Q;
    }

    public boolean H() {
        return this.R;
    }

    public boolean I() {
        return this.S;
    }

    public boolean J() {
        return this.n;
    }

    public Map<String, List<String>> p() {
        return this.f13798a;
    }

    public Map<String, List<String>> q() {
        return this.b;
    }

    public Map<String, List<String>> r() {
        return this.c;
    }

    public Map<String, List<String>> s() {
        return this.d;
    }

    public Map<String, List<String>> t() {
        return this.e;
    }

    public List<String> u() {
        return this.N;
    }

    public Map<String, List<String>> v() {
        return this.f;
    }

    public Map<String, String> w() {
        return this.g;
    }

    public String x() {
        return this.M;
    }

    public long y() {
        return this.h;
    }

    public long z() {
        return this.O;
    }
}
