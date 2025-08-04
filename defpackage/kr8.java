package defpackage;

import java.nio.charset.CodingErrorAction;

/* loaded from: classes2.dex */
public final class kr8 implements Cloneable {
    public int X;
    public int Y;
    public int Z;
    public boolean a;
    public boolean b;
    public CodingErrorAction c;
    public CodingErrorAction o;

    public final Object clone() {
        kr8 kr8Var = new kr8();
        kr8Var.a = true;
        kr8Var.b = true;
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        kr8Var.c = codingErrorAction;
        kr8Var.o = codingErrorAction;
        kr8Var.X = Integer.MAX_VALUE;
        kr8Var.Y = 8192;
        kr8Var.Z = 8192;
        kr8Var.a = this.a;
        kr8Var.b = this.b;
        kr8Var.c = this.c;
        kr8Var.o = this.o;
        kr8Var.X = this.X;
        kr8Var.Y = this.Y;
        return kr8Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kr8)) {
            return false;
        }
        kr8 kr8Var = (kr8) obj;
        return this.a == kr8Var.a && this.b == kr8Var.b && this.c == kr8Var.c && this.o == kr8Var.o && this.X == kr8Var.X && this.Z == kr8Var.Z && this.Y == kr8Var.Y;
    }

    public final int hashCode() {
        int i = (((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31;
        CodingErrorAction codingErrorAction = this.c;
        int iHashCode = (i + (codingErrorAction != null ? codingErrorAction.hashCode() : 0)) * 31;
        CodingErrorAction codingErrorAction2 = this.o;
        return ((((((iHashCode + (codingErrorAction2 != null ? codingErrorAction2.hashCode() : 0)) * 31) + this.X) * 31) + this.Y) * 31) + this.Z;
    }
}
