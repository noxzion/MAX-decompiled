package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class ezf {
    public final zk a;
    public final ib5 b;

    public /* synthetic */ ezf(zk zkVar, ib5 ib5Var) {
        this.a = zkVar;
        this.b = ib5Var;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof ezf)) {
            ezf ezfVar = (ezf) obj;
            if (x87.F(this.a, ezfVar.a) && x87.F(this.b, ezfVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        mn mnVar = new mn(this);
        mnVar.r(this.a, "key");
        mnVar.r(this.b, "feature");
        return mnVar.toString();
    }
}
