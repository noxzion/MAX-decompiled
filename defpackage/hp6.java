package defpackage;

import android.util.Rational;
import android.util.Size;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class hp6 implements oye {
    public final /* synthetic */ int a;
    public final fc9 b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hp6(int i) {
        this(fc9.c(), 0);
        this.a = i;
        switch (i) {
            case 1:
                this(fc9.c(), 1);
                break;
            case 2:
                this(fc9.c(), 2);
                break;
            default:
                break;
        }
    }

    public bq6 a() {
        Object objH;
        Object objH2;
        Object objH3;
        z80 z80Var = cq6.X;
        fc9 fc9Var = this.b;
        fc9Var.getClass();
        Object objH4 = null;
        try {
            objH = fc9Var.h(z80Var);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        Integer num = (Integer) objH;
        if (num != null) {
            fc9Var.j(qq6.z, num);
        } else {
            zp6 zp6Var = bq6.A;
            try {
                objH2 = fc9Var.h(cq6.Y);
            } catch (IllegalArgumentException unused2) {
                objH2 = null;
            }
            if (Objects.equals(objH2, 1)) {
                fc9Var.j(qq6.z, 4101);
                fc9Var.j(qq6.A, zq4.c);
            } else {
                fc9Var.j(qq6.z, 256);
            }
        }
        cq6 cq6Var = new cq6(hga.a(fc9Var));
        br6.A(cq6Var);
        bq6 bq6Var = new bq6(cq6Var);
        try {
            objH3 = fc9Var.h(br6.F);
        } catch (IllegalArgumentException unused3) {
            objH3 = null;
        }
        Size size = (Size) objH3;
        if (size != null) {
            bq6Var.t = new Rational(size.getWidth(), size.getHeight());
        }
        z80 z80Var2 = z17.M;
        Object objU = pa2.u();
        try {
            objU = fc9Var.h(z80Var2);
        } catch (IllegalArgumentException unused4) {
        }
        e07.o((Executor) objU, "The IO executor can't be null");
        z80 z80Var3 = cq6.c;
        if (fc9Var.a.containsKey(z80Var3)) {
            Integer num2 = (Integer) fc9Var.h(z80Var3);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
            }
            if (num2.intValue() == 3) {
                try {
                    objH4 = fc9Var.h(cq6.z0);
                } catch (IllegalArgumentException unused5) {
                }
                if (objH4 == null) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                }
            }
        }
        return bq6Var;
    }

    public b3b b() {
        c3b c3bVar = new c3b(hga.a(this.b));
        br6.A(c3bVar);
        b3b b3bVar = new b3b(c3bVar);
        b3bVar.q = b3b.y;
        return b3bVar;
    }

    public final Object c(ibc ibcVar) {
        switch (this.a) {
            case 0:
                this.b.j(br6.J, ibcVar);
                break;
            case 1:
                this.b.j(br6.J, ibcVar);
                break;
            case 2:
                this.b.j(br6.J, ibcVar);
                break;
            default:
                this.b.j(br6.J, ibcVar);
                break;
        }
        return this;
    }

    public final Object d(Size size) {
        switch (this.a) {
            case 0:
                this.b.j(br6.F, size);
                return this;
            case 1:
                this.b.j(br6.F, size);
                return this;
            case 2:
                this.b.j(br6.F, size);
                return this;
            default:
                throw new UnsupportedOperationException("setTargetResolution is not supported.");
        }
    }

    public final Object e(int i) {
        switch (this.a) {
            case 0:
                this.b.j(br6.C, Integer.valueOf(i));
                break;
            case 1:
                this.b.j(br6.C, Integer.valueOf(i));
                break;
            case 2:
                z80 z80Var = br6.C;
                Integer numValueOf = Integer.valueOf(i);
                fc9 fc9Var = this.b;
                fc9Var.j(z80Var, numValueOf);
                fc9Var.j(br6.D, Integer.valueOf(i));
                break;
            default:
                this.b.j(br6.C, Integer.valueOf(i));
                break;
        }
        return this;
    }

    @Override // defpackage.q55
    public final ob9 o() {
        switch (this.a) {
        }
        return this.b;
    }

    @Override // defpackage.oye
    public final pye r() {
        switch (this.a) {
            case 0:
                return new np6(hga.a(this.b));
            case 1:
                return new cq6(hga.a(this.b));
            case 2:
                return new c3b(hga.a(this.b));
            default:
                return new i2f(hga.a(this.b));
        }
    }

    public hp6(fc9 fc9Var, int i) {
        Object objH;
        Object objH2;
        Object objH3;
        Object objH4;
        this.a = i;
        switch (i) {
            case 1:
                this.b = fc9Var;
                Object objH5 = null;
                try {
                    objH = fc9Var.h(gde.d0);
                } catch (IllegalArgumentException unused) {
                    objH = null;
                }
                Class cls = (Class) objH;
                if (cls != null && !cls.equals(bq6.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                this.b.j(pye.s0, rye.a);
                z80 z80Var = gde.d0;
                fc9 fc9Var2 = this.b;
                fc9Var2.j(z80Var, bq6.class);
                try {
                    objH5 = fc9Var2.h(gde.c0);
                } catch (IllegalArgumentException unused2) {
                }
                if (objH5 == null) {
                    this.b.j(gde.c0, bq6.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                this.b = fc9Var;
                Object objH6 = null;
                try {
                    objH2 = fc9Var.h(gde.d0);
                } catch (IllegalArgumentException unused3) {
                    objH2 = null;
                }
                Class cls2 = (Class) objH2;
                if (cls2 != null && !cls2.equals(b3b.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                this.b.j(pye.s0, rye.b);
                z80 z80Var2 = gde.d0;
                fc9 fc9Var3 = this.b;
                fc9Var3.j(z80Var2, b3b.class);
                try {
                    objH6 = fc9Var3.h(gde.c0);
                } catch (IllegalArgumentException unused4) {
                }
                if (objH6 == null) {
                    this.b.j(gde.c0, b3b.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                Object objH7 = -1;
                try {
                    objH7 = fc9Var.h(br6.E);
                } catch (IllegalArgumentException unused5) {
                }
                if (((Integer) objH7).intValue() == -1) {
                    fc9Var.j(br6.E, 2);
                    return;
                }
                return;
            case 3:
                this.b = fc9Var;
                if (fc9Var.a.containsKey(i2f.b)) {
                    Object objH8 = null;
                    try {
                        objH3 = fc9Var.h(gde.d0);
                    } catch (IllegalArgumentException unused6) {
                        objH3 = null;
                    }
                    Class cls3 = (Class) objH3;
                    if (cls3 != null && !cls3.equals(h2f.class)) {
                        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls3);
                    }
                    this.b.j(pye.s0, rye.o);
                    z80 z80Var3 = gde.d0;
                    fc9 fc9Var4 = this.b;
                    fc9Var4.j(z80Var3, h2f.class);
                    try {
                        objH8 = fc9Var4.h(gde.c0);
                    } catch (IllegalArgumentException unused7) {
                    }
                    if (objH8 == null) {
                        fc9Var4.j(gde.c0, h2f.class.getCanonicalName() + "-" + UUID.randomUUID());
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("VideoOutput is required");
            default:
                this.b = fc9Var;
                Object objH9 = null;
                try {
                    objH4 = fc9Var.h(gde.d0);
                } catch (IllegalArgumentException unused8) {
                    objH4 = null;
                }
                Class cls4 = (Class) objH4;
                if (cls4 != null && !cls4.equals(kp6.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls4);
                }
                this.b.j(pye.s0, rye.c);
                z80 z80Var4 = gde.d0;
                fc9 fc9Var5 = this.b;
                fc9Var5.j(z80Var4, kp6.class);
                try {
                    objH9 = fc9Var5.h(gde.c0);
                } catch (IllegalArgumentException unused9) {
                }
                if (objH9 == null) {
                    fc9Var5.j(gde.c0, kp6.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hp6(d7f d7fVar) {
        this.a = 3;
        fc9 fc9VarC = fc9.c();
        fc9VarC.j(i2f.b, d7fVar);
        this(fc9VarC, 3);
    }
}
