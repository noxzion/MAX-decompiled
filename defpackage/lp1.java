package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class lp1 {
    public final i22 a;
    public final tf3 b;
    public final xm8 c;
    public final oa1 d;
    public List e;

    public lp1(xm8 xm8Var, tf3 tf3Var) {
        this.b = tf3Var;
        this.c = xm8Var;
        this.a = null;
        this.d = null;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(this.c.a.b));
        List list = this.e;
        if ((list == null ? 0 : list.size()) > 0) {
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((lp1) it.next()).c.a.b));
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lp1.class != obj.getClass()) {
            return false;
        }
        lp1 lp1Var = (lp1) obj;
        i22 i22Var = lp1Var.a;
        i22 i22Var2 = this.a;
        if (i22Var2 == null ? i22Var != null : !i22Var2.equals(i22Var)) {
            return false;
        }
        tf3 tf3Var = lp1Var.b;
        tf3 tf3Var2 = this.b;
        if (tf3Var2 == null ? tf3Var != null : !tf3Var2.equals(tf3Var)) {
            return false;
        }
        xm8 xm8Var = lp1Var.c;
        xm8 xm8Var2 = this.c;
        if (xm8Var2 == null ? xm8Var != null : !xm8Var2.equals(xm8Var)) {
            return false;
        }
        oa1 oa1Var = lp1Var.d;
        oa1 oa1Var2 = this.d;
        if (oa1Var2 == null ? oa1Var != null : !oa1Var2.equals(oa1Var)) {
            return false;
        }
        List list = this.e;
        return list != null ? list.equals(lp1Var.e) : lp1Var.e == null;
    }

    public final int hashCode() {
        i22 i22Var = this.a;
        int iHashCode = (i22Var != null ? i22Var.hashCode() : 0) * 31;
        tf3 tf3Var = this.b;
        int iHashCode2 = (iHashCode + (tf3Var != null ? tf3Var.hashCode() : 0)) * 31;
        xm8 xm8Var = this.c;
        int iHashCode3 = (iHashCode2 + (xm8Var != null ? xm8Var.hashCode() : 0)) * 31;
        oa1 oa1Var = this.d;
        int iHashCode4 = (iHashCode3 + (oa1Var != null ? oa1Var.hashCode() : 0)) * 31;
        List list = this.e;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public lp1(i22 i22Var, xm8 xm8Var) {
        this.a = i22Var;
        this.c = xm8Var;
        this.b = null;
        this.d = null;
    }

    public lp1(oa1 oa1Var) {
        this.d = oa1Var;
        this.a = null;
        this.c = null;
        this.b = null;
    }
}
