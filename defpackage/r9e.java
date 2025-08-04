package defpackage;

import android.database.Cursor;
import com.facebook.fresco.middleware.HasExtraData;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class r9e {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public r9e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    /* JADX WARN: Finally extract failed */
    public static final r9e a(sz5 sz5Var, String str) {
        Map mapB;
        u3d u3dVarH;
        u3d u3dVar;
        String str2;
        int i;
        int i2;
        Throwable th;
        q9e q9eVar;
        sz5 sz5Var2 = sz5Var;
        StringBuilder sb = new StringBuilder("PRAGMA table_info(`");
        sb.append(str);
        String str3 = "`)";
        sb.append("`)");
        Cursor cursorQ0 = sz5Var2.q0(sb.toString());
        try {
            String str4 = "name";
            if (cursorQ0.getColumnCount() <= 0) {
                mapB = iw4.a;
                urd.l(cursorQ0, null);
            } else {
                int columnIndex = cursorQ0.getColumnIndex("name");
                int columnIndex2 = cursorQ0.getColumnIndex("type");
                int columnIndex3 = cursorQ0.getColumnIndex("notnull");
                int columnIndex4 = cursorQ0.getColumnIndex("pk");
                int columnIndex5 = cursorQ0.getColumnIndex("dflt_value");
                ht7 ht7Var = new ht7();
                while (cursorQ0.moveToNext()) {
                    String string = cursorQ0.getString(columnIndex);
                    ht7Var.put(string, new n9e(cursorQ0.getInt(columnIndex4), 2, string, cursorQ0.getString(columnIndex2), cursorQ0.getString(columnIndex5), cursorQ0.getInt(columnIndex3) != 0));
                }
                mapB = ht7Var.b();
                urd.l(cursorQ0, null);
            }
            cursorQ0 = sz5Var2.q0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorQ0.getColumnIndex("id");
                int columnIndex7 = cursorQ0.getColumnIndex("seq");
                int columnIndex8 = cursorQ0.getColumnIndex("table");
                int columnIndex9 = cursorQ0.getColumnIndex("on_delete");
                int columnIndex10 = cursorQ0.getColumnIndex("on_update");
                int columnIndex11 = cursorQ0.getColumnIndex("id");
                int columnIndex12 = cursorQ0.getColumnIndex("seq");
                int columnIndex13 = cursorQ0.getColumnIndex("from");
                int columnIndex14 = cursorQ0.getColumnIndex("to");
                lg7 lg7VarC = hwf.c();
                while (cursorQ0.moveToNext()) {
                    lg7VarC.add(new p9e(cursorQ0.getString(columnIndex13), cursorQ0.getInt(columnIndex11), cursorQ0.getInt(columnIndex12), cursorQ0.getString(columnIndex14)));
                    mapB = mapB;
                    str4 = str4;
                    columnIndex11 = columnIndex11;
                    columnIndex12 = columnIndex12;
                    columnIndex13 = columnIndex13;
                }
                Map map = mapB;
                String str5 = str4;
                List listL0 = o23.l0(hwf.a(lg7VarC));
                cursorQ0.moveToPosition(-1);
                u3d u3dVar2 = new u3d();
                while (cursorQ0.moveToNext()) {
                    if (cursorQ0.getInt(columnIndex7) == 0) {
                        int i3 = cursorQ0.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listL0) {
                            List list = listL0;
                            if (((p9e) obj).a == i3) {
                                arrayList3.add(obj);
                            }
                            listL0 = list;
                        }
                        List list2 = listL0;
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            p9e p9eVar = (p9e) it.next();
                            arrayList.add(p9eVar.c);
                            arrayList2.add(p9eVar.o);
                        }
                        u3dVar2.add(new o9e(cursorQ0.getString(columnIndex8), cursorQ0.getString(columnIndex9), cursorQ0.getString(columnIndex10), arrayList, arrayList2));
                        listL0 = list2;
                    }
                }
                u3d u3dVarH2 = z3d.h(u3dVar2);
                urd.l(cursorQ0, null);
                cursorQ0 = sz5Var2.q0("PRAGMA index_list(`" + str + "`)");
                String str6 = str5;
                try {
                    int columnIndex15 = cursorQ0.getColumnIndex(str6);
                    int columnIndex16 = cursorQ0.getColumnIndex(HasExtraData.KEY_ORIGIN);
                    int columnIndex17 = cursorQ0.getColumnIndex("unique");
                    if (columnIndex15 == -1 || columnIndex16 == -1 || columnIndex17 == -1) {
                        u3dVarH = null;
                        urd.l(cursorQ0, null);
                    } else {
                        u3d u3dVar3 = new u3d();
                        while (cursorQ0.moveToNext()) {
                            if ("c".equals(cursorQ0.getString(columnIndex16))) {
                                String string2 = cursorQ0.getString(columnIndex15);
                                boolean z = cursorQ0.getInt(columnIndex17) == 1;
                                cursorQ0 = sz5Var2.q0("PRAGMA index_xinfo(`" + string2 + str3);
                                try {
                                    int columnIndex18 = cursorQ0.getColumnIndex("seqno");
                                    int columnIndex19 = cursorQ0.getColumnIndex("cid");
                                    int columnIndex20 = cursorQ0.getColumnIndex(str6);
                                    int columnIndex21 = cursorQ0.getColumnIndex("desc");
                                    String str7 = str6;
                                    if (columnIndex18 == -1 || columnIndex19 == -1 || columnIndex20 == -1 || columnIndex21 == -1) {
                                        str2 = str3;
                                        i = columnIndex15;
                                        i2 = columnIndex16;
                                        th = null;
                                        urd.l(cursorQ0, null);
                                        q9eVar = null;
                                    } else {
                                        TreeMap treeMap = new TreeMap();
                                        str2 = str3;
                                        TreeMap treeMap2 = new TreeMap();
                                        while (cursorQ0.moveToNext()) {
                                            if (cursorQ0.getInt(columnIndex19) >= 0) {
                                                int i4 = cursorQ0.getInt(columnIndex18);
                                                int i5 = columnIndex15;
                                                String string3 = cursorQ0.getString(columnIndex20);
                                                int i6 = columnIndex21;
                                                String str8 = cursorQ0.getInt(columnIndex21) > 0 ? "DESC" : "ASC";
                                                int i7 = columnIndex16;
                                                treeMap.put(Integer.valueOf(i4), string3);
                                                treeMap2.put(Integer.valueOf(i4), str8);
                                                columnIndex15 = i5;
                                                columnIndex16 = i7;
                                                columnIndex21 = i6;
                                            }
                                        }
                                        i = columnIndex15;
                                        i2 = columnIndex16;
                                        q9eVar = new q9e(string2, z, o23.s0(treeMap.values()), o23.s0(treeMap2.values()));
                                        urd.l(cursorQ0, null);
                                        th = null;
                                    }
                                    if (q9eVar == null) {
                                        urd.l(cursorQ0, th);
                                        u3dVar = null;
                                        break;
                                    }
                                    u3dVar3.add(q9eVar);
                                    sz5Var2 = sz5Var;
                                    str6 = str7;
                                    str3 = str2;
                                    columnIndex15 = i;
                                    columnIndex16 = i2;
                                } finally {
                                }
                            }
                        }
                        u3dVarH = z3d.h(u3dVar3);
                        urd.l(cursorQ0, null);
                    }
                    u3dVar = u3dVarH;
                    return new r9e(str, map, u3dVarH2, u3dVar);
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                }
            }
        } finally {
            try {
                throw th2;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9e)) {
            return false;
        }
        r9e r9eVar = (r9e) obj;
        if (!hhd.f(this.a, r9eVar.a) || !hhd.f(this.b, r9eVar.b) || !hhd.f(this.c, r9eVar.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = r9eVar.d) == null) {
            return true;
        }
        return hhd.f(set2, set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
