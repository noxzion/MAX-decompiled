package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class v1f implements b9f {
    public final v2f X;
    public final WeakReference Y;
    public final kr7 Z;
    public final String a;
    public final long b;
    public final k7f c;
    public final yya o;

    public v1f(String str, long j, k7f k7fVar, yya yyaVar, v2f v2fVar, WeakReference weakReference, ja2 ja2Var) {
        this.a = str;
        this.b = j;
        this.c = k7fVar;
        this.o = yyaVar;
        this.X = v2fVar;
        this.Y = weakReference;
        this.Z = ja2Var;
    }

    @Override // defpackage.b9f
    public final void G(Surface surface) {
        String name = v1f.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            long j = this.b;
            String str = this.a;
            boolean zA = this.c.a();
            StringBuilder sbJ = m4b.j("Player autoplay. Surface created, \n                            |msgId:", j, ", \n                            |attachId:", str);
            sbJ.append("\n                            |playing:");
            sbJ.append(zA);
            fn6Var.d(tn7Var, name, i0e.E(sbJ.toString()), null);
        }
        this.c.L0(surface);
    }

    @Override // defpackage.b9f
    public final int M0() {
        return this.X.getHeight();
    }

    @Override // defpackage.b9f
    public final int R() {
        return this.X.getWidth();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1f)) {
            return false;
        }
        v1f v1fVar = (v1f) obj;
        return hhd.f(this.a, v1fVar.a) && this.b == v1fVar.b && hhd.f(this.c, v1fVar.c) && hhd.f(this.o, v1fVar.o) && hhd.f(this.X, v1fVar.X) && hhd.f(this.Y, v1fVar.Y) && hhd.f(this.Z, v1fVar.Z);
    }

    public final int hashCode() {
        return this.Z.hashCode() + ((this.Y.hashCode() + ((this.X.hashCode() + ((this.o.hashCode() + ((this.c.hashCode() + sxe.m(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.b9f
    public final int j() {
        this.X.getClass();
        return 2;
    }

    @Override // defpackage.b9f
    public final void onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        String name = v1f.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            long j = this.b;
            String str = this.a;
            boolean zA = this.c.a();
            int iG = this.Z.g();
            StringBuilder sbJ = m4b.j("Player autoplay. Surface destroyed, \n                            |msgId:", j, ", \n                            |attachId:", str);
            sbJ.append("\n                            |playing:");
            sbJ.append(zA);
            sbJ.append("\n                            |states:");
            sbJ.append(iG);
            fn6Var.d(tn7Var, name, i0e.E(sbJ.toString()), null);
        }
        this.o.a(this.c);
        h9f h9fVar = (h9f) this.Y.get();
        if (h9fVar != null) {
            h9fVar.t();
        }
        this.Z.e(this.a);
    }

    public final String toString() {
        return "PlayingState(attachId=" + this.a + ", messageId=" + this.b + ", player=" + this.c + ", playerHolder=" + this.o + ", videoContent=" + this.X + ", weakViewRef=" + this.Y + ", states=" + this.Z + ")";
    }
}
