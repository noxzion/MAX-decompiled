package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class v66 implements Iterator, z67 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ dyc o;

    public v66(ij4 ij4Var) {
        this.a = 2;
        this.o = ij4Var;
        this.c = ((dyc) ij4Var.c).iterator();
    }

    public void a() {
        int i = this.b;
        ij4 ij4Var = (ij4) this.o;
        Object objInvoke = i == -2 ? ((s16) ij4Var.c).invoke() : ((u16) ij4Var.b).invoke(this.c);
        this.c = objInvoke;
        this.b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        x0e x0eVar;
        Iterator it;
        switch (this.a) {
            case 0:
                if (this.b < 0) {
                    a();
                }
                return this.b == 1;
            case 1:
                break;
            default:
                return ((Iterator) this.c).hasNext();
        }
        while (true) {
            int i = this.b;
            x0eVar = (x0e) this.o;
            int i2 = x0eVar.b;
            it = (Iterator) this.c;
            if (i < i2 && it.hasNext()) {
                it.next();
                this.b++;
            }
        }
        return this.b < x0eVar.c && it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        x0e x0eVar;
        Iterator it;
        switch (this.a) {
            case 0:
                if (this.b < 0) {
                    a();
                }
                if (this.b == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.c;
                this.b = -1;
                return obj;
            case 1:
                break;
            default:
                i26 i26Var = (i26) ((ij4) this.o).b;
                int i = this.b;
                this.b = i + 1;
                if (i >= 0) {
                    return i26Var.invoke(Integer.valueOf(i), ((Iterator) this.c).next());
                }
                p23.G();
                throw null;
        }
        while (true) {
            int i2 = this.b;
            x0eVar = (x0e) this.o;
            int i3 = x0eVar.b;
            it = (Iterator) this.c;
            if (i2 < i3 && it.hasNext()) {
                it.next();
                this.b++;
            }
        }
        int i4 = this.b;
        if (i4 >= x0eVar.c) {
            throw new NoSuchElementException();
        }
        this.b = i4 + 1;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public v66(x0e x0eVar) {
        this.a = 1;
        this.o = x0eVar;
        this.c = x0eVar.a.iterator();
    }

    public v66(ij4 ij4Var, byte b) {
        this.a = 0;
        this.o = ij4Var;
        this.b = -2;
    }
}
