package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class ir6 {
    public static ir6 p;
    public static fr6 q;
    public final v4b a;
    public final hr6 b;
    public final lv1 c;
    public final ai4 d;
    public lr7 e;
    public qe4 f;
    public lr7 g;
    public qe4 h;
    public m84 i;
    public n99 j;
    public b5b k;
    public f5b l;
    public gs m;
    public lga n;
    public AnimatedFactoryV2Impl o;

    public ir6(hr6 hr6Var) {
        n06.s();
        hr6Var.getClass();
        this.b = hr6Var;
        di9 di9Var = hr6Var.v;
        di9Var.getClass();
        this.a = new v4b(hr6Var.h.b());
        this.c = new lv1(hr6Var.x);
        n06.s();
        this.d = hr6Var.f;
        di9Var.getClass();
    }

    public static ir6 g() {
        ir6 ir6Var = p;
        ez3.n(ir6Var, "ImagePipelineFactory was not initialized!");
        return ir6Var;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [xe] */
    /* JADX WARN: Type inference failed for: r9v0, types: [xe] */
    public final h54 a() {
        AnimatedFactoryV2Impl animatedFactoryV2ImplB = b();
        if (animatedFactoryV2ImplB == null) {
            return null;
        }
        if (animatedFactoryV2ImplB.h == null) {
            final int i = 0;
            ?? r8 = new o3e() { // from class: xe
                @Override // defpackage.o3e
                public final Object get() {
                    switch (i) {
                        case 0:
                            return 2;
                        default:
                            return 3;
                    }
                }
            };
            wyc la4Var = animatedFactoryV2ImplB.i;
            if (la4Var == null) {
                la4Var = new la4(animatedFactoryV2ImplB.b.a());
            }
            wyc wycVar = la4Var;
            final int i2 = 1;
            ?? r9 = new o3e() { // from class: xe
                @Override // defpackage.o3e
                public final Object get() {
                    switch (i2) {
                        case 0:
                            return 2;
                        default:
                            return 3;
                    }
                }
            };
            if (animatedFactoryV2ImplB.f == null) {
                animatedFactoryV2ImplB.f = new x3a(2, animatedFactoryV2ImplB);
            }
            x3a x3aVar = animatedFactoryV2ImplB.f;
            if (aue.b == null) {
                aue.b = new aue(new Handler(Looper.getMainLooper()));
            }
            animatedFactoryV2ImplB.h = new h54(x3aVar, aue.b, wycVar, RealtimeSinceBootClock.get(), animatedFactoryV2ImplB.a, animatedFactoryV2ImplB.c, r8, r9, new uz3(3, Boolean.valueOf(animatedFactoryV2ImplB.k)), new uz3(3, Boolean.valueOf(animatedFactoryV2ImplB.d)), new uz3(3, Integer.valueOf(animatedFactoryV2ImplB.j)), new uz3(3, Integer.valueOf(animatedFactoryV2ImplB.l)));
        }
        return animatedFactoryV2ImplB.h;
    }

    public final AnimatedFactoryV2Impl b() {
        if (this.o == null) {
            mxa mxaVarH = h();
            hr6 hr6Var = this.b;
            h25 h25Var = hr6Var.h;
            fv3 fv3VarC = c();
            hr6Var.v.getClass();
            hr6Var.v.getClass();
            hr6Var.v.getClass();
            hr6Var.v.getClass();
            hr6Var.getClass();
            if (!gp0.k) {
                try {
                    Class cls = Boolean.TYPE;
                    Class cls2 = Integer.TYPE;
                    Constructor constructor = AnimatedFactoryV2Impl.class.getConstructor(mxa.class, h25.class, fv3.class, cls, cls, cls2, cls2, wyc.class);
                    Boolean bool = Boolean.FALSE;
                    gp0.l = (AnimatedFactoryV2Impl) constructor.newInstance(mxaVarH, h25Var, fv3VarC, bool, bool, 30, 1000, null);
                } catch (Throwable unused) {
                }
                if (gp0.l != null) {
                    gp0.k = true;
                }
            }
            this.o = gp0.l;
        }
        return this.o;
    }

    public final fv3 c() {
        if (this.e == null) {
            hr6 hr6Var = this.b;
            bqc bqcVar = hr6Var.y;
            k54 k54Var = hr6Var.a;
            lk9 lk9Var = hr6Var.l;
            y76 y76Var = hr6Var.b;
            hr6Var.v.getClass();
            hr6Var.v.getClass();
            hr6Var.getClass();
            bqcVar.getClass();
            lr7 lr7Var = new lr7(new j06(), k54Var);
            lk9Var.getClass();
            this.e = lr7Var;
        }
        return this.e;
    }

    public final qe4 d() {
        if (this.f == null) {
            fv3 fv3VarC = c();
            kk9 kk9Var = this.b.i;
            kk9Var.getClass();
            this.f = new qe4(fv3VarC, 22, new za6(kk9Var));
        }
        return this.f;
    }

    public final qe4 e() {
        if (this.h == null) {
            hr6 hr6Var = this.b;
            hr6Var.getClass();
            if (this.g == null) {
                lr7 lr7Var = new lr7(new lu7(), hr6Var.g);
                hr6Var.l.getClass();
                this.g = lr7Var;
            }
            lr7 lr7Var2 = this.g;
            kk9 kk9Var = hr6Var.i;
            kk9Var.getClass();
            this.h = new qe4(lr7Var2, 22, new lv1(15, kk9Var));
        }
        return this.h;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 fr6, still in use, count: 3, list:
          (r1v1 fr6) from 0x011d: MOVE (r22v0 fr6) = (r1v1 fr6)
          (r1v1 fr6) from 0x00e3: MOVE (r22v2 fr6) = (r1v1 fr6)
          (r1v1 fr6) from 0x00c0: MOVE (r22v4 fr6) = (r1v1 fr6)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v8, types: [we] */
    public final defpackage.fr6 f() {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir6.f():fr6");
    }

    public final mxa h() {
        if (this.m == null) {
            g0b g0bVar = this.b.n;
            i();
            this.m = new gs(g0bVar.a(), this.c);
        }
        return this.m;
    }

    public final nxa i() {
        if (this.n == null) {
            hr6 hr6Var = this.b;
            g0b g0bVar = hr6Var.n;
            hr6Var.v.getClass();
            hr6Var.v.getClass();
            kp0 kp0Var = (kp0) hr6Var.v.d;
            cn0 cn0VarA = g0bVar.a();
            int i = g0bVar.a.c.d;
            p0b p0bVar = new p0b(i);
            for (int i2 = 0; i2 < i; i2++) {
                rt0 rt0Var = d24.a;
                p0bVar.g(ByteBuffer.allocate(16384));
            }
            this.n = new lga(cn0VarA, p0bVar, kp0Var);
        }
        return this.n;
    }
}
