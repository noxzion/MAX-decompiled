package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class kz4 extends v2 {
    public abstract void A(yz5 yz5Var, Object obj);

    public final int B(Object obj) {
        yz5 yz5VarF = f();
        try {
            A(yz5VarF, obj);
            return yz5VarF.n();
        } finally {
            u(yz5VarF);
        }
    }

    public final void C(Iterable iterable) {
        yz5 yz5VarF = f();
        try {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                A(yz5VarF, it.next());
                yz5VarF.n();
            }
        } finally {
            u(yz5VarF);
        }
    }
}
