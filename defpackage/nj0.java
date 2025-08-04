package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class nj0 implements yk {
    public final Uri a;
    public final kl b;
    public final el c;
    public final h67 o;

    public nj0(Uri uri, kl klVar, el elVar, h67 h67Var) {
        this.a = uri;
        this.b = klVar;
        this.c = elVar;
        this.o = h67Var;
    }

    @Override // defpackage.yk
    public final h67 getOkParser() {
        return this.o;
    }

    @Override // defpackage.fl
    public final int getPriority() {
        return 16;
    }

    @Override // defpackage.fl
    public final kl getScope() {
        return this.b;
    }

    @Override // defpackage.fl
    public final Uri getUri() {
        return this.a;
    }

    @Override // defpackage.fl
    public final boolean shouldPost() {
        return this.c.c;
    }

    @Override // defpackage.fl
    public final boolean willWriteParams() {
        return this.c.d;
    }

    @Override // defpackage.fl
    public final boolean willWriteSupplyParams() {
        return this.c.e;
    }

    @Override // defpackage.fl
    public final void writeParams(t67 t67Var) {
        this.c.c(t67Var);
    }

    @Override // defpackage.fl
    public final void writeSupplyParams(t67 t67Var) {
        this.c.d(t67Var);
    }
}
