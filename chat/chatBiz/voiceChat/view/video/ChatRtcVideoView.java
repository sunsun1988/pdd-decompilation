package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.xunmeng.mediaengine.base.RtcVideoView;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatRtcVideoView extends RtcVideoView {

    /* renamed from: a  reason: collision with root package name */
    private float[] f10692a;

    public ChatRtcVideoView(Context context) {
        this(context, null);
    }

    private void setSurfaceViewCorner(final float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(true);
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.ChatRtcVideoView.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    Rect rect = new Rect();
                    view.getGlobalVisibleRect(rect);
                    outline.setRoundRect(new Rect(0, 0, (rect.right - rect.left) - 0, (rect.bottom - rect.top) - 0), f);
                }
            });
        }
    }

    public void setRadius(float f) {
        if (f != this.f10692a[0]) {
            setSurfaceViewCorner(f);
            Arrays.fill(this.f10692a, f);
        }
    }

    public ChatRtcVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10692a = new float[8];
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.U);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        float f = dimensionPixelSize;
        Arrays.fill(this.f10692a, f);
        if (dimensionPixelSize > 0) {
            setSurfaceViewCorner(f);
        }
        obtainStyledAttributes.recycle();
    }
}
