package defpackage;

/* loaded from: classes2.dex */
public final class t69 {
    public final w69 a;
    public final String b;
    public final String c;
    public final c79 d;
    public final gt0 e;
    public final j79 f;

    public t69(w69 w69Var, String str, String str2, c79 c79Var, gt0 gt0Var, j79 j79Var) {
        this.a = w69Var;
        this.b = str;
        this.c = str2;
        this.d = c79Var;
        this.e = gt0Var;
        this.f = j79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t69)) {
            return false;
        }
        t69 t69Var = (t69) obj;
        return hhd.f(this.a, t69Var.a) && hhd.f(this.b, t69Var.b) && hhd.f(this.c, t69Var.c) && this.d == t69Var.d && hhd.f(this.e, t69Var.e) && hhd.f(this.f, t69Var.f);
    }

    public final int hashCode() {
        return this.f.a.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + me4.d(me4.d(Long.hashCode(this.a.a) * 31, 31, this.b), 31, this.c)) * 31)) * 31);
    }

    public final String toString() {
        return "Movie(movieId=" + this.a + ", externalMovieId=" + this.b + ", title=" + this.c + ", sourceType=" + this.d + ", duration=" + this.e + ", thumbnail=" + this.f + ")";
    }
}
