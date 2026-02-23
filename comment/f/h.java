package com.xunmeng.pinduoduo.comment.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.Rotation;
import com.xunmeng.pinduoduo.comment.media.VideoInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13548a;
    public final com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.a.e b;
    protected FloatBuffer c;
    protected FloatBuffer d;
    private final com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.filter.e o;
    private final com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.a.c p;
    private final FloatBuffer q;
    private final FloatBuffer r;
    private int s;
    private int t;
    private int u;
    private int v;
    private SurfaceTexture w;
    private int x;
    private final float[] y;

    public h(Context context) {
        this(context, false, -1.0f);
    }

    private void z(int i) {
        this.w = new SurfaceTexture(i);
        Matrix.setIdentityM(this.y, 0);
    }

    public void e(int i, int i2, int i3) {
        Rotation rotation;
        PLog.logI("VideoEditRender", "setImageSize: " + i + ", " + i2 + ", " + i3, "0");
        this.s = i;
        this.t = i2;
        int i4 = ((i3 % 360) + 360) % 360;
        if (i4 != 90) {
            if (i4 != 180) {
                if (i4 != 270) {
                    rotation = Rotation.NORMAL;
                } else {
                    rotation = Rotation.ROTATION_270;
                }
            } else {
                rotation = Rotation.ROTATION_180;
            }
        } else {
            rotation = Rotation.ROTATION_90;
        }
        if (rotation == Rotation.ROTATION_270 || rotation == Rotation.ROTATION_90) {
            this.s = i2;
            this.t = i;
        }
    }

    public void f(float f, float f2) {
        int i;
        int i2 = this.s;
        if (i2 > 0 && (i = this.t) > 0 && f > 0.0f && f2 > 0.0f) {
            float max = Math.max(f / i2, f2 / i);
            float round = Math.round(this.s * max) / f;
            float round2 = Math.round(this.t * max) / f2;
            float[] fArr = com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.f;
            float[] fArr2 = com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.e;
            float[] fArr3 = {fArr[0] / round2, fArr[1] / round, fArr[2] / round2, fArr[3] / round, fArr[4] / round2, fArr[5] / round, fArr[6] / round2, fArr[7] / round};
            this.q.clear();
            this.q.put(fArr3).position(0);
            this.r.clear();
            this.r.put(fArr2).position(0);
            return;
        }
        PLog.logW("VideoEditRender", "adjustImageScaling: invalid params: imageWidth=" + this.s + ", imageHeight=" + this.t + ", surfaceWidth=" + f + ", surfaceHeight=" + f2, "0");
    }

    public void h(int i, int i2) {
        this.u = i;
        this.v = i2;
        PLog.logD("VideoEditRender", " surface size is  " + this.u + LivePlayUrlEntity.PLUS_SIGN + this.v, "0");
    }

    public void i(SurfaceTexture surfaceTexture) {
        surfaceTexture.getTransformMatrix(this.y);
        j(this.x, this.y);
    }

    public void j(int i, float[] fArr) {
        this.o.setTextureTransformMatrix(fArr);
        int onDrawFrameBuffer = this.o.onDrawFrameBuffer(i, this.q, this.r);
        if (this.p.l() != null) {
            int onDrawFrameBuffer2 = this.b.onDrawFrameBuffer(onDrawFrameBuffer, this.q, this.r);
            GLES20.glViewport(0, 0, this.u, this.v);
            this.p.onDraw(onDrawFrameBuffer2, this.q, this.r);
        } else {
            GLES20.glViewport(0, 0, this.u, this.v);
            this.b.onDraw(onDrawFrameBuffer, this.q, this.r);
        }
        GLES20.glFinish();
    }

    public void m(VideoInfo videoInfo) {
        e(videoInfo.width, videoInfo.height, videoInfo.rotation);
        f(this.u, this.v);
        this.o.initFrameBuffer(this.s, this.t);
        this.b.initFrameBuffer(this.s, this.t);
        PLog.logD("VideoEditRender", "onVideoChanged video size is" + this.s + LivePlayUrlEntity.PLUS_SIGN + this.t + " rotation " + videoInfo.rotation + " surface width is " + this.u + " surface height is " + this.v, "0");
    }

    public void n(Bitmap bitmap) {
        if (bitmap != null) {
            this.p.e(bitmap);
        }
    }

    public h(Context context, boolean z, float f) {
        this.o = new com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.filter.e();
        this.b = new com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.a.e(0.0f);
        this.p = new com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.a.c(1.0f);
        this.y = new float[16];
        this.f13548a = context;
        float[] fArr = com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.f;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.q = asFloatBuffer;
        asFloatBuffer.put(fArr).position(0);
        this.r = ByteBuffer.allocateDirect(com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.f4057a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.f.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.c = asFloatBuffer2;
        asFloatBuffer2.put(com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.f).position(0);
        FloatBuffer asFloatBuffer3 = ByteBuffer.allocateDirect(com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.f4057a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.d = asFloatBuffer3;
        asFloatBuffer3.put(com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.utils.c.g(Rotation.NORMAL, false, true)).position(0);
    }

    public SurfaceTexture g() {
        int e = com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.a.b.e();
        this.x = e;
        z(e);
        this.o.ifNeedInit();
        this.b.ifNeedInit();
        this.p.ifNeedInit();
        return this.w;
    }

    public void k(final String str, final float f) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "VideoEditRender#setLutImage", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.f.h.1
            @Override // java.lang.Runnable
            public void run() {
                GlideUtils.with(h.this.f13548a).load(str).downloadOnly(new EmptyTarget<File>() { // from class: com.xunmeng.pinduoduo.comment.f.h.1.1
                    @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                    /* renamed from: b */
                    public void onResourceReady(File file) {
                        super.onResourceReady(file);
                        h.this.b.e(com.xunmeng.pinduoduo.sensitive_api.c.o(file.getAbsolutePath(), null));
                        h.this.b.b(f);
                    }
                });
            }
        });
    }

    public SurfaceTexture l() {
        return this.w;
    }
}
