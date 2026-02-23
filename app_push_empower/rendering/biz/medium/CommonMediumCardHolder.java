package com.xunmeng.pinduoduo.app_push_empower.rendering.biz.medium;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_push_base.a.b;
import com.xunmeng.pinduoduo.app_push_empower.rendering.ViewHolderConfig;
import com.xunmeng.pinduoduo.app_push_empower.rendering.biz.base.AbsUnifyViewHolder;
import com.xunmeng.pinduoduo.app_push_empower.rendering.biz.base.ClientMixContent;
import com.xunmeng.pinduoduo.app_push_empower.rendering.biz.base.ResourceConfig;
import com.xunmeng.pinduoduo.app_push_empower.rendering.c;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.push.a;
import com.xunmeng.pinduoduo.push.refactor.DrogonOptions;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.Router;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CommonMediumCardHolder extends AbsUnifyViewHolder<ClientMixContent> {
    private final b logger;
    a manager;
    private final boolean mediumCard;

    private Bundle assembleCommonClickExtras() {
        Bundle bundle = new Bundle();
        bundle.putString("landing_url", getJumpUrl());
        return bundle;
    }

    public static boolean enableNewUnifyHolder() {
        if (p.b(com.xunmeng.pinduoduo.app_push_empower.b.a.h.get()) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.biz.base.AbsUnifyViewHolder
    public ResourceConfig getResourceConfig() {
        return new ResourceConfig(getContentLayoutId(), 96);
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public boolean isResourceReady() {
        return c.c(((ClientMixContent) this.displayData).fileUrl, ((ClientMixContent) this.displayData).params);
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.AbsViewHolder
    protected void preloadResource() {
        c.f(((ClientMixContent) this.displayData).fileUrl, ((ClientMixContent) this.displayData).params);
    }

    public CommonMediumCardHolder(ViewHolderConfig<ClientMixContent> viewHolderConfig, DrogonOptions drogonOptions) {
        super(viewHolderConfig, drogonOptions);
        b a2 = b.a("Empower.CommonMediumCardHolder");
        this.logger = a2;
        this.manager = (a) Router.build("dynamic_mix_manager").getModuleService(a.class);
        this.mediumCard = com.xunmeng.pinduoduo.app_push_empower.a.a.b();
        a2.b("init CommonMediumCardHolder, id:" + this.mNotificationId);
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.biz.base.AbsUnifyViewHolder, com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public int onMakeBuilder(NotificationHelper.Builder builder, boolean z) {
        boolean z2;
        int onMakeBuilder = super.onMakeBuilder(builder, z);
        if (onMakeBuilder != 1) {
            return onMakeBuilder;
        }
        int i = 14;
        if (this.mediumCard) {
            Bitmap textEnhancedDynamicBitmap = this.manager.getTextEnhancedDynamicBitmap(((ClientMixContent) this.displayData).fileUrl, ((ClientMixContent) this.displayData).params, ((ClientMixContent) this.displayData).textEnhanceParams);
            if (textEnhancedDynamicBitmap == null) {
                this.logger.e("[onMakeBuilder] getTextEnhancedDynamicBitmap null.");
                return 16;
            }
            RemoteViews remoteViews = this.contentView.get();
            remoteViews.setImageViewBitmap(R.id.pdd_res_0x7f090033, textEnhancedDynamicBitmap);
            if (this.binder != null) {
                remoteViews.setOnClickPendingIntent(R.id.pdd_res_0x7f090033, this.binder.createForwardIntent(getJumpUrl(), assembleCommonClickExtras(), Integer.valueOf(Math.abs(RandomUtils.getInstance().nextInt())), false));
            }
            if (com.xunmeng.pinduoduo.app_push_empower.a.a.a(NewBaseApplication.getContext(), builder, remoteViews)) {
                i = 1;
            }
            b bVar = this.logger;
            Object[] objArr = new Object[2];
            if (i == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            objArr[0] = Boolean.valueOf(z2);
            objArr[1] = Integer.valueOf(this.mNotificationId);
            bVar.c("[onMakeBuilder] build medium card suc:%b, notificationId:%d", objArr);
            return i;
        }
        this.logger.c("[onMakeBuilder] not medium card, will degrade to empty model, notificationId:%d", Integer.valueOf(this.mNotificationId));
        return 14;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public void onShowSuccess(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public void onStart(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public int getContentLayoutId() {
        return R.layout.pdd_res_0x7f0c0059;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public void onClear() {
    }
}
