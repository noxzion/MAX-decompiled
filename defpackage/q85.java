package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class q85 extends ijc {
    public final HashMap X = new HashMap();

    @Override // defpackage.ijc
    public final fjc a(Object obj) {
        return (fjc) this.X.get(obj);
    }

    @Override // defpackage.ijc
    public final Object b(Object obj, Object obj2) {
        fjc fjcVarA = a(obj);
        if (fjcVarA != null) {
            return fjcVarA.b;
        }
        HashMap map = this.X;
        fjc fjcVar = new fjc(obj, obj2);
        this.o++;
        fjc fjcVar2 = this.b;
        if (fjcVar2 == null) {
            this.a = fjcVar;
            this.b = fjcVar;
        } else {
            fjcVar2.c = fjcVar;
            fjcVar.o = fjcVar2;
            this.b = fjcVar;
        }
        map.put(obj, fjcVar);
        return null;
    }

    @Override // defpackage.ijc
    public final Object c(Object obj) {
        Object objC = super.c(obj);
        this.X.remove(obj);
        return objC;
    }
}
