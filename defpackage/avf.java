package defpackage;

/* loaded from: classes2.dex */
public final class avf {
    public final zuf a;
    public final dvf b;
    public final bvf c;
    public final cvf d;

    public avf(zuf zufVar, dvf dvfVar, bvf bvfVar, cvf cvfVar) {
        this.a = zufVar;
        this.b = dvfVar;
        this.c = bvfVar;
        this.d = cvfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof avf)) {
            return false;
        }
        avf avfVar = (avf) obj;
        return hhd.f(this.a, avfVar.a) && hhd.f(this.b, avfVar.b) && hhd.f(this.c, avfVar.c) && hhd.f(this.d, avfVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "WritebarColors(background=" + this.a + ", text=" + this.b + ", icon=" + this.c + ", stroke=" + this.d + ")";
    }
}
