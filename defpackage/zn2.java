package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zn2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ fo2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn2(fo2 fo2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = fo2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zn2) n((i22) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zn2 zn2Var = new zn2(this.Z, continuation);
        zn2Var.Y = obj;
        return zn2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        try {
            if (i == 0) {
                wx3.H(obj);
                o62 o62Var = ((i22) this.Y).b;
                long j = o62Var.a;
                m62 m62Var = o62Var.c;
                if (this.Z.h != j || this.Z.g != m62Var) {
                    this.Z.g = m62Var;
                    this.Z.h = j;
                    fo2 fo2Var = this.Z;
                    this.X = 1;
                    fo2Var.c(j, this);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
        } catch (Throwable th) {
            udd.s("fo2", "catch error in chatUpdateFlow.onEach", th);
        }
        return jueVar;
    }
}
