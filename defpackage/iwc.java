package defpackage;

/* loaded from: classes2.dex */
public final class iwc extends jwc {
    public final String b;
    public final String c;
    public final d10 d;
    public final int e;

    public iwc(String str, String str2, d10 d10Var, int i) {
        super(str);
        this.b = str;
        this.c = str2;
        this.d = d10Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwc)) {
            return false;
        }
        iwc iwcVar = (iwc) obj;
        return hhd.f(this.b, iwcVar.b) && hhd.f(this.c, iwcVar.c) && hhd.f(this.d, iwcVar.d) && this.e == iwcVar.e;
    }

    public final int hashCode() {
        return hr1.t(this.e) + ((this.d.hashCode() + me4.d(this.b.hashCode() * 31, 31, this.c)) * 31);
    }

    public final String toString() {
        return "Photo(localCroppedUri=" + this.b + ", originalUri=" + this.c + ", relativeCrop=" + this.d + ", source=" + hr1.v(this.e) + ")";
    }
}
