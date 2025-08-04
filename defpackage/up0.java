package defpackage;

/* loaded from: classes2.dex */
public final class up0 {
    public final int a;
    public final int b;
    public final boolean c;

    public up0(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof up0)) {
            return false;
        }
        up0 up0Var = (up0) obj;
        return this.a == up0Var.a && this.b == up0Var.b && this.c == up0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + us8.h(this.b, hr1.t(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BottomInsetConfig(persistentType=");
        sb.append(us8.p(this.a));
        sb.append(", imeInsetChange=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "Immediate" : "Animated" : "None");
        sb.append(", applyDeviceRoundCorners=");
        return hr1.j(sb, this.c, ")");
    }
}
