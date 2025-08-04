package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class aa3 implements Iterator, z67 {
    public final /* synthetic */ ba3 X;
    public final i26 a;
    public int b = -1;
    public Object c;
    public Object o;

    public aa3(ba3 ba3Var, i26 i26Var) {
        this.X = ba3Var;
        this.a = i26Var;
        a();
    }

    public final void a() {
        T t;
        while (true) {
            int i = this.b + 1;
            this.b = i;
            ba3 ba3Var = this.X;
            if (i >= ba3Var.a) {
                return;
            }
            qe6 qe6Var = (qe6) ba3Var.d.get(i);
            if (qe6Var != null && (t = qe6Var.get()) != 0) {
                this.c = t;
                Object obj = ba3Var.e.get(this.b);
                if (obj instanceof wu7) {
                    obj = ((wu7) obj).a;
                }
                if (obj != null) {
                    this.o = obj;
                    return;
                }
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.X.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b >= this.X.a) {
            throw new NoSuchElementException();
        }
        Object obj = this.c;
        Object obj2 = jue.a;
        if (obj == null) {
            obj = obj2;
        }
        Object obj3 = this.o;
        if (obj3 != null) {
            obj2 = obj3;
        }
        Object objInvoke = this.a.invoke(obj, obj2);
        a();
        return objInvoke;
    }

    @Override // java.util.Iterator
    public final void remove() {
        Symbol symbol = fa3.a;
        throw new UnsupportedOperationException("not implemented");
    }
}
