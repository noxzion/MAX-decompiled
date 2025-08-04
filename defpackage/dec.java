package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dec extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ aec Z;
    public final /* synthetic */ u16 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dec(aec aecVar, u16 u16Var, Continuation continuation) {
        super(2, continuation);
        this.Z = aecVar;
        this.w0 = u16Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dec decVar = new dec(this.Z, this.w0, continuation);
        decVar.Y = obj;
        return decVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Throwable th;
        ype ypeVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        aec aecVar = this.Z;
        try {
            if (i == 0) {
                wx3.H(obj);
                ype ypeVar2 = (ype) ((ou3) this.Y).getCoroutineContext().get(ype.c);
                ypeVar2.b.incrementAndGet();
                try {
                    aecVar.c();
                    try {
                        u16 u16Var = this.w0;
                        this.Y = ypeVar2;
                        this.X = 1;
                        Object objInvoke = u16Var.invoke(this);
                        if (objInvoke == pu3Var) {
                            return pu3Var;
                        }
                        obj = objInvoke;
                        ypeVar = ypeVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        aecVar.l();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    this = ypeVar2;
                    if (this.b.decrementAndGet() >= 0) {
                        throw th;
                    }
                    throw new IllegalStateException("Transaction was never started or was already released.");
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ypeVar = (ype) this.Y;
                try {
                    wx3.H(obj);
                } catch (Throwable th4) {
                    th = th4;
                    aecVar.l();
                    throw th;
                }
            }
            aecVar.r();
            aecVar.l();
            if (ypeVar.b.decrementAndGet() >= 0) {
                return obj;
            }
            throw new IllegalStateException("Transaction was never started or was already released.");
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
