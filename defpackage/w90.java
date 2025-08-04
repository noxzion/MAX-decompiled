package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class w90 extends pn7 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final ph9 g;

    public w90(long j, Integer num, long j2, byte[] bArr, String str, long j3, aa0 aa0Var) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = aa0Var;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pn7)) {
            return false;
        }
        pn7 pn7Var = (pn7) obj;
        if (this.a == ((w90) pn7Var).a && ((num = this.b) != null ? num.equals(((w90) pn7Var).b) : ((w90) pn7Var).b == null)) {
            w90 w90Var = (w90) pn7Var;
            if (this.c == w90Var.c) {
                if (Arrays.equals(this.d, pn7Var instanceof w90 ? ((w90) pn7Var).d : w90Var.d)) {
                    String str = w90Var.e;
                    String str2 = this.e;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f == w90Var.f) {
                            ph9 ph9Var = w90Var.g;
                            ph9 ph9Var2 = this.g;
                            if (ph9Var2 == null) {
                                if (ph9Var == null) {
                                    return true;
                                }
                            } else if (ph9Var2.equals(ph9Var)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j2 = this.c;
        int iHashCode2 = (((iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f;
        int i2 = (iHashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        ph9 ph9Var = this.g;
        return i2 ^ (ph9Var != null ? ph9Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}
