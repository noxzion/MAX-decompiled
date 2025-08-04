package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class hj4 extends q1 {
    public final HashSet X = new HashSet();
    public final Iterator c;
    public final u16 o;

    public hj4(Iterator it, t13 t13Var) {
        this.c = it;
        this.o = t13Var;
    }

    @Override // defpackage.q1
    public final void a() {
        Object next;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.a = 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.X.add(this.o.invoke(next)));
        this.b = next;
        this.a = 1;
    }
}
