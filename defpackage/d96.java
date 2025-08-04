package defpackage;

import android.net.Uri;
import java.io.File;

/* loaded from: classes2.dex */
public final class d96 extends jj0 {
    public final bf5 j;
    public final o10 k;

    public d96(bf5 bf5Var, o10 o10Var) {
        super(-1, -1, 0L, 0L, 0L, null, null, false, true);
        this.j = bf5Var;
        this.k = o10Var;
    }

    @Override // defpackage.jj0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d96.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        d96 d96Var = (d96) obj;
        return this.j.equals(d96Var.j) && this.k.equals(d96Var.k);
    }

    @Override // defpackage.u2f
    public final int getHeight() {
        return this.k.b.o;
    }

    @Override // defpackage.u2f
    public final int getWidth() {
        return this.k.b.c;
    }

    @Override // defpackage.jj0
    public final int hashCode() {
        return hr1.t(3) + ((this.k.hashCode() + ((this.j.hashCode() + (super.hashCode() * 31)) * 31)) * 31);
    }

    @Override // defpackage.u2f
    public final int j() {
        return 3;
    }

    @Override // defpackage.u2f
    public final Uri l() {
        o10 o10Var = this.k;
        if (!r1g.p(o10Var.r)) {
            return Uri.parse(o10Var.r);
        }
        File fileK = ((mg5) this.j).k(o10Var.b.w0);
        return fileK.exists() ? Uri.fromFile(fileK) : Uri.fromFile(new File(o10Var.r));
    }
}
