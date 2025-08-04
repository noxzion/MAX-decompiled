package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class ha5 {
    public final aec a;
    public final sh b;
    public final th c;

    public ha5(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 8);
        this.c = new th(oneMeRoomDatabase, 19);
    }

    public static ArrayList b(int i, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            Long l = (Long) list.get(i2);
            t85 t85Var = new t85();
            t85Var.a = l.longValue();
            t85Var.b = i + i2;
            arrayList.add(t85Var);
        }
        return arrayList;
    }

    public final void a(List list) {
        aec aecVar = this.a;
        aecVar.c();
        try {
            new w63(new y63(2, new g74(3, this)), 0, new y63(2, new ga5(this, b(0, list), 0))).a();
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }

    public final ArrayList c() {
        pec pecVarA = pec.a(0, "SELECT id FROM favorite_stickers ORDER BY `index` ASC");
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }
}
