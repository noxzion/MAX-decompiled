package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x3c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ y3c Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ byte[] w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3c(y3c y3cVar, long j, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.Y = y3cVar;
        this.Z = j;
        this.w0 = bArr;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((x3c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new x3c(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            y3c y3cVar = this.Y;
            z2c z2cVar = y3cVar.b;
            this.X = 1;
            if (y3c.r(y3cVar, z2cVar, this.Z, this.w0, this) == pu3Var) {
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
