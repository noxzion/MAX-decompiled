package defpackage;

/* loaded from: classes.dex */
public class cd4 extends qj0 {
    public final bw9 a;
    public Object b;

    public cd4(bw9 bw9Var) {
        this.a = bw9Var;
    }

    public void a(Object obj) {
        e(obj);
    }

    @Override // defpackage.xgd
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    public final void e(Object obj) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        bw9 bw9Var = this.a;
        if (i == 8) {
            this.b = obj;
            lazySet(16);
            bw9Var.c(null);
        } else {
            lazySet(2);
            bw9Var.c(obj);
        }
        if (get() != 4) {
            bw9Var.b();
        }
    }

    @Override // defpackage.xi4
    public void f() {
        set(4);
        this.b = null;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == 4;
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // defpackage.xgd
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.b;
        this.b = null;
        lazySet(32);
        return obj;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        lazySet(8);
        return 2;
    }
}
