package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class lu0 extends kga implements Serializable {
    public final e26 a;
    public final kga b;

    public lu0(e26 e26Var, kga kgaVar) {
        this.a = e26Var;
        kgaVar.getClass();
        this.b = kgaVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        e26 e26Var = this.a;
        return this.b.compare(e26Var.mo45apply(obj), e26Var.mo45apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lu0)) {
            return false;
        }
        lu0 lu0Var = (lu0) obj;
        return this.a.equals(lu0Var.a) && this.b.equals(lu0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
