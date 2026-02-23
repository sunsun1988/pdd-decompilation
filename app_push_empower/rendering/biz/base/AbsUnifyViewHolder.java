package com.xunmeng.pinduoduo.app_push_empower.rendering.biz.base;

import android.app.Notification;
import android.content.Context;
import android.widget.RemoteViews;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_push_base.a.b;
import com.xunmeng.pinduoduo.app_push_base.d;
import com.xunmeng.pinduoduo.app_push_base.utils.b;
import com.xunmeng.pinduoduo.app_push_empower.rendering.AbsViewHolder;
import com.xunmeng.pinduoduo.app_push_empower.rendering.ViewHolderConfig;
import com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IDataBinder;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.push.refactor.DrogonOptions;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class AbsUnifyViewHolder<T> extends AbsViewHolder<T> {
    private final b logger;
    private final boolean mNeedAddPddLogo;
    protected final DrogonOptions mOptions;
    protected final b.a mTextInfo;

    protected abstract ResourceConfig getResourceConfig();

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public String getContent() {
        return this.mTextInfo.b().toString();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public String getJumpUrl() {
        return this.mOptions.getContent();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public String getTitle() {
        return this.mTextInfo.a().toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.AbsViewHolder
    public RemoteViews onCreateView() {
        this.logger.b("[initRemoteView]");
        ResourceConfig resourceConfig = getResourceConfig();
        Context context = NewBaseApplication.getContext();
        RemoteViews remoteViews = new RemoteViews(l.F(context), resourceConfig.getContentLayout());
        RemoteViews remoteViews2 = new RemoteViews(l.F(context), resourceConfig.getContainerLayout());
        remoteViews2.addView(R.id.pdd_res_0x7f09002f, null);
        remoteViews2.addView(R.id.pdd_res_0x7f09002f, remoteViews);
        com.xunmeng.pinduoduo.app_push_base.a.b bVar = this.logger;
        bVar.b("[initRemoteView] add pdd logo ab: " + d.a() + ", val: " + this.mNeedAddPddLogo);
        return remoteViews2;
    }

    public AbsUnifyViewHolder(ViewHolderConfig<T> viewHolderConfig, DrogonOptions drogonOptions) {
        super(viewHolderConfig);
        this.logger = com.xunmeng.pinduoduo.app_push_base.a.b.a("Empower.AbsUnifyViewHolder");
        this.mOptions = drogonOptions;
        this.mTextInfo = com.xunmeng.pinduoduo.app_push_base.utils.b.a(drogonOptions.getTitle(), drogonOptions.getHwRealTitle(), drogonOptions.getMessage(), drogonOptions.getHwRealMessage());
        this.mNeedAddPddLogo = drogonOptions.isAddPddLogo();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public int onMakeBuilder(NotificationHelper.Builder builder, boolean z) {
        builder.setContentTitle(getTitle()).setContentText(getContent()).setContent(this.contentView.get()).setWhen(p.c(com.xunmeng.pinduoduo.app_push_base.b.b())).setAutoCancel(true).setSmallIcon(R.drawable.pdd_res_0x7f070005);
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public int onMakeNotification(Notification notification, boolean z) {
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.AbsViewHolder, com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public void onPrepare(IDataBinder iDataBinder) {
        this.binder = iDataBinder;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.AbsViewHolder, com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public boolean onDauDegrade() {
        return false;
    }
}
