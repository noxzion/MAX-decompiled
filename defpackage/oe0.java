package defpackage;

/* loaded from: classes2.dex */
public final class oe0 {
    public final boolean a;
    public final boolean b;

    public oe0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oe0)) {
            return false;
        }
        oe0 oe0Var = (oe0) obj;
        return this.a == oe0Var.a && this.b == oe0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SignalingConfig(dcReportNetworkStatEnabled=" + this.a + ", producerCommandV3=" + this.b + ")";
    }
}
