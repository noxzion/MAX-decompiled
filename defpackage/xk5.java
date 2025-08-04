package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xk5 extends l5e implements i26 {
    public l7c X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ l7c w0;
    public final /* synthetic */ rj5 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk5(l7c l7cVar, rj5 rj5Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = l7cVar;
        this.x0 = rj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xk5) n(new m12(((m12) obj).a), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xk5 xk5Var = new xk5(this.w0, this.x0, continuation);
        xk5Var.Z = obj;
        return xk5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        l7c l7cVar;
        l7c l7cVar2;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            Object obj2 = ((m12) this.Z).a;
            boolean z = obj2 instanceof l12;
            l7cVar = this.w0;
            if (!z) {
                l7cVar.a = obj2;
            }
            if (z) {
                Throwable thA = m12.a(obj2);
                if (thA != null) {
                    throw thA;
                }
                Object obj3 = l7cVar.a;
                if (obj3 != null) {
                    if (obj3 == wr9.a) {
                        obj3 = null;
                    }
                    this.Z = obj2;
                    this.X = l7cVar;
                    this.Y = 1;
                    if (this.x0.a(obj3, this) == pu3Var) {
                        return pu3Var;
                    }
                    l7cVar2 = l7cVar;
                }
                l7cVar.a = wr9.c;
            }
            return jue.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l7cVar2 = this.X;
        wx3.H(obj);
        l7cVar = l7cVar2;
        l7cVar.a = wr9.c;
        return jue.a;
    }
}
