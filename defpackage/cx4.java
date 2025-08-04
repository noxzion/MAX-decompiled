package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class cx4 {
    public final cy4 a;
    public final byte[] b;

    public cx4(cy4 cy4Var, byte[] bArr) {
        if (cy4Var == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.a = cy4Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx4)) {
            return false;
        }
        cx4 cx4Var = (cx4) obj;
        if (this.a.equals(cx4Var.a)) {
            return Arrays.equals(this.b, cx4Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
