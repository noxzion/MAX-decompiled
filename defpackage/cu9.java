package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class cu9 extends tj0 {
    public volatile boolean X;
    public final bw9 a;
    public final Object[] b;
    public int c;
    public boolean o;

    public cu9(bw9 bw9Var, Object[] objArr) {
        this.a = bw9Var;
        this.b = objArr;
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.c = this.b.length;
    }

    @Override // defpackage.xi4
    public final void f() {
        this.X = true;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.X;
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.c == this.b.length;
    }

    @Override // defpackage.xgd
    public final Object poll() {
        int i = this.c;
        Object[] objArr = this.b;
        if (i == objArr.length) {
            return null;
        }
        this.c = i + 1;
        Object obj = objArr[i];
        Objects.requireNonNull(obj, "The array element is null");
        return obj;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        this.o = true;
        return 1;
    }
}
