package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dof extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ kof Z;
    public final /* synthetic */ aof w0;
    public final /* synthetic */ nnf x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dof(nnf nnfVar, aof aofVar, kof kofVar, Continuation continuation) {
        super(2, continuation);
        this.Z = kofVar;
        this.w0 = aofVar;
        this.x0 = nnfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dof) n((Throwable) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dof dofVar = new dof(this.x0, this.w0, this.Z, continuation);
        dofVar.Y = obj;
        return dofVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Throwable th = (Throwable) this.Y;
            kof kofVar = this.Z;
            kofVar.getClass();
            o57 o57VarF = kof.f(th);
            m53 m53VarG = kofVar.g();
            String str = this.x0.b;
            this.X = 1;
            if (m53VarG.a(kofVar.e, o57VarF, this.w0, str, this) == pu3Var) {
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
