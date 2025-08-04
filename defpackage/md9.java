package defpackage;

import java.util.Objects;
import ru.ok.messages.settings.locations.FrgLiveLocationSettings;

/* loaded from: classes2.dex */
public final class md9 extends u2 {
    public boolean A0;
    public final tt0 X;
    public final bd Y;
    public final duf Z;
    public final g2b c;
    public final di7 o;
    public final qmc w0;
    public final rf4 x0;
    public bx7 y0;
    public c97 z0;

    public md9(te9 te9Var, j2b j2bVar, t52 t52Var, di7 di7Var, zs7 zs7Var, bd bdVar, duf dufVar, qmc qmcVar, rf4 rf4Var, FrgLiveLocationSettings frgLiveLocationSettings) {
        super(0, te9Var);
        this.c = j2bVar;
        this.o = di7Var;
        this.X = zs7Var;
        this.Y = bdVar;
        this.Z = dufVar;
        this.w0 = qmcVar;
        this.x0 = rf4Var;
    }

    public final void Z1() {
        tic.b(this.y0);
        ((j2b) this.c).a.s();
        this.x0.a();
        this.o.getClass();
        rs9 rs9VarV = new au9(new lx7(hx7.a.h(this.w0).f(de.a()), new dd9(3), 0), new ld9(this, 1), 3).v();
        dd9 dd9Var = new dd9(4);
        bx7 bx7Var = new bx7(new ld9(this, 2), new ld9(this, 3), new f5(13, this));
        Objects.requireNonNull(bx7Var, "observer is null");
        try {
            rs9VarV.k(new mx7(bx7Var, dd9Var, 1));
            this.y0 = bx7Var;
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ek8.a0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @a1e
    public void onEvent(lp3 lp3Var) {
        ((te9) ((ge9) this.b)).w0.m();
    }
}
