package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class yt0 implements Serializable {
    public final String X;
    public final boolean Y;
    public final long Z;
    public final String a;
    public final hu0 b;
    public final int c;
    public final String o;
    public final boolean w0;

    public yt0(vt0 vt0Var) {
        this.a = vt0Var.a;
        this.b = vt0Var.b;
        this.c = vt0Var.c;
        this.o = vt0Var.d;
        this.X = vt0Var.e;
        this.Y = vt0Var.f;
        this.w0 = vt0Var.g;
        this.Z = vt0Var.h;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yt0)) {
            return false;
        }
        yt0 yt0Var = (yt0) obj;
        if (r1g.c(this.a, yt0Var.a) && r1g.c(this.X, yt0Var.X) && this.b == yt0Var.b && this.Y == yt0Var.Y && this.c == yt0Var.c && this.Z == yt0Var.Z) {
            return r1g.c(this.o, yt0Var.o);
        }
        return false;
    }
}
