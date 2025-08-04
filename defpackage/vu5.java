package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class vu5 implements lt0 {
    public static final vu5 V0 = new vu5(new tu5());
    public static final yc5 W0 = new yc5(17);
    public final String A0;
    public final int B0;
    public final List C0;
    public final wn4 D0;
    public final long E0;
    public final int F0;
    public final int G0;
    public final float H0;
    public final int I0;
    public final float J0;
    public final byte[] K0;
    public final int L0;
    public final y23 M0;
    public final int N0;
    public final int O0;
    public final int P0;
    public final int Q0;
    public final int R0;
    public final int S0;
    public final int T0;
    public int U0;
    public final int X;
    public final int Y;
    public final int Z;
    public final String a;
    public final String b;
    public final String c;
    public final int o;
    public final int w0;
    public final String x0;
    public final y29 y0;
    public final String z0;

    public vu5(tu5 tu5Var) {
        this.a = tu5Var.a;
        this.b = tu5Var.b;
        this.c = mze.E(tu5Var.c);
        this.o = tu5Var.d;
        this.X = tu5Var.e;
        int i = tu5Var.f;
        this.Y = i;
        int i2 = tu5Var.g;
        this.Z = i2;
        this.w0 = i2 != -1 ? i2 : i;
        this.x0 = tu5Var.h;
        this.y0 = tu5Var.i;
        this.z0 = tu5Var.j;
        this.A0 = tu5Var.k;
        this.B0 = tu5Var.l;
        List list = tu5Var.m;
        this.C0 = list == null ? Collections.emptyList() : list;
        wn4 wn4Var = tu5Var.n;
        this.D0 = wn4Var;
        this.E0 = tu5Var.o;
        this.F0 = tu5Var.p;
        this.G0 = tu5Var.q;
        this.H0 = tu5Var.r;
        int i3 = tu5Var.s;
        this.I0 = i3 == -1 ? 0 : i3;
        float f = tu5Var.t;
        this.J0 = f == -1.0f ? 1.0f : f;
        this.K0 = tu5Var.u;
        this.L0 = tu5Var.v;
        this.M0 = tu5Var.w;
        this.N0 = tu5Var.x;
        this.O0 = tu5Var.y;
        this.P0 = tu5Var.z;
        int i4 = tu5Var.A;
        this.Q0 = i4 == -1 ? 0 : i4;
        int i5 = tu5Var.B;
        this.R0 = i5 != -1 ? i5 : 0;
        this.S0 = tu5Var.C;
        int i6 = tu5Var.D;
        if (i6 != 0 || wn4Var == null) {
            this.T0 = i6;
        } else {
            this.T0 = 1;
        }
    }

    public final tu5 a() {
        tu5 tu5Var = new tu5();
        tu5Var.a = this.a;
        tu5Var.b = this.b;
        tu5Var.c = this.c;
        tu5Var.d = this.o;
        tu5Var.e = this.X;
        tu5Var.f = this.Y;
        tu5Var.g = this.Z;
        tu5Var.h = this.x0;
        tu5Var.i = this.y0;
        tu5Var.j = this.z0;
        tu5Var.k = this.A0;
        tu5Var.l = this.B0;
        tu5Var.m = this.C0;
        tu5Var.n = this.D0;
        tu5Var.o = this.E0;
        tu5Var.p = this.F0;
        tu5Var.q = this.G0;
        tu5Var.r = this.H0;
        tu5Var.s = this.I0;
        tu5Var.t = this.J0;
        tu5Var.u = this.K0;
        tu5Var.v = this.L0;
        tu5Var.w = this.M0;
        tu5Var.x = this.N0;
        tu5Var.y = this.O0;
        tu5Var.z = this.P0;
        tu5Var.A = this.Q0;
        tu5Var.B = this.R0;
        tu5Var.C = this.S0;
        tu5Var.D = this.T0;
        return tu5Var;
    }

    public final int b() {
        int i;
        int i2 = this.F0;
        if (i2 == -1 || (i = this.G0) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(vu5 vu5Var) {
        List list = this.C0;
        if (list.size() != vu5Var.C0.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) vu5Var.C0.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final vu5 d(vu5 vu5Var) {
        String str;
        String str2;
        int i;
        int i2;
        int i3;
        if (this == vu5Var) {
            return this;
        }
        int iG = b49.g(this.A0);
        String str3 = vu5Var.a;
        String str4 = vu5Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if ((iG != 3 && iG != 1) || (str = vu5Var.c) == null) {
            str = this.c;
        }
        int i4 = this.Y;
        if (i4 == -1) {
            i4 = vu5Var.Y;
        }
        int i5 = this.Z;
        if (i5 == -1) {
            i5 = vu5Var.Z;
        }
        String str5 = this.x0;
        if (str5 == null) {
            String strQ = mze.q(iG, vu5Var.x0);
            if (mze.L(strQ).length == 1) {
                str5 = strQ;
            }
        }
        y29 y29Var = vu5Var.y0;
        y29 y29Var2 = this.y0;
        if (y29Var2 != null) {
            if (y29Var != null) {
                w29[] w29VarArr = y29Var.a;
                if (w29VarArr.length != 0) {
                    int i6 = mze.a;
                    w29[] w29VarArr2 = y29Var2.a;
                    Object[] objArrCopyOf = Arrays.copyOf(w29VarArr2, w29VarArr2.length + w29VarArr.length);
                    System.arraycopy(w29VarArr, 0, objArrCopyOf, w29VarArr2.length, w29VarArr.length);
                    y29Var2 = new y29((w29[]) objArrCopyOf);
                }
            }
            y29Var = y29Var2;
        }
        float f = this.H0;
        if (f == -1.0f && iG == 2) {
            f = vu5Var.H0;
        }
        int i7 = this.o | vu5Var.o;
        int i8 = this.X | vu5Var.X;
        ArrayList arrayList = new ArrayList();
        wn4 wn4Var = vu5Var.D0;
        if (wn4Var != null) {
            un4[] un4VarArr = wn4Var.a;
            int length = un4VarArr.length;
            int i9 = 0;
            while (i9 < length) {
                int i10 = length;
                un4 un4Var = un4VarArr[i9];
                un4[] un4VarArr2 = un4VarArr;
                if (un4Var.X != null) {
                    arrayList.add(un4Var);
                }
                i9++;
                length = i10;
                un4VarArr = un4VarArr2;
            }
            str2 = wn4Var.c;
        } else {
            str2 = null;
        }
        wn4 wn4Var2 = this.D0;
        if (wn4Var2 != null) {
            if (str2 == null) {
                str2 = wn4Var2.c;
            }
            int size = arrayList.size();
            un4[] un4VarArr3 = wn4Var2.a;
            int length2 = un4VarArr3.length;
            int i11 = 0;
            while (true) {
                String str6 = str2;
                if (i11 >= length2) {
                    break;
                }
                un4 un4Var2 = un4VarArr3[i11];
                un4[] un4VarArr4 = un4VarArr3;
                if (un4Var2.X != null) {
                    int i12 = 0;
                    while (i12 < size) {
                        i = size;
                        i2 = length2;
                        if (!((un4) arrayList.get(i12)).b.equals(un4Var2.b)) {
                            i12++;
                            length2 = i2;
                            size = i;
                        }
                    }
                    i = size;
                    i2 = length2;
                    i3 = 1;
                    arrayList.add(un4Var2);
                    i11 += i3;
                    str2 = str6;
                    un4VarArr3 = un4VarArr4;
                    length2 = i2;
                    size = i;
                } else {
                    i = size;
                    i2 = length2;
                }
                i3 = 1;
                i11 += i3;
                str2 = str6;
                un4VarArr3 = un4VarArr4;
                length2 = i2;
                size = i;
            }
        }
        wn4 wn4Var3 = arrayList.isEmpty() ? null : new wn4(str2, arrayList);
        tu5 tu5VarA = a();
        tu5VarA.a = str3;
        tu5VarA.b = str4;
        tu5VarA.c = str;
        tu5VarA.d = i7;
        tu5VarA.e = i8;
        tu5VarA.f = i4;
        tu5VarA.g = i5;
        tu5VarA.h = str5;
        tu5VarA.i = y29Var;
        tu5VarA.n = wn4Var3;
        tu5VarA.r = f;
        return new vu5(tu5VarA);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || vu5.class != obj.getClass()) {
            return false;
        }
        vu5 vu5Var = (vu5) obj;
        int i2 = this.U0;
        if (i2 == 0 || (i = vu5Var.U0) == 0 || i2 == i) {
            return this.o == vu5Var.o && this.X == vu5Var.X && this.Y == vu5Var.Y && this.Z == vu5Var.Z && this.B0 == vu5Var.B0 && this.E0 == vu5Var.E0 && this.F0 == vu5Var.F0 && this.G0 == vu5Var.G0 && this.I0 == vu5Var.I0 && this.L0 == vu5Var.L0 && this.N0 == vu5Var.N0 && this.O0 == vu5Var.O0 && this.P0 == vu5Var.P0 && this.Q0 == vu5Var.Q0 && this.R0 == vu5Var.R0 && this.S0 == vu5Var.S0 && this.T0 == vu5Var.T0 && Float.compare(this.H0, vu5Var.H0) == 0 && Float.compare(this.J0, vu5Var.J0) == 0 && mze.a(this.a, vu5Var.a) && mze.a(this.b, vu5Var.b) && mze.a(this.x0, vu5Var.x0) && mze.a(this.z0, vu5Var.z0) && mze.a(this.A0, vu5Var.A0) && mze.a(this.c, vu5Var.c) && Arrays.equals(this.K0, vu5Var.K0) && mze.a(this.y0, vu5Var.y0) && mze.a(this.M0, vu5Var.M0) && mze.a(this.D0, vu5Var.D0) && c(vu5Var);
        }
        return false;
    }

    public final int hashCode() {
        if (this.U0 == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.o) * 31) + this.X) * 31) + this.Y) * 31) + this.Z) * 31;
            String str4 = this.x0;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            y29 y29Var = this.y0;
            int iHashCode5 = (iHashCode4 + (y29Var == null ? 0 : Arrays.hashCode(y29Var.a))) * 31;
            String str5 = this.z0;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.A0;
            this.U0 = ((((((((((((((((Float.floatToIntBits(this.J0) + ((((Float.floatToIntBits(this.H0) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.B0) * 31) + ((int) this.E0)) * 31) + this.F0) * 31) + this.G0) * 31)) * 31) + this.I0) * 31)) * 31) + this.L0) * 31) + this.N0) * 31) + this.O0) * 31) + this.P0) * 31) + this.Q0) * 31) + this.R0) * 31) + this.S0) * 31) + this.T0;
        }
        return this.U0;
    }

    public final String toString() {
        String str = this.a;
        int iE = me4.e(104, str);
        String str2 = this.b;
        int iE2 = me4.e(iE, str2);
        String str3 = this.z0;
        int iE3 = me4.e(iE2, str3);
        String str4 = this.A0;
        int iE4 = me4.e(iE3, str4);
        String str5 = this.x0;
        int iE5 = me4.e(iE4, str5);
        String str6 = this.c;
        StringBuilder sb = new StringBuilder(me4.e(iE5, str6));
        sb.append("Format(");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(this.w0);
        sb.append(", ");
        sb.append(str6);
        sb.append(", [");
        sb.append(this.F0);
        sb.append(", ");
        sb.append(this.G0);
        sb.append(", ");
        sb.append(this.H0);
        sb.append("], [");
        sb.append(this.N0);
        sb.append(", ");
        return wn6.j(sb, this.O0, "])");
    }
}
