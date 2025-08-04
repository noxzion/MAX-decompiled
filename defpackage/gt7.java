package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class gt7 {
    public int a;
    public int b;
    public int c;
    public Object o;

    public gt7() {
        if (dr9.Z == null) {
            dr9.Z = new dr9(18);
        }
    }

    public int a(int i) {
        if (i < this.c) {
            return ((ByteBuffer) this.o).getShort(this.b + i);
        }
        return 0;
    }

    public void b() {
        if (((ht7) this.o).w0 != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public Object e(View view) {
        if (Build.VERSION.SDK_INT >= this.b) {
            return c(view);
        }
        Object tag = view.getTag(this.a);
        if (((Class) this.o).isInstance(tag)) {
            return tag;
        }
        return null;
    }

    public void f() {
        while (true) {
            int i = this.a;
            ht7 ht7Var = (ht7) this.o;
            if (i >= ht7Var.Y || ht7Var.c[i] >= 0) {
                return;
            } else {
                this.a = i + 1;
            }
        }
    }

    public void g(View view, Object obj) {
        if (Build.VERSION.SDK_INT >= this.b) {
            d(view, obj);
            return;
        }
        if (h(e(view), obj)) {
            WeakHashMap weakHashMap = eaf.a;
            View.AccessibilityDelegate accessibilityDelegateA = z9f.a(view);
            b4 b4Var = accessibilityDelegateA == null ? null : accessibilityDelegateA instanceof a4 ? ((a4) accessibilityDelegateA).a : new b4(accessibilityDelegateA);
            if (b4Var == null) {
                b4Var = new b4();
            }
            eaf.j(view, b4Var);
            view.setTag(this.a, obj);
            eaf.e(view, this.c);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    public boolean hasNext() {
        return this.a < ((ht7) this.o).Y;
    }

    public void remove() {
        b();
        if (this.b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        ht7 ht7Var = (ht7) this.o;
        ht7Var.c();
        ht7Var.j(this.b);
        this.b = -1;
        this.c = ht7Var.w0;
    }
}
