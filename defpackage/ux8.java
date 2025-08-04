package defpackage;

import java.util.Collections;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ux8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ j63 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux8(zz8 zz8Var, j63 j63Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = j63Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ux8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ux8(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        zz8 zz8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            do8 do8Var = (do8) zz8Var.R0.getValue();
            this.X = 1;
            do8Var.getClass();
            Object objA = do8Var.a(this.Z, Collections.singletonList(new Long(this.w0)), this);
            if (objA != pu3Var) {
                objA = jueVar;
            }
            if (objA == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        zr7 zr7VarC = ((n3a) zz8Var.Y).c();
        tx8 tx8Var = new tx8(zz8Var, null);
        this.X = 2;
        return xs7.U(zr7VarC, tx8Var, this) == pu3Var ? pu3Var : jueVar;
    }
}
