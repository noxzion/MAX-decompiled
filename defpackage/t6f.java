package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes2.dex */
public final class t6f implements b9f {
    public final v2f X;
    public final int Y;
    public final k7f Z;
    public final long a;
    public final String b;
    public final rz c;
    public final float o;
    public final yya w0;

    public t6f(long j, String str, rz rzVar, float f, v2f v2fVar, int i, k7f k7fVar, yya yyaVar) {
        this.a = j;
        this.b = str;
        this.c = rzVar;
        this.o = f;
        this.X = v2fVar;
        this.Y = i;
        this.Z = k7fVar;
        this.w0 = yyaVar;
    }

    public static t6f a(t6f t6fVar, int i) {
        return new t6f(t6fVar.a, t6fVar.b, t6fVar.c, t6fVar.o, t6fVar.X, i, t6fVar.Z, t6fVar.w0);
    }

    @Override // defpackage.b9f
    public final void G(Surface surface) {
        this.Z.L0(surface);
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
        if (!(obj instanceof t6f)) {
            return false;
        }
        t6f t6fVar = (t6f) obj;
        return this.a == t6fVar.a && hhd.f(this.b, t6fVar.b) && hhd.f(this.c, t6fVar.c) && Float.compare(this.o, t6fVar.o) == 0 && hhd.f(this.X, t6fVar.X) && this.Y == t6fVar.Y && hhd.f(this.Z, t6fVar.Z) && hhd.f(this.w0, t6fVar.w0);
    }

    public final int hashCode() {
        return this.w0.hashCode() + ((this.Z.hashCode() + us8.h(this.Y, (this.X.hashCode() + th2.e((this.c.hashCode() + me4.d(Long.hashCode(this.a) * 31, 31, this.b)) * 31, this.o, 31)) * 31, 31)) * 31);
    }

    @Override // defpackage.b9f
    public final int j() {
        return 3;
    }

    @Override // defpackage.b9f
    public final void onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        yya yyaVar = this.w0;
        k7f k7fVar = this.Z;
        yyaVar.a(k7fVar);
        k7fVar.M0();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoMessageState(messageId=");
        sb.append(this.a);
        sb.append(", attachId=");
        sb.append(this.b);
        sb.append(", attachModel=");
        sb.append(this.c);
        sb.append(", currentPosition=");
        sb.append(this.o);
        sb.append(", videoContent=");
        sb.append(this.X);
        sb.append(", state=");
        int i = this.Y;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "STOP" : "PAUSE" : "PLAY" : "PREPARE");
        sb.append(", player=");
        sb.append(this.Z);
        sb.append(", playerHolder=");
        sb.append(this.w0);
        sb.append(")");
        return sb.toString();
    }
}
