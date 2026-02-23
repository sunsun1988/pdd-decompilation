package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.comment.MallCommentBrowserItemConfig;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class co extends com.xunmeng.pinduoduo.app_base_photo_browser.c.b {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.mall.a.e f17710a;
    private Context e;

    public static co b(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, com.xunmeng.pinduoduo.mall.a.e eVar) {
        return new co(layoutInflater.inflate(i, viewGroup, false), eVar);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: c */
    public void bindData(final PhotoBrowserItemEntity photoBrowserItemEntity) {
        if (photoBrowserItemEntity != null && photoBrowserItemEntity.isImageValid()) {
            GlideUtils.with(this.e).load(photoBrowserItemEntity.getImgUrl()).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.mall.holder.co.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    photoBrowserItemEntity.setImageLoadState(1);
                    if (co.this.q != null) {
                        co.this.q.setVisibility(8);
                    }
                    co.this.d();
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    photoBrowserItemEntity.setImageLoadState(2);
                    if (co.this.q != null) {
                        co.this.q.setVisibility(0);
                    }
                    co.this.d();
                    return false;
                }
            }).build().into(this.q);
            this.q.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.xunmeng.pinduoduo.mall.holder.co.2
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    MallCommentInfoEntity.CommentEntity commentEntity;
                    PhotoBrowserItemConfig itemConfig = photoBrowserItemEntity.getItemConfig();
                    if ((itemConfig instanceof MallCommentBrowserItemConfig) && (commentEntity = ((MallCommentBrowserItemConfig) itemConfig).comment) != null && co.this.f17710a != null) {
                        co.this.f17710a.a(commentEntity);
                        return false;
                    }
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (co.this.f17710a != null) {
                        co.this.f17710a.b();
                        return false;
                    }
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return false;
                }
            });
        }
    }

    public void d() {
        if (this.r != null) {
            this.r.clearAnimation();
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 8);
        }
    }

    private co(View view, com.xunmeng.pinduoduo.mall.a.e eVar) {
        super(view);
        this.e = view.getContext();
        this.f17710a = eVar;
    }
}
