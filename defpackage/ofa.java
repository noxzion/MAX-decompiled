package defpackage;

import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ofa extends sg9 {
    public final Parcelable b;
    public final String c;

    public ofa(nr8 nr8Var, String str) {
        super(jue.a);
        this.b = nr8Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ofa)) {
            return false;
        }
        ofa ofaVar = (ofa) obj;
        return hhd.f(this.b, ofaVar.b) && hhd.f(this.c, ofaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "OpenImageLegacy(message=" + this.b + ", attachLocalId=" + this.c + ")";
    }
}
