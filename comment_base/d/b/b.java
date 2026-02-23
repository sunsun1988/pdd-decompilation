package com.xunmeng.pinduoduo.comment_base.d.b;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13768a;
    public static final b b = new a();
    @SerializedName("title")
    private String A;
    @SerializedName("paster_type")
    private String B;
    @SerializedName("icon_url")
    private String C;
    @SerializedName("resource_url")
    private String D;
    @SerializedName("file_folder")
    private String E;
    private String F;
    private VideoEffectData G;
    public C0595b c = new C0595b();
    @SerializedName("tab_id")
    public String d;
    public boolean e;
    public String f;
    public String g;
    @SerializedName("id")
    private String z;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends b {
        public static com.android.efix.a z;

        @Override // com.xunmeng.pinduoduo.comment_base.d.b.b
        public Object l() {
            e c = d.c(new Object[0], this, z, false, 5817);
            if (c.f1422a) {
                return c.b;
            }
            return ImString.get(R.string.app_comment_camera_no_effect_url);
        }
    }

    public boolean equals(Object obj) {
        e c = d.c(new Object[]{obj}, this, f13768a, false, 5838);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return q.a(this.z, bVar.z) && q.a(this.D, bVar.D);
    }

    public boolean h() {
        e c = d.c(new Object[0], this, f13768a, false, 5833);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (TextUtils.isEmpty(this.g) || TextUtils.isEmpty(this.f)) ? false : true;
    }

    public int hashCode() {
        e c = d.c(new Object[0], this, f13768a, false, 5841);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return q.c(this.z, this.D);
    }

    public String toString() {
        e c = d.c(new Object[0], this, f13768a, false, 5843);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "EffectMaterial{id='" + this.z + "', title='" + this.A + "', pasterType='" + this.B + "', iconUrl='" + this.C + "', resourceUrl='" + this.D + "', fileFolder='" + this.E + "'}";
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment_base.d.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0595b {
        private boolean e;
        private volatile boolean f = false;

        public void b(boolean z) {
            this.e = z;
        }

        public void d(boolean z) {
            this.f = z;
        }

        public boolean a() {
            return this.e;
        }

        public boolean c() {
            return this.f;
        }
    }

    public void p(String str) {
        this.F = str;
    }

    public void q(C0595b c0595b) {
        this.c = c0595b;
    }

    public void r(String str) {
        this.z = str;
    }

    public void s(String str) {
        this.A = str;
    }

    public void t(String str) {
        this.B = str;
    }

    public void u(String str) {
        this.C = str;
    }

    public void v(String str) {
        this.D = str;
    }

    public void w(String str) {
        this.E = str;
    }

    public void x(VideoEffectData videoEffectData) {
        this.G = videoEffectData;
    }

    public String i() {
        return this.z;
    }

    public String j() {
        return this.A;
    }

    public String k() {
        return this.B;
    }

    public Object l() {
        return this.C;
    }

    public String m() {
        return this.D;
    }

    public String n() {
        return this.E;
    }

    public String o() {
        return this.F;
    }

    public VideoEffectData y() {
        return this.G;
    }
}
