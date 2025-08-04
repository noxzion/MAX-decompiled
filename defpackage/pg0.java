package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class pg0 extends ol implements qce, tna {
    public final int o;

    public pg0(long j, int i) {
        super(j);
        this.o = i;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        if (plVar.e().b(p23.B(una.W0, una.Y0, una.Z0, una.X0)) > 1) {
            pl plVar2 = this.c;
            o1d.y((luf) (plVar2 != null ? plVar2 : null).g.getValue());
        }
        u(lbeVar);
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.b().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        m54 m54Var;
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        jee jeeVarE = plVar.e();
        List listB = p23.B(una.W0, una.Y0, una.Z0, una.X0);
        bfc bfcVar = ((hz3) ((a04) jeeVarE.a.get())).f;
        mee meeVarB = bfcVar.b();
        meeVarB.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM tasks WHERE type in (");
        int size = listB.size();
        a06.e(sb, size);
        sb.append(")");
        pec pecVarA = pec.a(size, sb.toString());
        Iterator it = listB.iterator();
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
                int i2 = cursorO.getInt(iO2);
                m54Var.getClass();
                arrayList.add(new aee(j, m54.t(i2), m54.s(cursorO.getInt(iO3)), cursorO.getInt(iO4), cursorO.getLong(iO5), cursorO.getInt(iO6), cursorO.isNull(iO7) ? null : cursorO.getBlob(iO7), cursorO.getLong(iO8)));
            }
            cursorO.close();
            pecVarA.m();
            List listC = bfcVar.c(arrayList);
            Iterator it2 = listC.iterator();
            while (true) {
                boolean zHasNext2 = it2.hasNext();
                long j2 = this.a;
                if (!zHasNext2) {
                    return ((zde) listC.get(0)).a != j2 ? 2 : 1;
                }
                zde zdeVar = (zde) it2.next();
                if (zdeVar.a == j2 && (zdeVar.f instanceof lt)) {
                    return 3;
                }
            }
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    @Override // defpackage.tna
    public final void f() {
        int i = this.o;
        int iT = hr1.t(i);
        if (iT == 3) {
            pl plVar = this.c;
            if (plVar == null) {
                plVar = null;
            }
            ((fa5) plVar.p.getValue()).c();
        } else if (iT != 4) {
            udd.T(getClass().getName(), "unsuspporeted type ".concat(hr1.u(i)), new Object[0]);
        } else {
            pl plVar2 = this.c;
            if (plVar2 == null) {
                plVar2 = null;
            }
            ((l95) plVar2.q.getValue()).f();
        }
        pl plVar3 = this.c;
        (plVar3 != null ? plVar3 : null).e().d(this.a);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final int h() {
        return 10;
    }

    public abstract void u(lbe lbeVar);

    public final void v(long j) {
        int i = this.o;
        if (i == 4) {
            pl plVar = this.c;
            ((fa5) (plVar != null ? plVar : null).p.getValue()).f(j);
        } else if (i == 5) {
            pl plVar2 = this.c;
            ((l95) (plVar2 != null ? plVar2 : null).q.getValue()).g(j);
        }
    }
}
