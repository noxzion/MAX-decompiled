package defpackage;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class qw5 implements lr6 {
    public final lr6 b;
    public final Object a = new Object();
    public final HashSet c = new HashSet();

    public qw5(lr6 lr6Var) {
        this.b = lr6Var;
    }

    @Override // defpackage.lr6
    public final Image Z() {
        return this.b.Z();
    }

    public final void a(pw5 pw5Var) {
        synchronized (this.a) {
            this.c.add(pw5Var);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        this.b.close();
        synchronized (this.a) {
            hashSet = new HashSet(this.c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((pw5) it.next()).a(this);
        }
    }

    @Override // defpackage.lr6
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // defpackage.lr6
    public pq6 getImageInfo() {
        return this.b.getImageInfo();
    }

    @Override // defpackage.lr6
    public int getWidth() {
        return this.b.getWidth();
    }

    @Override // defpackage.lr6
    public final int k0() {
        return this.b.k0();
    }

    @Override // defpackage.lr6
    public final mv4[] v() {
        return this.b.v();
    }
}
