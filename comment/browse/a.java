package com.xunmeng.pinduoduo.comment.browse;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.app_base_photo_browser.c.b {

    /* renamed from: a  reason: collision with root package name */
    public final CommentPhotoBrowserPhotoView f13454a;
    public final ViewGroup b;
    public final ImageView c;

    public a(View view) {
        super(view);
        this.b = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090071);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f09094d);
        this.f13454a = (CommentPhotoBrowserPhotoView) view.findViewById(R.id.pdd_res_0x7f090ae1);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, PhotoBrowserConfig photoBrowserConfig) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0183, viewGroup, false));
    }
}
