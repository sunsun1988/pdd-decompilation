package com.xunmeng.pinduoduo.comment.c;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_media_core_api.x;
import com.xunmeng.pinduoduo.aop_defensor.k;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final b f13455a = new b();

    private void b(float f) {
        this.f13455a.a(f + 0.0f);
    }

    private void c(float f) {
        this.f13455a.b(f + 1.0f);
    }

    private void d(float f) {
        this.f13455a.c(f + 1.0f);
    }

    public c(com.xunmeng.pinduoduo.comment.utils.c cVar) {
        e();
        if (cVar != null) {
            cVar.O(new x() { // from class: com.xunmeng.pinduoduo.comment.c.c.1
                @Override // com.xunmeng.pdd_av_foundation.pdd_media_core_api.x
                public void a(int i, int i2) {
                    c.this.f13455a.initFrameBuffer(i, i2);
                }

                @Override // com.xunmeng.pdd_av_foundation.pdd_media_core_api.x
                public void b(EGLContext eGLContext, EGLConfig eGLConfig, int i, int i2, int i3) {
                    c.this.f13455a.ifNeedInit();
                }

                @Override // com.xunmeng.pdd_av_foundation.pdd_media_core_api.x
                public int c(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
                    if (!c.this.f13455a.isInitialized()) {
                        return i;
                    }
                    return c.this.f13455a.onDrawFrameBuffer(i, floatBuffer, floatBuffer2);
                }
            });
        }
    }

    private void e() {
        JSONObject jSONObject;
        float f;
        float f2;
        try {
            jSONObject = k.a(Configuration.getInstance().getConfiguration("comment_camera.bcs_filter_compensation", "{\n\"brightness\":0,\n\"contrast\":0.05,\n\"saturation\":0.1\n}"));
        } catch (JSONException e) {
            Logger.e("BcsFilterManager", e);
            jSONObject = null;
        }
        float f3 = 0.0f;
        if (jSONObject != null) {
            f3 = (float) jSONObject.optDouble("brightness", 0.0d);
            f2 = (float) jSONObject.optDouble("contrast", 0.05d);
            f = (float) jSONObject.optDouble("saturation", 0.1d);
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        b(f3);
        c(f2);
        d(f);
    }
}
