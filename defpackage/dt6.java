package defpackage;

/* loaded from: classes2.dex */
public final class dt6 extends n1 implements uze {
    public static final dt6 a = new dt6();

    @Override // defpackage.uze
    public final String a() {
        return "null";
    }

    @Override // defpackage.uze
    public final int e() {
        return 1;
    }

    @Override // defpackage.uze
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uze)) {
            return false;
        }
        int iE = ((n1) ((uze) obj)).e();
        if (iE != 0) {
            return iE == 1;
        }
        throw null;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "null";
    }
}
