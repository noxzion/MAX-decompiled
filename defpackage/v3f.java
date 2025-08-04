package defpackage;

/* loaded from: classes.dex */
public final class v3f {
    public static final v3f i = new v3f(-1, 1, -1, -1, 1.0f, -1, -1, false);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final int f;
    public final int g;
    public final boolean h;

    public v3f(int i2, int i3, int i4, int i5, float f, int i6, int i7, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = f;
        this.f = i6;
        this.g = i7;
        this.h = z;
    }

    public final u3f a() {
        u3f u3fVar = new u3f();
        u3fVar.a = this.a;
        u3fVar.b = this.b;
        u3fVar.c = this.c;
        u3fVar.d = this.d;
        u3fVar.e = this.e;
        u3fVar.f = this.f;
        u3fVar.g = this.g;
        u3fVar.h = this.h;
        return u3fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3f)) {
            return false;
        }
        v3f v3fVar = (v3f) obj;
        return this.a == v3fVar.a && this.b == v3fVar.b && this.c == v3fVar.c && this.d == v3fVar.d && this.e == v3fVar.e && this.f == v3fVar.f && this.g == v3fVar.g && this.h == v3fVar.h;
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.e) + ((((((((217 + this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31)) * 31) + this.f) * 31) + this.g) * 31) + (this.h ? 1 : 0);
    }
}
