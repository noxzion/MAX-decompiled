package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class fpe {
    public static final String c;
    public static final String d;
    public final uoe a;
    public final ws6 b;

    static {
        int i = oze.a;
        c = Integer.toString(0, 36);
        d = Integer.toString(1, 36);
    }

    public fpe(uoe uoeVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= uoeVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = uoeVar;
        this.b = ws6.j(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fpe.class != obj.getClass()) {
            return false;
        }
        fpe fpeVar = (fpe) obj;
        return this.a.equals(fpeVar.a) && this.b.equals(fpeVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }
}
