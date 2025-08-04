package defpackage;

/* loaded from: classes.dex */
public abstract class e0 implements fu3 {
    private final gu3 key;

    public e0(gu3 gu3Var) {
        this.key = gu3Var;
    }

    @Override // defpackage.hu3
    public <R> R fold(R r, i26 i26Var) {
        return (R) i26Var.invoke(r, this);
    }

    @Override // defpackage.hu3
    public fu3 get(gu3 gu3Var) {
        return urd.r(this, gu3Var);
    }

    @Override // defpackage.fu3
    public gu3 getKey() {
        return this.key;
    }

    @Override // defpackage.hu3
    public hu3 minusKey(gu3 gu3Var) {
        return urd.z(this, gu3Var);
    }

    @Override // defpackage.hu3
    public hu3 plus(hu3 hu3Var) {
        return hhd.I(this, hu3Var);
    }
}
