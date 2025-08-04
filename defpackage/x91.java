package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x91 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ga1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x91(ga1 ga1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ga1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x91 x91Var = (x91) n((d41) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x91Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x91 x91Var = new x91(this.Y, continuation);
        x91Var.X = obj;
        return x91Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        y91 y91Var;
        String str;
        wx3.H(obj);
        d41 d41Var = (d41) this.X;
        if (d41Var instanceof v31) {
            long j = ((v31) d41Var).a;
            Long l = this.Y.D0;
            if (l != null && j == l.longValue()) {
                this.Y.D0 = null;
            }
        } else if (d41Var instanceof w31) {
            w31 w31Var = (w31) d41Var;
            long j2 = w31Var.a.a;
            Long l2 = this.Y.D0;
            if (l2 != null && j2 == l2.longValue()) {
                this.Y.D0 = null;
                ga1 ga1Var = this.Y;
                grd grdVar = ga1Var.A0;
                do {
                    value = grdVar.getValue();
                    y91Var = (y91) value;
                    qd7 qd7Var = w31Var.a;
                    zc6 zc6Var = qd7Var.X;
                    if (zc6Var == null || (str = zc6Var.X) == null) {
                        s2f s2fVar = qd7Var.Y;
                        str = s2fVar != null ? s2fVar.o : null;
                    }
                    s2f s2fVar2 = qd7Var.Y;
                    ga1Var.C0.o1(ga1Var, ga1.F0[0], xs7.D(ga1Var.a, ((n3a) ((pae) ga1Var.y0.getValue())).b(), ru3.b, new ea1(s2fVar2.Z, s2fVar2.X, ga1Var, null)));
                } while (!grdVar.b(value, y91.a(y91Var, null, null, null, false, str != null ? new lge(str) : new hge(r1a.c0), null, null, 111)));
            }
        }
        return jue.a;
    }
}
