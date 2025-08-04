package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ThreadLocalElement;

/* loaded from: classes.dex */
public final class cec extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ aec Z;
    public final /* synthetic */ yv1 w0;
    public final /* synthetic */ i26 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cec(aec aecVar, zv1 zv1Var, dec decVar, Continuation continuation) {
        super(2, continuation);
        this.Z = aecVar;
        this.w0 = zv1Var;
        this.x0 = decVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cec cecVar = new cec(this.Z, (zv1) this.w0, (dec) this.x0, continuation);
        cecVar.Y = obj;
        return cecVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Continuation continuation;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            fr3 fr3Var = (fr3) ((ou3) this.Y).getCoroutineContext().get(cqc.c);
            ype ypeVar = new ype(fr3Var);
            hu3 hu3VarPlus = fr3Var.plus(ypeVar).plus(new ThreadLocalElement(Integer.valueOf(System.identityHashCode(ypeVar)), this.Z.j));
            yv1 yv1Var = this.w0;
            this.Y = yv1Var;
            this.X = 1;
            obj = xs7.U(hu3VarPlus, this.x0, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            continuation = yv1Var;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            continuation = (Continuation) this.Y;
            wx3.H(obj);
        }
        continuation.resumeWith(obj);
        return jue.a;
    }
}
