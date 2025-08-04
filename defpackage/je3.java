package defpackage;

/* loaded from: classes.dex */
public final class je3 implements dke {
    public final long X;
    public int Y;
    public final float a;
    public final double b;
    public final int c;
    public final long o;

    public je3(float f, long j, long j2) {
        boolean z = false;
        oyb.d(j2 > 0);
        oyb.d(f > 0.0f);
        if (0 <= j && j < j2) {
            z = true;
        }
        oyb.d(z);
        this.o = j;
        this.X = j2;
        this.a = f;
        this.c = Math.round(((j2 - j) / 1000000.0f) * f);
        this.b = 1000000.0f / f;
    }

    @Override // defpackage.dke
    public final dke a() {
        return new je3(this.a, this.o, this.X);
    }

    @Override // defpackage.dke
    public final boolean hasNext() {
        return this.Y < this.c;
    }

    @Override // defpackage.dke
    public final long next() {
        oyb.k(hasNext());
        int i = this.Y;
        this.Y = i + 1;
        long jRound = Math.round(this.b * i) + this.o;
        oyb.k(jRound >= 0);
        return jRound;
    }
}
