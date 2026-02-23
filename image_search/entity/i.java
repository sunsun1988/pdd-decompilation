package com.xunmeng.pinduoduo.image_search.entity;

import com.xunmeng.pinduoduo.image_search.new_version.localFocus.ImageSearchOutput;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.VideoSearchOutput;
import com.xunmeng.pinduoduo.image_search.new_version.x;
import java.lang.ref.SoftReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends com.xunmeng.pinduoduo.upload_base.entity.a {
    private String E;
    private String F;
    private String G;
    private long H;
    private String I;
    private x J;
    private ImageSearchResponse K;
    private String L;
    private String M;
    private long N;
    private String O;
    private boolean P;
    private VideoSearchOutput Q;
    private ImageSearchOutput R;
    private SoftReference<f> S;

    public void j(ImageSearchOutput imageSearchOutput) {
        f fVar;
        String uuid;
        SoftReference<f> softReference = this.S;
        if (softReference != null) {
            fVar = softReference.get();
        } else {
            fVar = null;
        }
        if (fVar != null) {
            if (imageSearchOutput == null) {
                uuid = com.pushsdk.a.d;
            } else {
                uuid = imageSearchOutput.getUuid();
            }
            fVar.E(uuid);
        }
        this.R = imageSearchOutput;
    }

    public f o() {
        SoftReference<f> softReference = this.S;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public void p(f fVar) {
        this.S = new SoftReference<>(fVar);
    }

    public String toString() {
        return "SearchImageMessage{source='" + this.E + "', searchMet='" + this.F + "', requestId=" + this.N + ", goods_id=" + this.G + '}';
    }

    public void B(String str) {
        this.G = str;
    }

    public void D(String str) {
        this.L = str;
    }

    public void b(VideoSearchOutput videoSearchOutput) {
        this.Q = videoSearchOutput;
    }

    public void d(boolean z) {
        this.P = z;
    }

    public void f(String str) {
        this.O = str;
    }

    public void g(String str) {
        this.M = str;
    }

    public void l(x xVar) {
        this.J = xVar;
    }

    public void n(long j) {
        this.N = j;
    }

    public void r(long j) {
        this.H = j;
    }

    public void t(String str) {
        this.I = str;
    }

    public void v(ImageSearchResponse imageSearchResponse) {
        this.K = imageSearchResponse;
    }

    public void x(String str) {
        this.E = str;
    }

    public void z(String str) {
        this.F = str;
    }

    public String A() {
        return this.G;
    }

    public String C() {
        return this.L;
    }

    public VideoSearchOutput a() {
        return this.Q;
    }

    public boolean c() {
        return this.P;
    }

    public String e() {
        return this.O;
    }

    public String h() {
        return this.M;
    }

    public ImageSearchOutput i() {
        return this.R;
    }

    public x k() {
        return this.J;
    }

    public long m() {
        return this.N;
    }

    public long q() {
        return this.H;
    }

    public String s() {
        return this.I;
    }

    public ImageSearchResponse u() {
        return this.K;
    }

    public String w() {
        return this.E;
    }

    public String y() {
        return this.F;
    }
}
