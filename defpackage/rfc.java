package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class rfc {
    public static final rfc b = new rfc(false);
    public static final rfc c = new rfc(true);
    public final boolean a;

    public rfc(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rfc)) {
            return false;
        }
        rfc rfcVar = (rfc) obj;
        rfcVar.getClass();
        return this.a == rfcVar.a;
    }

    public final int hashCode() {
        Integer num = -1;
        Boolean boolValueOf = Boolean.valueOf(this.a);
        return ((num.hashCode() + 31) * 31) + boolValueOf.hashCode();
    }

    public final String toString() {
        return String.format(null, "%d defer:%b", Arrays.copyOf(new Object[]{-1, Boolean.valueOf(this.a)}, 2));
    }
}
