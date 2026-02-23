package com.xunmeng.pinduoduo.location_api;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    protected boolean F;
    protected boolean H;
    protected double L;
    protected String S;
    protected String T;
    protected String U;
    protected String V;
    protected String W;
    protected String X;
    protected String Y;
    protected boolean Z;
    protected int G = 0;
    protected int I = 0;
    protected boolean J = true;
    protected long K = aa();
    protected boolean M = true;
    protected boolean N = false;
    protected long O = 0;
    protected boolean P = false;
    protected long Q = -1;
    protected long R = -1;

    static long aa() {
        if (AbTest.instance().isFlowControl("ab_location_timeout_1s_5430", true)) {
            return 1000L;
        }
        return -1L;
    }
}
