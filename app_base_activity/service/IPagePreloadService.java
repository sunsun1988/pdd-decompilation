package com.xunmeng.pinduoduo.app_base_activity.service;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.router.GlobalService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IPagePreloadService extends GlobalService {
    void onPageIdleToPreload(BaseFragment baseFragment);
}
