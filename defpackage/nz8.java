package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nz8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ o10 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz8(zz8 zz8Var, String str, o10 o10Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = str;
        this.w0 = o10Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nz8(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ikc ikcVar = this.Y.A0;
            boolean z = this.w0.b.X;
            this.X = 1;
            obj = ikcVar.b(this.Z, z, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
