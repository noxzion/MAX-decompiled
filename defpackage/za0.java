package defpackage;

/* loaded from: classes.dex */
public final class za0 {
    public final int a = 0;
    public final q4e b;

    public za0(q4e q4eVar) {
        if (q4eVar == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.b = q4eVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof za0)) {
            return false;
        }
        za0 za0Var = (za0) obj;
        return this.a == za0Var.a && this.b.equals(za0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Event{eventCode=" + this.a + ", surfaceOutput=" + this.b + "}";
    }
}
