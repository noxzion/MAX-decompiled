package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c66 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ m66 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c66(m66 m66Var, Continuation continuation) {
        super(2, continuation);
        this.Y = m66Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((c66) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new c66(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            m66 m66Var = this.Y;
            f56 f56Var = m66Var.Y;
            ArrayList arrayListT = pfa.t(m66Var.J0);
            f56Var.getClass();
            taf.o(f56Var.c, new z46(arrayListT));
            this.X = 1;
            Object objU = xs7.U(((n3a) m66Var.s()).e(), new l66(m66Var, false, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
