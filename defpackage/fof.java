package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fof extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ wnf Z;
    public final /* synthetic */ kof w0;
    public final /* synthetic */ aof x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fof(wnf wnfVar, aof aofVar, kof kofVar, Continuation continuation) {
        super(2, continuation);
        this.Z = wnfVar;
        this.w0 = kofVar;
        this.x0 = aofVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fof) n((String) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kof kofVar = this.w0;
        fof fofVar = new fof(this.Z, this.x0, kofVar, continuation);
        fofVar.Y = obj;
        return fofVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        aof aofVar = this.x0;
        kof kofVar = this.w0;
        if (i == 0) {
            wx3.H(obj);
            String str = (String) this.Y;
            wnf wnfVar = this.Z;
            znf znfVar = new znf(wnfVar.b, wnfVar.c, str);
            us0 us0Var = kofVar.e;
            String str2 = aofVar.a;
            r57 r57Var = kofVar.a;
            r57Var.getClass();
            f57 f57Var = new f57(str2, r57Var.b(znf.Companion.serializer(), znfVar));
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
