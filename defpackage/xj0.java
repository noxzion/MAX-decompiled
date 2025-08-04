package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class xj0 {
    public final nu7[] a;

    public xj0(nu7[] nu7VarArr) {
        this.a = nu7VarArr;
    }

    public final Object a(nj0 nj0Var) {
        for (nu7 nu7Var : this.a) {
            if (nu7Var.b == nj0Var) {
                Object obj = nu7Var.a;
                if (obj instanceof jl) {
                    return null;
                }
                return obj;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
