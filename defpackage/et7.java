package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class et7 extends gt7 implements Iterator, z67 {
    public final /* synthetic */ int X;

    public et7(int i, ht7 ht7Var) {
        this.X = i;
        this.o = ht7Var;
        this.b = -1;
        this.c = ht7Var.w0;
        f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.X) {
            case 0:
                b();
                int i = this.a;
                ht7 ht7Var = (ht7) this.o;
                if (i >= ht7Var.Y) {
                    throw new NoSuchElementException();
                }
                this.a = i + 1;
                this.b = i;
                ft7 ft7Var = new ft7(i, ht7Var);
                f();
                return ft7Var;
            case 1:
                b();
                int i2 = this.a;
                ht7 ht7Var2 = (ht7) this.o;
                if (i2 >= ht7Var2.Y) {
                    throw new NoSuchElementException();
                }
                this.a = i2 + 1;
                this.b = i2;
                Object obj = ht7Var2.a[i2];
                f();
                return obj;
            default:
                b();
                int i3 = this.a;
                ht7 ht7Var3 = (ht7) this.o;
                if (i3 >= ht7Var3.Y) {
                    throw new NoSuchElementException();
                }
                this.a = i3 + 1;
                this.b = i3;
                Object obj2 = ht7Var3.b[i3];
                f();
                return obj2;
        }
    }
}
