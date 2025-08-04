package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class y95 {
    public final aec a;
    public final sh b;
    public final th c;

    public y95(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 7);
        this.c = new th(oneMeRoomDatabase, 18);
    }

    public static ArrayList b(long j, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            Long l = (Long) list.get(i);
            m95 m95Var = new m95();
            m95Var.a = l.longValue();
            m95Var.b = i + j;
            arrayList.add(m95Var);
        }
        return arrayList;
    }

    public final void a(List list) {
        aec aecVar = this.a;
        aecVar.c();
        try {
            new w63(new y63(2, new g74(2, this)), 0, new y63(2, new x95(this, b(0L, list), 0))).a();
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }

    public final ArrayList c() {
        pec pecVarA = pec.a(0, "SELECT id FROM favorite_sticker_sets ORDER BY `index` ASC");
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
