package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class gjc extends hjc implements Iterator {
    public fjc a;
    public boolean b = true;
    public final /* synthetic */ ijc c;

    public gjc(ijc ijcVar) {
        this.c = ijcVar;
    }

    @Override // defpackage.hjc
    public final void a(fjc fjcVar) {
        fjc fjcVar2 = this.a;
        if (fjcVar == fjcVar2) {
            fjc fjcVar3 = fjcVar2.o;
            this.a = fjcVar3;
            this.b = fjcVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        fjc fjcVar = this.a;
        return (fjcVar == null || fjcVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            this.a = this.c.a;
        } else {
            fjc fjcVar = this.a;
            this.a = fjcVar != null ? fjcVar.c : null;
        }
        return this.a;
    }
}
