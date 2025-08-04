package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sd7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ td7 Y;
    public final /* synthetic */ jh0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd7(td7 td7Var, jh0 jh0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = td7Var;
        this.Z = jh0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sd7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sd7(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            jh0 jh0Var = this.Z;
            long j = jh0Var.a;
            uae uaeVar = jh0Var.b;
            String str = uaeVar.o;
            if (str == null) {
                str = uaeVar.c;
            }
            kd7 kd7Var = new kd7(j, str);
            this.X = 1;
            if (hcdVar.a(kd7Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
