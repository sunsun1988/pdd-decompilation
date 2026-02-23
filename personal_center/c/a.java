package com.xunmeng.pinduoduo.personal_center.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.BannerResult;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Map;
import org.json.JSONException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f19116a;
    public Context b;
    private View f;
    private FrameLayout g;
    private m h;

    public static boolean c(BannerResult bannerResult) {
        return (bannerResult == null || bannerResult.result == null || com.xunmeng.pinduoduo.aop_defensor.l.u(bannerResult.result) <= 0 || com.xunmeng.pinduoduo.aop_defensor.l.y(bannerResult.result, 0) == null || TextUtils.isEmpty(((BannerResult.Banner) com.xunmeng.pinduoduo.aop_defensor.l.y(bannerResult.result, 0)).imgUrl)) ? false : true;
    }

    private void i(final BannerResult.Banner banner) {
        Logger.logI("Personal.ActivityBannerHolder", "showImageBanner:" + banner.imgUrl, "0");
        final String str = banner.imgUrl;
        final int i = banner.contentId;
        if (AbTest.isTrue("ab_personal_fix_image_error_6980", false)) {
            if (banner.attribute != null && banner.attribute.height > 0 && banner.attribute.width > 0) {
                this.f19116a.getLayoutParams().width = ScreenUtil.getDisplayWidth(this.f19116a.getContext());
                this.f19116a.getLayoutParams().height = (ScreenUtil.getDisplayWidth(this.f19116a.getContext()) * banner.attribute.height) / banner.attribute.width;
            }
            GlideUtils.with(this.f19116a.getContext()).load(str).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.personal_center.c.a.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    a.this.e(false);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    a.this.e(true);
                    return false;
                }
            }).into(this.f19116a);
        } else if (com.xunmeng.pinduoduo.personal_center.util.e.u()) {
            GlideUtils.with(this.b).load(str).asBitmap().into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.personal_center.c.a.2
                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: c */
                public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
                    boolean z;
                    ViewGroup.LayoutParams layoutParams = a.this.f19116a.getLayoutParams();
                    if (bitmap != null) {
                        layoutParams.width = ScreenUtil.getDisplayWidth(a.this.b);
                        layoutParams.height = (int) (((layoutParams.width * 1.0f) * bitmap.getHeight()) / bitmap.getWidth());
                        a.this.f19116a.setLayoutParams(layoutParams);
                        String str2 = str;
                        if (str2 != null && str2.endsWith(".gif")) {
                            GlideUtils.with(a.this.b).load(str).into(a.this.f19116a);
                        } else {
                            a.this.f19116a.setImageBitmap(bitmap);
                        }
                    } else {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074lB", "0");
                    }
                    a aVar = a.this;
                    if (layoutParams.width > 0 && layoutParams.height > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    aVar.e(z);
                }

                @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    a.this.e(false);
                    super.onLoadFailed(exc, drawable);
                }
            });
        } else if (str != null && str.endsWith(".gif")) {
            GlideUtils.with(this.b).load(str).build().into(this.f19116a);
            e(true);
        } else if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(this.b).isWebp(true).load(str).asBitmap().into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.personal_center.c.a.3
                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: b */
                public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
                    boolean z;
                    if (bitmap != null) {
                        a.this.f19116a.setImageBitmap(bitmap);
                        ViewGroup.LayoutParams layoutParams = a.this.f19116a.getLayoutParams();
                        layoutParams.width = ScreenUtil.getDisplayWidth(a.this.b);
                        layoutParams.height = (int) (((layoutParams.width * 1.0f) * bitmap.getHeight()) / bitmap.getWidth());
                        a.this.f19116a.setLayoutParams(layoutParams);
                    } else {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074lA", "0");
                    }
                    ViewGroup.LayoutParams layoutParams2 = a.this.f19116a.getLayoutParams();
                    a aVar = a.this;
                    if (layoutParams2.width > 0 && layoutParams2.height > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    aVar.e(z);
                }

                @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    a.this.e(false);
                    super.onLoadFailed(exc, drawable);
                }
            });
        }
        final IEventTrack.Builder with = ITracker.event().with(this.b);
        if (banner.expTrack != null) {
            for (Map.Entry<String, String> entry : banner.expTrack.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    with = with.append(entry.getKey(), entry.getValue());
                }
            }
        }
        with.impr().track();
        this.f19116a.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.a.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str2;
                if (aa.a()) {
                    return;
                }
                with.click().track();
                if (banner.url != null) {
                    str2 = PageUrlJoint.pageUrlWithSuffix(banner.url) + "refer_content_id=" + i;
                } else {
                    str2 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.api_login.b.a.a().b().i(a.this.b, RouterService.getInstance().url2ForwardProps(str2));
            }
        });
    }

    private void j(View view, DynamicViewEntity dynamicViewEntity, String str) {
        Logger.logI("Personal.ActivityBannerHolder", "abFixTemplateChange mPersonalDynamicViewHolder:" + this.h, "0");
        if (this.h == null) {
            this.h = new m();
        }
        com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> a2 = this.h.a(view, dynamicViewEntity);
        int i = 67;
        DynamicTemplateEntity dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity();
        if (dynamicTemplateEntity != null) {
            try {
                if (dynamicTemplateEntity.getFileInfo() != null) {
                    int optInt = com.xunmeng.pinduoduo.aop_defensor.k.a(String.valueOf(dynamicTemplateEntity.getFileInfo())).optInt("card_height");
                    if (optInt > 0) {
                        i = optInt;
                    }
                }
            } catch (JSONException e) {
                Logger.logI("Personal.ActivityBannerHolder", "card_height json exception:" + e, "0");
            }
        }
        a2.u(ScreenUtil.getDisplayWidth(this.b), ScreenUtil.dip2px(i));
        a2.bindData(dynamicViewEntity);
        new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.b, dynamicViewEntity, a2.af(), null, -1, str).track();
    }

    public void d(BannerResult bannerResult, String str) {
        if (bannerResult != null && bannerResult.result != null && com.xunmeng.pinduoduo.aop_defensor.l.u(bannerResult.result) > 0 && com.xunmeng.pinduoduo.aop_defensor.l.y(bannerResult.result, 0) != null) {
            BannerResult.Banner banner = (BannerResult.Banner) com.xunmeng.pinduoduo.aop_defensor.l.y(bannerResult.result, 0);
            if (com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(banner) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(banner.getDynamicTemplateEntity())) {
                this.g.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.f19116a, 8);
                j(this.g, banner, str);
                return;
            }
            this.g.setVisibility(8);
            i(banner);
        }
    }

    public void e(boolean z) {
        int i;
        ImageView imageView = this.f19116a;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
        View view = this.f;
        if (!z) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
    }

    public a(View view) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090991);
        this.f19116a = imageView;
        imageView.setContentDescription(ImString.get(R.string.app_personal_banner_picture));
        this.f = view.findViewById(R.id.pdd_res_0x7f0905be);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0909e7);
        this.g = frameLayout;
        frameLayout.setContentDescription(ImString.get(R.string.app_personal_banner_picture));
        this.f19116a.setTag(R.id.pdd_res_0x7f091126, "97425");
        this.b = view.getContext();
    }
}
