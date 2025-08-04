package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class dac implements ahc {
    public final long a;
    public final long b;

    public dac(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.ahc
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dac.class != obj.getClass()) {
            return false;
        }
        dac dacVar = (dac) obj;
        return this.a == dacVar.a && this.b == dacVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportPerfStatCommand{framesReceived=");
        sb.append(this.a);
        sb.append(", framesDecoded=");
        return m4b.i(sb, this.b, '}');
    }
}
