package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pi9 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ qi9 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi9(qi9 qi9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = qi9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pi9) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pi9 pi9Var = new pi9(this.Z, continuation);
        pi9Var.Y = obj;
        return pi9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [rj5] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, rj5] */
    /* JADX WARN: Type inference failed for: r1v7, types: [rj5] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        ?? r1;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
        } catch (Throwable th) {
            kccVar = new kcc(th);
            r1 = i;
        }
        if (i == 0) {
            wx3.H(obj);
            ?? r12 = (rj5) this.Y;
            qi9 qi9Var = this.Z;
            y2b y2bVar = qi9Var.a;
            if (y2bVar != null) {
                this.X = 3;
                if (r12.a(y2bVar, this) == pu3Var) {
                    return pu3Var;
                }
                return jue.a;
            }
            yy9 yy9Var = (yy9) qi9Var.b.getValue();
            this.Y = r12;
            this.X = 1;
            obj = ((sce) yy9Var.a.getValue()).e(w2b.o, this);
            i = r12;
            if (obj == pu3Var) {
                return pu3Var;
            }
            kccVar = a06.w(((x2b) obj).c);
            r1 = i;
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            ?? r13 = (rj5) this.Y;
            wx3.H(obj);
            i = r13;
            kccVar = a06.w(((x2b) obj).c);
            r1 = i;
        }
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        this.Y = null;
        this.X = 2;
        if (r1.a((y2b) kccVar, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
