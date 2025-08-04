package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class vqe implements dyc {
    public final dyc a;
    public final u16 b;

    public vqe(dyc dycVar, u16 u16Var) {
        this.a = dycVar;
        this.b = u16Var;
    }

    @Override // defpackage.dyc
    public final Iterator iterator() {
        return new uqe(this);
    }
}
