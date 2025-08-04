package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ye6 implements Iterable, z67 {
    public final String[] a;

    public ye6(String[] strArr) {
        this.a = strArr;
    }

    public final String a(String str) {
        String[] strArr = this.a;
        dz6 dz6VarQ = gwf.Q(new dz6(strArr.length - 2, 0, -1), 2);
        int i = dz6VarQ.a;
        int i2 = dz6VarQ.b;
        int i3 = dz6VarQ.c;
        if (i3 < 0 ? i >= i2 : i <= i2) {
            while (!p0e.M(str, strArr[i], true)) {
                if (i != i2) {
                    i += i3;
                }
            }
            return strArr[i + 1];
        }
        return null;
    }

    public final String b(int i) {
        return this.a[i * 2];
    }

    public final xe6 c() {
        xe6 xe6Var = new xe6(0);
        u23.M(xe6Var.a, this.a);
        return xe6Var;
    }

    public final String d(int i) {
        return this.a[(i * 2) + 1];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ye6) {
            if (Arrays.equals(this.a, ((ye6) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        wia[] wiaVarArr = new wia[size];
        for (int i = 0; i < size; i++) {
            wiaVarArr[i] = new wia(b(i), d(i));
        }
        return new u1(2, wiaVarArr);
    }

    public final int size() {
        return this.a.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strB = b(i);
            String strD = d(i);
            sb.append(strB);
            sb.append(": ");
            if (nze.p(strB)) {
                strD = "██";
            }
            sb.append(strD);
            sb.append("\n");
        }
        return sb.toString();
    }
}
