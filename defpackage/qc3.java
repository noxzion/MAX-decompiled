package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* loaded from: classes.dex */
public final class qc3 extends us0 {
    public final int B0;

    public qc3(int i, int i2, u16 u16Var) {
        super(i, u16Var);
        this.B0 = i2;
        if (i2 != 1) {
            if (i < 1) {
                throw new IllegalArgumentException(rf0.f(i, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + m7c.a(us0.class).b() + " instead").toString());
        }
    }

    public final Object K(Object obj, boolean z) {
        n12 n12Var;
        u16 u16Var;
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        jue jueVar = jue.a;
        if (this.B0 == 3) {
            Object objN = super.n(obj);
            if ((!(objN instanceof l12)) || (objN instanceof k12)) {
                return objN;
            }
            if (!z || (u16Var = this.b) == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(u16Var, obj, null, 2, null)) == null) {
                return jueVar;
            }
            throw undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        }
        Object obj2 = ws0.d;
        n12 n12Var2 = (n12) us0.w0.get(this);
        while (true) {
            long andIncrement = us0.o.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zW = w(andIncrement, false);
            int i = ws0.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (n12Var2.id != j3) {
                n12 n12VarA = us0.a(this, j3, n12Var2);
                if (n12VarA != null) {
                    n12Var = n12VarA;
                } else if (zW) {
                    return new k12(t());
                }
            } else {
                n12Var = n12Var2;
            }
            int iD = us0.d(this, n12Var, i2, obj, j, obj2, zW);
            if (iD == 0) {
                n12Var.cleanPrev();
                return jueVar;
            }
            if (iD == 1) {
                return jueVar;
            }
            if (iD == 2) {
                if (zW) {
                    n12Var.onSlotCleaned();
                    return new k12(t());
                }
                fef fefVar = obj2 instanceof fef ? (fef) obj2 : null;
                if (fefVar != null) {
                    fefVar.a(n12Var, i2 + i);
                }
                m((n12Var.id * j2) + i2);
                return jueVar;
            }
            if (iD == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iD == 4) {
                if (j < us0.X.get(this)) {
                    n12Var.cleanPrev();
                }
                return new k12(t());
            }
            if (iD == 5) {
                n12Var.cleanPrev();
            }
            n12Var2 = n12Var;
        }
    }

    @Override // defpackage.us0, defpackage.kxc
    public final Object n(Object obj) {
        return K(obj, false);
    }

    @Override // defpackage.us0, defpackage.kxc
    public final Object o(Object obj, Continuation continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        Object objK = K(obj, true);
        if (!(objK instanceof k12)) {
            return jue.a;
        }
        m12.a(objK);
        u16 u16Var = this.b;
        if (u16Var == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(u16Var, obj, null, 2, null)) == null) {
            throw t();
        }
        jjd.d(undeliveredElementExceptionCallUndeliveredElementCatchingException$default, t());
        throw undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
    }

    @Override // defpackage.us0
    public final boolean y() {
        return this.B0 == 2;
    }
}
