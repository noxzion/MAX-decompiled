package defpackage;

/* loaded from: classes2.dex */
public final class g7c implements fu3 {
    public final h7c a;

    public g7c(h7c h7cVar) {
        this.a = h7cVar;
    }

    @Override // defpackage.hu3
    public final Object fold(Object obj, i26 i26Var) {
        return i26Var.invoke(obj, this);
    }

    @Override // defpackage.hu3
    public final fu3 get(gu3 gu3Var) {
        return urd.r(this, gu3Var);
    }

    @Override // defpackage.fu3
    public final gu3 getKey() {
        return this.a;
    }

    @Override // defpackage.hu3
    public final hu3 minusKey(gu3 gu3Var) {
        return urd.z(this, gu3Var);
    }

    @Override // defpackage.hu3
    public final hu3 plus(hu3 hu3Var) {
        return hhd.I(this, hu3Var);
    }
}
