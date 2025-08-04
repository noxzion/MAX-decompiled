package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z5e extends l5e implements m26 {
    public int X;
    public /* synthetic */ Throwable Y;
    public final /* synthetic */ h6e Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5e(h6e h6eVar, Continuation continuation) {
        super(4, continuation);
        this.Z = h6eVar;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj3).longValue();
        z5e z5eVar = new z5e(this.Z, (Continuation) obj4);
        z5eVar.Y = (Throwable) obj2;
        return z5eVar.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Throwable th = this.Y;
            this.X = 1;
            obj = h6e.c(this.Z, th, this);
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
