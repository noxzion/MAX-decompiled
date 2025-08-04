package defpackage;

import android.text.Layout;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class qs8 {
    public final i22 a;
    public final xm8 b;
    public final t97 c;
    public final CopyOnWriteArraySet d = new CopyOnWriteArraySet();

    public qs8(i22 i22Var, xm8 xm8Var, r7e r7eVar) {
        this.a = i22Var;
        this.b = xm8Var;
        this.c = r7eVar;
    }

    public final Layout a() {
        return (Layout) this.c.getValue();
    }

    public final void b(Layout layout) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ts8 ts8Var = (ts8) ((ps8) it.next());
            ts8Var.getClass();
            ts8Var.post(new zo5(ts8Var, 26, this));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs8)) {
            return false;
        }
        qs8 qs8Var = (qs8) obj;
        if (a() != qs8Var.a()) {
            return false;
        }
        i22 i22Var = this.a;
        Long lValueOf = i22Var != null ? Long.valueOf(i22Var.a) : null;
        i22 i22Var2 = qs8Var.a;
        return hhd.f(lValueOf, i22Var2 != null ? Long.valueOf(i22Var2.a) : null) && this.b.a.b == qs8Var.b.a.b;
    }

    public final int hashCode() {
        i22 i22Var = this.a;
        Long lValueOf = i22Var != null ? Long.valueOf(i22Var.a) : null;
        return a().hashCode() + sxe.m((lValueOf != null ? lValueOf.hashCode() : 0) * 31, 31, this.b.a.b);
    }
}
