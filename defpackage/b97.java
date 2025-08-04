package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class b97 implements v26, Serializable {
    private final int arity;

    public b97(int i) {
        this.arity = i;
    }

    @Override // defpackage.v26
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        m7c.a.getClass();
        return n7c.a(this);
    }
}
