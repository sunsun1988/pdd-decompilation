package com.xunmeng.pinduoduo.image_search.new_version;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ToastUtil;
import com.bumptech.glide.request.target.Target;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.image_search.ImageSearchResultTabFragment;
import com.xunmeng.pinduoduo.image_search.entity.ImageCategoryInfo;
import com.xunmeng.pinduoduo.image_search.entity.ImageCategoryItem;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchRecord;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResponse;
import com.xunmeng.pinduoduo.image_search.entity.MoreSortEntity;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import com.xunmeng.pinduoduo.image_search.entity.c;
import com.xunmeng.pinduoduo.image_search.entity.h;
import com.xunmeng.pinduoduo.image_search.h.h;
import com.xunmeng.pinduoduo.image_search.h.q;
import com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchModel;
import com.xunmeng.pinduoduo.image_search.widget.ImageScrollView;
import com.xunmeng.pinduoduo.image_search.widget.ImageSearchNestedScrollContainer;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NewImageSearchFragment extends PDDFragment implements View.OnClickListener, TabLayout.b, com.xunmeng.pinduoduo.app_search_common.d.b, com.xunmeng.pinduoduo.base.fragment.a, com.xunmeng.pinduoduo.image_search.c.f, com.xunmeng.pinduoduo.image_search.e.a, ImageSearchNestedScrollContainer.a {
    public static com.android.efix.a s;
    private String aB;
    private int aC;
    private int aD;
    private int aG;
    private int aH;
    private Dialog aI;
    private com.xunmeng.pinduoduo.image_search.i.d aJ;
    private ImageSearchNestedScrollContainer aK;
    private RelativeLayout aL;
    private ImageScrollView aM;
    private ConstraintLayout aN;
    private ImageView aO;
    private ImageView aP;
    private com.xunmeng.pinduoduo.image_search.widget.f aQ;
    private TabLayout aR;
    private TextView aS;
    private View aT;
    private Vibrator aU;
    private NewImageSearchModel aV;
    private com.xunmeng.pinduoduo.image_search.c.e aW;
    private com.xunmeng.pinduoduo.image_search.j.a aX;
    private ImageSearchResultTabFragment aY;
    private TabLayout.e aZ;
    private PddHandler bA;
    private Runnable bB;
    private RectF bC;
    private RectF bD;
    private boolean bE;
    private z bM;
    private ba ba;
    private MoreSortEntity bb;
    private String bc;
    private String bd;
    private String be;
    private String bf;
    private String bg;
    private boolean bh;
    private int bl;
    private int bm;
    private View bn;
    private View bo;
    private ValueAnimator bp;
    private RecyclerView bq;
    private boolean bu;
    private int bw;
    private int bx;
    @EventTrackInfo(key = BaseFragment.EXTRA_KEY_PUSH_URL)
    private String imageUrl;
    @EventTrackInfo(key = "page_name", value = "pic_search")
    private String pageName;
    @EventTrackInfo(key = Consts.PAGE_SOURCE)
    private String source;
    @EventTrackInfo(key = "version", value = "new")
    private String version;
    @EventTrackInfo(key = "page_sn", value = "14038")
    private String pageSn = "14038";
    @EventTrackInfo(key = "search_met")
    private String searchMet = com.pushsdk.a.d;
    @EventTrackInfo(key = "sort")
    private String sort = SearchSortType.DEFAULT.sort();
    @EventTrackInfo(key = "is_first")
    private String isFirstSearch = "1";
    private int aE = ScreenUtil.dip2px(60.5f);
    private int aF = -com.xunmeng.pinduoduo.business_ui.a.a.p;
    private boolean bi = true;
    private boolean bj = false;
    private boolean bk = false;
    private WeakReference<Dialog> br = null;
    private WeakReference<View.OnClickListener> bs = null;
    private boolean bt = true;
    private boolean bv = true;
    private boolean by = false;
    private boolean bz = false;
    private boolean bF = false;
    private final Observer<String> bG = new Observer(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.b

        /* renamed from: a  reason: collision with root package name */
        private final NewImageSearchFragment f16533a;

        @Override // android.arch.lifecycle.Observer
        public void onChanged(Object obj) {
            this.f16533a.Q((String) obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16533a = this;
        }
    };
    private h.a bH = new h.a() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.1
        public static com.android.efix.a b;

        @Override // com.xunmeng.pinduoduo.image_search.h.h.a
        public void a(Bitmap bitmap) {
            if (com.android.efix.d.c(new Object[]{bitmap}, this, b, false, 8528).f1422a) {
                return;
            }
            NewImageSearchFragment.this.aP.setImageBitmap(bitmap);
            com.xunmeng.pinduoduo.aop_defensor.l.U(NewImageSearchFragment.this.aP, 0);
            NewImageSearchFragment.this.bh = true;
        }
    };
    private com.xunmeng.pinduoduo.image_search.m bI = new com.xunmeng.pinduoduo.image_search.m() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.6

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f16504a;

        @Override // com.bumptech.glide.request.e
        public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f16504a, false, 8533);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if ((target instanceof com.bumptech.glide.request.target.l) && ((com.bumptech.glide.request.target.l) target).a() == NewImageSearchFragment.this.aO && NewImageSearchFragment.this.ba != null) {
                NewImageSearchFragment.this.ba.t(obj);
            }
            return false;
        }
    };
    private RecyclerView.OnScrollListener bJ = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.7

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f16505a;

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, f16505a, false, 8537).f1422a) {
                return;
            }
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            boolean z;
            int i3;
            int i4;
            int i5 = 0;
            if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f16505a, false, 8541).f1422a) {
                return;
            }
            super.onScrolled(recyclerView, i, i2);
            NewImageSearchFragment newImageSearchFragment = NewImageSearchFragment.this;
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            newImageSearchFragment.bz = z;
            if (NewImageSearchFragment.this.aK != null && NewImageSearchFragment.this.aK.getScrollY() == NewImageSearchFragment.this.aK.getInitScrollY()) {
                int measuredHeight = NewImageSearchFragment.this.bo.getMeasuredHeight();
                if (i2 != 0 && measuredHeight != 0) {
                    if (NewImageSearchFragment.this.bp != null && NewImageSearchFragment.this.bp.isRunning()) {
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) NewImageSearchFragment.this.bn.getLayoutParams();
                    boolean j = com.xunmeng.pinduoduo.image_search.h.k.j();
                    if (j && recyclerView.getScrollState() == 1) {
                        if (i2 > 0) {
                            layoutParams.topMargin = Math.max(layoutParams.topMargin - Math.min(i2, measuredHeight), -measuredHeight);
                        } else {
                            layoutParams.topMargin = Math.min(layoutParams.topMargin + Math.min(-i2, 0), 0);
                        }
                        NewImageSearchFragment.this.bn.setLayoutParams(layoutParams);
                        return;
                    }
                    if (i2 > 0) {
                        if (j) {
                            i5 = layoutParams.topMargin;
                        }
                        i4 = -measuredHeight;
                    } else {
                        if (j) {
                            i3 = layoutParams.topMargin;
                        } else {
                            i3 = -measuredHeight;
                        }
                        if (recyclerView.canScrollVertically(-1)) {
                            return;
                        }
                        i5 = i3;
                        i4 = 0;
                    }
                    if (layoutParams.topMargin != i5) {
                        return;
                    }
                    NewImageSearchFragment.this.bR(i5, i4);
                }
            }
        }
    };
    private NewImageSearchModel.a bK = new NewImageSearchModel.a() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.9

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f16507a;

        @Override // com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchModel.a
        public void c(int i, ImageCategoryInfo imageCategoryInfo) {
            List<ImageCategoryItem> imageCates;
            boolean z;
            if (com.android.efix.d.c(new Object[]{new Integer(i), imageCategoryInfo}, this, f16507a, false, 8545).f1422a) {
                return;
            }
            if (imageCategoryInfo != null && (imageCates = imageCategoryInfo.getImageCates()) != null && !imageCates.isEmpty()) {
                if (!NewImageSearchFragment.this.bj) {
                    NewImageSearchFragment.this.bj = true;
                    com.xunmeng.pinduoduo.image_search.h.p.a(NewImageSearchFragment.this.getContext(), EventStat.Op.IMPR);
                }
                if (NewImageSearchFragment.this.aS != null) {
                    NewImageSearchFragment.this.aS.setVisibility(0);
                }
                if (NewImageSearchFragment.this.aR != null) {
                    NewImageSearchFragment.this.aR.setVisibility(0);
                    NewImageSearchFragment.this.aR.removeAllTabs();
                }
                NewImageSearchFragment.this.bL = false;
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(imageCates);
                int i2 = 0;
                while (V.hasNext()) {
                    ImageCategoryItem imageCategoryItem = (ImageCategoryItem) V.next();
                    if (NewImageSearchFragment.this.aR == null) {
                        break;
                    }
                    TabLayout.d newTab = NewImageSearchFragment.this.aR.newTab();
                    newTab.o(imageCategoryItem.getShowName());
                    if (newTab.f() == null) {
                        newTab.g(NewImageSearchFragment.this.getLayoutInflater().inflate(R.layout.pdd_res_0x7f0c02a0, (ViewGroup) NewImageSearchFragment.this.aR, false));
                    }
                    TabLayout tabLayout = NewImageSearchFragment.this.aR;
                    int i3 = i2 + 1;
                    if (i == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tabLayout.addTab(newTab, z);
                    i2 = i3;
                }
                NewImageSearchFragment.this.aZ.onPageSelected(i);
                NewImageSearchFragment.this.bL = true;
                return;
            }
            if (NewImageSearchFragment.this.aR != null) {
                NewImageSearchFragment.this.aR.setVisibility(8);
            }
            if (NewImageSearchFragment.this.aS != null) {
                NewImageSearchFragment.this.aS.setVisibility(8);
            }
            NewImageSearchFragment.this.bU(0);
        }
    };
    private boolean bL = true;

    private void bN(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, s, false, 8549).f1422a || !z) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073J7", "0");
        } else if (com.xunmeng.pinduoduo.image_search.h.k.v()) {
            String string = arguments.getString("image_search_bundle_local_Image_Url");
            String string2 = arguments.getString("image_search_bundle_local_file_path");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jv", "0");
                this.bF = true;
                this.bG.onChanged(string);
                this.bc = string2;
                this.bl = 1;
            }
        }
    }

    private String bO(JSONObject jSONObject) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, s, false, 8550);
        if (c.f1422a) {
            return (String) c.b;
        }
        String optString = jSONObject.optString("image_url");
        if (!TextUtils.isEmpty(optString)) {
            return optString;
        }
        return jSONObject.optString("image_path");
    }

    private void bP(View view) {
        ba baVar;
        if (com.android.efix.d.c(new Object[]{view}, this, s, false, 8552).f1422a) {
            return;
        }
        ImageSearchNestedScrollContainer imageSearchNestedScrollContainer = (ImageSearchNestedScrollContainer) view.findViewById(R.id.pdd_res_0x7f091430);
        this.aK = imageSearchNestedScrollContainer;
        if (imageSearchNestedScrollContainer != null) {
            imageSearchNestedScrollContainer.setCanSlideDown(true ^ cj());
        }
        this.aL = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0914d5);
        this.aN = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090497);
        this.aM = (ImageScrollView) view.findViewById(R.id.pdd_res_0x7f0915d9);
        this.aO = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c14);
        this.aP = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c01);
        this.aR = (TabLayout) view.findViewById(R.id.pdd_res_0x7f0915ff);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091791);
        this.aS = textView;
        textView.setVisibility(0);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0908af);
        com.xunmeng.pinduoduo.image_search.g.a.i(this, IEventTrack.Op.IMPR);
        this.aT = view.findViewById(R.id.pdd_res_0x7f091908);
        this.aJ = new com.xunmeng.pinduoduo.image_search.i.d((RelativeLayout) view.findViewById(R.id.pdd_res_0x7f09142a));
        this.bn = view.findViewById(R.id.pdd_res_0x7f091573);
        this.bo = view.findViewById(R.id.pdd_res_0x7f09147c);
        ba baVar2 = this.ba;
        if (baVar2 != null) {
            baVar2.p(view);
            this.ba.v(new aw(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.n
                private final NewImageSearchFragment b;

                @Override // com.xunmeng.pinduoduo.image_search.new_version.aw
                public void a(ImageSearchBox imageSearchBox, boolean z) {
                    this.b.O(imageSearchBox, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            this.aJ.k(this.ba);
        }
        ImageSearchNestedScrollContainer imageSearchNestedScrollContainer2 = this.aK;
        if (imageSearchNestedScrollContainer2 != null) {
            imageSearchNestedScrollContainer2.a(this.aE).setHeaderHeight(this.aC);
            this.aK.setOnScrollChangedListener(this);
            this.aK.setOnContainerScrollVerticallyListener(this);
        }
        final FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            this.bE = com.xunmeng.pinduoduo.image_search.c.b.i((BaseActivity) activity, cj(), new View[0]);
        }
        this.aQ = new com.xunmeng.pinduoduo.image_search.widget.f(this.bn, new com.xunmeng.pinduoduo.app_search_common.d.c() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.4
            public static com.android.efix.a d;

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void a(String str, com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
                if (com.android.efix.d.c(new Object[]{str, iVar}, this, d, false, 8530).f1422a) {
                    return;
                }
                if (NewImageSearchFragment.this.aV != null && str != null) {
                    NewImageSearchFragment.this.aV.A(str);
                }
                if (TextUtils.equals(NewImageSearchFragment.this.sort, str)) {
                    return;
                }
                NewImageSearchFragment.this.aQ.y(str);
                NewImageSearchFragment.this.bW();
                NewImageSearchFragment newImageSearchFragment = NewImageSearchFragment.this;
                com.xunmeng.pinduoduo.image_search.g.a.d(newImageSearchFragment, newImageSearchFragment.bY(str));
                NewImageSearchFragment.this.ca(str, true, false, 8);
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, d, false, 8532).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.app_search_common.d.d.a(this);
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void b(com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
            }
        });
        if (cj()) {
            this.aJ.i(8);
        } else {
            this.aM.b(this.aJ);
            this.aO.setTag(R.id.pdd_res_0x7f090238, this.bI);
            this.aO.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this, activity) { // from class: com.xunmeng.pinduoduo.image_search.new_version.p

                /* renamed from: a  reason: collision with root package name */
                private final NewImageSearchFragment f16592a;
                private final Activity b;

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    this.f16592a.N(this.b, view2, i, i2, i3, i4, i5, i6, i7, i8);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16592a = this;
                    this.b = activity;
                }
            });
            this.aJ.d(new com.xunmeng.pinduoduo.image_search.i.a() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.5
                public static com.android.efix.a d;

                @Override // com.xunmeng.pinduoduo.image_search.i.a
                public void a(int i) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, d, false, 8534).f1422a) {
                        return;
                    }
                    if (i == 2) {
                        com.xunmeng.pinduoduo.image_search.h.h.f(NewImageSearchFragment.this.getContext(), NewImageSearchFragment.this.aO, NewImageSearchFragment.this.bH);
                    } else if (i == 8) {
                        NewImageSearchFragment.this.bW();
                    }
                }

                @Override // com.xunmeng.pinduoduo.image_search.i.a
                public void b(int i, RectF rectF, boolean z) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), rectF, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 8542).f1422a) {
                        return;
                    }
                    NewImageSearchFragment.this.aV.t(i);
                    NewImageSearchFragment.this.aV.f(true);
                    if (NewImageSearchFragment.this.aM != null) {
                        NewImageSearchFragment.this.aM.c(rectF);
                    }
                    NewImageSearchFragment newImageSearchFragment = NewImageSearchFragment.this;
                    newImageSearchFragment.ca(newImageSearchFragment.sort, true, true, 16);
                    EventTrackSafetyUtils.with(NewImageSearchFragment.this).pageElSn(294201).click().track();
                }

                @Override // com.xunmeng.pinduoduo.image_search.i.a
                public void c(RectF rectF, int i) {
                    if (com.android.efix.d.c(new Object[]{rectF, new Integer(i)}, this, d, false, 8538).f1422a) {
                        return;
                    }
                    ImageSearchBox s2 = NewImageSearchFragment.this.aV.s(rectF);
                    NewImageSearchFragment.this.aV.f(true);
                    NewImageSearchFragment newImageSearchFragment = NewImageSearchFragment.this;
                    newImageSearchFragment.ca(newImageSearchFragment.sort, true, true, 16);
                    com.xunmeng.pinduoduo.image_search.g.a.h(NewImageSearchFragment.this, i);
                    if (s2 != null) {
                        EventTrackSafetyUtils.with(NewImageSearchFragment.this).pageElSn(2480469).append("b_box_id", s2.getId()).append("img_idx", NewImageSearchFragment.this.aV.r() - 1).append("box_type", s2.getType()).click().track();
                    }
                }
            });
        }
        ViewGroup.LayoutParams layoutParams = this.aL.getLayoutParams();
        layoutParams.height = this.aG;
        this.aL.setLayoutParams(layoutParams);
        this.aX = com.xunmeng.pinduoduo.image_search.j.a.a();
        this.aZ = new TabLayout.e(this.aR);
        TabLayout tabLayout = this.aR;
        if (tabLayout != null) {
            tabLayout.addOnTabSelectedListener(this);
        }
        findViewById.setOnClickListener(this);
        this.aP.setOnClickListener(this);
        this.aM.setOnClickListener(this);
        this.aN.setOnClickListener(this);
        com.xunmeng.pinduoduo.image_search.entity.f fVar = null;
        if (!TextUtils.isEmpty(this.bd)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073JG", "0");
            fVar = com.xunmeng.pinduoduo.image_search.h.l.b(this.bd);
            if (!com.xunmeng.pinduoduo.image_search.h.k.x()) {
                if (fVar != null) {
                    this.aO.setImageBitmap(fVar.t());
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073K5", "0");
                }
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073K6", "0");
        }
        if (fVar == null) {
            fVar = com.xunmeng.pinduoduo.image_search.controller.b.a().b(this.bg, this.aO);
        }
        if (fVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Kh", "0");
            ImageSearchBox r = fVar.r();
            this.aV.F(fVar);
            this.aJ.e(r);
            if (!com.xunmeng.pinduoduo.image_search.h.k.x() && (baVar = this.ba) != null) {
                baVar.t(this.aO.getDrawable());
            }
        } else if (com.xunmeng.pinduoduo.image_search.h.d.l()) {
            byte[] cf = cf();
            if (cf != null) {
                this.aW.i(getContext(), cf, com.xunmeng.pinduoduo.image_search.h.h.h(cf), this.aO);
            } else if (!TextUtils.isEmpty(this.bc)) {
                this.aW.j(getContext(), this.bc, this.aO, this.bl);
            } else if (!TextUtils.isEmpty(this.imageUrl)) {
                this.aW.k(getContext(), this.imageUrl, this.aO, GlideUtils.ImageCDNParams.FULL_SCREEN);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073KN", "0");
            }
        }
        if (!com.xunmeng.pinduoduo.image_search.h.d.l()) {
            byte[] cf2 = cf();
            if (cf2 != null) {
                this.aW.i(getContext(), cf2, com.xunmeng.pinduoduo.image_search.h.h.h(cf2), this.aO);
            } else if (!TextUtils.isEmpty(this.bc)) {
                this.aW.j(getContext(), this.bc, this.aO, this.bl);
            } else if (!TextUtils.isEmpty(this.imageUrl)) {
                this.aW.k(getContext(), this.imageUrl, this.aO, GlideUtils.ImageCDNParams.FULL_SCREEN);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073KW", "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bQ() {
        if (!com.android.efix.d.c(new Object[0], this, s, false, 8553).f1422a && com.xunmeng.pinduoduo.image_search.h.k.t() && this.bD != null && this.aM != null && this.aK != null) {
            final RectF rectF = new RectF(this.bD);
            if (this.bA == null) {
                this.bA = HandlerBuilder.getMainHandler(ThreadBiz.Search);
            }
            this.bA.postDelayed("NewImageSearchFrag#showAllAreaIfNeed", new Runnable(this, rectF) { // from class: com.xunmeng.pinduoduo.image_search.new_version.q

                /* renamed from: a  reason: collision with root package name */
                private final NewImageSearchFragment f16593a;
                private final RectF b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16593a.M(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16593a = this;
                    this.b = rectF;
                }
            }, 50L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bR(int i, final int i2) {
        View view;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, s, false, 8555).f1422a) {
            return;
        }
        ValueAnimator valueAnimator = this.bp;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (view = this.bn) == null) {
            return;
        }
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i2 && i != i2) {
            if (this.bp == null) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.bp = valueAnimator2;
                valueAnimator2.setInterpolator(new android.support.v4.view.b.b());
                this.bp.setDuration(400L);
            }
            this.bp.setIntValues(i, i2);
            this.bp.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.8

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16506a;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    if (com.android.efix.d.c(new Object[]{valueAnimator3}, this, f16506a, false, 8540).f1422a) {
                        return;
                    }
                    marginLayoutParams.topMargin = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator3.getAnimatedValue());
                    NewImageSearchFragment.this.bn.setLayoutParams(marginLayoutParams);
                    if (marginLayoutParams.topMargin == i2) {
                        NewImageSearchFragment.this.bp.removeUpdateListener(this);
                    }
                }
            });
            this.bp.start();
        }
    }

    private Map<String, String> bS(Bundle bundle, int i, int i2) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bundle, new Integer(i), new Integer(i2)}, this, s, false, 8557);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        if (!com.xunmeng.pinduoduo.image_search.h.k.z()) {
            return hashMap;
        }
        if (i != -1) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "last_process_id", String.valueOf(i));
        }
        if (i2 != -1) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "cur_process_id", String.valueOf(i2));
        }
        if (this.bF) {
            str = "true";
        } else {
            str = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isCurrentRecovery", str);
        if (!TextUtils.isEmpty(this.bc)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "file_path", this.bc);
        }
        if (!TextUtils.isEmpty(this.source)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.PAGE_SOURCE, this.source);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "search_scene", String.valueOf(this.bm));
        if (!TextUtils.isEmpty(this.bf)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "scene_id", this.bf);
        }
        if (!TextUtils.isEmpty(this.searchMet)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "search_met", this.searchMet);
        }
        if (bundle != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "image_search_bundle_save_status", String.valueOf(bundle.getInt("image_search_bundle_save_status", -1)));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "image_search_bundle_local_Image_Url", bundle.getString("image_search_bundle_local_Image_Url", com.pushsdk.a.d));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "image_search_bundle_local_file_path", bundle.getString("image_search_bundle_local_file_path", com.pushsdk.a.d));
        }
        return hashMap;
    }

    private void bT(boolean z, boolean z2, boolean z3, Map<String, String> map) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), map}, this, s, false, 8558).f1422a || getContext() == null) {
            return;
        }
        if (!z) {
            str = "非重建的页面异常0";
        } else if (z2) {
            str = "页面重建-进程未重启";
        } else {
            str = "页面重建-进程重启";
        }
        if (z3) {
            str = "页面finish兜底-" + str;
        }
        com.xunmeng.pinduoduo.app_search_common.g.c.b(com.xunmeng.pinduoduo.image_search.h.f.f16469a, str, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bU(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, s, false, 8562).f1422a) {
            return;
        }
        if (this.aY == null) {
            boolean L = com.xunmeng.pinduoduo.image_search.h.d.L();
            Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag("result_list");
            if (L && (findFragmentByTag instanceof ImageSearchResultTabFragment)) {
                this.aY = (ImageSearchResultTabFragment) findFragmentByTag;
            } else {
                this.aY = new ImageSearchResultTabFragment();
            }
            if (L && this.aY.isStateSaved()) {
                return;
            }
            this.aY.a(this);
            Bundle bundle = new Bundle();
            bundle.putInt("current_index", i);
            bundle.putString("ext", this.be);
            bundle.putString("scene_id", this.bf);
            this.aY.setArguments(bundle);
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            if (L && this.aY.isAdded()) {
                beginTransaction.show(this.aY);
            } else {
                beginTransaction.add(R.id.pdd_res_0x7f09075d, this.aY, "result_list");
            }
            try {
                beginTransaction.commitNowAllowingStateLoss();
            } catch (IllegalStateException e) {
                PLog.e("Pdd.NewImageSearchResultFragment", e);
            }
        }
        this.aY.c(i);
    }

    private void bV() {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[0], this, s, false, 8564).f1422a && isAdded() && (activity = getActivity()) != null) {
            com.xunmeng.pinduoduo.image_search.h.q.a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bW() {
        long j;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, s, false, 8566);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.aK == null) {
            return false;
        }
        final int height = this.aN.getHeight();
        if (this.bi) {
            cg(height);
        }
        PLog.logI("Pdd.NewImageSearchResultFragment", "pullUpResultList() final imageHeight = " + height, "0");
        final int i = height - this.aH;
        PLog.logI("Pdd.NewImageSearchResultFragment", "pullUpResultList() deltaHeight = " + i, "0");
        this.aK.setEnableScroll(true);
        this.aK.f(false);
        final int i2 = this.aG - i;
        if (this.aK.getScrollY() == i2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Lv", "0");
            return true;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(this.aK.getScrollY(), i2);
        PLog.logI("Pdd.NewImageSearchResultFragment", "pullUpResultList() pullAnimator start at " + this.aK.getScrollY() + ", end at " + i2, "0");
        if (cj()) {
            j = 0;
        } else {
            j = 300;
        }
        if (cj()) {
            this.aK.setBackgroundColor(getResources().getColor(R.color.pdd_res_0x7f060086));
        }
        ofInt.setDuration(j).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, height, i, i2) { // from class: com.xunmeng.pinduoduo.image_search.new_version.r

            /* renamed from: a  reason: collision with root package name */
            private final NewImageSearchFragment f16594a;
            private final int b;
            private final int c;
            private final int d;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f16594a.L(this.b, this.c, this.d, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16594a = this;
                this.b = height;
                this.c = i;
                this.d = i2;
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16501a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f16501a, false, 8544).f1422a) {
                    return;
                }
                super.onAnimationEnd(animator);
                if (NewImageSearchFragment.this.aK != null) {
                    NewImageSearchFragment.this.aK.scrollTo(0, i2);
                }
                if (NewImageSearchFragment.this.bi) {
                    NewImageSearchFragment.this.bi = false;
                    NewImageSearchFragment.av(NewImageSearchFragment.this, i);
                    if (NewImageSearchFragment.this.ba != null) {
                        int q = NewImageSearchFragment.this.ba.q();
                        if (NewImageSearchFragment.this.aM != null) {
                            NewImageSearchFragment.this.aM.setPreviewImageListHeight(q);
                        }
                    }
                }
                if (NewImageSearchFragment.this.bh) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(NewImageSearchFragment.this.aP, 0);
                }
                NewImageSearchFragment.this.bQ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f16501a, false, 8543).f1422a) {
                    return;
                }
                NewImageSearchFragment.this.aL.setVisibility(0);
            }
        });
        if (Build.VERSION.SDK_INT >= 21) {
            ofInt.setInterpolator(new PathInterpolator(0.25f, 1.0f, 0.25f, 1.0f));
        }
        ofInt.start();
        return false;
    }

    private void bX() {
        ImageSearchNestedScrollContainer imageSearchNestedScrollContainer;
        if (com.android.efix.d.c(new Object[0], this, s, false, 8567).f1422a || (imageSearchNestedScrollContainer = this.aK) == null) {
            return;
        }
        imageSearchNestedScrollContainer.f(true);
        if (this.aK.getScrollY() == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073LS", "0");
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(this.aK.getScrollY(), 0);
        ofInt.setDuration(300L).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.s

            /* renamed from: a  reason: collision with root package name */
            private final NewImageSearchFragment f16595a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f16595a.K(valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16595a = this;
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16502a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f16502a, false, 8529).f1422a) {
                    return;
                }
                super.onAnimationEnd(animator);
                if (NewImageSearchFragment.this.aK != null) {
                    NewImageSearchFragment.this.aK.scrollTo(0, 0);
                }
            }
        });
        if (Build.VERSION.SDK_INT >= 21) {
            ofInt.setInterpolator(new PathInterpolator(0.25f, 1.0f, 0.25f, 1.0f));
        }
        this.aJ.i(0);
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String bY(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, s, false, 8568);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.bb != null && TextUtils.equals(str, SearchSortType.BRAND_.sort())) {
            return this.bb.getType();
        }
        return str;
    }

    private void bZ(String str, boolean z, boolean z2, int i, ImageSearchResponse imageSearchResponse) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), imageSearchResponse}, this, s, false, 8569).f1422a) {
            return;
        }
        cb(com.xunmeng.pinduoduo.image_search.entity.j.a().c(this.imageUrl).t(bY(str)).o(1).s(z).i(i).j(this.be).H(this.bf).y(this.aV.D()).A(this.aV.z()).l(z2).E(imageSearchResponse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ca(String str, boolean z, boolean z2, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i)}, this, s, false, 8570).f1422a) {
            return;
        }
        bZ(str, z, z2, i, null);
    }

    private void cb(final com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        int i;
        ImageSearchResultTabFragment imageSearchResultTabFragment;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{jVar}, this, s, false, 8571).f1422a || jVar == null) {
            return;
        }
        String str = "0";
        if (!isAdded()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073M0", "0");
            return;
        }
        if (jVar.r()) {
            showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        }
        if (!jVar.x() && (imageSearchResultTabFragment = this.aY) != null) {
            jVar.n(imageSearchResultTabFragment.h());
        }
        if (jVar.g() == 8 && TextUtils.equals(jVar.u(), "default")) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aY, new com.xunmeng.pinduoduo.chat.api.foundation.c(jVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.t

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.image_search.entity.j f16596a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    m.b.a(this.f16596a).g(l.f16557a).g(m.f16590a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c((ImageSearchResultTabFragment) obj) { // from class: com.xunmeng.pinduoduo.image_search.new_version.o

                        /* renamed from: a  reason: collision with root package name */
                        private final ImageSearchResultTabFragment f16591a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj2) {
                            ((com.xunmeng.pinduoduo.image_search.j.i) obj2).I(this.f16591a.j());
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16591a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16596a = jVar;
                }
            });
        }
        ImageSearchResultTabFragment imageSearchResultTabFragment2 = this.aY;
        if (imageSearchResultTabFragment2 == null) {
            i = 0;
        } else {
            i = imageSearchResultTabFragment2.i();
        }
        jVar.e(i);
        if (jVar.x()) {
            this.aV.y();
            jVar.t(SearchSortType.DEFAULT.sort());
        }
        ch();
        NewImageSearchModel newImageSearchModel = this.aV;
        boolean x = jVar.x();
        ImageSearchResultTabFragment imageSearchResultTabFragment3 = this.aY;
        if (imageSearchResultTabFragment3 != null) {
            i2 = imageSearchResultTabFragment3.i();
        }
        newImageSearchModel.w(x, i2);
        if (jVar.k()) {
            str = "1";
        }
        this.isFirstSearch = str;
        this.aW.l(requestTag(), jVar);
    }

    private void cc(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, s, false, 8576).f1422a) {
            return;
        }
        this.bk = com.xunmeng.pinduoduo.image_search.h.q.d(i);
    }

    private void cd(Fragment fragment, JSONObject jSONObject, JsonElement jsonElement) {
        if (com.android.efix.d.c(new Object[]{fragment, jSONObject, jsonElement}, this, s, false, 8578).f1422a) {
            return;
        }
        String str = this.isFirstSearch;
        com.xunmeng.pinduoduo.image_search.g.a.c(fragment, jSONObject, jsonElement);
        this.isFirstSearch = str;
    }

    private void ce() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, s, false, 8583).f1422a || !com.xunmeng.pinduoduo.image_search.h.k.t() || com.xunmeng.pinduoduo.app_search_common.g.i.n()) {
            return;
        }
        if (this.bM == null) {
            this.bM = new z(this);
        }
        ImageScrollView imageScrollView = this.aM;
        if (imageScrollView != null) {
            z zVar = this.bM;
            int top = imageScrollView.getTop();
            if (this.bE) {
                i = 0;
            } else {
                i = this.bx;
            }
            zVar.h(top + i);
            this.bM.n(this.aM.getScrollY());
        }
        this.bM.f(this.bD);
        if (this.aK != null) {
            ba baVar = this.ba;
            int z = baVar != null ? baVar.z() : 0;
            if (z <= 0) {
                return;
            }
            this.bM.g(z);
            this.bM.j(this.aK);
            com.xunmeng.pinduoduo.image_search.g.a.j(this, IEventTrack.Op.IMPR);
        }
        com.xunmeng.pinduoduo.image_search.i.d dVar = this.aJ;
        if (dVar != null) {
            dVar.j(this.bM);
        }
    }

    private byte[] cf() {
        FragmentActivity activity;
        Intent intent;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, s, false, 8585);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        if (!isAdded() || (activity = getActivity()) == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        if (TextUtils.isEmpty(this.imageUrl)) {
            this.bG.onChanged(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "image_url"));
        }
        String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "search_met");
        if (!TextUtils.isEmpty(f)) {
            this.searchMet = f;
            com.xunmeng.pinduoduo.image_search.h.o.a().d(f);
        }
        return com.xunmeng.pinduoduo.aop_defensor.j.l(intent, "image_data");
    }

    private void cg(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, s, false, 8586).f1422a || this.aC == i) {
            return;
        }
        PLog.logI("Pdd.NewImageSearchResultFragment", "syncScreenHeight: original SCREEN_HEIGHT = " + this.aC + ", and new = " + i, "0");
        this.aC = i;
        this.aH = ((i * 2) / 3) + this.aD;
        this.aG = (i - this.aE) - this.aF;
        ViewGroup.LayoutParams layoutParams = this.aL.getLayoutParams();
        layoutParams.height = this.aG;
        this.aL.setLayoutParams(layoutParams);
    }

    private void ch() {
        Dialog dialog;
        if (!com.android.efix.d.c(new Object[0], this, s, false, 8588).f1422a && (dialog = this.aI) != null) {
            if (dialog.isShowing()) {
                this.aI.dismiss();
            }
            this.aI = null;
        }
    }

    private void ci(com.xunmeng.pinduoduo.image_search.entity.i iVar) {
        Bundle arguments;
        if (com.android.efix.d.c(new Object[]{iVar}, this, s, false, 8592).f1422a || (arguments = getArguments()) == null) {
            return;
        }
        if (getContext() == null) {
            arguments.putInt("image_search_bundle_save_status", 0);
        } else if (!TextUtils.isEmpty(iVar.s()) && !TextUtils.isEmpty(iVar.getUrl())) {
            if (com.xunmeng.pinduoduo.image_search.h.k.v()) {
                PLog.logI("Pdd.NewImageSearchResultFragment", "saveImageRecordToBundle add args bundle file path:" + iVar.s(), "0");
                arguments.putInt("image_search_bundle_save_status", 2);
                arguments.putString("image_search_bundle_local_file_path", iVar.s());
                arguments.putString("image_search_bundle_local_Image_Url", iVar.getUrl());
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073N5", "0");
            arguments.putInt("image_search_bundle_save_status", 1);
        }
    }

    private void ck() {
        if (com.android.efix.d.c(new Object[0], this, s, false, 8597).f1422a) {
            return;
        }
        if (this.bA == null) {
            this.bA = HandlerBuilder.getMainHandler(ThreadBiz.Search);
        }
        if (this.bA.hasMessages(1)) {
            this.bA.removeMessages(1);
        }
        if (this.bB == null) {
            this.bB = new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.h

                /* renamed from: a  reason: collision with root package name */
                private final NewImageSearchFragment f16553a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16553a.w();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16553a = this;
                }
            };
        }
        this.bA.postDelayed("SearchStarBannerModel#initFoldAnimRunnable", this.bB, 50L);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.d.b
    public void a(int i, int i2, int i3, int i4) {
        ImageSearchNestedScrollContainer imageSearchNestedScrollContainer;
        boolean z;
        boolean z2;
        int i5;
        Integer num = new Integer(i);
        boolean z3 = false;
        if (com.android.efix.d.c(new Object[]{num, new Integer(i2), new Integer(i3), new Integer(i4)}, this, s, false, 8581).f1422a || (imageSearchNestedScrollContainer = this.aK) == null) {
            return;
        }
        int headerHeight = imageSearchNestedScrollContainer.getHeaderHeight();
        if (this.bh) {
            this.aP.setAlpha((i2 * 1.0f) / headerHeight);
            ImageView imageView = this.aP;
            if (i2 == 0) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i5);
        }
        if (!this.bi) {
            this.aN.requestLayout();
            ImageSearchNestedScrollContainer imageSearchNestedScrollContainer2 = this.aK;
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            imageSearchNestedScrollContainer2.setExtraAreaValid(z2);
            ba baVar = this.ba;
            if (baVar != null) {
                baVar.r(i2, headerHeight);
            }
        }
        ImageScrollView imageScrollView = this.aM;
        if (i2 != headerHeight) {
            z = true;
        } else {
            z = false;
        }
        imageScrollView.setEnableScrolling(z);
        this.aN.setTranslationY(this.aK.getScrollY());
        if (i2 == 0 || i2 == headerHeight) {
            if (i2 == 0) {
                z3 = true;
            }
            u(z3);
        }
    }

    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
    public void an(com.xunmeng.pinduoduo.upload_base.entity.a aVar, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, new Integer(i)}, this, s, false, 8599).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.e.b.a(this, aVar, i);
    }

    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
    public void ao(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, s, false, 8600).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.e.b.b(this, aVar);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.a
    public void b(MotionEvent motionEvent) {
        RecyclerView recyclerView;
        if (!com.android.efix.d.c(new Object[]{motionEvent}, this, s, false, 8598).f1422a && motionEvent.getAction() == 1) {
            if (!this.bz && (recyclerView = this.bq) != null && recyclerView.canScrollVertically(-1)) {
                return;
            }
            ck();
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.e.a
    public void b(com.xunmeng.pinduoduo.image_search.entity.i iVar, final int i) {
        if (com.android.efix.d.c(new Object[]{iVar, new Integer(i)}, this, s, false, 8593).f1422a) {
            return;
        }
        PLog.logI("Pdd.NewImageSearchResultFragment", "onSendImageStatus=" + i, "0");
        if (i != 2) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("NewImageSearchFragment#onSendImageStatus", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.image_search.new_version.g

                /* renamed from: a  reason: collision with root package name */
                private final NewImageSearchFragment f16552a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16552a.x(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16552a = this;
                    this.b = i;
                }
            });
            return;
        }
        if (!TextUtils.isEmpty(iVar.s())) {
            this.aX.e(ImageSearchRecord.createFromMessage(iVar));
        }
        PLog.logI("Pdd.NewImageSearchResultFragment", "UploadResultStatus.SUCCESS imageUrl:" + iVar.getUrl(), "0");
        this.bG.onChanged(iVar.getUrl());
        ImageSearchBox E = this.aV.E();
        if (E != null) {
            cb(com.xunmeng.pinduoduo.image_search.entity.j.a().c(this.imageUrl).t(this.sort).s(false).i(32).y(this.aV.D()).A(this.aV.z()).E(iVar.u()).H(iVar.h()).C(E));
        } else {
            bZ(this.sort, false, true, 32, iVar.u());
        }
        ci(iVar);
    }

    @Override // com.xunmeng.pinduoduo.image_search.e.a
    public void c(com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        Bitmap t;
        ba baVar;
        if (com.android.efix.d.c(new Object[]{fVar}, this, s, false, 8594).f1422a || (t = fVar.t()) == null) {
            return;
        }
        this.aV.F(fVar);
        if (this.aJ.c(t)) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.aO, 4);
        } else {
            this.aO.setImageBitmap(t);
        }
        if (com.xunmeng.pinduoduo.image_search.h.k.x() && (baVar = this.ba) != null) {
            baVar.t(t);
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void c(com.xunmeng.pinduoduo.image_search.entity.j jVar, int i) {
        if (com.android.efix.d.c(new Object[]{jVar, new Integer(i)}, this, s, false, 8572).f1422a) {
            return;
        }
        String str = "0";
        if (!isAdded()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Ml", "0");
            return;
        }
        if (jVar.r()) {
            showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        }
        ch();
        boolean D = this.aV.D();
        jVar.c(this.imageUrl).t(this.sort).y(D).A(this.aV.h());
        if (D) {
            com.xunmeng.pinduoduo.image_search.j.j m = jVar.m();
            if (m != null) {
                m.n(false);
                jVar.n(null);
            }
            this.aV.y();
            i = this.aV.v();
            jVar.t(SearchSortType.DEFAULT.sort());
        }
        this.aV.w(D, i);
        if (jVar.k()) {
            str = "1";
        }
        this.isFirstSearch = str;
        this.aW.l(requestTag(), jVar);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void d(int i, ImageSearchResponse imageSearchResponse, com.xunmeng.pinduoduo.image_search.entity.j jVar, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), imageSearchResponse, jVar, jSONObject}, this, s, false, 8577).f1422a || !isAdded()) {
            return;
        }
        hideLoading();
        ba baVar = this.ba;
        if (baVar != null) {
            baVar.w(imageSearchResponse.getQueryGoodsInfo());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aT, 8);
        if (this.bi || !TextUtils.equals(this.sort, jVar.u())) {
            String u = jVar.u();
            this.sort = u;
            this.aQ.q(SearchSortType.getByOrder(u));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Mx", "0");
            this.aQ.y(this.sort);
            if (!imageSearchResponse.hideMoreSort()) {
                MoreSortEntity moreSortEntity = imageSearchResponse.getMoreSortEntity();
                this.bb = moreSortEntity;
                this.aQ.z(moreSortEntity);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073My", "0");
            }
        }
        if (this.aY != null) {
            if (jVar.f()) {
                this.aY.d(i, imageSearchResponse, jVar);
            }
            this.aY.e(imageSearchResponse);
        }
        PLog.logI("Pdd.NewImageSearchResultFragment", com.pushsdk.a.d + jSONObject + ",imageUrl:" + this.imageUrl, "0");
        cd(this, jSONObject, imageSearchResponse.getpSearch());
    }

    @Override // com.xunmeng.pinduoduo.image_search.e.a
    public String e(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, s, false, 8601);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.image_search.e.b.c(this, j);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void e(int i, HttpError httpError, final com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, jVar}, this, s, false, 8579).f1422a) {
            return;
        }
        PLog.logE("Pdd.NewImageSearchResultFragment", "onImageSearchResponseError , code:" + i, "0");
        hideLoading();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aT, 8);
        if (httpError != null) {
            i2 = httpError.getError_code();
        }
        cc(i2);
        this.aI = this.aW.m(getContext(), ImString.get(R.string.app_image_search_general_error), new View.OnClickListener(this, jVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.e

            /* renamed from: a  reason: collision with root package name */
            private final NewImageSearchFragment f16550a;
            private final com.xunmeng.pinduoduo.image_search.entity.j b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16550a.C(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16550a = this;
                this.b = jVar;
            }
        }, true);
        if (this.aY != null && jVar.f()) {
            this.aY.g();
        }
        com.xunmeng.pinduoduo.app_search_common.g.c.b(com.xunmeng.pinduoduo.image_search.h.f.d, "接口失败1", bS(getArguments(), -1, -1));
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void f(final com.xunmeng.pinduoduo.image_search.entity.j jVar, Exception exc) {
        if (com.android.efix.d.c(new Object[]{jVar, exc}, this, s, false, 8580).f1422a) {
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073MT", "0");
        hideLoading();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aT, 8);
        this.aW.m(getContext(), ImString.get(R.string.app_image_search_general_error), new View.OnClickListener(this, jVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.f

            /* renamed from: a  reason: collision with root package name */
            private final NewImageSearchFragment f16551a;
            private final com.xunmeng.pinduoduo.image_search.entity.j b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16551a.B(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16551a = this;
                this.b = jVar;
            }
        }, true);
        if (this.aY != null && jVar.f()) {
            this.aY.g();
        }
        com.xunmeng.pinduoduo.app_search_common.g.c.b(com.xunmeng.pinduoduo.image_search.h.f.d, "接口失败2", bS(getArguments(), -1, -1));
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void g(boolean z, ImageSearchResponse imageSearchResponse, JSONObject jSONObject, com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        String str;
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), imageSearchResponse, jSONObject, jVar}, this, s, false, 8574).f1422a) {
            return;
        }
        if (imageSearchResponse != null) {
            str = imageSearchResponse.getErrorMsg();
            i = imageSearchResponse.getErrorCode();
        } else {
            str = ImString.get(R.string.error_network_slow);
            i = 0;
        }
        if (TextUtils.isEmpty(str)) {
            str = ImString.get(R.string.app_image_search_upload_failure);
        }
        cc(i);
        if (isAdded() && this.bi) {
            hideLoading();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aT, 8);
            ImageSearchResultTabFragment imageSearchResultTabFragment = this.aY;
            if (imageSearchResultTabFragment != null && z) {
                imageSearchResultTabFragment.f(str, jVar);
            } else {
                StandardDialog create = AlertDialogHelper.build(getActivity()).title(str).cancelable(false).canceledOnTouchOutside(false).cancel().onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.u

                    /* renamed from: a  reason: collision with root package name */
                    private final NewImageSearchFragment f16597a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16597a.F(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16597a = this;
                    }
                }).confirm(ImString.get(R.string.app_image_search_failure_try_again)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.v

                    /* renamed from: a  reason: collision with root package name */
                    private final NewImageSearchFragment f16598a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16598a.E(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16598a = this;
                    }
                }).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.d

                    /* renamed from: a  reason: collision with root package name */
                    private final NewImageSearchFragment f16549a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16549a.D(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16549a = this;
                    }
                }).create();
                this.aI = create;
                if (create != null) {
                    create.show();
                }
            }
            if (imageSearchResponse != null) {
                cd(this, jSONObject, imageSearchResponse.getpSearch());
            }
            EventTrackSafetyUtils.with(this).pageElSn(294214).append("type", str).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public boolean h(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, s, false, 8575);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(str);
        if (url2ForwardProps != null) {
            com.xunmeng.pinduoduo.router.e.a(getContext(), url2ForwardProps, null);
        }
        finish();
        return true;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void i(RecyclerView recyclerView, int i) {
        ImageSearchNestedScrollContainer imageSearchNestedScrollContainer;
        if (!com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, s, false, 8554).f1422a && (imageSearchNestedScrollContainer = this.aK) != null && !imageSearchNestedScrollContainer.b()) {
            RecyclerView recyclerView2 = this.bq;
            if (recyclerView2 != null) {
                recyclerView2.removeOnScrollListener(this.bJ);
            }
            this.bq = recyclerView;
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(this.bJ);
            }
            this.aK.setNestedChildView(recyclerView);
            this.aK.setIsHeaderInstanceOfNestedScrollingChild(true);
            if (cj()) {
                bW();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, s, false, 8551);
        if (c.f1422a) {
            return (View) c.b;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0295, viewGroup, false);
        bP(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void j() {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[0], this, s, false, 8565).f1422a && isAdded() && this.aV.J() && (activity = getActivity()) != null) {
            com.xunmeng.pinduoduo.image_search.h.q.a(activity);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, s, false, 8546).f1422a) {
            return;
        }
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.aE = ScreenUtil.dip2px(44.0f);
        ax.a().b();
        this.aD = activity.getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f080103);
        this.bx = com.xunmeng.pinduoduo.image_search.h.h.i(activity);
        PLog.logI("Pdd.NewImageSearchResultFragment", "ImageSearch statuesBarHeight = " + this.bx, "0");
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        this.aC = rect.height() + this.bx;
        PLog.logI("Pdd.NewImageSearchResultFragment", "calculate screen height = " + this.aC, "0");
        int i = this.aC;
        this.aH = ((i * 2) / 3) + this.aD;
        this.aG = (i - this.aE) - this.aF;
        PLog.logI("Pdd.NewImageSearchResultFragment", "resultListHeight onAttach() = " + this.aG + ", finalHeaderHeight = " + this.aH, "0");
        this.aU = (Vibrator) activity.getSystemService("vibrator");
        this.aV = (NewImageSearchModel) ViewModelProviders.of(activity).get(NewImageSearchModel.class);
        this.ba = new ba(context, this);
        com.xunmeng.pinduoduo.image_search.j jVar = new com.xunmeng.pinduoduo.image_search.j(true);
        this.aW = jVar;
        jVar.attachView(this);
        this.aW.h(this.aV);
        this.aV.H(this.bK);
        this.aV.I(this.ba);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, s, false, 8559).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        ba baVar = this.ba;
        if (baVar != null) {
            baVar.u(z);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, s, false, 8563).f1422a) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0908af) {
            com.xunmeng.pinduoduo.image_search.g.a.i(this, IEventTrack.Op.CLICK);
            bV();
        } else if (id == R.id.pdd_res_0x7f090c01 || id == R.id.pdd_res_0x7f0915d9) {
            bX();
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (com.android.efix.d.c(new Object[]{configuration}, this, s, false, 8587).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        if (com.xunmeng.pinduoduo.image_search.h.d.I() && this.bw != configuration.screenHeightDp) {
            this.bw = configuration.screenHeightDp;
            int dip2px = ScreenUtil.dip2px(configuration.screenHeightDp) + this.bx;
            Logger.logI("Pdd.NewImageSearchResultFragment", "onConfigurationChanged height: " + dip2px, "0");
            cg(dip2px);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, s, false, 8560).f1422a) {
            return;
        }
        super.onDestroy();
        if (cj()) {
            com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.j.a().e();
        }
        z zVar = this.bM;
        if (zVar != null) {
            zVar.k();
        }
        this.aV.u();
        com.xunmeng.pinduoduo.image_search.controller.b.a().k(this.bg, true);
        this.aW.detachView(false);
        com.xunmeng.pinduoduo.image_search.h.l.e();
        com.xunmeng.pinduoduo.image_search.h.k.B();
        com.xunmeng.pinduoduo.app_search_common.g.a.d();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, s, false, 8596).f1422a) {
            return;
        }
        super.onDestroyView();
        Logger.logI("Pdd.NewImageSearchResultFragment", "onDestroyView clear " + this.bt, "0");
        if (this.bt) {
            com.xunmeng.pinduoduo.image_search.h.l.c(this.bd);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        Dialog dialog;
        WeakReference<View.OnClickListener> weakReference;
        View.OnClickListener onClickListener;
        if (com.android.efix.d.c(new Object[]{message0}, this, s, false, 8591).f1422a) {
            return;
        }
        String str = message0.name;
        char c = 65535;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -667104719) {
            if (i == 997811965 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                c = 1;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES)) {
            c = 0;
        }
        if (c != 0) {
            if (c == 1 && message0.payload.optInt("type") == 0 && this.bk) {
                cb(this.aV.B());
                this.bk = false;
                return;
            }
            return;
        }
        WeakReference<Dialog> weakReference2 = this.br;
        if (weakReference2 != null && (dialog = weakReference2.get()) != null && dialog.isShowing() && (weakReference = this.bs) != null && (onClickListener = weakReference.get()) != null) {
            if (message0.payload.optInt("is_success") == 1) {
                dialog.dismiss();
                onClickListener.onClick(null);
                this.br = null;
                this.bs = null;
            }
        } else if (this.bk) {
            if (message0.payload.optInt("is_success") == 1) {
                cb(this.aV.B());
                this.bk = false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, s, false, 8595).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Nm", "0");
        this.bt = false;
        com.xunmeng.pinduoduo.image_search.h.l.d(this.bd);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{dVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, s, false, 8561).f1422a) {
            return;
        }
        this.aV.x(dVar.j());
        if (this.bL) {
            com.xunmeng.pinduoduo.image_search.h.p.a(getContext(), EventStat.Op.CLICK);
        }
        bU(dVar.j());
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void p(com.xunmeng.pinduoduo.image_search.entity.j jVar) {
        if (com.android.efix.d.c(new Object[]{jVar}, this, s, false, 8573).f1422a) {
            return;
        }
        this.aW.l(requestTag(), jVar);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public void q(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, s, false, 8589).f1422a) {
            return;
        }
        this.bG.onChanged(str);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public boolean r(com.xunmeng.pinduoduo.image_search.entity.h hVar) {
        h.a.C0686a a2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{hVar}, this, s, false, 8590);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (hVar == null) {
            return false;
        }
        boolean R = com.xunmeng.pinduoduo.aop_defensor.l.R("camera_icon_album", this.searchMet);
        if (hVar.e()) {
            com.xunmeng.pinduoduo.image_search.g.c.a(getContext(), R, null, hVar.c());
            RouterService.getInstance().go(getContext(), hVar.c(), null);
            finish();
            return true;
        } else if (!hVar.d()) {
            return false;
        } else {
            h.a b = hVar.b();
            if (b != null && (a2 = b.a()) != null) {
                com.xunmeng.pinduoduo.image_search.g.c.a(getContext(), R, null, a2.d());
            }
            com.xunmeng.pinduoduo.image_search.h.q.i(getContext(), hVar.b(), new q.a() { // from class: com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16503a;

                @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                public void b(h.a.C0686a c0686a) {
                    if (com.android.efix.d.c(new Object[]{c0686a}, this, f16503a, false, 8531).f1422a || c0686a == null) {
                        return;
                    }
                    if (!TextUtils.isEmpty(c0686a.d())) {
                        RouterService.getInstance().go(NewImageSearchFragment.this.getContext(), c0686a.d(), null);
                    }
                    NewImageSearchFragment.this.finish();
                }

                @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                public void c(h.a.C0686a c0686a) {
                    if (com.android.efix.d.c(new Object[]{c0686a}, this, f16503a, false, 8535).f1422a || c0686a == null) {
                        return;
                    }
                    if (!TextUtils.isEmpty(c0686a.d())) {
                        RouterService.getInstance().go(NewImageSearchFragment.this.getContext(), c0686a.d(), null);
                    }
                    NewImageSearchFragment.this.finish();
                }

                @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                public void d() {
                    if (com.android.efix.d.c(new Object[0], this, f16503a, false, 8536).f1422a) {
                        return;
                    }
                    NewImageSearchFragment.this.finish();
                }

                @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                public void e() {
                    if (com.android.efix.d.c(new Object[0], this, f16503a, false, 8539).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.image_search.h.u.a(this);
                }
            });
            return true;
        }
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, s, false, 8547).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        arrayList.add(BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES);
        registerEvent(arrayList);
    }

    public void u(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, s, false, 8582).f1422a) {
            return;
        }
        if (z != this.by && z) {
            com.xunmeng.pinduoduo.image_search.g.a.g(this);
        }
        this.by = z;
        if (z) {
            ce();
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.widget.ImageSearchNestedScrollContainer.a
    public void v(boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, s, false, 8584).f1422a) {
            return;
        }
        if (z2) {
            if (z) {
                bW();
            }
            EventTrackSafetyUtils.with(this).pageElSn(294255).append("type", !z3 ? 1 : 0).click().track();
            return;
        }
        if (z) {
            bX();
        }
        EventTrackSafetyUtils.with(this).pageElSn(294198).append("type", !z3 ? 1 : 0).click().track();
    }

    static /* synthetic */ int av(NewImageSearchFragment newImageSearchFragment, int i) {
        int i2 = newImageSearchFragment.aG - i;
        newImageSearchFragment.aG = i2;
        return i2;
    }

    private boolean cj() {
        if (this.bm == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(View view) {
        cb(this.aV.B());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(RectF rectF) {
        this.aM.c(rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(Activity activity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if ((i3 - i != i7 - i5 || i4 - i2 != i8 - i2) && this.aJ != null) {
            if (this.bC == null) {
                this.bC = new RectF();
            }
            this.bC.set(i, i2, i3, i4);
            if (i3 == 0) {
                this.bC.right = ScreenUtil.getDisplayWidth(activity);
            }
            if (i4 == 0) {
                this.bC.bottom = ScreenUtil.getDisplayHeight(activity);
            }
            ba baVar = this.ba;
            if (baVar != null) {
                baVar.x(this.bC);
            }
            this.aJ.f(i, i2, i3, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P() {
        Vibrator vibrator = this.aU;
        if (vibrator != null && vibrator.hasVibrator()) {
            com.xunmeng.pinduoduo.sensitive_api.o.a.a(this.aU, 100L, "com.xunmeng.pinduoduo.image_search.new_version.NewImageSearchFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(String str) {
        this.imageUrl = str;
        PLog.logI("Pdd.NewImageSearchResultFragment", "ImageUrl:" + this.imageUrl, "0");
        ba baVar = this.ba;
        if (baVar != null) {
            baVar.s(this.imageUrl);
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public String l() {
        String str = this.searchMet;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public boolean o() {
        if (this.rootView != null) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        boolean z;
        int i;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{bundle}, this, s, false, 8556).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        Bundle arguments = getArguments();
        if (z && arguments != null) {
            i = arguments.getInt("image_search_bundle_process_id");
        } else {
            i = -1;
        }
        int h = com.aimi.android.common.util.n.h(getContext(), AppUtils.d(getContext()));
        this.aJ.b(this.bc);
        this.aJ.g();
        if (this.aX.g()) {
            this.aX.d();
        }
        this.aV.C(com.xunmeng.pinduoduo.image_search.h.o.a().e());
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aT, 0);
        if (!TextUtils.isEmpty(this.imageUrl)) {
            ca(this.sort, false, true, 32);
        } else if (!com.xunmeng.pinduoduo.image_search.controller.b.a().c(this.bg, this)) {
            if (!TextUtils.isEmpty(this.bd)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Lh", "0");
                com.xunmeng.pinduoduo.image_search.entity.f b = com.xunmeng.pinduoduo.image_search.h.l.b(this.bd);
                if (b != null) {
                    com.xunmeng.pinduoduo.image_search.controller.b.a().g(this.bg, b, null, null, k(), l(), this.be, null, null, this.bf);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.aT, 8);
                    Logger.logE("Pdd.NewImageSearchResultFragment", "register uploadImage but found null PicBufferInfoEntity, recovery:" + z, "0");
                    if (i != -1 && h == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (com.xunmeng.pinduoduo.image_search.h.k.w()) {
                        bT(z, z2, true, bS(arguments, i, h));
                        finish();
                        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_image_search_finish_image_result_toast));
                    } else {
                        bT(z, z2, false, bS(arguments, i, h));
                    }
                }
            } else {
                com.xunmeng.pinduoduo.image_search.controller.b.a().d(this.bg, this.bc, null, k(), l(), null, this.be, this.bf);
            }
        }
        if (arguments == null) {
            return;
        }
        arguments.putInt("image_search_bundle_process_id", h);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{bundle}, this, s, false, 8548).f1422a) {
            return;
        }
        super.onCreate(bundle);
        t();
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null) {
            String props = forwardProps.getProps();
            if (TextUtils.isEmpty(props)) {
                return;
            }
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
                this.bu = a2.optBoolean("need_goods_info", false);
                this.bc = a2.optString("file_path", com.pushsdk.a.d);
                this.bg = a2.optString("image_upload_id");
                this.bd = a2.optString("pic_cache_id");
                this.bG.onChanged(bO(a2));
                this.searchMet = a2.optString("search_met", "take_pic");
                this.source = a2.optString(Consts.PAGE_SOURCE);
                this.aB = a2.optString("goods_id");
                this.bm = a2.optInt("search_scene", 2);
                this.bl = a2.optInt("encryption_method", 0);
                this.be = a2.optString("ext");
                this.bf = a2.optString("scene_id");
                com.xunmeng.pinduoduo.image_search.h.o.a().d(this.searchMet);
                if (bundle == null) {
                    z = false;
                }
                bN(z);
            } catch (JSONException e) {
                com.xunmeng.pinduoduo.app_search_common.g.c.b(com.xunmeng.pinduoduo.image_search.h.f.b, com.pushsdk.a.d, bS(bundle, -1, -1));
                PLog.e("Pdd.NewImageSearchResultFragment", e);
                if (com.xunmeng.pinduoduo.image_search.h.k.w()) {
                    finish();
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_image_search_finish_image_result_toast));
                }
            }
        }
        this.aW.g(cj());
        ba baVar = this.ba;
        if (baVar != null) {
            baVar.o(this.bm);
        }
        String str = this.searchMet;
        if (str != null && str.endsWith("real_time_rec")) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("NewImageSearchFragment#onCreate", new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.c

                /* renamed from: a  reason: collision with root package name */
                private final NewImageSearchFragment f16548a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16548a.P();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16548a = this;
                }
            });
        }
        if (com.xunmeng.pinduoduo.image_search.h.d.I()) {
            this.bw = getResources().getConfiguration().screenHeightDp;
        }
        if (com.xunmeng.pinduoduo.image_search.h.k.j()) {
            setTouchEventListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w() {
        int i;
        View view = this.bo;
        if (view != null && this.bn != null) {
            int measuredHeight = view.getMeasuredHeight();
            int i2 = ((ViewGroup.MarginLayoutParams) this.bn.getLayoutParams()).topMargin;
            if (this.bz) {
                i = -measuredHeight;
            } else {
                i = 0;
            }
            bR(i2, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(View view) {
        if (!TextUtils.isEmpty(this.bd)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073NB", "0");
            com.xunmeng.pinduoduo.image_search.entity.f b = com.xunmeng.pinduoduo.image_search.h.l.b(this.bd);
            if (b != null) {
                com.xunmeng.pinduoduo.image_search.controller.b.a().f(new c.a(this.bg).m(b).q(k()).n(true).r(l()).s());
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073NC", "0");
            return;
        }
        com.xunmeng.pinduoduo.image_search.controller.b.a().f(new c.a(this.bg).o(this.bc).q(k()).n(true).r(l()).s());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(com.xunmeng.pinduoduo.image_search.entity.f fVar, View view) {
        com.xunmeng.pinduoduo.image_search.controller.b.a().f(new c.a(this.bg).m(fVar).p(fVar.r()).q(k()).r(l()).n(true).s());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(ValueAnimator valueAnimator) {
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue());
        ImageSearchNestedScrollContainer imageSearchNestedScrollContainer = this.aK;
        if (imageSearchNestedScrollContainer != null) {
            imageSearchNestedScrollContainer.scrollTo(0, b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(int i, int i2, int i3, ValueAnimator valueAnimator) {
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue());
        ImageSearchNestedScrollContainer imageSearchNestedScrollContainer = this.aK;
        if (imageSearchNestedScrollContainer != null) {
            imageSearchNestedScrollContainer.scrollTo(0, b);
            if (this.bi) {
                ViewGroup.LayoutParams layoutParams = this.aN.getLayoutParams();
                layoutParams.height = i - ((int) (((i2 * 1.0f) / i3) * b));
                this.aK.setHeaderHeight(layoutParams.height);
                this.aN.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(ImageSearchBox imageSearchBox, boolean z) {
        if (cj() && imageSearchBox.isGoodsType()) {
            if (!this.bv) {
                this.aV.t(imageSearchBox.getId());
                this.aV.f(true);
                ca(this.sort, true, true, 16);
            } else {
                this.bv = false;
            }
        }
        com.xunmeng.pinduoduo.image_search.i.d dVar = this.aJ;
        if (dVar != null) {
            dVar.a(imageSearchBox, z);
            this.bD = this.aJ.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(int i) {
        View.OnClickListener onClickListener;
        if (!isAdded()) {
            return;
        }
        com.xunmeng.pinduoduo.app_search_common.g.c.b(com.xunmeng.pinduoduo.image_search.h.f.c, String.valueOf(i), bS(getArguments(), -1, -1));
        if (i != 3) {
            final com.xunmeng.pinduoduo.image_search.entity.f G = this.aV.G();
            if (G != null) {
                G.n(false);
                onClickListener = new View.OnClickListener(this, G) { // from class: com.xunmeng.pinduoduo.image_search.new_version.j

                    /* renamed from: a  reason: collision with root package name */
                    private final NewImageSearchFragment f16555a;
                    private final com.xunmeng.pinduoduo.image_search.entity.f b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16555a.z(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16555a = this;
                        this.b = G;
                    }
                };
            } else {
                onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.k

                    /* renamed from: a  reason: collision with root package name */
                    private final NewImageSearchFragment f16556a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16556a.y(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16556a = this;
                    }
                };
            }
            Dialog m = this.aW.m(getContext(), ImString.get(R.string.app_image_search_upload_failure), onClickListener, true);
            if (com.xunmeng.pinduoduo.image_search.h.d.g() && 8 == i) {
                this.br = new WeakReference<>(m);
                this.bs = new WeakReference<>(onClickListener);
                return;
            }
            return;
        }
        this.aW.m(getContext(), ImString.get(R.string.app_image_search_size_too_small), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.i

            /* renamed from: a  reason: collision with root package name */
            private final NewImageSearchFragment f16554a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16554a.A(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16554a = this;
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(View view) {
        j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(View view) {
        bV();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(View view) {
        bV();
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabReselected(TabLayout.d dVar) {
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar) {
        com.xunmeng.android_ui.tablayout.g.a(this, dVar);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabUnselected(TabLayout.d dVar) {
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public String k() {
        return this.source;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public String m() {
        return this.aB;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.f
    public boolean n() {
        return this.bu;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(com.xunmeng.pinduoduo.image_search.entity.j jVar, View view) {
        cb(jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(com.xunmeng.pinduoduo.image_search.entity.j jVar, View view) {
        cb(jVar);
    }
}
