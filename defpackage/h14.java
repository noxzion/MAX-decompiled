package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h14 extends l5e implements i26 {
    public int X;
    public int Y;
    public final /* synthetic */ m14 Z;
    public final /* synthetic */ u16 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(m14 m14Var, u16 u16Var, Continuation continuation) {
        super(2, continuation);
        this.Z = m14Var;
        this.w0 = u16Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h14) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h14(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Throwable th;
        int i;
        String str;
        StringBuilder sb;
        pu3 pu3Var = pu3.a;
        int i2 = this.Y;
        m14 m14Var = this.Z;
        try {
            if (i2 == 0) {
                wx3.H(obj);
                int iIncrementAndGet = m14Var.i.incrementAndGet();
                udd.q(m14.k, "start " + iIncrementAndGet);
                try {
                    u16 u16Var = this.w0;
                    this.X = iIncrementAndGet;
                    this.Y = 1;
                    if (u16Var.invoke(this) == pu3Var) {
                        return pu3Var;
                    }
                    i = iIncrementAndGet;
                    str = m14.k;
                    sb = new StringBuilder("finish ");
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    i = iIncrementAndGet;
                    k77[] k77VarArr = m14.j;
                    m14Var.getClass();
                    udd.s("DebounceNotificationDispatcher", "failure", th);
                    ((r4a) ((g15) m14Var.b.getValue())).c(th, false);
                    str = m14.k;
                    sb = new StringBuilder("finish ");
                    sb.append(i);
                    udd.q(str, sb.toString());
                    return jue.a;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.X;
                try {
                    wx3.H(obj);
                    str = m14.k;
                    sb = new StringBuilder("finish ");
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Throwable th3) {
                    th = th3;
                    k77[] k77VarArr2 = m14.j;
                    m14Var.getClass();
                    udd.s("DebounceNotificationDispatcher", "failure", th);
                    ((r4a) ((g15) m14Var.b.getValue())).c(th, false);
                    str = m14.k;
                    sb = new StringBuilder("finish ");
                    sb.append(i);
                    udd.q(str, sb.toString());
                    return jue.a;
                }
            }
            sb.append(i);
            udd.q(str, sb.toString());
            return jue.a;
        } catch (Throwable th4) {
            udd.q(m14.k, "finish " + ((int) this));
            throw th4;
        }
    }
}
