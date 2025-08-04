package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class u60 implements nk {
    public static final u60 o;
    public final String a;
    public final boolean b;
    public final String c;

    static {
        it4 it4Var = new it4();
        it4Var.b = Boolean.FALSE;
        o = new u60(it4Var);
    }

    public u60(it4 it4Var) {
        this.a = (String) it4Var.a;
        this.b = ((Boolean) it4Var.b).booleanValue();
        this.c = (String) it4Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u60)) {
            return false;
        }
        u60 u60Var = (u60) obj;
        return x87.F(this.a, u60Var.a) && this.b == u60Var.b && x87.F(this.c, u60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.b), this.c});
    }
}
