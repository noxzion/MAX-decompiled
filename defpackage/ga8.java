package defpackage;

import android.view.KeyEvent;
import android.widget.SeekBar;
import androidx.mediarouter.app.d;
import androidx.mediarouter.app.e;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ga8 extends fja {
    public final /* synthetic */ int e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ ga8(KeyEvent.Callback callback, int i) {
        this.e = i;
        this.f = callback;
    }

    @Override // defpackage.fja
    public void m() {
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
        }
    }

    @Override // defpackage.fja
    public void n() {
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
        }
    }

    @Override // defpackage.fja
    public void o() {
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
        }
    }

    @Override // defpackage.fja
    public void p() {
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
            case 1:
                ((ka8) this.f).g();
                break;
            case 3:
                ((ab8) this.f).g();
                break;
            case 4:
                ((jb8) this.f).n();
                break;
        }
    }

    @Override // defpackage.fja
    public final void q(xb8 xb8Var) {
        x3a x3aVarB;
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
            case 1:
                ((ka8) this.f).g();
                break;
            case 2:
                ((d) this.f).q(true);
                break;
            case 3:
                ((ab8) this.f).g();
                break;
            default:
                jb8 jb8Var = (jb8) this.f;
                if (xb8Var == jb8Var.x0 && xb8.a() != null) {
                    wb8 wb8Var = xb8Var.a;
                    wb8Var.getClass();
                    yb8.b();
                    for (xb8 xb8Var2 : Collections.unmodifiableList(wb8Var.b)) {
                        if (!Collections.unmodifiableList(jb8Var.x0.u).contains(xb8Var2) && (x3aVarB = jb8Var.x0.b(xb8Var2)) != null && x3aVarB.A() && !jb8Var.z0.contains(xb8Var2)) {
                            jb8Var.o();
                            jb8Var.m();
                            break;
                        }
                    }
                }
                jb8Var.n();
                break;
        }
    }

    @Override // defpackage.fja
    public void r() {
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
            case 1:
                ((ka8) this.f).g();
                break;
            case 3:
                ((ab8) this.f).g();
                break;
            case 4:
                ((jb8) this.f).n();
                break;
        }
    }

    @Override // defpackage.fja
    public void s(xb8 xb8Var) {
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
            case 1:
                ((ka8) this.f).dismiss();
                break;
            case 3:
                ((ab8) this.f).dismiss();
                break;
            case 4:
                jb8 jb8Var = (jb8) this.f;
                jb8Var.x0 = xb8Var;
                jb8Var.o();
                jb8Var.m();
                break;
        }
    }

    @Override // defpackage.fja
    public void t() {
        switch (this.e) {
            case 0:
                ((ia8) this.f).b();
                break;
            case 2:
                ((d) this.f).q(false);
                break;
            case 4:
                ((jb8) this.f).n();
                break;
        }
    }

    @Override // defpackage.fja
    public void u(xb8 xb8Var) {
        e eVar;
        KeyEvent.Callback callback = this.f;
        switch (this.e) {
            case 2:
                d dVar = (d) callback;
                SeekBar seekBar = (SeekBar) dVar.f1.get(xb8Var);
                int i = xb8Var.o;
                int i2 = d.D1;
                if (seekBar != null && dVar.a1 != xb8Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 4:
                int i3 = jb8.i1;
                jb8 jb8Var = (jb8) callback;
                if (jb8Var.L0 != xb8Var && (eVar = (e) jb8Var.K0.get(xb8Var.c)) != null) {
                    int i4 = eVar.J0.o;
                    eVar.B(i4 == 0);
                    eVar.L0.setProgress(i4);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.fja
    public void v() {
        switch (this.e) {
            case 0:
                ((ia8) this.f).getClass();
                break;
        }
    }
}
