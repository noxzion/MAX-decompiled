package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class cpa implements Serializable {
    public boolean X;
    public boolean Y;
    public boolean Z;
    public int a;
    public long b;
    public boolean c;
    public String o;
    public int w0;
    public String x0;
    public int y0;
    public String z0;

    public final boolean equals(Object obj) {
        cpa cpaVar;
        return (obj instanceof cpa) && (cpaVar = (cpa) obj) != null && (this == cpaVar || (this.a == cpaVar.a && this.b == cpaVar.b && this.o.equals(cpaVar.o) && this.Y == cpaVar.Y && this.w0 == cpaVar.w0 && this.x0.equals(cpaVar.x0) && this.y0 == cpaVar.y0 && this.z0.equals(cpaVar.z0)));
    }

    public final int hashCode() {
        return ((this.z0.hashCode() + us8.h(this.y0, me4.d((((me4.d((Long.valueOf(this.b).hashCode() + ((2173 + this.a) * 53)) * 53, 53, this.o) + (this.Y ? 1231 : 1237)) * 53) + this.w0) * 53, 53, this.x0), 53)) * 53) + 1237;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Country Code: ");
        sb.append(this.a);
        sb.append(" National Number: ");
        sb.append(this.b);
        if (this.X && this.Y) {
            sb.append(" Leading Zero(s): true");
        }
        if (this.Z) {
            sb.append(" Number of leading zeros: ");
            sb.append(this.w0);
        }
        if (this.c) {
            sb.append(" Extension: ");
            sb.append(this.o);
        }
        return sb.toString();
    }
}
