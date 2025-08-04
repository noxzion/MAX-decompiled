package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class oec {
    public final bec a;
    public final r7e b = new r7e(new u5b(11, this));

    public oec(bec becVar) {
        this.a = becVar;
    }

    public static joa b(oec oecVar, ioa ioaVar) {
        oecVar.getClass();
        return new joa(ioaVar.b, ioaVar.c, ioaVar.o, ioaVar.X, ioaVar.Y, ioaVar.Z, ioaVar.w0, ioaVar.x0, ioaVar.y0, ioaVar.z0);
    }

    public static ioa d(joa joaVar) {
        long j = joaVar.a;
        int iT = hr1.t(joaVar.j);
        return new ioa(j, joaVar.b, joaVar.c, joaVar.d, joaVar.e, joaVar.f, joaVar.g, joaVar.h, joaVar.i, iT);
    }

    public final void a() {
        dpa dpaVarC = c();
        aec aecVar = dpaVarC.a;
        aecVar.b();
        yv8 yv8Var = dpaVarC.e;
        yz5 yz5VarF = yv8Var.f();
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            yv8Var.u(yz5VarF);
        }
    }

    public final dpa c() {
        return (dpa) this.b.getValue();
    }

    public final ArrayList e() {
        dpa dpaVarC = c();
        dpaVarC.getClass();
        pec pecVarA = pec.a(0, "SELECT * FROM phones");
        aec aecVar = dpaVarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "phonebook_id");
            int iO3 = gp0.o(cursorO, "contact_id");
            int iO4 = gp0.o(cursorO, "phone");
            int iO5 = gp0.o(cursorO, "server_phone");
            int iO6 = gp0.o(cursorO, "email");
            int iO7 = gp0.o(cursorO, "first_name");
            int iO8 = gp0.o(cursorO, "last_name");
            int iO9 = gp0.o(cursorO, "avatar_path");
            int iO10 = gp0.o(cursorO, "type");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(new joa(cursorO.getLong(iO), cursorO.getLong(iO2), cursorO.getInt(iO3), cursorO.isNull(iO4) ? null : cursorO.getString(iO4), cursorO.getLong(iO5), cursorO.isNull(iO6) ? null : cursorO.getString(iO6), cursorO.isNull(iO7) ? null : cursorO.getString(iO7), cursorO.isNull(iO8) ? null : cursorO.getString(iO8), cursorO.isNull(iO9) ? null : cursorO.getString(iO9), us8.b(cursorO.getInt(iO10))));
            }
            cursorO.close();
            pecVarA.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(d((joa) it.next()));
            }
            return arrayList2;
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    public final ArrayList f(List list) {
        dpa dpaVarC = c();
        dpaVarC.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM phones WHERE server_phone in (");
        int size = list.size();
        a06.e(sb, size);
        sb.append(")");
        pec pecVarA = pec.a(size, sb.toString());
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (l == null) {
                pecVarA.W(i);
            } else {
                pecVarA.j(i, l.longValue());
            }
            i++;
        }
        aec aecVar = dpaVarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "phonebook_id");
            int iO3 = gp0.o(cursorO, "contact_id");
            int iO4 = gp0.o(cursorO, "phone");
            int iO5 = gp0.o(cursorO, "server_phone");
            int iO6 = gp0.o(cursorO, "email");
            int iO7 = gp0.o(cursorO, "first_name");
            int iO8 = gp0.o(cursorO, "last_name");
            int iO9 = gp0.o(cursorO, "avatar_path");
            int iO10 = gp0.o(cursorO, "type");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(new joa(cursorO.getLong(iO), cursorO.getLong(iO2), cursorO.getInt(iO3), cursorO.isNull(iO4) ? null : cursorO.getString(iO4), cursorO.getLong(iO5), cursorO.isNull(iO6) ? null : cursorO.getString(iO6), cursorO.isNull(iO7) ? null : cursorO.getString(iO7), cursorO.isNull(iO8) ? null : cursorO.getString(iO8), cursorO.isNull(iO9) ? null : cursorO.getString(iO9), us8.b(cursorO.getInt(iO10))));
            }
            cursorO.close();
            pecVarA.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(d((joa) it2.next()));
            }
            return arrayList2;
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }
}
