package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class ycc extends kga implements Serializable {
    public final kga a;

    public ycc(kga kgaVar) {
        kgaVar.getClass();
        this.a = kgaVar;
    }

    @Override // defpackage.kga
    public final kga b() {
        return this.a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ycc) {
            return this.a.equals(((ycc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a + ".reverse()";
    }
}
