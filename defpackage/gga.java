package defpackage;

import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class gga extends x1 implements RandomAccess {
    public final uu0[] a;
    public final int[] b;

    public gga(uu0[] uu0VarArr, int[] iArr) {
        this.a = uu0VarArr;
        this.b = iArr;
    }

    @Override // defpackage.x1, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof uu0) {
            return super.contains((uu0) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.a[i];
    }

    @Override // defpackage.x1
    public final int getSize() {
        return this.a.length;
    }

    @Override // defpackage.x1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof uu0) {
            return super.indexOf((uu0) obj);
        }
        return -1;
    }

    @Override // defpackage.x1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof uu0) {
            return super.lastIndexOf((uu0) obj);
        }
        return -1;
    }
}
