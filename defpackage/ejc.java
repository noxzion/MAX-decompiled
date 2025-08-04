package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class ejc extends hjc implements Iterator {
    public fjc a;
    public fjc b;
    public final /* synthetic */ int c;

    public ejc(fjc fjcVar, fjc fjcVar2, int i) {
        this.c = i;
        this.a = fjcVar2;
        this.b = fjcVar;
    }

    @Override // defpackage.hjc
    public final void a(fjc fjcVar) {
        fjc fjcVarC = null;
        if (this.a == fjcVar && fjcVar == this.b) {
            this.b = null;
            this.a = null;
        }
        fjc fjcVar2 = this.a;
        if (fjcVar2 == fjcVar) {
            this.a = b(fjcVar2);
        }
        fjc fjcVar3 = this.b;
        if (fjcVar3 == fjcVar) {
            fjc fjcVar4 = this.a;
            if (fjcVar3 != fjcVar4 && fjcVar4 != null) {
                fjcVarC = c(fjcVar3);
            }
            this.b = fjcVarC;
        }
    }

    public final fjc b(fjc fjcVar) {
        switch (this.c) {
            case 0:
                return fjcVar.o;
            default:
                return fjcVar.c;
        }
    }

    public final fjc c(fjc fjcVar) {
        switch (this.c) {
            case 0:
                return fjcVar.c;
            default:
                return fjcVar.o;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        fjc fjcVar = this.b;
        fjc fjcVar2 = this.a;
        this.b = (fjcVar == fjcVar2 || fjcVar2 == null) ? null : c(fjcVar);
        return fjcVar;
    }
}
