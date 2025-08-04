package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class q5b {
    public final r7e a = new r7e(new qga(23));

    public final xeb a(int i, CharSequence charSequence, boolean z) {
        int iT = hr1.t(i);
        if (iT == 0 || iT == 1) {
            jge jgeVar = new jge(l8a.n1, cs.g0(new Object[]{charSequence}));
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(new kc3(j8a.R, new hge(l8a.m1), 1, false));
            lg7VarC.add(new kc3(j8a.y, new hge(l8a.l1), 3, false));
            return new xeb(jgeVar, null, hwf.a(lg7VarC), null);
        }
        if (iT != 2) {
            if (iT == 3) {
                return c();
            }
            throw new NoWhenBranchMatchedException();
        }
        jge jgeVar2 = new jge(l8a.j1, cs.g0(new Object[]{charSequence}));
        hge hgeVar = z ? new hge(l8a.g1) : null;
        lg7 lg7VarC2 = hwf.c();
        lg7VarC2.add(new kc3(j8a.R, new hge(l8a.h1), 1, false));
        lg7VarC2.add(new kc3(j8a.y, new hge(l8a.l1), 3, false));
        return new xeb(jgeVar2, hgeVar, hwf.a(lg7VarC2), null);
    }

    public final kc3 b() {
        return (kc3) this.a.getValue();
    }

    public final xeb c() {
        lge lgeVar = new lge("Unsupported chat type");
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(new kc3(j8a.B, new hge(l8a.K0), 1, false));
        lg7VarC.add(b());
        return new xeb(lgeVar, null, hwf.a(lg7VarC), null);
    }
}
