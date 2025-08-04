package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class rg0 implements k50 {
    public h50 b;
    public h50 c;
    public h50 d;
    public h50 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public rg0() {
        ByteBuffer byteBuffer = k50.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        h50 h50Var = h50.e;
        this.d = h50Var;
        this.e = h50Var;
        this.b = h50Var;
        this.c = h50Var;
    }

    @Override // defpackage.k50
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.g;
        this.g = k50.a;
        return byteBuffer;
    }

    @Override // defpackage.k50
    public final void c() {
        this.h = true;
        i();
    }

    @Override // defpackage.k50
    public boolean d() {
        return this.h && this.g == k50.a;
    }

    @Override // defpackage.k50
    public final h50 e(h50 h50Var) {
        this.d = h50Var;
        this.e = g(h50Var);
        return isActive() ? this.e : h50.e;
    }

    @Override // defpackage.k50
    public final void flush() {
        this.g = k50.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        h();
    }

    public abstract h50 g(h50 h50Var);

    public void h() {
    }

    public void i() {
    }

    @Override // defpackage.k50
    public boolean isActive() {
        return this.e != h50.e;
    }

    public void j() {
    }

    public final ByteBuffer k(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.k50
    public final void reset() {
        flush();
        this.f = k50.a;
        h50 h50Var = h50.e;
        this.d = h50Var;
        this.e = h50Var;
        this.b = h50Var;
        this.c = h50Var;
        j();
    }
}
