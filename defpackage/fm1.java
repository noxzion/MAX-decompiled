package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class fm1 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ gm1 o;

    /* JADX WARN: Illegal instructions before constructor call */
    public fm1(gm1 gm1Var, int i) {
        this.c = i;
        switch (i) {
            case 1:
                dm1 dm1Var = dm1.o;
                this.o = gm1Var;
                super(9, dm1Var);
                break;
            default:
                cm1 cm1Var = cm1.b;
                this.o = gm1Var;
                super(9, cm1Var);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        jdd background;
        jdd background2;
        jdd background3;
        jdd background4;
        switch (this.c) {
            case 0:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                int iOrdinal = ((cm1) obj2).ordinal();
                yfc yfcVar = yfc.b;
                gm1 gm1Var = this.o;
                if (iOrdinal == 0) {
                    gm1Var.getNegativeButtonView().setMode(yfc.c);
                    gm1Var.getPositiveButtonView().setMode(yfcVar);
                    return;
                } else {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    gm1Var.getNegativeButtonView().setMode(yfc.a);
                    gm1Var.getPositiveButtonView().setMode(yfcVar);
                    return;
                }
            default:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                dm1 dm1Var = (dm1) obj2;
                dm1 dm1Var2 = (dm1) obj;
                int iOrdinal2 = dm1Var.ordinal();
                qda qdaVar = qda.a;
                gm1 gm1Var2 = this.o;
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    if (gm1Var2.getBackground() == null) {
                        gm1Var2.setBackground(gm1Var2.getAnimatedBackground());
                    }
                    dm1 dm1Var3 = dm1.b;
                    dm1 dm1Var4 = dm1.a;
                    if (dm1Var2 == dm1Var3 && dm1Var == dm1Var4 && (background2 = gm1Var2.getBackground()) != null) {
                        background2.setAlpha(128);
                    }
                    jdd background5 = gm1Var2.getBackground();
                    if (background5 != null) {
                        background5.b.b(dm1Var == dm1Var4 ? fdd.c : fdd.b);
                    }
                    if (!gm1Var2.isAttachedToWindow() || (background = gm1Var2.getBackground()) == null || background.isRunning()) {
                        return;
                    }
                    jdd background6 = gm1Var2.getBackground();
                    if (background6 != null) {
                        background6.onThemeChanged(qdaVar);
                    }
                    jdd background7 = gm1Var2.getBackground();
                    if (background7 != null) {
                        background7.start();
                        return;
                    }
                    return;
                }
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (gm1Var2.isAttachedToWindow() && (background4 = gm1Var2.getBackground()) != null) {
                        background4.stop();
                    }
                    gm1Var2.setBackground(null);
                    return;
                }
                if (gm1Var2.getBackground() == null) {
                    gm1Var2.setBackground(gm1Var2.getAnimatedBackground());
                }
                jdd background8 = gm1Var2.getBackground();
                if (background8 != null) {
                    background8.b.b(fdd.o);
                }
                if (!gm1Var2.isAttachedToWindow() || (background3 = gm1Var2.getBackground()) == null || background3.isRunning()) {
                    return;
                }
                jdd background9 = gm1Var2.getBackground();
                if (background9 != null) {
                    background9.onThemeChanged(qdaVar);
                }
                jdd background10 = gm1Var2.getBackground();
                if (background10 != null) {
                    background10.start();
                    return;
                }
                return;
        }
    }
}
