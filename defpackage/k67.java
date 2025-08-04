package defpackage;

import com.fasterxml.jackson.core.JsonParseException;

/* loaded from: classes.dex */
public final class k67 extends o67 {
    public final k67 c;
    public final nxc d;
    public k67 e;
    public String f;
    public int g;
    public int h;

    public k67(k67 k67Var, nxc nxcVar, int i, int i2, int i3) {
        this.c = k67Var;
        this.d = nxcVar;
        this.a = i;
        this.g = i2;
        this.h = i3;
        this.b = -1;
    }

    @Override // defpackage.o67
    public final String a() {
        return this.f;
    }

    public final k67 f(int i, int i2) {
        k67 k67Var = this.e;
        if (k67Var == null) {
            nxc nxcVar = this.d;
            k67Var = new k67(this, nxcVar != null ? new nxc(nxcVar.b) : null, 1, i, i2);
            this.e = k67Var;
        } else {
            k67Var.a = 1;
            k67Var.b = -1;
            k67Var.g = i;
            k67Var.h = i2;
            k67Var.f = null;
            nxc nxcVar2 = k67Var.d;
            if (nxcVar2 != null) {
                nxcVar2.a = null;
                nxcVar2.c = null;
                nxcVar2.o = null;
            }
        }
        return k67Var;
    }

    public final k67 g(int i, int i2) {
        k67 k67Var = this.e;
        if (k67Var == null) {
            nxc nxcVar = this.d;
            k67 k67Var2 = new k67(this, nxcVar != null ? new nxc(nxcVar.b) : null, 2, i, i2);
            this.e = k67Var2;
            return k67Var2;
        }
        k67Var.a = 2;
        k67Var.b = -1;
        k67Var.g = i;
        k67Var.h = i2;
        k67Var.f = null;
        nxc nxcVar2 = k67Var.d;
        if (nxcVar2 != null) {
            nxcVar2.a = null;
            nxcVar2.c = null;
            nxcVar2.o = null;
        }
        return k67Var;
    }

    public final void h(String str) throws JsonParseException {
        this.f = str;
        nxc nxcVar = this.d;
        if (nxcVar == null || !nxcVar.M(str)) {
            return;
        }
        Object obj = nxcVar.b;
        throw new JsonParseException(obj instanceof i67 ? (i67) obj : null, wn6.i("Duplicate field '", str, "'"));
    }
}
