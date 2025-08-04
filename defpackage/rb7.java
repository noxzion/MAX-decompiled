package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class rb7 extends st1 {
    public nc7 E;

    @Override // defpackage.st1
    public final qb7 p() {
        jg8 jg8VarB;
        if (this.E == null || this.n == null) {
            return null;
        }
        if (!i() || this.p == null || this.o == null) {
            jg8VarB = null;
        } else {
            tye tyeVar = new tye();
            tyeVar.a(this.c);
            gt0.i();
            if ((this.b & 1) != 0) {
                tyeVar.a(this.d);
            } else {
                this.n.a(this.d);
            }
            gt0.i();
            if ((this.b & 2) != 0) {
                tyeVar.a(this.e);
            } else {
                this.n.a(this.e);
            }
            gt0.i();
            if ((this.b & 4) != 0) {
                tyeVar.a(this.f);
            } else {
                this.n.a(this.f);
            }
            tyeVar.a = this.o;
            Iterator it = this.A.iterator();
            while (it.hasNext()) {
                tyeVar.c.add((k5f) it.next());
            }
            jg8VarB = tyeVar.b();
        }
        if (jg8VarB == null) {
            return null;
        }
        try {
            return this.n.a.c(this.E, this.a, jg8VarB);
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e);
        }
    }
}
