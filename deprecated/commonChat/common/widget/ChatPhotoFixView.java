package com.xunmeng.pinduoduo.deprecated.commonChat.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.az;
import uk.co.senab.photoview.PhotoView;
import uk.co.senab.photoview.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatPhotoFixView extends PhotoView {
    private GestureDetector.OnDoubleTapListener onDoubleTapListener;
    private View.OnLongClickListener onLongClickListener;
    private d.f onViewTapListener;

    public d getPhotoViewAttacher(int i) {
        if (this.mAttacher == null || this.mAttacher.o() == null) {
            this.mAttacher = new d(this);
        }
        return this.mAttacher;
    }

    @Override // uk.co.senab.photoview.PhotoView
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.onDoubleTapListener = onDoubleTapListener;
        if (onDoubleTapListener != null) {
            super.setOnDoubleTapListener(onDoubleTapListener);
        }
    }

    @Override // uk.co.senab.photoview.PhotoView, android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.onLongClickListener = onLongClickListener;
        if (onLongClickListener != null) {
            super.setOnLongClickListener(onLongClickListener);
        }
    }

    @Override // uk.co.senab.photoview.PhotoView
    public void setOnViewTapListener(d.f fVar) {
        this.onViewTapListener = fVar;
        if (fVar != null) {
            super.setOnViewTapListener(fVar);
        }
    }

    @Override // uk.co.senab.photoview.PhotoView
    public void init() {
        super.init();
        setMaximumScale(5.0f);
        setMediumScale(2.4f);
        d.f fVar = this.onViewTapListener;
        if (fVar != null) {
            super.setOnViewTapListener(fVar);
        }
        View.OnLongClickListener onLongClickListener = this.onLongClickListener;
        if (onLongClickListener != null) {
            super.setOnLongClickListener(onLongClickListener);
        }
        GestureDetector.OnDoubleTapListener onDoubleTapListener = this.onDoubleTapListener;
        if (onDoubleTapListener != null) {
            super.setOnDoubleTapListener(onDoubleTapListener);
        }
    }

    @Override // uk.co.senab.photoview.PhotoView
    public void setScale(float f) {
        boolean z;
        super.setScale(f);
        if (this.mAttacher != null) {
            GestureDetector.OnDoubleTapListener onDoubleTapListener = this.onDoubleTapListener;
            if (onDoubleTapListener instanceof az) {
                az azVar = (az) onDoubleTapListener;
                if (f == this.mAttacher.p()) {
                    z = true;
                } else {
                    z = false;
                }
                azVar.f9632a = z;
            }
        }
    }

    public ChatPhotoFixView(Context context) {
        super(context);
    }

    @Override // uk.co.senab.photoview.PhotoView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
    }

    public ChatPhotoFixView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ChatPhotoFixView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
