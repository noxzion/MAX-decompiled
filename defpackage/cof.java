package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cof extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nnf Y;
    public final /* synthetic */ kof Z;
    public final /* synthetic */ aof w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cof(nnf nnfVar, aof aofVar, kof kofVar, Continuation continuation) {
        super(2, continuation);
        this.Y = nnfVar;
        this.Z = kofVar;
        this.w0 = aofVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cof) n((jue) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kof kofVar = this.Z;
        return new cof(this.Y, this.w0, kofVar, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        aof aofVar = this.w0;
        kof kofVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            d2e d2eVar = new d2e(c2e.o, this.Y.b);
            us0 us0Var = kofVar.e;
            String str = aofVar.a;
            r57 r57Var = kofVar.a;
            r57Var.getClass();
            f57 f57Var = new f57(str, r57Var.b(d2e.Companion.serializer(), d2eVar));
            this.X = 1;
            if (us0Var.o(f57Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        kof.e(kofVar, aofVar.a);
        return jue.a;
    }
}
