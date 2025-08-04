package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pd1 extends l5e implements i26 {
    public final /* synthetic */ td1 X;
    public final /* synthetic */ t97 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd1(td1 td1Var, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.X = td1Var;
        this.Y = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pd1 pd1Var = (pd1) n((ea) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pd1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pd1(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        be1 be1Var;
        lg7 lg7VarR;
        po1 po1Var;
        List listA;
        wx3.H(obj);
        td1 td1Var = this.X;
        grd grdVar = td1Var.B0;
        do {
            value = grdVar.getValue();
            be1Var = (be1) value;
            lg7VarR = td1.r();
            po1Var = td1Var.X;
            if (po1Var.d().a.m()) {
                ea eaVar = (ea) ((py0) ((vx0) td1Var.w0.getValue())).F0.getValue();
                boolean z = eaVar.b;
                lg7 lg7VarC = hwf.c();
                if (z) {
                    lg7VarC.add(new c1a(o1a.b, Integer.valueOf(r1a.a), (Integer) null, Integer.valueOf(n1a.e), (Integer) null, 52));
                }
                if (eaVar.c) {
                    lg7VarC.add(new c1a(o1a.d, Integer.valueOf(r1a.c), (Integer) null, Integer.valueOf(n1a.h), (Integer) null, 52));
                }
                lg7VarC.add(new c1a(o1a.c, Integer.valueOf(r1a.b), (Integer) null, Integer.valueOf(n1a.K), (Integer) null, 52));
                listA = hwf.a(lg7VarC);
            } else {
                listA = hw4.a;
            }
        } while (!grdVar.b(value, be1.a(be1Var, null, lg7VarR, listA, true, null, ((kb5) ((jb5) this.Y.getValue())).p() ? po1Var.d().a.m() : false, 17)));
        return jue.a;
    }
}
