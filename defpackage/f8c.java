package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f8c extends ws6 {
    public final /* synthetic */ g8c c;

    public f8c(g8c g8cVar) {
        this.c = g8cVar;
    }

    @Override // defpackage.ns6
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g8c g8cVar = this.c;
        a06.k(i, g8cVar.Z);
        int i2 = i * 2;
        int i3 = g8cVar.Y;
        Object[] objArr = g8cVar.X;
        Object obj = objArr[i2 + i3];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (i3 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.Z;
    }
}
