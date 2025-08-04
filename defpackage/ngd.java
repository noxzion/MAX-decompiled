package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class ngd implements ov0 {
    public final String a;

    public ngd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.ov0
    public final boolean a(Uri uri) {
        return this.a.contains(uri.toString());
    }

    @Override // defpackage.ov0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.ov0
    public final String c() {
        return this.a;
    }

    @Override // defpackage.ov0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ngd) {
            return this.a.equals(((ngd) obj).a);
        }
        return false;
    }

    @Override // defpackage.ov0
    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
