package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a66 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ m66 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a66(m66 m66Var, Continuation continuation) {
        super(2, continuation);
        this.Z = m66Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a66) n((wia) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a66 a66Var = new a66(this.Z, continuation);
        a66Var.Y = obj;
        return a66Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        m66 m66Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            wia wiaVar = (wia) this.Y;
            int iIntValue = ((Number) wiaVar.a).intValue();
            i56 i56Var = (i56) wiaVar.b;
            if (hhd.f(i56Var, g56.b)) {
                boolean zB = ((qna) m66Var.w0.getValue()).b(qna.l);
                us0 us0Var = m66Var.H0;
                if (zB) {
                    r46 r46Var = r46.a;
                    this.X = 1;
                    if (us0Var.o(r46Var, this) == pu3Var) {
                        return pu3Var;
                    }
                    taf.o(m66Var.Y.c, y46.a);
                } else {
                    s46 s46Var = s46.a;
                    this.X = 2;
                    if (us0Var.o(s46Var, this) == pu3Var) {
                        return pu3Var;
                    }
                }
            } else {
                if (!(i56Var instanceof h56)) {
                    throw new NoWhenBranchMatchedException();
                }
                l05 l05Var = m66Var.Y.c;
                if (m66Var.b.a) {
                    iIntValue--;
                }
                taf.o(l05Var, new a56(iIntValue, ((o46) m66Var.G0.a.getValue()).a.b(), ((h56) i56Var).c));
            }
        } else if (i == 1) {
            wx3.H(obj);
            taf.o(m66Var.Y.c, y46.a);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
