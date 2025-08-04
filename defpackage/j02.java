package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j02 extends p02 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Y = AtomicIntegerFieldUpdater.newUpdater(j02.class, "consumed$volatile");
    public final boolean X;
    private volatile /* synthetic */ int consumed$volatile;
    public final n1c o;

    public /* synthetic */ j02(n1c n1cVar, boolean z) {
        this(n1cVar, z, bw4.a, -3, 1);
    }

    @Override // defpackage.p02, defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) throws Throwable {
        jue jueVar = jue.a;
        pu3 pu3Var = pu3.a;
        if (this.b != -3) {
            Object objC = super.c(rj5Var, continuation);
            return objC == pu3Var ? objC : jueVar;
        }
        boolean z = this.X;
        if (z && Y.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
        }
        Object objW = a24.w(rj5Var, this.o, z, continuation);
        return objW == pu3Var ? objW : jueVar;
    }

    @Override // defpackage.p02
    public final String e() {
        return "channel=" + this.o;
    }

    @Override // defpackage.p02
    public final Object h(d5b d5bVar, Continuation continuation) throws Throwable {
        Object objW = a24.w(new ayc(d5bVar), this.o, this.X, continuation);
        return objW == pu3.a ? objW : jue.a;
    }

    @Override // defpackage.p02
    public final p02 j(hu3 hu3Var, int i, int i2) {
        return new j02(this.o, this.X, hu3Var, i, i2);
    }

    @Override // defpackage.p02
    public final pj5 k() {
        return new j02(this.o, this.X);
    }

    @Override // defpackage.p02
    public final n1c l(ou3 ou3Var) {
        if (!this.X || Y.getAndSet(this, 1) == 0) {
            return this.b == -3 ? this.o : super.l(ou3Var);
        }
        throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
    }

    public j02(n1c n1cVar, boolean z, hu3 hu3Var, int i, int i2) {
        super(hu3Var, i, i2);
        this.o = n1cVar;
        this.X = z;
        this.consumed$volatile = 0;
    }
}
