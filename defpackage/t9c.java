package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class t9c implements Serializable {
    public final xga X;
    public final int a;
    public final int b;
    public final String c;
    public final fpa o;

    public t9c(int i, int i2, String str, fpa fpaVar, xga xgaVar) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.o = fpaVar;
        this.X = xgaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t9c)) {
            return false;
        }
        t9c t9cVar = (t9c) obj;
        return this.a == t9cVar.a && this.b == t9cVar.b && hhd.f(this.c, t9cVar.c) && hhd.f(this.o, t9cVar.o) && hhd.f(this.X, t9cVar.X);
    }

    public final int hashCode() {
        int iD = me4.d(us8.h(this.b, hr1.t(this.a) * 31, 31), 31, this.c);
        fpa fpaVar = this.o;
        int iHashCode = (iD + (fpaVar == null ? 0 : fpaVar.hashCode())) * 31;
        xga xgaVar = this.X;
        return iHashCode + (xgaVar != null ? xgaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReplyButton(type=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "UNKNOWN" : "LOCATION" : "CONTACT" : "IMAGE" : "MESSAGE");
        sb.append(", intent=");
        int i2 = this.b;
        sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "null" : "UNKNOWN" : "NEGATIVE" : "POSITIVE" : "DEFAULT");
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", image=");
        sb.append(this.o);
        sb.append(", outgoingMessage=");
        sb.append(this.X);
        sb.append(")");
        return sb.toString();
    }
}
