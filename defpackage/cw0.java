package defpackage;

import java.util.ArrayList;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class cw0 {
    public final int a;
    public final String b;
    public final TreeSet c = new TreeSet();
    public final ArrayList d = new ArrayList();
    public y54 e;

    public cw0(int i, String str, y54 y54Var) {
        this.a = i;
        this.b = str;
        this.e = y54Var;
    }

    public final ogd a(long j, long j2) {
        ogd ogdVar = new ogd(this.b, j, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.c;
        ogd ogdVar2 = (ogd) treeSet.floor(ogdVar);
        if (ogdVar2 != null && ogdVar2.b + ogdVar2.c > j) {
            return ogdVar2;
        }
        ogd ogdVar3 = (ogd) treeSet.ceiling(ogdVar);
        if (ogdVar3 != null) {
            long j3 = ogdVar3.b - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return new ogd(this.b, j, j2, -9223372036854775807L, null);
    }

    public final boolean b(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return false;
            }
            aw0 aw0Var = (aw0) arrayList.get(i);
            long j3 = aw0Var.b;
            long j4 = aw0Var.a;
            if (j3 == -1) {
                if (j >= j4) {
                    return true;
                }
            } else if (j2 != -1 && j4 <= j && j + j2 <= j4 + j3) {
                return true;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cw0.class != obj.getClass()) {
            return false;
        }
        cw0 cw0Var = (cw0) obj;
        return this.a == cw0Var.a && this.b.equals(cw0Var.b) && this.c.equals(cw0Var.c) && this.e.equals(cw0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + me4.d(this.a * 31, 31, this.b);
    }
}
