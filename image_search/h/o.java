package com.xunmeng.pinduoduo.image_search.h;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    private int f;
    private String g;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final o f16475a = new o();
    }

    public void b(Map map) {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "refer_page_el_sn");
        if (h instanceof String) {
            this.f = com.xunmeng.pinduoduo.basekit.commonutil.b.a((String) h);
        } else {
            this.f = -1;
        }
    }

    public void d(String str) {
        if (this.g == null || com.xunmeng.pinduoduo.aop_defensor.l.R("sdk", str)) {
            this.g = str;
        }
    }

    public boolean e() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("sdk", this.g);
    }

    private o() {
        this.f = -1;
        this.g = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean h(String str) {
        char c;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -816089887:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "trial_pic")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -644384302:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "take_pic")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 92896879:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "album")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 112202875:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "video")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 354426140:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "browsing_history")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 926934164:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "history")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1118492063:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "real_time_rec")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1197722116:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "suggestion")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public String c(String str) {
        String str2;
        if (h(str)) {
            StringBuilder sb = new StringBuilder();
            if (this.f == 448326) {
                str2 = "soutongkuan_";
            } else {
                str2 = "camera_icon_";
            }
            sb.append(str2);
            sb.append(str);
            return sb.toString();
        }
        return str;
    }

    public static o a() {
        return a.f16475a;
    }
}
