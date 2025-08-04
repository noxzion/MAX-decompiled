package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class sg5 implements dyc {
    public final dyc a;
    public final boolean b;
    public final u16 c;

    public sg5(dyc dycVar, boolean z, u16 u16Var) {
        this.a = dycVar;
        this.b = z;
        this.c = u16Var;
    }

    @Override // defpackage.dyc
    public final Iterator iterator() {
        return new rg5(this);
    }
}
