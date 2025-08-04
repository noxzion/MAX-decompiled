package defpackage;

/* loaded from: classes2.dex */
public class n14 implements dke {
    public final long a;
    public boolean b;
    public final Object c;

    public n14(long j) {
        this.a = j;
        this.b = true;
        this.c = new gz3(1, this);
    }

    @Override // defpackage.dke
    public dke a() {
        return new n14(((dke) this.c).a(), this.a);
    }

    @Override // defpackage.dke
    public boolean hasNext() {
        return !this.b && ((dke) this.c).hasNext();
    }

    @Override // defpackage.dke
    public long next() {
        oyb.k(hasNext());
        long next = ((dke) this.c).next();
        if (this.a <= next) {
            this.b = true;
        }
        return next;
    }

    public n14(dke dkeVar, long j) {
        this.c = dkeVar;
        this.a = j;
    }
}
