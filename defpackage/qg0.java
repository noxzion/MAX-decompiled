package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class qg0 implements i50 {
    public g50 b;
    public g50 c;
    public g50 d;
    public g50 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public qg0() {
        ByteBuffer byteBuffer = i50.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        g50 g50Var = g50.e;
        this.d = g50Var;
        this.e = g50Var;
        this.b = g50Var;
        this.c = g50Var;
    }

    @Override // defpackage.i50
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.g;
        this.g = i50.a;
        return byteBuffer;
    }

    @Override // defpackage.i50
    public final void c() {
        this.h = true;
        h();
    }

    @Override // defpackage.i50
    public boolean d() {
        return this.h && this.g == i50.a;
    }

    @Override // defpackage.i50
    public final g50 e(g50 g50Var) {
        this.d = g50Var;
        this.e = f(g50Var);
        return isActive() ? this.e : g50.e;
    }

    public abstract g50 f(g50 g50Var);

    @Override // defpackage.i50
    public final void flush() {
        this.g = i50.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        g();
    }

    public void g() {
    }

    public void h() {
    }

    public void i() {
    }

    @Override // defpackage.i50
    public boolean isActive() {
        return this.e != g50.e;
    }

    public final ByteBuffer j(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.i50
    public final void reset() {
        flush();
        this.f = i50.a;
        g50 g50Var = g50.e;
        this.d = g50Var;
        this.e = g50Var;
        this.b = g50Var;
        this.c = g50Var;
        i();
    }
}
