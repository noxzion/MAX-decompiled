package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class l5e extends er3 implements v26 {
    public final int o;

    public l5e(int i, Continuation continuation) {
        super(continuation);
        this.o = i;
    }

    @Override // defpackage.v26
    public final int getArity() {
        return this.o;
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
