package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public abstract class v2 implements ge9, m96 {
    public final Object a;
    public final Object b;
    public Object c;

    public v2(Context context) {
        this.a = Collections.newSetFromMap(new ConcurrentHashMap());
        this.b = context;
    }

    public yz5 f() {
        aec aecVar = (aec) this.a;
        aecVar.a();
        return ((AtomicBoolean) this.b).compareAndSet(false, true) ? (yz5) ((r7e) this.c).getValue() : aecVar.d(g());
    }

    public abstract String g();

    public void h() {
        synchronized (this.b) {
            try {
                i4f i4fVar = (i4f) this.c;
                if (i4fVar != null) {
                    ((ew0) this.a).w(i4fVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Surface j() {
        throw new UnsupportedOperationException();
    }

    public abstract int l();

    public void m(ViewGroup viewGroup, int i) {
        this.c = LayoutInflater.from((Context) this.b).inflate(i, viewGroup, false);
        n();
    }

    public abstract void n();

    public void o(rf3 rf3Var) {
        Iterator it = ((Set) this.a).iterator();
        while (it.hasNext()) {
            rf3Var.accept(it.next());
        }
    }

    @Override // defpackage.m96
    public void p() {
        ((ew0) this.a).v(new mc4(5, this));
    }

    public void q(Bitmap bitmap, bz5 bz5Var, dke dkeVar) {
        throw new UnsupportedOperationException();
    }

    public void r(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public abstract void release();

    public void s(bz5 bz5Var) {
        throw new UnsupportedOperationException();
    }

    public void t(Object obj) {
        ((Set) this.a).add(obj);
    }

    public void u(yz5 yz5Var) {
        if (yz5Var == ((yz5) ((r7e) this.c).getValue())) {
            ((AtomicBoolean) this.b).set(false);
        }
    }

    public void v() {
    }

    public void w(bz5 bz5Var) {
    }

    public void x(la9 la9Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void y(na4 na4Var);

    public abstract void z();

    public v2(aec aecVar) {
        this.a = aecVar;
        this.b = new AtomicBoolean(false);
        this.c = new r7e(new ke(8, this));
    }

    public v2(ew0 ew0Var) {
        this.a = ew0Var;
        this.b = new Object();
    }
}
