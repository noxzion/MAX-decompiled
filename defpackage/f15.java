package defpackage;

/* loaded from: classes.dex */
public final class f15 implements ku3 {
    public final /* synthetic */ e15 a = e15.a;

    public final boolean equals(Object obj) {
        return (obj instanceof f15) || (obj instanceof e15);
    }

    @Override // defpackage.hu3
    public Object fold(Object obj, i26 i26Var) {
        return this.a.fold(obj, i26Var);
    }

    @Override // defpackage.ku3
    public void g(hu3 hu3Var, Throwable th) {
        this.a.getClass();
        synchronized (e15.b) {
        }
    }

    @Override // defpackage.hu3
    public fu3 get(gu3 gu3Var) {
        return this.a.get(gu3Var);
    }

    @Override // defpackage.fu3
    public gu3 getKey() {
        return this.a.getKey();
    }

    public final int hashCode() {
        return e15.a.hashCode();
    }

    @Override // defpackage.hu3
    public hu3 minusKey(gu3 gu3Var) {
        return this.a.minusKey(gu3Var);
    }

    @Override // defpackage.hu3
    public hu3 plus(hu3 hu3Var) {
        return this.a.plus(hu3Var);
    }
}
