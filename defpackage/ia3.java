package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public interface ia3 {
    static void p(fc9 fc9Var, ia3 ia3Var, ia3 ia3Var2, z80 z80Var) {
        if (!Objects.equals(z80Var, br6.J)) {
            fc9Var.g(z80Var, ia3Var2.m(z80Var), ia3Var2.h(z80Var));
            return;
        }
        ibc ibcVar = (ibc) ia3Var2.d(z80Var, null);
        ibc ibcVar2 = (ibc) ia3Var.d(z80Var, null);
        ha3 ha3VarM = ia3Var2.m(z80Var);
        if (ibcVar == null) {
            ibcVar = ibcVar2;
        } else if (ibcVar2 != null) {
            ii5 ii5Var = ibcVar.a;
            if (ii5Var == null) {
                ii5Var = ibcVar2.a;
            }
            jbc jbcVar = ibcVar.b;
            if (jbcVar == null) {
                jbcVar = ibcVar2.b;
            }
            int i = ibcVar.c;
            if (i == 0) {
                i = ibcVar2.c;
            }
            ibcVar2 = new ibc(ii5Var, jbcVar, i);
            ibcVar = ibcVar2;
        }
        fc9Var.g(z80Var, ha3VarM, ibcVar);
    }

    static hga s(ia3 ia3Var, ia3 ia3Var2) {
        if (ia3Var == null && ia3Var2 == null) {
            return hga.c;
        }
        fc9 fc9VarE = ia3Var2 != null ? fc9.e(ia3Var2) : fc9.c();
        if (ia3Var != null) {
            Iterator it = ia3Var.f().iterator();
            while (it.hasNext()) {
                p(fc9VarE, ia3Var2, ia3Var, (z80) it.next());
            }
        }
        return hga.a(fc9VarE);
    }

    void b(j9 j9Var);

    Object d(z80 z80Var, Object obj);

    Set f();

    Object h(z80 z80Var);

    Set i(z80 z80Var);

    Object k(z80 z80Var, ha3 ha3Var);

    boolean l(z80 z80Var);

    ha3 m(z80 z80Var);
}
