package defpackage;

/* loaded from: classes.dex */
public abstract class lzd {
    public final /* synthetic */ int a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long g;
    public boolean h;
    public boolean i;
    public final Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;

    public lzd(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.j = new iw9(1);
                this.n = new j1c();
                break;
            default:
                this.j = new iw9(0);
                this.n = new v2b(8);
                break;
        }
    }

    public void a(long j) {
        switch (this.a) {
            case 0:
                this.d = j;
                break;
            default:
                this.d = j;
                break;
        }
    }

    public abstract long b(ija ijaVar);

    public abstract long c(yze yzeVar);

    public abstract boolean d(ija ijaVar, long j, j1c j1cVar);

    public abstract boolean e(yze yzeVar, long j, v2b v2bVar);

    public void f(boolean z) {
        switch (this.a) {
            case 0:
                if (z) {
                    this.n = new v2b(8);
                    this.c = 0L;
                    this.e = 0;
                } else {
                    this.e = 1;
                }
                this.b = -1L;
                this.d = 0L;
                break;
            default:
                if (z) {
                    this.n = new j1c();
                    this.c = 0L;
                    this.e = 0;
                } else {
                    this.e = 1;
                }
                this.b = -1L;
                this.d = 0L;
                break;
        }
    }
}
