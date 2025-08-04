package defpackage;

/* loaded from: classes2.dex */
public final class po7 extends qo7 {
    public final mge d;
    public final mge e;

    public po7(mge mgeVar, mge mgeVar2) {
        super(mgeVar, null);
        this.d = mgeVar;
        this.e = mgeVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof po7)) {
            return false;
        }
        po7 po7Var = (po7) obj;
        return hhd.f(this.d, po7Var.d) && hhd.f(this.e, po7Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "SmsCountExceeded(title=" + this.d + ", description=" + this.e + ")";
    }
}
