package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class lz4 extends v2 {
    public abstract void A(yz5 yz5Var, Object obj);

    public final void B(Iterable iterable) {
        yz5 yz5VarF = f();
        try {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                A(yz5VarF, it.next());
                yz5VarF.m();
            }
        } finally {
            u(yz5VarF);
        }
    }

    public final void C(Object obj) {
        yz5 yz5VarF = f();
        try {
            A(yz5VarF, obj);
            yz5VarF.m();
        } finally {
            u(yz5VarF);
        }
    }

    public final long D(Object obj) {
        yz5 yz5VarF = f();
        try {
            A(yz5VarF, obj);
            return yz5VarF.m();
        } finally {
            u(yz5VarF);
        }
    }
}
