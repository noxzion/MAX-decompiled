package defpackage;

import android.graphics.Bitmap;
import com.facebook.common.references.SharedReference$NullReferenceException;
import java.io.Closeable;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class e13 implements Cloneable, Closeable {
    public static final jk9 X = new jk9();
    public static final kk9 Y = new kk9();
    public boolean a = false;
    public final rcd b;
    public final d13 c;
    public final Throwable o;

    public e13(rcd rcdVar, d13 d13Var, Throwable th) {
        int i;
        boolean z;
        rcdVar.getClass();
        this.b = rcdVar;
        synchronized (rcdVar) {
            synchronized (rcdVar) {
                i = rcdVar.b;
                z = i > 0;
            }
            this.c = d13Var;
            this.o = th;
        }
        if (!z) {
            throw new SharedReference$NullReferenceException();
        }
        rcdVar.b = i + 1;
        this.c = d13Var;
        this.o = th;
    }

    public static void S(e13 e13Var) {
        if (e13Var != null) {
            e13Var.close();
        }
    }

    public static void U(Iterable iterable) {
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                S((e13) it.next());
            }
        }
    }

    public static boolean n0(e13 e13Var) {
        return e13Var != null && e13Var.m0();
    }

    public static e13 o(e13 e13Var) {
        if (e13Var != null) {
            return e13Var.n();
        }
        return null;
    }

    public static t54 o0(Closeable closeable) {
        return p0(closeable, X, Y);
    }

    public static t54 p0(Object obj, nbc nbcVar, d13 d13Var) {
        if (obj == null) {
            return null;
        }
        d13Var.j();
        if (!(obj instanceof Bitmap)) {
            boolean z = obj instanceof b13;
        }
        return new t54(obj, nbcVar, d13Var, null, true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                this.b.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Object e0() {
        Object objB;
        ez3.o(!this.a);
        objB = this.b.b();
        objB.getClass();
        return objB;
    }

    /* renamed from: m */
    public abstract e13 clone();

    public synchronized boolean m0() {
        return !this.a;
    }

    public synchronized e13 n() {
        if (!m0()) {
            return null;
        }
        return clone();
    }

    public e13(Object obj, nbc nbcVar, d13 d13Var, Throwable th, boolean z) {
        this.b = new rcd(obj, nbcVar, z);
        this.c = d13Var;
        this.o = th;
    }
}
