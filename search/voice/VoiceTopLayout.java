package com.xunmeng.pinduoduo.search.voice;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.app_base_ui.widget.LoadingHeader;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.search.voice.VoiceComponent;
import com.xunmeng.pinduoduo.search.voice.WaveView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class VoiceTopLayout extends LinearLayout {
    private r A;
    private VoiceComponent.b B;
    private int C;
    private Map<String, String> D;
    private PDDFragment E;

    /* renamed from: a  reason: collision with root package name */
    View f20470a;
    List<String> b;
    private WaveView l;
    private LinearLayout m;
    private ConstraintLayout n;
    private TextView o;
    private RecyclerView p;
    private TextView q;
    private TextView r;
    private IconSVGView s;
    private ConstraintLayout t;
    private RelativeLayout u;
    private LinearLayout v;
    private LoadingHeader w;
    private View x;
    private boolean y;
    private String z;

    public void d(boolean z) {
        if (z) {
            this.o.setVisibility(0);
            this.p.setVisibility(0);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.p, AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.o, AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(200L);
            ofFloat2.setDuration(200L);
            ofFloat.start();
            ofFloat2.start();
            this.v.setVisibility(8);
            return;
        }
        this.o.setVisibility(4);
        this.p.setVisibility(4);
        this.v.setVisibility(0);
    }

    public void f(CharSequence charSequence, int i) {
        g(charSequence, null, i);
    }

    public void setHasInternet(boolean z) {
        if (z) {
            this.m.setVisibility(8);
            this.n.setVisibility(0);
            d(true);
            return;
        }
        this.n.setVisibility(8);
        this.m.setVisibility(0);
        af.c(this.E, 2000680, this.D);
    }

    public void setIsEnoughTime(boolean z) {
        d(false);
        if (!z) {
            f(ImString.get(R.string.app_search_voice_not_enough_time_hint), 1);
            af.c(this.E, 2019797, this.D);
            return;
        }
        this.v.setVisibility(8);
    }

    public void g(CharSequence charSequence, JsonElement jsonElement, int i) {
        LoadingHeader loadingHeader = this.w;
        if (loadingHeader == null) {
            return;
        }
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        loadingHeader.c();
                        this.w.setVisibility(8);
                        this.v.setVisibility(8);
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 4);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 4);
                        this.v.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, charSequence);
                        this.w.c();
                        this.w.setVisibility(8);
                    }
                } else {
                    this.v.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 4);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, charSequence);
                    this.w.setVisibility(0);
                    this.w.b();
                }
            } else {
                this.v.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, charSequence);
                this.w.c();
                this.w.setVisibility(8);
            }
        } else {
            VoiceComponent.b bVar = this.B;
            if (bVar != null) {
                bVar.S(charSequence, this.z, jsonElement);
            }
            this.w.c();
            this.w.setVisibility(8);
            this.v.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 4);
        }
        d(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        if (this.u.getHeight() < ScreenUtil.dip2px(86.0f)) {
            this.s.setVisibility(8);
        } else {
            this.s.setVisibility(0);
        }
    }

    public void setButtonState(int i) {
        if (i != 0) {
            if (i == 1) {
                this.t.setVisibility(0);
                this.r.setVisibility(8);
                this.y = true;
                return;
            }
            return;
        }
        this.t.setVisibility(8);
        this.r.setVisibility(0);
        this.y = false;
    }

    public void setVoiceSuggestion(List<String> list) {
        this.b = list;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        while (true) {
            if (u < 0) {
                break;
            }
            double d = this.C;
            Double.isNaN(d);
            double d2 = com.xunmeng.pinduoduo.app_search_common.b.a.q;
            Double.isNaN(d2);
            double d3 = (d * 0.4375d) - d2;
            double d4 = com.xunmeng.pinduoduo.app_search_common.b.a.L;
            Double.isNaN(d4);
            double d5 = d3 - d4;
            double d6 = com.xunmeng.pinduoduo.app_search_common.b.a.g;
            Double.isNaN(d6);
            if (com.xunmeng.pinduoduo.app_search_common.b.a.s * 2 * u < d5 - d6) {
                this.b = list.subList(0, u);
                break;
            } else if (u == 0) {
                this.b = list.subList(0, u);
                break;
            } else {
                u--;
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) > 3) {
            this.b = this.b.subList(0, 3);
        }
        this.A.q(this.b);
    }

    public VoiceTopLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList();
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0485, this);
        this.f20470a = inflate;
        this.l = (WaveView) inflate.findViewById(R.id.pdd_res_0x7f091ef5);
        this.m = (LinearLayout) this.f20470a.findViewById(R.id.pdd_res_0x7f090ef1);
        this.n = (ConstraintLayout) this.f20470a.findViewById(R.id.pdd_res_0x7f090ef5);
        this.r = (TextView) this.f20470a.findViewById(R.id.pdd_res_0x7f091785);
        this.t = (ConstraintLayout) this.f20470a.findViewById(R.id.pdd_res_0x7f090def);
        this.u = (RelativeLayout) this.f20470a.findViewById(R.id.pdd_res_0x7f0913b8);
        this.s = (IconSVGView) this.f20470a.findViewById(R.id.pdd_res_0x7f090a04);
        this.q = (TextView) this.f20470a.findViewById(R.id.pdd_res_0x7f091c5c);
        this.o = (TextView) this.f20470a.findViewById(R.id.pdd_res_0x7f091bca);
        this.p = (RecyclerView) this.f20470a.findViewById(R.id.pdd_res_0x7f091492);
        this.v = (LinearLayout) this.f20470a.findViewById(R.id.pdd_res_0x7f090f35);
        LoadingHeader loadingHeader = (LoadingHeader) this.f20470a.findViewById(R.id.pdd_res_0x7f091cfe);
        this.w = loadingHeader;
        if (loadingHeader != null) {
            loadingHeader.setLoadingImage(R.drawable.pdd_res_0x7f070502);
        }
        this.x = this.f20470a.findViewById(R.id.pdd_res_0x7f090bbf);
        this.A = new r(context);
        WaveView waveView = this.l;
        if (waveView != null) {
            waveView.setVoiceStateListener(new WaveView.a() { // from class: com.xunmeng.pinduoduo.search.voice.VoiceTopLayout.1
                @Override // com.xunmeng.pinduoduo.search.voice.WaveView.a
                public void c() {
                    VoiceTopLayout.this.t.setVisibility(8);
                    VoiceTopLayout.this.r.setVisibility(8);
                }

                @Override // com.xunmeng.pinduoduo.search.voice.WaveView.a
                public void b() {
                }
            });
        }
        this.p.setAdapter(this.A);
        this.p.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.search.voice.VoiceTopLayout.2
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
                super.getItemOffsets(rect, i, recyclerView);
                if (i != VoiceTopLayout.this.A.getItemCount() - 1) {
                    rect.bottom = com.xunmeng.pinduoduo.app_search_common.b.a.s;
                }
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.p.setLayoutManager(linearLayoutManager);
    }

    public VoiceTopLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new ArrayList();
    }

    public boolean c() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getVisibility() != 0 && i == 0) {
            com.google.gson.g gVar = new com.google.gson.g();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.A.g());
            while (V.hasNext()) {
                gVar.c((String) V.next());
            }
            PDDFragment pDDFragment = this.E;
            if (pDDFragment != null) {
                af.f(pDDFragment).pageElSn(2000338).appendTrans("suggestion_query", (JsonElement) gVar).impr().track();
            }
        }
        super.setVisibility(i);
        if (i == 0) {
            ThreadPool.getInstance().uiTaskWithView(this.u, ThreadBiz.Search, "VoiceTopLayout#setVisibility", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.voice.k

                /* renamed from: a  reason: collision with root package name */
                private final VoiceTopLayout f20484a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20484a.h();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20484a = this;
                }
            });
        }
    }

    public void setFragment(PDDFragment pDDFragment) {
        this.E = pDDFragment;
    }

    public void setListId(String str) {
        this.z = str;
    }

    public void setOnVoiceSearchListener(VoiceComponent.b bVar) {
        this.B = bVar;
    }

    public void setTrackInfo(Map<String, String> map) {
        this.D = map;
    }

    public void setViewHeight(int i) {
        this.C = i;
    }

    public boolean e() {
        return this.y;
    }

    public RelativeLayout getCancelSpace() {
        return this.u;
    }

    public WaveView getWaveView() {
        return this.l;
    }
}
