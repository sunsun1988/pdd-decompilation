package com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.room.GroupDatabase;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.f;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private Context f;
    private String g;

    public boolean a(List<GroupPO> list) {
        if (list != null && l.u(list) != 0) {
            e.a("GroupDAOImpl", "upsert batch  " + l.u(list));
            try {
                GroupDatabase.getInstance(this.f, this.g).groupDao().upsert((List) list);
                return true;
            } catch (Exception e) {
                e.d("GroupDAOImpl", "upsert list  Exception  " + l.s(e));
                f.a(e);
                h(e);
            }
        }
        return false;
    }

    public int b(GroupPO groupPO) {
        if (groupPO != null && !TextUtils.isEmpty(groupPO.getGroupId())) {
            e.a("GroupDAOImpl", "update  " + groupPO.getGroupId());
            try {
                return GroupDatabase.getInstance(this.f, this.g).groupDao().update((IGroupDao) groupPO);
            } catch (Exception e) {
                e.d("GroupDAOImpl", "update  Exception  " + l.s(e));
                f.a(e);
                h(e);
            }
        }
        return 0;
    }

    public List<GroupPO> d(List<String> list) {
        if (list != null && l.u(list) != 0) {
            try {
                return GroupDatabase.getInstance(this.f, this.g).groupDao().findGroupByidList(list);
            } catch (Exception e) {
                e.d("GroupDAOImpl", "findGroupByidList  Exception  " + l.s(e));
                f.a(e);
                h(e);
                return new ArrayList();
            }
        }
        return new ArrayList();
    }

    public List<GroupPO> e() {
        try {
            return GroupDatabase.getInstance(this.f, this.g).groupDao().findALLGroup();
        } catch (Exception e) {
            e.d("GroupDAOImpl", "findAllGroup  Exception  " + l.s(e));
            f.a(e);
            h(e);
            return new ArrayList();
        }
    }

    public a(Context context, String str) {
        this.f = context;
        this.g = str;
    }

    private void h(Exception exc) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_group_db_corrupt_delete_5930", true) && (exc instanceof SQLiteDatabaseCorruptException)) {
            com.xunmeng.pinduoduo.chat.base.db.b.a(GroupDatabase.getInstance(this.f, this.g).getOpenHelper().a());
        }
    }

    public GroupPO c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e.a("GroupDAOImpl", "findGroupByid groupId  " + str);
        try {
            return GroupDatabase.getInstance(this.f, this.g).groupDao().findGroupByid(str);
        } catch (Exception e) {
            e.d("GroupDAOImpl", "findGroupByid  Exception  " + l.s(e));
            f.a(e);
            h(e);
            return null;
        }
    }
}
