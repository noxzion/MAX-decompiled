package defpackage;

/* loaded from: classes2.dex */
public final class ne0 {
    public final boolean a;
    public final boolean b;

    public ne0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static void a(boolean z, xwb xwbVar, String str, String str2) {
        if (z) {
            xwbVar.log("BadNetworkIndicatorConfig", me4.j("[", str, "]: ", str2));
        }
    }

    public final void b(xwb xwbVar, String str, String str2) {
        a(this.a, xwbVar, str, str2);
    }

    public final void c(xwb xwbVar, String str, String str2) {
        a(this.b, xwbVar, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ne0)) {
            return false;
        }
        ne0 ne0Var = (ne0) obj;
        return this.a == ne0Var.a && this.b == ne0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "DebugLoggingConfig(debugLogging=" + this.a + ", debugVerboseLogging=" + this.b + ")";
    }
}
