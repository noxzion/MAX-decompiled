package defpackage;

import android.app.PendingIntent;

/* loaded from: classes.dex */
public final class t0g extends bdc {
    public final PendingIntent a;
    public final boolean b;

    public t0g(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.a = pendingIntent;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bdc) {
            bdc bdcVar = (bdc) obj;
            if (this.a.equals(((t0g) bdcVar).a) && this.b == ((t0g) bdcVar).b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.b ? 1237 : 1231) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return hr1.j(hr1.m("ReviewInfo{pendingIntent=", this.a.toString(), ", isNoOp="), this.b, "}");
    }
}
