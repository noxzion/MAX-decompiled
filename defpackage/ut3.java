package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ut3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ l83 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut3(l83 l83Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = l83Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ut3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ut3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ikc ikcVar = (ikc) this.Y.c;
            this.X = 1;
            ikcVar.getClass();
            obj = xs7.U(sk9.a.plus(ikcVar.b), new gkc(ikcVar, this.Z, false, true, null), this);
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
