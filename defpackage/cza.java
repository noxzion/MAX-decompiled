package defpackage;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* loaded from: classes.dex */
public final class cza {
    public final String a;
    public final aza b;
    public final Object c;

    static {
        if (oze.a < 31) {
            new cza("");
        } else {
            new cza(aza.b, "");
        }
    }

    public cza(String str) {
        oyb.k(oze.a < 31);
        this.a = str;
        this.b = null;
        this.c = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cza)) {
            return false;
        }
        cza czaVar = (cza) obj;
        return Objects.equals(this.a, czaVar.a) && Objects.equals(this.b, czaVar.b) && Objects.equals(this.c, czaVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public cza(LogSessionId logSessionId, String str) {
        this(new aza(logSessionId), str);
    }

    public cza(aza azaVar, String str) {
        this.b = azaVar;
        this.a = str;
        this.c = new Object();
    }
}
