package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class tie extends zxb {
    public final boolean b;
    public final boolean c;

    public tie() {
        this.b = false;
        this.c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tie)) {
            return false;
        }
        tie tieVar = (tie) obj;
        return this.c == tieVar.c && this.b == tieVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public tie(boolean z) {
        this.b = true;
        this.c = z;
    }
}
