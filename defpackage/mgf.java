package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mgf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zgf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgf(zgf zgfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zgfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mgf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mgf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            zgf zgfVar = this.Y;
            xff xffVarA = zgf.a(zgfVar);
            long j = zgfVar.a;
            long j2 = zgfVar.b;
            this.X = 1;
            obj = xffVarA.a(j, j2, this);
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
