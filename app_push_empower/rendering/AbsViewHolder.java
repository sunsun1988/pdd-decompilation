package com.xunmeng.pinduoduo.app_push_empower.rendering;

import android.view.LayoutInflater;
import android.widget.RemoteViews;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_push_base.utils.ThreadCheckUtils;
import com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle$$CC;
import com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder;
import com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IDataBinder;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class AbsViewHolder<T> implements IBaseViewHolder {
    protected IDataBinder binder;
    protected final T displayData;
    protected final int mNotificationId;
    protected final String templateKey;
    protected final LayoutInflater inflater = (LayoutInflater) l.P(NewBaseApplication.getContext(), "layout_inflater");
    protected final e<RemoteViews> contentView = com.xunmeng.pinduoduo.push.a.a.a.a(new e(this) { // from class: com.xunmeng.pinduoduo.app_push_empower.rendering.a

        /* renamed from: a  reason: collision with root package name */
        private final AbsViewHolder f7717a;

        @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
        public Object get() {
            return this.f7717a.onCreateView();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7717a = this;
        }
    });

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract RemoteViews onCreateView();

    protected abstract void preloadResource();

    protected RemoteViews getContentRemoteViews() {
        return this.contentView.get();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public void preloadResourceAsync() {
        ThreadCheckUtils.shareHandlerPost(new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_push_empower.rendering.b

            /* renamed from: a  reason: collision with root package name */
            private final AbsViewHolder f7718a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7718a.preloadResourceSync();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7718a = this;
            }
        });
    }

    public AbsViewHolder(ViewHolderConfig<T> viewHolderConfig) {
        this.displayData = viewHolderConfig.getDisplayData();
        this.templateKey = viewHolderConfig.getTemplateKey();
        this.mNotificationId = viewHolderConfig.getNotificationId();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public boolean onDauDegrade() {
        return IBaseLifecycle$$CC.onDauDegrade(this);
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public void preloadResourceSync() {
        if (!isResourceReady()) {
            preloadResource();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseLifecycle
    public void onPrepare(IDataBinder iDataBinder) {
        this.binder = iDataBinder;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public Map<String, String> getExtraImpTrackParams() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.rendering.interfaces.IBaseViewHolder
    public int getNotificationId() {
        return this.mNotificationId;
    }
}
