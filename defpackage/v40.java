package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* loaded from: classes.dex */
public final class v40 implements r30 {
    public boolean X;
    public boolean Y;
    public final t40 Z;
    public final va9 a;
    public final mib b;
    public final r7e c;
    public final s30 o;

    public v40(Context context, va9 va9Var, mib mibVar) {
        this.a = va9Var;
        this.b = mibVar;
        r7e r7eVarD = w40.a.getAccessor().d(so1.class);
        this.c = new r7e(new b5(context, 4));
        this.o = new s30(context, this);
        gvf gvfVar = new gvf(3, this);
        this.Z = new t40(this);
        r7e r7eVar = new r7e(new c6(13, this));
        ((nb9) va9Var).e(gvfVar);
        ((ep1) ((so1) r7eVarD.getValue())).d((u40) r7eVar.getValue());
    }

    public static final boolean b(v40 v40Var) {
        for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) v40Var.c.getValue()).getDevices(2)) {
            int type = audioDeviceInfo.getType();
            if (type == 3 || type == 4 || type == 8) {
                return true;
            }
        }
        return false;
    }

    public static final void c(v40 v40Var) {
        boolean z = ((nb9) v40Var.a).x;
        s30 s30Var = v40Var.o;
        if (z) {
            s30Var.p(1);
            v40Var.d();
            return;
        }
        s30Var.o();
        if (v40Var.X) {
            v40Var.X = false;
            mib mibVar = v40Var.b;
            mibVar.b();
            mibVar.h.remove(v40Var.Z);
        }
    }

    @Override // defpackage.r30
    public final boolean a() {
        return ((nb9) this.a).x;
    }

    public final void d() {
        if (this.Y && !this.X && ((nb9) this.a).x) {
            this.X = true;
            mib mibVar = this.b;
            mibVar.a();
            mibVar.h.add(this.Z);
        }
    }

    @Override // defpackage.r30
    public final float e() {
        return ((nb9) this.a).z;
    }

    @Override // defpackage.r30
    public final void g(float f) {
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.o.n(i);
    }

    @Override // defpackage.r30
    public final void pause() {
        va9 va9Var = this.a;
        if (va9Var.b()) {
            return;
        }
        ((nb9) va9Var).q();
    }

    @Override // defpackage.r30
    public final void play() {
        va9 va9Var = this.a;
        if (va9Var.b()) {
            return;
        }
        this.o.p(1);
        ((nb9) va9Var).r();
    }
}
