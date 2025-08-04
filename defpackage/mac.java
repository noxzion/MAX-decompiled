package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class mac implements ahc {
    public final boolean a;

    public mac(boolean z) {
        this.a = z;
    }

    @Override // defpackage.ahc
    public final boolean a() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && mac.class == obj.getClass() && this.a == ((mac) obj).a;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a));
    }

    public final String toString() {
        return "RequestAsr{isEnabled=" + this.a + '}';
    }
}
