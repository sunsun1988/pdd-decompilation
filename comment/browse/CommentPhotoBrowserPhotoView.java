package com.xunmeng.pinduoduo.comment.browse;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.sensitive_api.c;
import uk.co.senab.photoview.PhotoView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentPhotoBrowserPhotoView extends PhotoView {
    private float b;
    private float c;
    private float d;

    public void a(Context context, String str) {
        if (str != null && l.m(str) != 0) {
            this.c = ScreenUtil.getDisplayWidthV2(context);
            this.d = ScreenUtil.getDisplayHeight(context);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            c.o(str, options);
            float f = options.outWidth;
            float f2 = options.outHeight;
            float f3 = f2 / f;
            if (f3 >= 2.0f && (f2 != this.d || f != this.c)) {
                Logger.logI("CommentPhotoBrowserPhotoView", "picture path: " + str + ", ratio = " + this.b, "0");
                this.b = this.c / (this.d / f3);
                return;
            }
            this.b = 1.0f;
        }
    }

    @Override // uk.co.senab.photoview.PhotoView, android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        float f = this.b;
        if (f > 1.0f) {
            setMaximumScale(f + 1.0f);
            setScale(this.b, this.c / 2.0f, this.d / 2.0f, false);
        }
    }

    public CommentPhotoBrowserPhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CommentPhotoBrowserPhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
