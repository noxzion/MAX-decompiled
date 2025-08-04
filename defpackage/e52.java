package defpackage;

import java.util.Iterator;
import ru.ok.tamtam.exception.UserNotFoundException;

/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements r3e {
    public final /* synthetic */ int a;
    public final /* synthetic */ t52 b;

    public /* synthetic */ e52(t52 t52Var, int i) {
        this.a = i;
        this.b = t52Var;
    }

    @Override // defpackage.r3e
    public final Object get() {
        Long l;
        switch (this.a) {
            case 0:
                t52 t52Var = this.b;
                i22 i22Var = t52Var.a;
                if (i22Var != null) {
                    return i22Var;
                }
                j2b j2bVar = (j2b) t52Var.n;
                if (j2bVar.a.s() == -1) {
                    throw new UserNotFoundException("no user id");
                }
                p62 p62VarM = t52Var.M(j2bVar.a.s());
                t52Var.d.put(Long.valueOf(p62VarM.b), p62VarM);
                i22 i22VarG = t52Var.g(p62VarM, null);
                t52Var.a = i22VarG;
                return i22VarG;
            case 1:
                return this.b.a;
            default:
                try {
                    Iterator it = this.b.D(t52.I).iterator();
                    if (it.hasNext()) {
                        Long lValueOf = Long.valueOf(((i22) it.next()).b.k);
                        while (it.hasNext()) {
                            Long lValueOf2 = Long.valueOf(((i22) it.next()).b.k);
                            if (lValueOf.compareTo(lValueOf2) > 0) {
                                lValueOf = lValueOf2;
                            }
                        }
                        l = lValueOf;
                    } else {
                        l = null;
                    }
                    return Long.valueOf(l != null ? l.longValue() : 0L);
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
        }
    }
}
