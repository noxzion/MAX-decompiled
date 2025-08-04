package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class p58 {
    public static final String b;
    public final Uri a;

    static {
        int i = oze.a;
        b = Integer.toString(0, 36);
    }

    public p58(gvf gvfVar) {
        this.a = (Uri) gvfVar.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p58) {
            return this.a.equals(((p58) obj).a) && oze.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
