package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.content.Context;
import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;
import com.xunmeng.pinduoduo.entity.BannerEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<List<BannerEntity>>, C0524a> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0524a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public ImageView f10150a;

        public void b(final BannerEntity bannerEntity) {
            if (bannerEntity == null) {
                return;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10150a.getLayoutParams();
            final Context context = this.f10150a.getContext();
            int width = bannerEntity.getWidth();
            int height = bannerEntity.getHeight();
            String img_url = bannerEntity.getImg_url();
            if (width > 0 && height > 0) {
                float f = (height * 1.0f) / width;
                int displayWidth = ScreenUtil.getDisplayWidth();
                layoutParams.width = displayWidth;
                layoutParams.height = (int) (f * displayWidth);
                this.f10150a.setLayoutParams(layoutParams);
            } else {
                layoutParams.height = ScreenUtil.dip2px(25.0f);
            }
            GlideUtils.with(context).load(img_url).placeholder(0).dontAnimate().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(this.f10150a);
            this.f10150a.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.a.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.api_login.a.a.b(context, com.xunmeng.pinduoduo.router.e.C(bannerEntity.getUrl()), NewEventTrackerUtils.with(view.getContext()).pageElSn(98963).append("page_sn", "10051").append("to_url", Uri.encode(bannerEntity.getUrl())).click().track());
                }
            });
        }

        public C0524a(View view) {
            super(view);
            this.f10150a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: d */
    public C0524a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new C0524a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0717, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: e */
    public void c(C0524a c0524a, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<List<BannerEntity>> eVar, int i) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(eVar.b()) > 0) {
            c0524a.b((BannerEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(eVar.b(), 0));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
    }
}
