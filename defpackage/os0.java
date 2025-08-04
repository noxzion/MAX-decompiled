package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class os0 implements fef {
    public Object a = ws0.p;
    public zv1 b;
    public final /* synthetic */ us0 c;

    public os0(us0 us0Var) {
        this.c = us0Var;
    }

    @Override // defpackage.fef
    public final void a(Segment segment, int i) {
        zv1 zv1Var = this.b;
        if (zv1Var != null) {
            zv1Var.a(segment, i);
        }
    }

    public final Object b(Continuation continuation) throws Throwable {
        n12 n12Var;
        Boolean bool;
        n12 n12Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == ws0.p || obj == ws0.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = us0.x0;
            us0 us0Var = this.c;
            n12 n12Var3 = (n12) atomicReferenceFieldUpdater.get(us0Var);
            while (true) {
                if (us0Var.x()) {
                    this.a = ws0.l;
                    Throwable thS = us0Var.s();
                    if (thS != null) {
                        throw StackTraceRecoveryKt.recoverStackTrace(thS);
                    }
                    z = false;
                } else {
                    long andIncrement = us0.X.getAndIncrement(us0Var);
                    long j = ws0.b;
                    long j2 = andIncrement / j;
                    int i = (int) (andIncrement % j);
                    if (n12Var3.id != j2) {
                        n12 n12VarR = us0Var.r(j2, n12Var3);
                        if (n12VarR == null) {
                            continue;
                        } else {
                            n12Var = n12VarR;
                        }
                    } else {
                        n12Var = n12Var3;
                    }
                    Object objH = us0Var.H(n12Var, i, andIncrement, null);
                    Symbol symbol = ws0.m;
                    if (objH == symbol) {
                        throw new IllegalStateException("unreachable".toString());
                    }
                    Symbol symbol2 = ws0.o;
                    if (objH == symbol2) {
                        if (andIncrement < us0Var.u()) {
                            n12Var.cleanPrev();
                        }
                        n12Var3 = n12Var;
                    } else {
                        if (objH == ws0.n) {
                            us0 us0Var2 = this.c;
                            zv1 zv1VarN = bm3.n(urd.y(continuation));
                            try {
                                this.b = zv1VarN;
                                Object objH2 = us0Var2.H(n12Var, i, andIncrement, this);
                                if (objH2 == symbol) {
                                    a(n12Var, i);
                                } else {
                                    ms0 ms0Var = null;
                                    u16 u16Var = us0Var2.b;
                                    if (objH2 == symbol2) {
                                        if (andIncrement < us0Var2.u()) {
                                            n12Var.cleanPrev();
                                        }
                                        n12 n12Var4 = (n12) us0.x0.get(us0Var2);
                                        while (true) {
                                            if (us0Var2.x()) {
                                                zv1 zv1Var = this.b;
                                                this.b = null;
                                                this.a = ws0.l;
                                                Throwable thS2 = us0Var.s();
                                                if (thS2 == null) {
                                                    zv1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    zv1Var.resumeWith(new kcc(thS2));
                                                }
                                            } else {
                                                long andIncrement2 = us0.X.getAndIncrement(us0Var2);
                                                long j3 = ws0.b;
                                                long j4 = andIncrement2 / j3;
                                                int i2 = (int) (andIncrement2 % j3);
                                                if (n12Var4.id != j4) {
                                                    n12 n12VarR2 = us0Var2.r(j4, n12Var4);
                                                    if (n12VarR2 != null) {
                                                        n12Var2 = n12VarR2;
                                                    }
                                                } else {
                                                    n12Var2 = n12Var4;
                                                }
                                                Object objH3 = us0Var2.H(n12Var2, i2, andIncrement2, this);
                                                if (objH3 == ws0.m) {
                                                    a(n12Var2, i2);
                                                    break;
                                                }
                                                if (objH3 == ws0.o) {
                                                    if (andIncrement2 < us0Var2.u()) {
                                                        n12Var2.cleanPrev();
                                                    }
                                                    n12Var4 = n12Var2;
                                                } else {
                                                    if (objH3 == ws0.n) {
                                                        throw new IllegalStateException("unexpected".toString());
                                                    }
                                                    n12Var2.cleanPrev();
                                                    this.a = objH3;
                                                    this.b = null;
                                                    bool = Boolean.TRUE;
                                                    if (u16Var != null) {
                                                        ms0Var = new ms0(u16Var, 0, objH3);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        n12Var.cleanPrev();
                                        this.a = objH2;
                                        this.b = null;
                                        bool = Boolean.TRUE;
                                        if (u16Var != null) {
                                            ms0Var = new ms0(u16Var, 0, objH2);
                                        }
                                    }
                                    zv1VarN.e(bool, ms0Var);
                                }
                                return zv1VarN.m();
                            } catch (Throwable th) {
                                zv1VarN.u();
                                throw th;
                            }
                        }
                        n12Var.cleanPrev();
                        this.a = objH;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public final Object c() throws Throwable {
        Object obj = this.a;
        Symbol symbol = ws0.p;
        if (obj == symbol) {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
        this.a = symbol;
        if (obj != ws0.l) {
            return obj;
        }
        Throwable thS = this.c.s();
        if (thS == null) {
            thS = new ClosedReceiveChannelException("Channel was closed");
        }
        throw StackTraceRecoveryKt.recoverStackTrace(thS);
    }
}
