package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b40 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t97 Y;
    public final /* synthetic */ e40 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b40(t97 t97Var, e40 e40Var, Continuation continuation) {
        super(2, continuation);
        this.Y = t97Var;
        this.Z = e40Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b40) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b40(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            t97 t97Var = this.Y;
            t0c t0cVar = ((nb9) ((va9) t97Var.getValue())).H;
            e40 e40Var = this.Z;
            bw bwVar = new bw(1, e40Var);
            this.X = 1;
            Object objC = t0cVar.a.c(new a40(bwVar, e40Var, t97Var, 0), this);
            if (objC != pu3Var) {
                objC = jueVar;
            }
            if (objC == pu3Var) {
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
