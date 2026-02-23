package com.xunmeng.pinduoduo.comment.j;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.utils.f;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m implements com.xunmeng.pinduoduo.base.lifecycle.a {
    private View b;
    private View c;
    private View d;
    private View e;
    private TextView f;
    private TextView g;
    private Context h;
    private f.a i;
    private com.xunmeng.pinduoduo.comment.l.a j;

    private void k() {
        if (this.c == null) {
            View inflate = ((ViewStub) this.b.findViewById(R.id.pdd_res_0x7f091e72)).inflate();
            this.c = inflate;
            this.d = inflate.findViewById(R.id.pdd_res_0x7f0913f5);
            this.f = (TextView) this.c.findViewById(R.id.pdd_res_0x7f0919cd);
            this.g = (TextView) this.c.findViewById(R.id.pdd_res_0x7f090398);
            this.e = this.c.findViewById(R.id.pdd_res_0x7f091d1e);
            this.g.setOnClickListener(this.j);
            this.e.setOnClickListener(this.j);
            l();
        }
    }

    private void l() {
        int i;
        Context context = this.h;
        if (context instanceof Activity) {
            i = com.xunmeng.pinduoduo.comment_base.c.d.a((Activity) context);
        } else {
            i = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        marginLayoutParams.topMargin = ((i - ScreenUtil.dip2px(81.0f)) / 2) - ScreenUtil.dip2px(46.0f);
        this.d.setLayoutParams(marginLayoutParams);
    }

    @Override // com.xunmeng.pinduoduo.base.lifecycle.a
    public void S(boolean z, VisibleType visibleType) {
        boolean z2;
        Logger.logI("PermissionViewHolder", "onBecomeVisible visible:" + z + ", visibleType:" + visibleType, "0");
        if (z) {
            Context context = this.h;
            if ((context instanceof Activity) && x.a(context) && com.xunmeng.pinduoduo.comment_base.c.b.c((Activity) this.h, 4)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.i.a(z2);
        }
    }

    public void a(boolean z) {
        String str;
        Context context = this.h;
        if (!(context instanceof Activity)) {
            return;
        }
        boolean c = com.xunmeng.pinduoduo.comment_base.c.b.c((Activity) context, 4);
        boolean c2 = com.xunmeng.pinduoduo.comment_base.c.b.c((Activity) this.h, 5);
        Logger.logI("PermissionViewHolder", "onPermissionResult hasCameraPermission:" + c + ", hasAudioPermission:" + c2 + ", isTakeCamera:" + z, "0");
        int i = 0;
        if (!z) {
            if (c && c2) {
                c = true;
            } else {
                c = false;
            }
        }
        if (!c) {
            k();
        }
        View view = this.c;
        if (view != null && this.f != null) {
            if (c) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            TextView textView = this.f;
            if (z) {
                str = ImString.get(R.string.app_comment_camera_camera_no_permission_image);
            } else {
                str = ImString.get(R.string.app_comment_camera_camera_no_permission_video);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        }
    }

    public m(View view, com.xunmeng.pinduoduo.comment.l.a aVar, f.a aVar2) {
        this.h = view.getContext();
        this.b = view;
        this.j = aVar;
        this.i = aVar2;
    }
}
