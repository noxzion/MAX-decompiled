package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class xi5 implements dyc {
    public final dyc a;
    public final u16 b;
    public final u16 c;

    public xi5(dyc dycVar, u16 u16Var, u16 u16Var2) {
        this.a = dycVar;
        this.b = u16Var;
        this.c = u16Var2;
    }

    @Override // defpackage.dyc
    public final Iterator iterator() {
        return new rg5(this);
    }
}
