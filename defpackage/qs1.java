package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class qs1 extends ps1 {
    public final ArrayList a = new ArrayList();

    public qs1(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ps1 ps1Var = (ps1) it.next();
            if (!(ps1Var instanceof rs1)) {
                this.a.add(ps1Var);
            }
        }
    }

    @Override // defpackage.ps1
    public final void a(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ps1) it.next()).a(i);
        }
    }

    @Override // defpackage.ps1
    public final void b(int i, ws1 ws1Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ps1) it.next()).b(i, ws1Var);
        }
    }

    @Override // defpackage.ps1
    public final void c(int i, bqc bqcVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ps1) it.next()).c(i, bqcVar);
        }
    }

    @Override // defpackage.ps1
    public final void d(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ps1) it.next()).d(i);
        }
    }
}
