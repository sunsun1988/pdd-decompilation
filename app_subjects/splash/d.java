package com.xunmeng.pinduoduo.app_subjects.splash;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.stat.EventStat;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_subjects.entity.BrandActivityTheme;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.router.e;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f7951a;
    public BaseFragment b;
    public boolean c = false;
    public boolean d = false;
    private ImageView j;
    private View k;
    private ICommonCallBack l;

    public void e(BrandActivityTheme brandActivityTheme, ICommonCallBack iCommonCallBack) {
        if (brandActivityTheme == null) {
            return;
        }
        this.l = iCommonCallBack;
        GlideUtils.with(this.b).load(brandActivityTheme.hidden_banner_background).reportEmptyUrlStack(false).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.d.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                d.this.c = false;
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                int intrinsicWidth;
                d.this.c = true;
                d.this.i();
                if (!(obj instanceof Drawable) || (intrinsicWidth = ((Drawable) obj).getIntrinsicWidth()) == 0) {
                    return false;
                }
                float displayWidth = (ScreenUtil.getDisplayWidth(d.this.b.getActivity()) * 1.0f) / intrinsicWidth;
                Matrix matrix = new Matrix();
                matrix.setScale(displayWidth, displayWidth);
                d.this.f7951a.setImageMatrix(matrix);
                return false;
            }
        }).build().into(this.f7951a);
        GlideUtils.with(this.b).load(brandActivityTheme.hidden_banner_image).reportEmptyUrlStack(false).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.d.2
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                d.this.d = false;
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                d.this.d = true;
                d.this.i();
                return false;
            }
        }).build().into(this.j);
        int i = brandActivityTheme.hidden_banner_width;
        int i2 = brandActivityTheme.hidden_banner_height;
        float displayWidth = (ScreenUtil.getDisplayWidth(this.b.getActivity()) * 1.0f) / 750.0f;
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        layoutParams.width = (int) (i * displayWidth);
        layoutParams.height = (int) (i2 * displayWidth);
        this.j.requestLayout();
        final String str = brandActivityTheme.banner_link;
        if (!TextUtils.isEmpty(str)) {
            this.j.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_subjects.splash.d.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "page_el_sn", "276064");
                    EventTrackSafetyUtils.trackEvent(view.getContext(), EventStat.Event.GENERAL_CLICK, hashMap);
                    e.a(view.getContext(), e.C(str), hashMap);
                }
            });
        }
    }

    public void f() {
        int intrinsicWidth;
        Drawable drawable = this.f7951a.getDrawable();
        if (drawable == null || (intrinsicWidth = drawable.getIntrinsicWidth()) == 0) {
            return;
        }
        float displayWidth = (ScreenUtil.getDisplayWidth(this.b.getActivity()) * 1.0f) / intrinsicWidth;
        Matrix matrix = new Matrix();
        matrix.setScale(displayWidth, displayWidth);
        this.f7951a.setImageMatrix(matrix);
    }

    public void g(int i) {
        ((ViewGroup.MarginLayoutParams) this.j.getLayoutParams()).topMargin = i;
        this.j.requestLayout();
    }

    public void h(int i) {
        ((ViewGroup.MarginLayoutParams) this.k.getLayoutParams()).topMargin = i;
        this.k.requestLayout();
    }

    public void i() {
        ICommonCallBack iCommonCallBack;
        if (this.c && this.d && (iCommonCallBack = this.l) != null) {
            iCommonCallBack.invoke(0, null);
        }
    }

    public d(BaseFragment baseFragment, View view) {
        this.b = baseFragment;
        this.f7951a = (ImageView) view.findViewById(R.id.pdd_res_0x7f0902a2);
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f0902a4);
        this.k = view.findViewById(R.id.pdd_res_0x7f0902a3);
    }
}
