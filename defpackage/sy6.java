package defpackage;

/* loaded from: classes2.dex */
public final class sy6 {
    public static final sy6 c = new sy6(0, null, 3);
    public static final sy6 d = new sy6(3, new up0(3, 3, false));
    public final int a;
    public final up0 b;

    public sy6(int i, up0 up0Var) {
        this.a = i;
        this.b = up0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy6)) {
            return false;
        }
        sy6 sy6Var = (sy6) obj;
        int i = sy6Var.a;
        int i2 = this.a;
        if (i2 != 0 ? i != 0 && i2 == i : i == 0) {
            return hhd.f(this.b, sy6Var.b);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int iT = (i == 0 ? 0 : hr1.t(i)) * 31;
        up0 up0Var = this.b;
        return iT + (up0Var != null ? up0Var.hashCode() : 0);
    }

    public final String toString() {
        String str;
        int i = this.a;
        if (i == 0) {
            str = "null";
        } else {
            str = "TopInsetConfig(persistentType=" + us8.p(i) + ")";
        }
        StringBuilder sbM = hr1.m("InsetsConfig(topConfig=", str, ", bottomConfig=");
        sbM.append(this.b);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ sy6(int i, up0 up0Var, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : up0Var);
    }
}
