package com.xunmeng.pinduoduo.share;

import android.content.Context;
import com.xunmeng.pinduoduo.share.aw;
import com.xunmeng.router.Router;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ShareService implements IShareService {
    private static volatile ShareService instance;
    private IShareService impl;

    private IShareService getImpl() {
        if (this.impl == null) {
            this.impl = (IShareService) Router.build("router_app_share").getGlobalService(IShareService.class);
        }
        return this.impl;
    }

    public static ShareService getInstance() {
        if (instance == null) {
            synchronized (ShareService.class) {
                if (instance == null) {
                    instance = new ShareService();
                }
            }
        }
        return instance;
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public String getGhostName() {
        return getImpl().getGhostName();
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public String getShareDomain() {
        return getImpl().getShareDomain();
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public String handleShareUrlDomain(String str) {
        return getImpl().handleShareUrlDomain(str);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void isSystemShareSupported(Context context, aa<Boolean> aaVar) {
        getImpl().isSystemShareSupported(context, aaVar);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void makeImage(Context context, ah ahVar, aw.b bVar) {
        getImpl().makeImage(context, ahVar, bVar);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void perform(y yVar, boolean z) {
        getImpl().perform(yVar, z);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void shareNoPopup(Context context, ai aiVar, List<AppShareChannel> list, g gVar, aa<aj> aaVar) {
        getImpl().shareNoPopup(context, aiVar, list, gVar, aaVar);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void showSharePopup(Context context, ai aiVar) {
        getImpl().showSharePopup(context, aiVar);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void showSharePopup(Context context, ai aiVar, List<AppShareChannel> list) {
        getImpl().showSharePopup(context, aiVar, list);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void showSharePopup(Context context, ai aiVar, List<AppShareChannel> list, g gVar, aa<aj> aaVar) {
        getImpl().showSharePopup(context, aiVar, list, gVar, aaVar);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void showSharePopup(Context context, ai aiVar, List<AppShareChannel> list, List<t> list2, g gVar, aa<aj> aaVar) {
        getImpl().showSharePopup(context, aiVar, list, list2, gVar, aaVar);
    }

    @Override // com.xunmeng.pinduoduo.share.IShareService
    public void webShare(Context context, int i, ai aiVar, ah ahVar, aa<aj> aaVar) {
        getImpl().webShare(context, i, aiVar, ahVar, aaVar);
    }

    private ShareService() {
    }
}
