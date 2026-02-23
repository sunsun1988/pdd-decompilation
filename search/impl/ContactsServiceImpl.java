package com.xunmeng.pinduoduo.search.impl;

import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.interfaces.IContactsService;
import com.xunmeng.pinduoduo.search.s.b;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ContactsServiceImpl implements IContactsService {
    @Override // com.xunmeng.pinduoduo.interfaces.IContactsService
    public int checkContact() {
        return b.c();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IContactsService
    public void searchContacts(Fragment fragment, List<String> list, IContactsService.a aVar) {
        b.b(fragment, list, aVar);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IContactsService
    public void selectContact(Fragment fragment, IContactsService.a aVar) {
        b.a(fragment, aVar);
    }
}
