package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class ha2 {
    public final i22 a;

    public ha2(i22 i22Var) {
        this.a = i22Var;
    }

    public final boolean equals(Object obj) {
        tf3 tf3Var;
        tf3 tf3Var2;
        tf3 tf3Var3;
        tf3 tf3Var4;
        vo8 vo8Var;
        vo8 vo8Var2;
        xm8 xm8Var;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha2)) {
            return false;
        }
        i22 i22Var = this.a;
        xm8 xm8Var2 = i22Var.c;
        boolean zD = (xm8Var2 == null || (xm8Var = ((ha2) obj).a.c) == null) ? true : ete.d(xm8Var2, xm8Var);
        o62 o62Var = i22Var.b;
        long j = o62Var.l;
        ha2 ha2Var = (ha2) obj;
        o62 o62Var2 = ha2Var.a.b;
        if (j == o62Var2.l && o62Var.a == o62Var2.a && o62Var.k == o62Var2.k) {
            xm8 xm8Var3 = i22Var.c;
            String strP = null;
            Long lValueOf = (xm8Var3 == null || (vo8Var2 = xm8Var3.a) == null) ? null : Long.valueOf(vo8Var2.h());
            i22 i22Var2 = ha2Var.a;
            xm8 xm8Var4 = i22Var2.c;
            if (hhd.f(lValueOf, (xm8Var4 == null || (vo8Var = xm8Var4.a) == null) ? null : Long.valueOf(vo8Var.h())) && zD) {
                String strD = (xm8Var3 == null || (tf3Var4 = xm8Var3.b) == null) ? null : tf3Var4.d();
                xm8 xm8Var5 = i22Var2.c;
                if (hhd.f(strD, (xm8Var5 == null || (tf3Var3 = xm8Var5.b) == null) ? null : tf3Var3.d())) {
                    fj0 fj0Var = fj0.a;
                    String strP2 = (xm8Var3 == null || (tf3Var2 = xm8Var3.b) == null) ? null : tf3Var2.p(fj0Var);
                    xm8 xm8Var6 = i22Var2.c;
                    if (xm8Var6 != null && (tf3Var = xm8Var6.b) != null) {
                        strP = tf3Var.p(fj0Var);
                    }
                    if (hhd.f(strP2, strP)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        tf3 tf3Var;
        tf3 tf3Var2;
        vo8 vo8Var;
        vo8 vo8Var2;
        int iHashCode2 = ha2.class.hashCode();
        i22 i22Var = this.a;
        int iHashCode3 = (Long.hashCode(i22Var.b.k) * 31) + (Long.hashCode(i22Var.b.a) * 31) + (Long.hashCode(i22Var.b.l) * 31) + iHashCode2;
        xm8 xm8Var = i22Var.c;
        String strP = null;
        Long lValueOf = (xm8Var == null || (vo8Var2 = xm8Var.a) == null) ? null : Long.valueOf(vo8Var2.h());
        int iHashCode4 = ((lValueOf != null ? lValueOf.hashCode() : 0) * 31) + iHashCode3;
        xm8 xm8Var2 = i22Var.c;
        jj7 jj7Var = (xm8Var2 == null || (vo8Var = xm8Var2.a) == null) ? null : vo8Var.D0;
        if (jj7Var == null || jj7Var.v() == 0) {
            iHashCode = 0;
        } else {
            iHashCode = 0;
            for (int i = 0; i < jj7Var.v(); i++) {
                o10 o10VarU = jj7Var.u(i);
                if (o10VarU != null) {
                    iHashCode = (iHashCode * 31) + Boolean.hashCode(o10VarU.y) + th2.f((Objects.hashCode(o10VarU.w) + sxe.m(sxe.m(sxe.m(th2.f((Objects.hashCode(o10VarU.r) + ((Objects.hashCode(o10VarU.q) + th2.e(sxe.m((Objects.hashCode(o10VarU.n) + ((Objects.hashCode(o10VarU.m) + ((Objects.hashCode(o10VarU.l) + ((Objects.hashCode(o10VarU.k) + ((Objects.hashCode(o10VarU.j) + ((Objects.hashCode(o10VarU.i) + ((Objects.hashCode(o10VarU.h) + ((Objects.hashCode(o10VarU.g) + ((Objects.hashCode(o10VarU.f) + ((Objects.hashCode(o10VarU.e) + ((Objects.hashCode(o10VarU.d) + ((Objects.hashCode(o10VarU.c) + ((Objects.hashCode(o10VarU.b) + (Objects.hashCode(o10VarU.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, o10VarU.o), o10VarU.p, 31)) * 31)) * 31, 31, o10VarU.s), 31, o10VarU.t), 31, o10VarU.u), 31, o10VarU.v)) * 31, 31, o10VarU.x);
                }
            }
        }
        int i2 = (iHashCode * 31) + iHashCode4;
        xm8 xm8Var3 = i22Var.c;
        String strD = (xm8Var3 == null || (tf3Var2 = xm8Var3.b) == null) ? null : tf3Var2.d();
        int iHashCode5 = ((strD != null ? strD.hashCode() : 0) * 31) + i2;
        xm8 xm8Var4 = i22Var.c;
        if (xm8Var4 != null && (tf3Var = xm8Var4.b) != null) {
            strP = tf3Var.p(fj0.a);
        }
        return ((strP != null ? strP.hashCode() : 0) * 31) + iHashCode5;
    }

    public final String toString() {
        vo8 vo8Var;
        i22 i22Var = this.a;
        o62 o62Var = i22Var.b;
        long j = o62Var.l;
        long j2 = o62Var.a;
        long j3 = o62Var.k;
        xm8 xm8Var = i22Var.c;
        long jH = (xm8Var == null || (vo8Var = xm8Var.a) == null) ? 0L : vo8Var.h();
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append(":");
        sb.append(j2);
        hr1.s(sb, ":", j3, ":");
        sb.append(jH);
        return sb.toString();
    }
}
