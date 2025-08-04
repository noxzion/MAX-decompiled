package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class icc extends hcc implements v26 {
    public final int b;

    public icc(int i, Continuation continuation) {
        super(continuation);
        this.b = i;
    }

    @Override // defpackage.v26
    public final int getArity() {
        return this.b;
    }

    @Override // defpackage.bh0
    public final String toString() {
        if (this.a != null) {
            return super.toString();
        }
        m7c.a.getClass();
        return n7c.a(this);
    }
}
