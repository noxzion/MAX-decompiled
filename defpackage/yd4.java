package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class yd4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ae4 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ c9 o;

    public /* synthetic */ yd4(ae4 ae4Var, Runnable runnable, c9 c9Var, int i) {
        this.a = i;
        this.b = ae4Var;
        this.c = runnable;
        this.o = c9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ae4 ae4Var = this.b;
                ae4Var.getClass();
                final Runnable runnable = this.c;
                final c9 c9Var = this.o;
                final int i = 0;
                ae4Var.a.execute(new Runnable() { // from class: wd4
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e) {
                                    ((ce4) c9Var.b).j(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ce4) c9Var.b).j(e2);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                c9 c9Var2 = c9Var;
                                try {
                                    runnable2.run();
                                    ((ce4) c9Var2.b).i(null);
                                    return;
                                } catch (Exception e3) {
                                    ((ce4) c9Var2.b).j(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                ae4 ae4Var2 = this.b;
                ae4Var2.getClass();
                final Runnable runnable2 = this.c;
                final c9 c9Var2 = this.o;
                final int i2 = 2;
                ae4Var2.a.execute(new Runnable() { // from class: wd4
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ce4) c9Var2.b).j(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ce4) c9Var2.b).j(e2);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                c9 c9Var22 = c9Var2;
                                try {
                                    runnable22.run();
                                    ((ce4) c9Var22.b).i(null);
                                    return;
                                } catch (Exception e3) {
                                    ((ce4) c9Var22.b).j(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                ae4 ae4Var3 = this.b;
                ae4Var3.getClass();
                final Runnable runnable3 = this.c;
                final c9 c9Var3 = this.o;
                final int i3 = 1;
                ae4Var3.a.execute(new Runnable() { // from class: wd4
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i3) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e) {
                                    ((ce4) c9Var3.b).j(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ce4) c9Var3.b).j(e2);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                c9 c9Var22 = c9Var3;
                                try {
                                    runnable22.run();
                                    ((ce4) c9Var22.b).i(null);
                                    return;
                                } catch (Exception e3) {
                                    ((ce4) c9Var22.b).j(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
