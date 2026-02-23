package com.xunmeng.pinduoduo.comment.l;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.comment.camera_video.t;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.comment.utils.f;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public f.a f13621a;
    private View.OnClickListener d;
    private View.OnClickListener e;
    private View.OnClickListener f;

    public a(View.OnClickListener onClickListener, f.a aVar) {
        this.d = onClickListener;
        this.f13621a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CommentCameraViewModel commentCameraViewModel;
        String str;
        Context context = view.getContext();
        if (!(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity instanceof FragmentActivity) {
            commentCameraViewModel = CommentCameraViewModel.a((FragmentActivity) activity);
        } else {
            commentCameraViewModel = new CommentCameraViewModel();
        }
        int id = view.getId();
        if (id != R.id.pdd_res_0x7f090e08 && id != R.id.pdd_res_0x7f090e09 && id != R.id.pdd_res_0x7f0906cc && id != R.id.pdd_res_0x7f0906cd && id != R.id.pdd_res_0x7f09069c) {
            if (id == R.id.pdd_res_0x7f090398) {
                if (commentCameraViewModel.b().f13623a) {
                    if (commentCameraViewModel.b().d) {
                        return;
                    }
                    PermissionManager.goPermissionSettings(activity);
                    t.x(activity, 1);
                    return;
                }
                boolean c = com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 4);
                if (!com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 5) || !c) {
                    PermissionManager.goPermissionSettings(activity);
                }
                if (!c) {
                    t.x(activity, 1);
                    return;
                }
                return;
            }
            return;
        }
        boolean c2 = com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 4);
        boolean c3 = com.xunmeng.pinduoduo.comment_base.c.b.c(activity, 5);
        boolean z = commentCameraViewModel.b().f13623a;
        StringBuilder sb = new StringBuilder();
        sb.append("onClick.comment ");
        if (id == R.id.pdd_res_0x7f090e08) {
            str = "beauty";
        } else {
            str = "effect";
        }
        sb.append(str);
        sb.append(", hasCameraPermission:");
        sb.append(c2);
        sb.append(", hasAudioPermission:");
        sb.append(c3);
        sb.append(", isTakeCamera:");
        sb.append(z);
        Logger.logI("Comment.OnCheckPermissionClickListener", sb.toString(), "0");
        if (z && !c2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ah", "0");
            f.a(activity, new f.a() { // from class: com.xunmeng.pinduoduo.comment.l.a.1
                @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                public void a(boolean z2) {
                    a.this.f13621a.a(z2);
                }
            });
        } else if (!z && (!c2 || !c3)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ai", "0");
            f.c(activity, new f.a() { // from class: com.xunmeng.pinduoduo.comment.l.a.2
                @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                public void a(boolean z2) {
                    a.this.f13621a.a(z2);
                }
            });
        } else if (id != R.id.pdd_res_0x7f0906cc && id != R.id.pdd_res_0x7f0906cd) {
            if (id == R.id.pdd_res_0x7f09069c) {
                this.f.onClick(view);
            } else {
                this.d.onClick(view);
            }
        } else {
            this.e.onClick(view);
        }
    }

    public void b(View.OnClickListener onClickListener) {
        this.e = onClickListener;
    }

    public void c(View.OnClickListener onClickListener) {
        this.f = onClickListener;
    }
}
