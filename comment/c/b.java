package com.xunmeng.pinduoduo.comment.c;

import android.opengl.GLES20;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.a.d {
    private float d;
    private float e;
    private float f;
    private int g;
    private int h;
    private int i;

    public b() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "precision mediump float;\nvarying highp vec2 textureCoordinate;\n\nuniform sampler2D inputImageTexture;\nuniform lowp float saturation;\nuniform lowp float brightness;\nuniform lowp float contrast;\nfloat colorGray(vec4 color) {\n    float gray = 0.2125 * color.r + 0.7154 * color.g + 0.0721 * color.b;\n    \n    return gray;\n}\nvec4 colorControl(vec4 color, float saturation, float brightness, float contrast) {\n    float gray = colorGray(color);\n\n    color.rgb = vec3(saturation) * color.rgb + vec3(1.0-saturation) * vec3(gray);\n    color.r = clamp(color.r, 0.0, 1.0);\n    color.g = clamp(color.g, 0.0, 1.0);\n    color.b = clamp(color.b, 0.0, 1.0);\n\n    color.rgb = vec3(contrast) * (color.rgb - vec3(0.5)) + vec3(0.5);\n    color.r = clamp(color.r, 0.0, 1.0);\n    color.g = clamp(color.g, 0.0, 1.0);\n    color.b = clamp(color.b, 0.0, 1.0);\n\n    color.rgb = color.rgb + vec3(brightness);\n    color.r = clamp(color.r, 0.0, 1.0);\n    color.g = clamp(color.g, 0.0, 1.0);\n    color.b = clamp(color.b, 0.0, 1.0);\n\n    return color;\n }\n void main(){\n    vec4 textureColor = texture2D(inputImageTexture, textureCoordinate.xy);\n    textureColor = colorControl(textureColor, saturation, brightness, contrast);\n    gl_FragColor = textureColor;\n }");
        this.d = 0.0f;
        this.e = 1.0f;
        this.f = 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.a.d
    public void onDrawArraysPre() {
        super.onDrawArraysPre();
        GLES20.glUniform1f(this.g, this.d);
        GLES20.glUniform1f(this.h, this.e);
        GLES20.glUniform1f(this.i, this.f);
    }

    @Override // com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.gpuimage.a.d
    public void onInit() {
        super.onInit();
        this.g = GLES20.glGetUniformLocation(getProgram(), "brightness");
        this.h = GLES20.glGetUniformLocation(getProgram(), "contrast");
        this.i = GLES20.glGetUniformLocation(getProgram(), "saturation");
    }

    public void a(float f) {
        this.d = f;
    }

    public void b(float f) {
        this.e = f;
    }

    public void c(float f) {
        this.f = f;
    }
}
