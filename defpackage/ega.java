package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class ega {
    public static final ega b = new ega(null);
    public final Object a;

    public ega(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        ega egaVar;
        return (obj instanceof ega) && ((egaVar = (ega) obj) == this || (egaVar != null && Objects.equals(this.a, egaVar.a)));
    }

    public final int hashCode() {
        return Objects.hashCode(this.a);
    }

    public final String toString() {
        Object obj = this.a;
        return obj != null ? String.format("Optional[%s]", obj) : "Optional.empty";
    }
}
