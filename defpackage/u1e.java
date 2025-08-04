package defpackage;

/* loaded from: classes.dex */
public interface u1e {
    default h1e C(int i, byte[] bArr, int i2) {
        ts6 ts6VarI = ws6.i();
        Q(bArr, i, i2, t1e.c, new sic(20, ts6VarI));
        return new yw3(ts6VarI.j());
    }

    void Q(byte[] bArr, int i, int i2, t1e t1eVar, nf3 nf3Var);

    int R();

    default void reset() {
    }
}
