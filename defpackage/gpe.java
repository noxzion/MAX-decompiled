package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class gpe implements lt0 {
    public static final kce c = new kce(21);
    public final toe a;
    public final ws6 b;

    public gpe(toe toeVar) {
        this.a = toeVar;
        ete.l(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        int i2 = 0;
        while (i < toeVar.a) {
            Integer numValueOf = Integer.valueOf(i);
            int i3 = i2 + 1;
            if (objArrCopyOf.length < i3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, ms6.h(objArrCopyOf.length, i3));
            }
            objArrCopyOf[i2] = numValueOf;
            i++;
            i2 = i3;
        }
        this.b = ws6.h(i2, objArrCopyOf);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gpe.class != obj.getClass()) {
            return false;
        }
        gpe gpeVar = (gpe) obj;
        return this.a.equals(gpeVar.a) && this.b.equals(gpeVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public gpe(toe toeVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= toeVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = toeVar;
        this.b = ws6.j(list);
    }
}
