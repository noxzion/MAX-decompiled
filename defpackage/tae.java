package defpackage;

import java.io.File;
import ru.ok.tamtam.android.emoji.font.LoadEmojiFontWorker;

/* loaded from: classes2.dex */
public final class tae implements dd3 {
    public long A0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public pn1 w0;
    public c97 x0;
    public ea6 y0;
    public int z0;

    public tae(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = t97Var4;
        this.X = t97Var5;
        this.Y = t97Var6;
        this.Z = t97Var7;
    }

    @Override // defpackage.dd3
    public final void a() {
    }

    @Override // defpackage.dd3
    public final void b() {
        if (((ed3) this.Z.getValue()).b() == wd3.c) {
            c(this.y0);
            return;
        }
        tic.b(this.x0);
        ea6 ea6Var = this.y0;
        if (ea6Var != null) {
            int i = this.z0;
            udd.p(LoadEmojiFontWorker.TAG, "onDownloadEmojiFontProgressChange %d", Integer.valueOf(i));
            ((LoadEmojiFontWorker) ea6Var.b).state = new si7(i);
        }
    }

    public final void c(ea6 ea6Var) {
        udd.q("tae", "Load font");
        this.y0 = ea6Var;
        if (!tic.c(this.w0)) {
            udd.q("tae", "Font already loading");
            return;
        }
        mv9 mv9Var = new mv9(2, new m5(15, this));
        mbe mbeVar = (mbe) this.X.getValue();
        mbeVar.getClass();
        yhd yhdVarI = mv9Var.m(((nbe) mbeVar).a()).i(cnc.d);
        pn1 pn1Var = new pn1(new rae(this, ea6Var, 0), 2, new rae(this, ea6Var, 1));
        yhdVarI.k(pn1Var);
        this.w0 = pn1Var;
    }

    public final void d(File file, ea6 ea6Var) {
        udd.q("tae", "Tam emoji font loaded");
        t97 t97Var = this.X;
        t97 t97Var2 = this.Y;
        nxc nxcVar = new nxc();
        nxcVar.a = file;
        nxcVar.b = t97Var;
        nxcVar.c = t97Var2;
        tt5 tt5Var = new tt5(nxcVar);
        if (ea6Var != null) {
            udd.p(LoadEmojiFontWorker.TAG, "onDownloadEmojiFontSuccess %s", tt5Var);
            ((LoadEmojiFontWorker) ea6Var.b).state = new ti7(tt5Var);
        }
        ((ed3) this.Z.getValue()).e(this);
        this.y0 = null;
    }
}
