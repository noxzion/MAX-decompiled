package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ic8 {
    public final pd8 a;
    public final int b;
    public final int c;
    public final hc8 d;
    public final Bundle e;

    public ic8(pd8 pd8Var, int i, int i2, boolean z, hc8 hc8Var, Bundle bundle) {
        this.a = pd8Var;
        this.b = i;
        this.c = i2;
        this.d = hc8Var;
        this.e = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ic8)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ic8 ic8Var = (ic8) obj;
        hc8 hc8Var = this.d;
        return (hc8Var == null && ic8Var.d == null) ? this.a.equals(ic8Var.a) : oze.a(hc8Var, ic8Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.d, this.a});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        pd8 pd8Var = this.a;
        sb.append(pd8Var.a.a);
        sb.append(", uid=");
        return wn6.j(sb, pd8Var.a.c, "}");
    }
}
