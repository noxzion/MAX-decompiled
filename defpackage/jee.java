package defpackage;

import android.database.Cursor;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class jee {
    public static final List d = Arrays.asList(lee.o, lee.c);
    public final nj4 a;
    public final g15 b;
    public final ajb c = new ajb();

    public jee(nj4 nj4Var, g15 g15Var) {
        this.a = nj4Var;
        this.b = g15Var;
    }

    public final j73 a(List list) {
        int i = 7;
        int i2 = 2;
        udd.p("jee", "awaitNoTasksByTypes: types=%s", list);
        return new w63(new mhd(new mv9(2, new rz3(this, i, list)), new d52(28, list), i2).h(new kce(8)), i2, new iee(this, list)).f(new b95(i, list));
    }

    public final long b(List list) {
        mee meeVarB = ((hz3) ((a04) this.a.get())).f.b();
        meeVarB.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT COUNT(*) FROM tasks where type in (");
        int size = list.size();
        a06.e(sb, size);
        sb.append(")");
        pec pecVarA = pec.a(size, sb.toString());
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            una unaVar = (una) it.next();
            meeVarB.c.getClass();
            pecVarA.j(i, unaVar.a);
            i++;
        }
        aec aecVar = meeVarB.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            return cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final void c(long j) {
        mee meeVarB = ((hz3) ((a04) this.a.get())).f.b();
        aec aecVar = meeVarB.a;
        aecVar.c();
        try {
            mee.a(meeVarB, j);
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }

    public final void d(long j) {
        udd.q("jee", "remove task = " + j);
        ((hz3) ((a04) this.a.get())).f.a(j);
        this.c.c(Boolean.TRUE);
    }

    public final void e(AbstractCollection abstractCollection) {
        udd.p("jee", "remove tasks %d", Integer.valueOf(abstractCollection.size()));
        if (ek8.J(abstractCollection)) {
            return;
        }
        aec aecVar = ((hz3) ((a04) this.a.get())).f.b().a;
        aecVar.b();
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM tasks WHERE id in (");
        a06.e(sb, abstractCollection.size());
        sb.append(")");
        yz5 yz5VarD = aecVar.d(sb.toString());
        Iterator it = abstractCollection.iterator();
        int i = 1;
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (l == null) {
                yz5VarD.W(i);
            } else {
                yz5VarD.j(i, l.longValue());
            }
            i++;
        }
        aecVar.c();
        try {
            yz5VarD.n();
            aecVar.r();
            aecVar.l();
            this.c.c(Boolean.TRUE);
        } catch (Throwable th) {
            aecVar.l();
            throw th;
        }
    }

    public final void f() {
        udd.p("jee", "remove tasks by type = %d", una.C0);
        mee meeVarB = ((hz3) ((a04) this.a.get())).f.b();
        aec aecVar = meeVarB.a;
        aecVar.b();
        tdc tdcVar = meeVarB.i;
        yz5 yz5VarF = tdcVar.f();
        meeVarB.c.getClass();
        yz5VarF.j(1, 12);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                tdcVar.u(yz5VarF);
                this.c.c(Boolean.TRUE);
            } finally {
                aecVar.l();
            }
        } catch (Throwable th) {
            tdcVar.u(yz5VarF);
            throw th;
        }
    }

    public final void g(tna tnaVar, long j, int i) {
        udd.q("jee", "save task = " + tnaVar);
        mee meeVarB = ((hz3) ((a04) this.a.get())).f.b();
        aee aeeVar = new aee(tnaVar.getId(), tnaVar.getType(), lee.c, 0, j, i, tnaVar.g(), System.currentTimeMillis());
        aec aecVar = meeVarB.a;
        aecVar.b();
        aecVar.c();
        try {
            meeVarB.b.D(aeeVar);
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }

    public final List h(long j, una unaVar) {
        bfc bfcVar = ((hz3) ((a04) this.a.get())).f;
        mee meeVarB = bfcVar.b();
        meeVarB.getClass();
        pec pecVarA = pec.a(2, "SELECT * FROM tasks WHERE id > ? AND type = ?");
        pecVarA.j(1, j);
        meeVarB.c.getClass();
        pecVarA.j(2, unaVar.a);
        aec aecVar = meeVarB.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "type");
            int iO3 = gp0.o(cursorO, "status");
            int iO4 = gp0.o(cursorO, "fails_count");
            int iO5 = gp0.o(cursorO, "depends_request_id");
            int iO6 = gp0.o(cursorO, "dependency_type");
            int iO7 = gp0.o(cursorO, "data");
            int iO8 = gp0.o(cursorO, "created_time");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(new aee(cursorO.getLong(iO), m54.t(cursorO.getInt(iO2)), m54.s(cursorO.getInt(iO3)), cursorO.getInt(iO4), cursorO.getLong(iO5), cursorO.getInt(iO6), cursorO.isNull(iO7) ? null : cursorO.getBlob(iO7), cursorO.getLong(iO8)));
            }
            cursorO.close();
            pecVarA.m();
            return bfcVar.c(arrayList);
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    public final List i(Collection collection) {
        m54 m54Var;
        bfc bfcVar = ((hz3) ((a04) this.a.get())).f;
        mee meeVarB = bfcVar.b();
        meeVarB.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM tasks WHERE type in (");
        int size = collection.size();
        a06.e(sb, size);
        sb.append(") AND status in (");
        List<lee> list = d;
        int size2 = list.size();
        a06.e(sb, size2);
        sb.append(")");
        pec pecVarA = pec.a(size2 + size, sb.toString());
        Iterator it = collection.iterator();
        int i = 1;
        while (true) {
            boolean zHasNext = it.hasNext();
            m54Var = meeVarB.c;
            if (!zHasNext) {
                break;
            }
            una unaVar = (una) it.next();
            m54Var.getClass();
            pecVarA.j(i, unaVar.a);
            i++;
        }
        int i2 = size + 1;
        for (lee leeVar : list) {
            m54Var.getClass();
            pecVarA.j(i2, leeVar.a);
            i2++;
        }
        aec aecVar = meeVarB.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "type");
            int iO3 = gp0.o(cursorO, "status");
            int iO4 = gp0.o(cursorO, "fails_count");
            int iO5 = gp0.o(cursorO, "depends_request_id");
            int iO6 = gp0.o(cursorO, "dependency_type");
            int iO7 = gp0.o(cursorO, "data");
            int iO8 = gp0.o(cursorO, "created_time");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j = cursorO.getLong(iO);
                int i3 = cursorO.getInt(iO2);
                m54Var.getClass();
                arrayList.add(new aee(j, m54.t(i3), m54.s(cursorO.getInt(iO3)), cursorO.getInt(iO4), cursorO.getLong(iO5), cursorO.getInt(iO6), cursorO.isNull(iO7) ? null : cursorO.getBlob(iO7), cursorO.getLong(iO8)));
            }
            cursorO.close();
            pecVarA.m();
            return bfcVar.c(arrayList);
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    public final zde j(long j) {
        una unaVarT;
        nj4 nj4Var = this.a;
        try {
            return ((hz3) ((a04) nj4Var.get())).f.e(j);
        } catch (Exception e) {
            mee meeVarB = ((hz3) ((a04) nj4Var.get())).f.b();
            meeVarB.getClass();
            pec pecVarA = pec.a(1, "SELECT type FROM tasks WHERE id = ?");
            pecVarA.j(1, j);
            aec aecVar = meeVarB.a;
            aecVar.b();
            Cursor cursorO = aecVar.o(pecVarA, null);
            try {
                if (cursorO.moveToFirst()) {
                    int i = cursorO.getInt(0);
                    meeVarB.c.getClass();
                    unaVarT = m54.t(i);
                } else {
                    unaVarT = null;
                }
                cursorO.close();
                pecVarA.m();
                udd.R("jee", null, "selectTask: id=%d; type=%d; exception=%s", Arrays.copyOf(new Object[]{Long.valueOf(j), unaVarT, e.getMessage()}, 3));
                ((r4a) this.b).c(new HandledException("Can't select task with type=" + unaVarT + "; exception= " + e.getMessage()), true);
                return null;
            } catch (Throwable th) {
                cursorO.close();
                pecVarA.m();
                throw th;
            }
        }
    }

    public final int k() {
        mee meeVarB = ((hz3) ((a04) this.a.get())).f.b();
        List<lee> listB = p23.B(lee.c, lee.X);
        meeVarB.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT COUNT(*) FROM tasks WHERE status in (");
        int size = listB.size();
        a06.e(sb, size);
        sb.append(")");
        pec pecVarA = pec.a(size, sb.toString());
        int i = 1;
        for (lee leeVar : listB) {
            meeVarB.c.getClass();
            pecVarA.j(i, leeVar.a);
            i++;
        }
        aec aecVar = meeVarB.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            return cursorO.moveToFirst() ? cursorO.getInt(0) : 0;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final ArrayList l() {
        return ((hz3) ((a04) this.a.get())).f.b().b(Integer.MAX_VALUE, p23.B(lee.c, lee.X));
    }

    public final ArrayList m() {
        m54 m54Var;
        mee meeVarB = ((hz3) ((a04) this.a.get())).f.b();
        List listB = p23.B(lee.c, lee.X);
        meeVarB.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT type, COUNT(*) as count FROM tasks WHERE status in (");
        int size = listB.size();
        a06.e(sb, size);
        sb.append(") GROUP BY type");
        pec pecVarA = pec.a(size, sb.toString());
        Iterator it = listB.iterator();
        int i = 1;
        while (true) {
            boolean zHasNext = it.hasNext();
            m54Var = meeVarB.c;
            if (!zHasNext) {
                break;
            }
            lee leeVar = (lee) it.next();
            m54Var.getClass();
            pecVarA.j(i, leeVar.a);
            i++;
        }
        aec aecVar = meeVarB.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                int i2 = cursorO.getInt(0);
                m54Var.getClass();
                arrayList.add(new yde(m54.t(i2), cursorO.getInt(1)));
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final void n(long j, lee leeVar) {
        ((hz3) ((a04) this.a.get())).f.b().c(j, leeVar);
    }
}
