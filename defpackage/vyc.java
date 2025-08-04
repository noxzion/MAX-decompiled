package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class vyc implements Iterator, z67 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ syc c;

    public vyc(syc sycVar, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.c = sycVar;
                this.b = sycVar.f();
                break;
            default:
                this.c = sycVar;
                this.b = sycVar.f();
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b > 0) {
                }
                break;
            default:
                if (this.b > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                syc sycVar = this.c;
                int iF = sycVar.f();
                int i = this.b;
                this.b = i - 1;
                return sycVar.i(iF - i);
            default:
                syc sycVar2 = this.c;
                int iF2 = sycVar2.f();
                int i2 = this.b;
                this.b = i2 - 1;
                return sycVar2.g(iF2 - i2);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
