package com.xunmeng.pinduoduo.n;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.g;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements View.OnClickListener, IScreenShotService.b {

    /* renamed from: a  reason: collision with root package name */
    public View f18224a;
    public InterfaceC0742a b;
    private Context f;
    private ViewGroup g;
    private ImageView h;
    private ViewGroup i;
    private IScreenShotService j;
    private List<AppShareChannel> k = new ArrayList();
    private ai l;
    private int m;
    private int n;
    private PddHandler o;
    private PddHandler.b p;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0742a {
        ai a();
    }

    public void e() {
        this.f = null;
        this.j.destroy();
    }

    private void q() {
        this.h = (ImageView) this.f18224a.findViewById(R.id.pdd_res_0x7f090c08);
        this.g = (ViewGroup) this.f18224a.findViewById(R.id.pdd_res_0x7f091d9c);
    }

    private void r() {
        if (!this.j.isStarted()) {
            this.j.setListener(this);
            this.j.start();
        }
    }

    private void s() {
        if (this.j.isStarted()) {
            this.j.stop();
            this.j.setListener((IScreenShotService.b) null);
        }
    }

    public void c(ai aiVar, List<AppShareChannel> list, int i, int i2) {
        this.l = aiVar;
        this.k.clear();
        this.k.addAll(list);
        this.m = i;
        this.n = i2;
        r();
    }

    public void d() {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.removeView(this.f18224a);
        }
        s();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC0742a interfaceC0742a = this.b;
        if (interfaceC0742a != null) {
            this.l = interfaceC0742a.a();
        }
        if (this.l == null) {
            return;
        }
        EventTrackSafetyUtils.with(this.f).pageElSn(this.n).click().track();
        ShareService.getInstance().showSharePopup(this.f, this.l, this.k, new g() { // from class: com.xunmeng.pinduoduo.n.a.3
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, ai aiVar, v vVar) {
                super.d(appShareChannel, aiVar, vVar);
                vVar.f();
            }
        }, null);
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService.b
    public void onShot(String str) {
        l.T(this.f18224a, 8);
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        if (decodeFile != null) {
            this.l.s = decodeFile;
            l.T(this.f18224a, 0);
            this.h.setImageBitmap(decodeFile);
            this.o.removeMessages(1);
            this.o.sendEmptyMessageDelayed("ScreenShareManager#onShot", 1, 5000L);
            EventTrackSafetyUtils.with(this.f).pageElSn(this.m).impr().track();
            if (this.i != null && this.f18224a.getParent() == null) {
                this.i.addView(this.f18224a, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        l.T(this.f18224a, 8);
    }

    public a(Context context) {
        this.f = context;
        Window window = ((Activity) context).getWindow();
        if (window == null) {
            return;
        }
        IScreenShotService iScreenShotService = (IScreenShotService) Router.build("screen_service").getModuleService(IScreenShotService.class);
        this.j = iScreenShotService;
        iScreenShotService.initService(context, new IScreenShotService.a().a(true).b(this));
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c070d, (ViewGroup) null, false);
        this.f18224a = inflate;
        inflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.n.a.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                l.T(a.this.f18224a, 8);
                return false;
            }
        });
        q();
        this.i = (ViewGroup) window.getDecorView();
        this.g.setOnClickListener(this);
        l.T(this.f18224a, 8);
        this.p = new PddHandler.b() { // from class: com.xunmeng.pinduoduo.n.a.2
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    l.T(a.this.f18224a, 8);
                }
            }
        };
        this.o = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, this.p);
    }
}
