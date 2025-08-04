package defpackage;

import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class g0b {
    public final f0b a;
    public il8 b;
    public cn0 c;
    public il8 d;
    public zi5 e;
    public il8 f;
    public qe4 g;
    public og0 h;
    public w66 i;

    public g0b(f0b f0bVar) {
        this.a = f0bVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.cn0 a() {
        /*
            r6 = this;
            cn0 r0 = r6.c
            if (r0 != 0) goto L85
            f0b r0 = r6.a
            java.lang.String r1 = r0.i
            int r2 = r1.hashCode()
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -1868884870: goto L3b;
                case -1106578487: goto L31;
                case -404562712: goto L27;
                case -402149703: goto L1d;
                case 95945896: goto L13;
                default: goto L12;
            }
        L12:
            goto L45
        L13:
            java.lang.String r2 = "dummy"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L45
            r1 = 0
            goto L46
        L1d:
            java.lang.String r2 = "dummy_with_tracking"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L45
            r1 = r5
            goto L46
        L27:
            java.lang.String r2 = "experimental"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L45
            r1 = r4
            goto L46
        L31:
            java.lang.String r2 = "legacy"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L45
            r1 = 4
            goto L46
        L3b:
            java.lang.String r2 = "legacy_default_params"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L45
            r1 = r3
            goto L46
        L45:
            r1 = -1
        L46:
            if (r1 == 0) goto L7e
            if (r1 == r5) goto L76
            if (r1 == r4) goto L68
            mk9 r2 = r0.b
            lk9 r4 = r0.d
            if (r1 == r3) goto L5c
            mr0 r1 = new mr0
            h0b r0 = r0.a
            r1.<init>(r4, r0, r2)
            r6.c = r1
            goto L85
        L5c:
            mr0 r0 = new mr0
            h0b r1 = defpackage.l54.a()
            r0.<init>(r4, r1, r2)
            r6.c = r0
            goto L85
        L68:
            jr7 r1 = new jr7
            mk9 r2 = defpackage.mk9.j()
            int r0 = r0.j
            r1.<init>(r0, r2)
            r6.c = r1
            goto L85
        L76:
            yp4 r0 = new yp4
            r0.<init>()
            r6.c = r0
            goto L85
        L7e:
            sp4 r0 = new sp4
            r0.<init>()
            r6.c = r0
        L85:
            cn0 r6 = r6.c
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g0b.a():cn0");
    }

    public final zi5 b() {
        if (this.e == null) {
            f0b f0bVar = this.a;
            this.e = new zi5(f0bVar.d, f0bVar.c);
        }
        return this.e;
    }

    public final qe4 c(int i) {
        il8 il8Var;
        if (this.g == null) {
            f0b f0bVar = this.a;
            if (i == 0) {
                if (this.f == null) {
                    try {
                        this.f = (il8) NativeMemoryChunkPool.class.getConstructor(ll8.class, h0b.class, i0b.class).newInstance(f0bVar.d, f0bVar.e, f0bVar.f);
                    } catch (ClassNotFoundException e) {
                        m75.c("PoolFactory", "", e);
                        this.f = null;
                    } catch (IllegalAccessException e2) {
                        m75.c("PoolFactory", "", e2);
                        this.f = null;
                    } catch (InstantiationException e3) {
                        m75.c("PoolFactory", "", e3);
                        this.f = null;
                    } catch (NoSuchMethodException e4) {
                        m75.c("PoolFactory", "", e4);
                        this.f = null;
                    } catch (InvocationTargetException e5) {
                        m75.c("PoolFactory", "", e5);
                        this.f = null;
                    }
                }
                il8Var = this.f;
            } else if (i == 1) {
                if (this.d == null) {
                    try {
                        this.d = (il8) BufferMemoryChunkPool.class.getConstructor(ll8.class, h0b.class, i0b.class).newInstance(f0bVar.d, f0bVar.e, f0bVar.f);
                    } catch (ClassNotFoundException unused) {
                        this.d = null;
                    } catch (IllegalAccessException unused2) {
                        this.d = null;
                    } catch (InstantiationException unused3) {
                        this.d = null;
                    } catch (NoSuchMethodException unused4) {
                        this.d = null;
                    } catch (InvocationTargetException unused5) {
                        this.d = null;
                    }
                }
                il8Var = this.d;
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("Invalid MemoryChunkType");
                }
                if (this.b == null) {
                    try {
                        this.b = (il8) AshmemMemoryChunkPool.class.getConstructor(ll8.class, h0b.class, i0b.class).newInstance(f0bVar.d, f0bVar.e, f0bVar.f);
                    } catch (ClassNotFoundException unused6) {
                        this.b = null;
                    } catch (IllegalAccessException unused7) {
                        this.b = null;
                    } catch (InstantiationException unused8) {
                        this.b = null;
                    } catch (NoSuchMethodException unused9) {
                        this.b = null;
                    } catch (InvocationTargetException unused10) {
                        this.b = null;
                    }
                }
                il8Var = this.b;
            }
            ez3.n(il8Var, "failed to get pool for chunk type: " + i);
            this.g = new qe4(il8Var, 25, d());
        }
        return this.g;
    }

    public final og0 d() {
        if (this.h == null) {
            if (this.i == null) {
                f0b f0bVar = this.a;
                this.i = new w66(f0bVar.d, f0bVar.g, f0bVar.h);
            }
            this.h = new og0(this.i);
        }
        return this.h;
    }
}
