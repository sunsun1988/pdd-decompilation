package com.xunmeng.pinduoduo.album.plugin.support.engine;

import android.content.Context;
import com.xunmeng.effect.render_engine_sdk.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EAssetsToSdcard {

    /* renamed from: a  reason: collision with root package name */
    private static final b f6238a = com.xunmeng.effect.b.b.a().getEffectResourceRepository();

    public static String getAlbumBlurPath() {
        return f6238a.p();
    }

    public static String getAutoClipPath() {
        return f6238a.t();
    }

    public static String getBlendPath() {
        return f6238a.r();
    }

    public static String getBuildInResDirPath() {
        return f6238a.d();
    }

    public static String getCopyAlphaPath() {
        return f6238a.z();
    }

    public static String getCropPath() {
        return f6238a.v();
    }

    public static String getFaceLiftingPath() {
        return f6238a.n();
    }

    public static String getFaceMorphPath() {
        return f6238a.x();
    }

    public static String getFaceSwapPath() {
        return f6238a.j();
    }

    public static String getFacialFeatureReshapePath() {
        return f6238a.l();
    }

    public static String getRootDir() {
        return f6238a.a("default");
    }

    public static String getSmoothSkinPath() {
        return f6238a.f();
    }

    public static void init(Context context) {
    }
}
