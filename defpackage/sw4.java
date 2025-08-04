package defpackage;

/* loaded from: classes2.dex */
public final class sw4 implements uw4 {
    public final ktd a;

    public sw4(ktd ktdVar) {
        this.a = ktdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sw4) && hhd.f(this.a, ((sw4) obj).a);
    }

    public final int hashCode() {
        ktd ktdVar = this.a;
        if (ktdVar == null) {
            return 0;
        }
        return ktdVar.hashCode();
    }

    public final String toString() {
        return "EmptyDialog(sticker=" + this.a + ")";
    }
}
