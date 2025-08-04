package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class tr extends AbstractSet {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public tr(uze[] uzeVarArr) {
        this.b = uzeVarArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new wr((yr) this.b);
            default:
                return new ds6((uze[]) this.b, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.a) {
            case 0:
                return ((yr) this.b).c;
            default:
                return ((uze[]) this.b).length / 2;
        }
    }

    public tr(yr yrVar) {
        this.b = yrVar;
    }
}
