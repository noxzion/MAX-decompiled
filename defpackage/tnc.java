package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class tnc {
    public final snc a;
    public final aq6 b;

    public tnc(snc sncVar, aq6 aq6Var) {
        this.a = sncVar;
        this.b = aq6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tnc)) {
            return false;
        }
        tnc tncVar = (tnc) obj;
        return this.a == tncVar.a && Objects.equals(this.b, tncVar.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
