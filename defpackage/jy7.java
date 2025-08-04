package defpackage;

/* loaded from: classes2.dex */
public final class jy7 {
    public final int a;
    public final ema b;
    public final boolean c;

    public jy7(int i, ema emaVar, boolean z) {
        this.a = i;
        this.b = emaVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jy7)) {
            return false;
        }
        jy7 jy7Var = (jy7) obj;
        return this.a == jy7Var.a && hhd.f(this.b, jy7Var.b) && this.c == jy7Var.c;
    }

    public final int hashCode() {
        int iT = hr1.t(this.a) * 31;
        ema emaVar = this.b;
        return Boolean.hashCode(this.c) + ((iT + (emaVar == null ? 0 : emaVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkConditionChange(condition=");
        sb.append(wn6.s(this.a));
        sb.append(", suggestedVideoSettings=");
        sb.append(this.b);
        sb.append(", preferHardwarePVXEncoder=");
        return hr1.j(sb, this.c, ")");
    }
}
