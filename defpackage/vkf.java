package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vkf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ alf Z;
    public final /* synthetic */ xkf w0;
    public final /* synthetic */ String x0 = "WebAppRequestPhone";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vkf(xkf xkfVar, alf alfVar, Continuation continuation) {
        super(2, continuation);
        this.Z = alfVar;
        this.w0 = xkfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vkf) n((String) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vkf vkfVar = new vkf(this.w0, this.Z, continuation);
        vkfVar.Y = obj;
        return vkfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        xkf xkfVar = this.w0;
        if (i == 0) {
            wx3.H(obj);
            dlf dlfVar = new dlf(this.Z.a, (String) this.Y);
            us0 us0Var = xkfVar.e;
            r57 r57Var = xkfVar.a;
            r57Var.getClass();
            f57 f57Var = new f57(this.x0, r57Var.b(dlf.Companion.serializer(), dlfVar));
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
        jff jffVar = xkfVar.f;
        if (jffVar != null) {
            tif.a((tif) xkfVar.b.getValue(), this.x0, jffVar.a, jffVar.b, true, 0, null, null, 240);
        }
        return jue.a;
    }
}
