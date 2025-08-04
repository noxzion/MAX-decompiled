package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w91 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ga1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w91(ga1 ga1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ga1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w91) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w91(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        y91 y91Var;
        mc0 mc0Var;
        fna fnaVar;
        boolean zB;
        hy7 hy7Var;
        hy7 hy7Var2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ga1 ga1Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            d4b d4bVar = ga1Var.c;
            this.X = 1;
            obj = ((ap3) ((t97) d4bVar.c).getValue()).d(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        tf3 tf3Var = (tf3) obj;
        grd grdVar = ga1Var.A0;
        do {
            value = grdVar.getValue();
            y91Var = (y91) value;
            ub0 ub0Var = new ub0(tf3Var.m(), ((Number) ga1Var.z0.getValue()).longValue());
            ga1Var.c.getClass();
            mc0Var = new mc0(ub0Var, tf3Var.p(fj0.c));
            fnaVar = ga1Var.X;
            zB = fnaVar.a().b(qna.l);
            hy7Var = hy7.a;
            hy7Var2 = hy7.X;
        } while (!grdVar.b(value, y91.a(y91Var, mc0Var, !fnaVar.a().b(qna.h) ? hy7Var2 : hy7Var, !zB ? hy7Var2 : hy7Var, false, null, null, null, 120)));
        return jue.a;
    }
}
