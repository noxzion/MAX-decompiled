package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q32 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ o42 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q32(o42 o42Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = o42Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((q32) n((j8b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        q32 q32Var = new q32(this.Z, this.w0, continuation);
        q32Var.Y = obj;
        return q32Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        i22 i22VarO;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            j8b j8bVar = (j8b) this.Y;
            if (j8bVar instanceof f8b) {
                long j = ((f8b) j8bVar).a;
                o42 o42Var = this.Z;
                long j2 = o42Var.t.get();
                hcd hcdVar = o42Var.f;
                if (j == j2) {
                    o42Var.w.set(false);
                    i22 i22VarO2 = o42Var.o();
                    if (i22VarO2 == null) {
                        return jueVar;
                    }
                    o42.m(o42Var, i22VarO2);
                    if (o42Var.j == c8b.c && i22VarO2.G()) {
                        b6b b6bVar = new b6b(this.w0);
                        this.X = 1;
                        if (hcdVar.a(b6bVar, this) == pu3Var) {
                            return pu3Var;
                        }
                    }
                } else if (j == o42Var.v.get()) {
                    i22 i22VarO3 = o42Var.o();
                    if (i22VarO3 == null) {
                        return jueVar;
                    }
                    o42.m(o42Var, i22VarO3);
                    f6b f6bVar = new f6b(new hge(i8a.w2), new Integer(phc.A), 6);
                    this.X = 2;
                    if (hcdVar.a(f6bVar, this) == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    if (j != o42Var.u.get() || (i22VarO = o42Var.o()) == null) {
                        return jueVar;
                    }
                    o42.m(o42Var, i22VarO);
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
