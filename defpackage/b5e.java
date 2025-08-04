package defpackage;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b5e implements SurfaceHolder.Callback {
    public Size X;
    public boolean Y = false;
    public boolean Z = false;
    public Size a;
    public y4e b;
    public y4e c;
    public xz o;
    public final /* synthetic */ c5e w0;

    public b5e(c5e c5eVar) {
        this.w0 = c5eVar;
    }

    public final boolean a() {
        c5e c5eVar = this.w0;
        Surface surface = c5eVar.e.getHolder().getSurface();
        if (this.Y || this.b == null || !Objects.equals(this.a, this.X)) {
            return false;
        }
        xz xzVar = this.o;
        y4e y4eVar = this.b;
        Objects.requireNonNull(y4eVar);
        y4eVar.b(surface, kq3.a(c5eVar.e.getContext()), new jv1(8, xzVar));
        this.Y = true;
        c5eVar.a = true;
        c5eVar.m();
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.X = new Size(i2, i3);
        a();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        y4e y4eVar;
        if (!this.Z || (y4eVar = this.c) == null) {
            return;
        }
        y4eVar.d();
        y4eVar.j.b(null);
        this.c = null;
        this.Z = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (this.Y) {
            y4e y4eVar = this.b;
            if (y4eVar != null) {
                Objects.toString(y4eVar);
                this.b.l.a();
            }
        } else {
            y4e y4eVar2 = this.b;
            if (y4eVar2 != null) {
                Objects.toString(y4eVar2);
                this.b.d();
            }
        }
        this.Z = true;
        y4e y4eVar3 = this.b;
        if (y4eVar3 != null) {
            this.c = y4eVar3;
        }
        this.Y = false;
        this.b = null;
        this.o = null;
        this.X = null;
        this.a = null;
    }
}
