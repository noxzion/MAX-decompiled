package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class az5 implements xy5 {
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public ok7 j;
    public r8c k;
    public uy5 a = uy5.d;
    public final String b = az5.class.getName();
    public final r7e f = new r7e(new gz3(15, this));
    public final int g = a24.X(120 * dh4.c().getDisplayMetrics().density);
    public final int h = a24.X(146 * dh4.c().getDisplayMetrics().density);
    public final int[] i = new int[2];

    public az5(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.c = t97Var2;
        this.d = t97Var3;
        this.e = t97Var;
    }

    @Override // defpackage.xy5
    public final uy5 c() {
        return this.a;
    }

    @Override // defpackage.xy5
    public final boolean d() {
        v2f v2fVar = this.a.a;
        if (v2fVar == null) {
            udd.s(this.b, "You should call init before prepare!", null);
            return false;
        }
        Uri uriL = v2fVar.l();
        int i = oze.a;
        String scheme = uriL.getScheme();
        if (TextUtils.isEmpty(scheme) || "file".equals(scheme)) {
            ok7 ok7Var = this.j;
            if (ok7Var == null || !ok7Var.d()) {
                return false;
            }
        } else {
            r8c r8cVar = this.k;
            if (r8cVar == null || !r8cVar.d()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.xy5
    public final Object e(long j, Continuation continuation) {
        v2f v2fVar = this.a.a;
        if (v2fVar == null) {
            udd.s(this.b, "You should call setVideoContent before extractFrame!", null);
            return null;
        }
        Uri uriL = v2fVar.l();
        int i = oze.a;
        String scheme = uriL.getScheme();
        if (TextUtils.isEmpty(scheme) || "file".equals(scheme)) {
            ok7 ok7Var = this.j;
            if (ok7Var != null) {
                return ok7Var.e(j, continuation);
            }
        } else {
            r8c r8cVar = this.k;
            if (r8cVar != null) {
                return r8cVar.e(j, continuation);
            }
        }
        return null;
    }

    @Override // defpackage.xy5
    public final void f(uy5 uy5Var) {
        v2f v2fVar;
        if (uy5Var.equals(this.a) || (v2fVar = uy5Var.a) == null) {
            return;
        }
        if (uy5Var.b == 0 || uy5Var.c == 0) {
            int width = v2fVar.getWidth();
            int height = v2fVar.getHeight();
            int[] iArr = this.i;
            int i = this.g;
            if (width <= 0 || height <= 0) {
                iArr[0] = i;
                iArr[1] = i;
            } else if (width < height) {
                oyb.B(i, i, width, height, iArr);
            } else {
                int i2 = this.h;
                oyb.B(i2, i2, width, height, iArr);
            }
            this.a = new uy5(v2fVar, iArr[0], iArr[1]);
        } else {
            this.a = uy5Var;
        }
        Uri uriL = v2fVar.l();
        int i3 = oze.a;
        String scheme = uriL.getScheme();
        if (TextUtils.isEmpty(scheme) || "file".equals(scheme)) {
            if (this.j == null) {
                this.j = new ok7((pae) this.d.getValue(), (sma) this.c.getValue());
            }
            ok7 ok7Var = this.j;
            if (ok7Var != null) {
                ok7Var.a = this.a;
                return;
            }
            return;
        }
        if (this.k == null) {
            this.k = new r8c((fr6) this.f.getValue());
        }
        r8c r8cVar = this.k;
        if (r8cVar != null) {
            r8cVar.c = this.a;
        }
    }

    @Override // defpackage.xy5
    public final void prepare() throws NumberFormatException {
        v2f v2fVar = this.a.a;
        String str = this.b;
        if (v2fVar == null) {
            udd.s(str, "You should call init before prepare!", null);
            return;
        }
        if (!d()) {
            udd.T(str, "Can't extract video frame", new Object[0]);
            return;
        }
        Uri uriL = v2fVar.l();
        int i = oze.a;
        String scheme = uriL.getScheme();
        if (TextUtils.isEmpty(scheme) || "file".equals(scheme)) {
            ok7 ok7Var = this.j;
            if (ok7Var != null) {
                ok7Var.prepare();
                return;
            }
            return;
        }
        r8c r8cVar = this.k;
        if (r8cVar != null) {
            r8cVar.prepare();
        }
    }
}
