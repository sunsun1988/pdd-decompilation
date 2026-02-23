package com.xunmeng.pinduoduo.app_push_empower.stark_notification.a;

import android.app.Notification;
import android.os.Build;
import com.xunmeng.pinduoduo.app_push_empower.stark_notification.main.IStark;
import com.xunmeng.pinduoduo.app_push_empower.stark_notification.main.StarkOption;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.helper.NotificationHelper;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j extends a implements IStark.IUnfold {
    boolean e;
    int f;
    int g;
    int h;
    boolean i;

    public static j j(StarkOption starkOption, int i) {
        return new j(starkOption.isVivoUnfold(), starkOption.getVivoUnfoldPriority(), starkOption.isVivoUnfoldLimit(), i);
    }

    private boolean l() {
        if (this.h == 0) {
            return true;
        }
        return false;
    }

    private int m(boolean z) {
        if (!this.e) {
            return 3;
        }
        if (!k()) {
            return 1;
        }
        if (z && !com.xunmeng.pinduoduo.app_push_base.b.a.a().b(this.g, this.f)) {
            return 2;
        }
        return 0;
    }

    public j(boolean z, int i, boolean z2, int i2) {
        boolean z3 = false;
        this.i = false;
        this.e = z;
        this.f = i;
        this.g = i2;
        this.h = m(z2);
        if (com.xunmeng.pinduoduo.app_push_base.e.b() && com.xunmeng.pinduoduo.app_push_base.d.b()) {
            z3 = true;
        }
        this.i = z3;
    }

    private boolean k() {
        if (RomOsUtil.c() && Build.VERSION.SDK_INT >= 20) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.stark_notification.a.a
    public void a(NotificationHelper.Builder builder, b bVar) {
        if (l() && this.i) {
            builder.setGroupSummery(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.stark_notification.a.a
    public void b(Notification notification, b bVar) {
        if (l() && !this.i) {
            notification.flags |= 512;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.stark_notification.main.IStark.IUnfold
    public int unfoldStatus() {
        return this.h;
    }
}
