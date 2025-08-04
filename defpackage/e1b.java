package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e1b extends l5e implements i26 {
    public int X;
    public final /* synthetic */ f1b Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ s16 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1b(f1b f1bVar, String str, nya nyaVar, Continuation continuation) {
        super(2, continuation);
        this.Y = f1bVar;
        this.Z = str;
        this.w0 = nyaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e1b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e1b(this.Y, this.Z, (nya) this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            f1b f1bVar = this.Y;
            ((lqc) ((f03) f1bVar.b.getValue())).l("server.port", this.Z);
            if (((lqc) ((f03) f1bVar.b.getValue())).s() != -1) {
                ((dce) f1bVar.o.getValue()).i();
            }
            zr7 zr7VarC = ((n3a) ((pae) f1bVar.c.getValue())).c();
            d1b d1bVar = new d1b((nya) this.w0, null);
            this.X = 1;
            if (xs7.U(zr7VarC, d1bVar, this) == pu3Var) {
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
