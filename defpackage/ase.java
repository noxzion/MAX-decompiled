package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ase implements dyc {
    public final Object a;
    public final u16 b;
    public final u16 d;
    public final int c = 1;
    public final u16 e = null;
    public final i26 f = null;
    public final int g = Integer.MAX_VALUE;

    public ase(Object obj, u16 u16Var, u16 u16Var2) {
        this.a = obj;
        this.b = u16Var;
        this.d = u16Var2;
    }

    @Override // defpackage.dyc
    public final Iterator iterator() {
        return new lf5(this);
    }
}
