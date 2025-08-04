package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rx8 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zz8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx8(zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.Z = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rx8) n((i19) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rx8 rx8Var = new rx8(this.Z, continuation);
        rx8Var.Y = obj;
        return rx8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objU;
        Object objU2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            i19 i19Var = (i19) this.Y;
            boolean z = i19Var instanceof g19;
            zz8 zz8Var = this.Z;
            if (z) {
                g19 g19Var = (g19) i19Var;
                this.X = 1;
                if (!zz8Var.C1.remove(g19Var.b, jueVar) || (objU2 = xs7.U(((n3a) zz8Var.Y).c(), new ay8(zz8Var, g19Var, null), this)) != pu3Var) {
                    objU2 = jueVar;
                }
                if (objU2 == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (!(i19Var instanceof h19)) {
                    throw new NoWhenBranchMatchedException();
                }
                h19 h19Var = (h19) i19Var;
                this.X = 2;
                if (!zz8Var.C1.remove(h19Var.b, jueVar) || (objU = xs7.U(((n3a) zz8Var.Y).c(), new by8(zz8Var, h19Var, null), this)) != pu3Var) {
                    objU = jueVar;
                }
                if (objU == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
